import { BrowserRouter, Navigate, NavLink, Route, Routes } from 'react-router-dom'
import ClientsPage from './pages/ClientsPage'
import CategoriesPage from './pages/CategoriesPage'
import ProductsPage from './pages/ProductsPage'
import CurrenciesPage from './pages/CurrenciesPage'
import InvoicesPage from './pages/InvoicesPage'
import PaymentsPage from './pages/PaymentsPage'
import StatisticsPage from './pages/StatisticsPage'

const pages = [
    ['clients', 'Clients', ClientsPage],
    ['categories', 'Categories', CategoriesPage],
    ['products', 'Products', ProductsPage],
    ['currencies', 'Currencies', CurrenciesPage],
    ['invoices', 'Invoices', InvoicesPage],
    ['payments', 'Payments', PaymentsPage],
    ['statistics', 'Statistics', StatisticsPage],
]

export default function App() {
    return (
        <BrowserRouter>
            <header>
                <strong>IT Sales</strong>
                <nav>
                    {pages.map(([path, label]) => <NavLink key={path} to={`/${path}`}>{label}</NavLink>)}
                </nav>
            </header>
            <main>
                <Routes>
                    <Route path="/" element={<Navigate to="/clients" />} />
                    {pages.map(([path, , Page]) => <Route key={path} path={`/${path}`} element={<Page />} />)}
                </Routes>
            </main>
        </BrowserRouter>
    )
}