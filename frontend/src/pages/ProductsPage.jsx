import { useEffect, useState } from 'react'
import api, { errorMessage } from '../api'

const empty = { name: '', price: '', stockQuantity: 0, categoryId: '' }

export default function ProductsPage() {
    const [products, setProducts] = useState([])
    const [categories, setCategories] = useState([])
    const [form, setForm] = useState(empty)
    const [editId, setEditId] = useState(null)
    const [error, setError] = useState('')

    const load = () =>
        api.get('/products')
            .then((res) => setProducts(res.data))
            .catch((e) => setError(errorMessage(e)))

    useEffect(() => {
        load()
        api.get('/categories')
            .then((res) => setCategories(res.data))
            .catch((e) => setError(errorMessage(e)))
    }, [])

    const change = (field) => (e) => setForm({ ...form, [field]: e.target.value })
    const reset = () => { setForm(empty); setEditId(null); setError('') }

    const submit = async (event) => {
        event.preventDefault()
        try {
            if (editId) await api.put(`/products/${editId}`, form)
            else await api.post('/products', form)
            reset()
            load()
        } catch (e) {
            setError(errorMessage(e))
        }
    }

    const edit = (p) => {
        setEditId(p.id)
        setForm({ name: p.name, price: p.price,
            stockQuantity: p.stockQuantity, categoryId: p.categoryId })
        setError('')
    }

    const remove = async (id) => {
        if (!window.confirm('Delete this product?')) return
        try {
            await api.delete(`/products/${id}`)
            reset()
            load()
        } catch (e) {
            setError(errorMessage(e))
        }
    }

    return (
        <>
            <h1>Products</h1>
            {error && <p className="error">{error}</p>}

            <form onSubmit={submit}>
                <input placeholder="name" required value={form.name} onChange={change('name')} />
                <input type="number" step="0.001" min="0.001" placeholder="price" required
                       value={form.price} onChange={change('price')} />
                <input type="number" min="0" placeholder="stock" required
                       value={form.stockQuantity} onChange={change('stockQuantity')} />
                <select required value={form.categoryId} onChange={change('categoryId')}>
                    <option value="">Category...</option>
                    {categories.map((c) => <option key={c.id} value={c.id}>{c.name}</option>)}
                </select>
                <button type="submit">{editId ? 'Update' : 'Add'}</button>
                {editId && <button type="button" onClick={reset}>Cancel</button>}
            </form>

            <table>
                <thead>
                <tr><th>Name</th><th>Price</th><th>Stock</th><th>Category</th><th>Actions</th></tr>
                </thead>
                <tbody>
                {products.map((p) => (
                    <tr key={p.id}>
                        <td>{p.name}</td>
                        <td>{p.price}</td>
                        <td>{p.stockQuantity}</td>
                        <td>{p.categoryName}</td>
                        <td>
                            <button onClick={() => edit(p)}>Edit</button>
                            <button onClick={() => remove(p.id)}>Delete</button>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </>
    )
}