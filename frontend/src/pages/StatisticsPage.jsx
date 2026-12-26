import { useEffect, useState } from 'react'
import api, { errorMessage } from '../api'

function Table({ title, head, rows }) {
    return (
        <>
            <h2>{title}</h2>
            <table>
                <thead><tr>{head.map((h) => <th key={h}>{h}</th>)}</tr></thead>
                <tbody>
                {rows.map((r, i) => <tr key={i}>{r.map((v, j) => <td key={j}>{v}</td>)}</tr>)}
                </tbody>
            </table>
        </>
    )
}

export default function StatisticsPage() {
    const [clients, setClients] = useState([])
    const [client, setClient] = useState(null)
    const [loyal, setLoyal] = useState([])
    const [best, setBest] = useState([])
    const [out, setOut] = useState([])
    const [money, setMoney] = useState(null)
    const [year, setYear] = useState('')
    const [error, setError] = useState('')

    const get = (url, set) =>
        api.get(url).then((r) => set(r.data)).catch((e) => setError(errorMessage(e)))

    useEffect(() => {
        get('/clients', setClients)
        get('/stats/loyal-clients', setLoyal)
        get('/stats/out-of-stock', setOut)
        get('/stats/financial', setMoney)
    }, [])

    useEffect(() => {
        get(`/stats/best-products${year ? `?year=${year}` : ''}`, setBest)
    }, [year])

    const productRows = (list) => list.map((p) => [p.productName, p.quantity])

    return (
        <>
            <h1>Statistics</h1>
            {error && <p className="error">{error}</p>}

            {money && (
                <p>Revenue: {money.revenue} TND | Collected: {money.collected} TND |
                    Outstanding: {money.outstanding} TND</p>
            )}

            <h2>Client</h2>
            <select onChange={(e) => e.target.value
                ? get(`/stats/clients/${e.target.value}`, setClient) : setClient(null)}>
                <option value="">Client...</option>
                {clients.map((c) => <option key={c.id} value={c.id}>{c.name}</option>)}
            </select>
            {client && (
                <>
                    <p>Revenue: {client.revenue} TND | Outstanding: {client.outstanding} TND |
                        Paid invoices: {client.paidInvoices} | Unpaid: {client.unpaidInvoices}</p>
                    <Table title="Most requested products" head={['Product', 'Quantity']}
                           rows={productRows(client.topProducts)} />
                </>
            )}

            <Table title="Most loyal clients" head={['Client', 'Invoices', 'Revenue (TND)']}
                   rows={loyal.map((c) => [c.clientName, c.invoiceCount, c.revenue])} />

            <input type="number" placeholder="year (all)" value={year}
                   onChange={(e) => setYear(e.target.value)} />
            <Table title="Best-selling products" head={['Product', 'Quantity']}
                   rows={productRows(best)} />

            <Table title="Out of stock" head={['Product']} rows={out.map((n) => [n])} />

            <Table title="Debts per client" head={['Client', 'Debt (TND)']}
                   rows={(money?.debts ?? []).map((d) => [d.clientName, d.debt])} />
        </>
    )
}