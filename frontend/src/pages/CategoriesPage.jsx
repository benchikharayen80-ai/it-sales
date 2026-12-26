import { useEffect, useState } from 'react'
import api, { errorMessage } from '../api'

export default function CategoriesPage() {
    const [categories, setCategories] = useState([])
    const [name, setName] = useState('')
    const [editId, setEditId] = useState(null)
    const [error, setError] = useState('')

    const load = () =>
        api.get('/categories')
            .then((res) => setCategories(res.data))
            .catch((e) => setError(errorMessage(e)))

    useEffect(() => { load() }, [])

    const reset = () => { setName(''); setEditId(null); setError('') }

    const submit = async (event) => {
        event.preventDefault()
        try {
            if (editId) await api.put(`/categories/${editId}`, { name })
            else await api.post('/categories', { name })
            reset()
            load()
        } catch (e) {
            setError(errorMessage(e))
        }
    }

    const edit = (c) => { setEditId(c.id); setName(c.name); setError('') }

    const remove = async (id) => {
        if (!window.confirm('Delete this category?')) return
        try {
            await api.delete(`/categories/${id}`)
            reset()
            load()
        } catch (e) {
            setError(errorMessage(e))
        }
    }

    return (
        <>
            <h1>Categories</h1>
            {error && <p className="error">{error}</p>}

            <form onSubmit={submit}>
                <input placeholder="name" required value={name}
                       onChange={(e) => setName(e.target.value)} />
                <button type="submit">{editId ? 'Update' : 'Add'}</button>
                {editId && <button type="button" onClick={reset}>Cancel</button>}
            </form>

            <table>
                <thead><tr><th>Name</th><th>Actions</th></tr></thead>
                <tbody>
                {categories.map((c) => (
                    <tr key={c.id}>
                        <td>{c.name}</td>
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