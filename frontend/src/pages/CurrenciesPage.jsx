import { useEffect, useState } from 'react'
import api, { errorMessage } from '../api'

const empty = { code: '', rateToBase: '' }

export default function CurrenciesPage() {
    const [currencies, setCurrencies] = useState([])
    const [form, setForm] = useState(empty)
    const [editId, setEditId] = useState(null)
    const [error, setError] = useState('')

    const fail = (e) => setError(errorMessage(e))
    const load = () => api.get('/currencies').then((r) => setCurrencies(r.data)).catch(fail)
    useEffect(() => { load() }, [])

    const reset = () => { setForm(empty); setEditId(null); setError('') }

    const submit = async (event) => {
        event.preventDefault()
        try {
            if (editId) await api.put(`/currencies/${editId}`, form)
            else await api.post('/currencies', form)
            reset()
            load()
        } catch (e) { fail(e) }
    }

    const remove = async (id) => {
        if (!window.confirm('Delete this currency?')) return
        try {
            await api.delete(`/currencies/${id}`)
            reset()
            load()
        } catch (e) { fail(e) }
    }

    return (
        <>
            <h1>Currencies</h1>
            {error && <p className="error">{error}</p>}
            <form onSubmit={submit}>
                <input placeholder="code (EUR)" required minLength={3} maxLength={3} value={form.code}
                       onChange={(e) => setForm({ ...form, code: e.target.value })} />
                <input type="number" step="0.000001" min="0.000001" placeholder="rate in TND" required
                       value={form.rateToBase}
                       onChange={(e) => setForm({ ...form, rateToBase: e.target.value })} />
                <button type="submit">{editId ? 'Update' : 'Add'}</button>
                {editId && <button type="button" onClick={reset}>Cancel</button>}
            </form>
            <table>
                <thead><tr><th>Code</th><th>Rate (TND)</th><th>Actions</th></tr></thead>
                <tbody>
                {currencies.map((c) => (
                    <tr key={c.id}>
                        <td>{c.code}</td>
                        <td>{c.rateToBase}</td>
                        <td>
                            <button onClick={() => {
                                setEditId(c.id)
                                setForm({ code: c.code, rateToBase: c.rateToBase })
                            }}>Edit</button>
                            <button onClick={() => remove(c.id)}>Delete</button>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </>
    )
}