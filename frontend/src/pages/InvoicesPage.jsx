import { useEffect, useState } from 'react'
import api, { errorMessage } from '../api'

const emptyLine = { productId: '', quantity: 1 }

export default function InvoicesPage() {
    const [data, setData] = useState({ invoices: [], clients: [], currencies: [], products: [] })
    const [clientId, setClientId] = useState('')
    const [currencyId, setCurrencyId] = useState('')
    const [lines, setLines] = useState([emptyLine])
    const [error, setError] = useState('')
    const [filter, setFilter] = useState('ALL')

    const fail = (e) => setError(errorMessage(e))
    const load = () =>
        Promise.all(['invoices', 'clients', 'currencies', 'products'].map((n) => api.get(`/${n}`)))
            .then(([i, c, cu, p]) =>
                setData({ invoices: i.data, clients: c.data, currencies: cu.data, products: p.data }))
            .catch(fail)
    useEffect(() => { load() }, [])

    const setLine = (index, field, value) =>
        setLines(lines.map((l, i) => (i === index ? { ...l, [field]: value } : l)))

    const submit = async (event) => {
        event.preventDefault()
        try {
            await api.post('/invoices', { clientId, currencyId, lines })
            setLines([emptyLine]); setError(''); load()
        } catch (e) { fail(e) }
    }

    const remove = async (id) => {
        if (!window.confirm('Delete this invoice?')) return
        try { await api.delete(`/invoices/${id}`); setError(''); load() }
        catch (e) { fail(e) }
    }

    const options = (list, label) =>
        list.map((x) => <option key={x.id} value={x.id}>{x[label]}</option>)

    return (
        <>
            <h1>Invoices</h1>
            {error && <p className="error">{error}</p>}
            <form onSubmit={submit}>
                <select required value={clientId} onChange={(e) => setClientId(e.target.value)}>
                    <option value="">Client...</option>{options(data.clients, 'name')}
                </select>
                <select required value={currencyId} onChange={(e) => setCurrencyId(e.target.value)}>
                    <option value="">Currency...</option>{options(data.currencies, 'code')}
                </select>
                {lines.map((l, index) => (
                    <div key={index} style={{ width: '100%' }}>
                        <select required value={l.productId}
                                onChange={(e) => setLine(index, 'productId', e.target.value)}>
                            <option value="">Product...</option>{options(data.products, 'name')}
                        </select>
                        <input type="number" min="1" required value={l.quantity}
                               onChange={(e) => setLine(index, 'quantity', e.target.value)} />
                        {lines.length > 1 && (
                            <button type="button"
                                    onClick={() => setLines(lines.filter((_, i) => i !== index))}>Remove</button>
                        )}
                    </div>
                ))}
                <button type="button" onClick={() => setLines([...lines, emptyLine])}>Add line</button>
                <button type="submit">Create invoice</button>
            </form>
            <select value={filter} onChange={(e) => setFilter(e.target.value)}>
                {['ALL', 'PAID', 'PARTIAL', 'UNPAID'].map((s) => <option key={s}>{s}</option>)}
            </select>
            <table>
                <thead>
                <tr><th>Number</th><th>Date</th><th>Client</th><th>Total</th>
                    <th>Paid</th><th>Remaining</th><th>Status</th><th>Actions</th></tr>
                </thead>
                <tbody>
                {data.invoices.filter((i) => filter === 'ALL' || i.status === filter).map((i) => (
                    <tr key={i.id}>
                        <td>{i.number}</td><td>{i.date}</td><td>{i.clientName}</td>
                        <td>{i.total} {i.currencyCode}</td><td>{i.paid}</td>
                        <td>{i.remaining}</td><td><span className={`badge ${i.status}`}>{i.status}</span></td>
                        <td><button onClick={() => remove(i.id)}>Delete</button></td>
                    </tr>
                ))}
                </tbody>
            </table>
        </>
    )
}