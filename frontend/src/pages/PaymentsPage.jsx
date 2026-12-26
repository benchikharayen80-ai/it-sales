import { useEffect, useState } from 'react'
import api, { errorMessage } from '../api'

const empty = { invoiceId: '', currencyId: '', amount: '', method: 'CASH' }

export default function PaymentsPage() {
    const [data, setData] = useState({ payments: [], invoices: [], currencies: [] })
    const [form, setForm] = useState(empty)
    const [error, setError] = useState('')

    const fail = (e) => setError(errorMessage(e))
    const load = () =>
        Promise.all(['payments', 'invoices', 'currencies'].map((n) => api.get(`/${n}`)))
            .then(([p, i, c]) => setData({ payments: p.data, invoices: i.data, currencies: c.data }))
            .catch(fail)
    useEffect(() => { load() }, [])

    const change = (field) => (e) => setForm({ ...form, [field]: e.target.value })

    const submit = async (event) => {
        event.preventDefault()
        try {
            await api.post('/payments', form)
            setForm(empty); setError(''); load()
        } catch (e) { fail(e) }
    }

    const remove = async (id) => {
        if (!window.confirm('Delete this payment?')) return
        try { await api.delete(`/payments/${id}`); setError(''); load() }
        catch (e) { fail(e) }
    }

    return (
        <>
            <h1>Payments</h1>
            {error && <p className="error">{error}</p>}
            <form onSubmit={submit}>
                <select required value={form.invoiceId} onChange={change('invoiceId')}>
                    <option value="">Invoice...</option>
                    {data.invoices.filter((i) => i.status !== 'PAID').map((i) => (
                        <option key={i.id} value={i.id}>
                            {i.number} - {i.clientName} ({i.remaining} {i.currencyCode} left)
                        </option>
                    ))}
                </select>
                <select required value={form.currencyId} onChange={change('currencyId')}>
                    <option value="">Currency...</option>
                    {data.currencies.map((c) => <option key={c.id} value={c.id}>{c.code}</option>)}
                </select>
                <input type="number" step="0.001" min="0.001" placeholder="amount" required
                       value={form.amount} onChange={change('amount')} />
                <select value={form.method} onChange={change('method')}>
                    {['CASH', 'CHECK', 'CARD', 'TRANSFER'].map((m) => <option key={m}>{m}</option>)}
                </select>
                <button type="submit">Add payment</button>
            </form>

            <table>
                <thead>
                <tr><th>Date</th><th>Invoice</th><th>Client</th>
                    <th>Amount</th><th>Method</th><th>Actions</th></tr>
                </thead>
                <tbody>
                {data.payments.map((p) => (
                    <tr key={p.id}>
                        <td>{p.date}</td><td>{p.invoiceNumber}</td><td>{p.clientName}</td>
                        <td>{p.amount} {p.currencyCode}</td><td>{p.method}</td>
                        <td><button onClick={() => remove(p.id)}>Delete</button></td>
                    </tr>
                ))}
                </tbody>
            </table>
        </>
    )
}