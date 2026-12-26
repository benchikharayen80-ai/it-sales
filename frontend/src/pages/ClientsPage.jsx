import { useEffect, useState } from 'react'
import api, { errorMessage } from '../api'

const empty = { name: '', email: '', phone: '', address: '' }

export default function ClientsPage() {
    const [clients, setClients] = useState([])
    const [form, setForm] = useState(empty)
    const [editId, setEditId] = useState(null)
    const [error, setError] = useState('')

    const load = () =>
        api.get('/clients')
            .then((res) => setClients(res.data))
            .catch((e) => setError(errorMessage(e)))

    useEffect(() => { load() }, [])

    const reset = () => { setForm(empty); setEditId(null); setError('') }

    const submit = async (event) => {
        event.preventDefault()
        try {
            if (editId) await api.put(`/clients/${editId}`, form)
            else await api.post('/clients', form)
            reset()
            load()
        } catch (e) {
            setError(errorMessage(e))
        }
    }

    const edit = (c) => {
        setEditId(c.id)
        setForm({ name: c.name, email: c.email, phone: c.phone ?? '', address: c.address ?? '' })
        setError('')
    }

    const remove = async (id) => {
        if (!window.confirm('Delete this client?')) return
        try {
            await api.delete(`/clients/${id}`)
            reset()
            load()
        } catch (e) {
            setError(errorMessage(e))
        }
    }

    return (
        <>
            <h1>Clients</h1>
            {error && <p className="error">{error}</p>}

            <form onSubmit={submit}>
                {Object.keys(empty).map((field) => (
                    <input
                        key={field}
                        type={field === 'email' ? 'email' : 'text'}
                        placeholder={field}
                        value={form[field]}
                        required={field === 'name' || field === 'email'}
                        onChange={(e) => setForm({ ...form, [field]: e.target.value })}
                    />
                ))}
                <button type="submit">{editId ? 'Update' : 'Add'}</button>
                {editId && <button type="button" onClick={reset}>Cancel</button>}
            </form>

            <table>
                <thead>
                <tr><th>Name</th><th>Email</th><th>Phone</th><th>Address</th><th>Actions</th></tr>
                </thead>
                <tbody>
                {clients.map((c) => (
                    <tr key={c.id}>
                        <td>{c.name}</td>
                        <td>{c.email}</td>
                        <td>{c.phone}</td>
                        <td>{c.address}</td>
                        <td>
                            <button onClick={() => edit(c)}>Edit</button>
                            <button onClick={() => remove(c.id)}>Delete</button>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </>
    )
}