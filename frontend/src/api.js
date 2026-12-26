import axios from 'axios'

const api = axios.create({ baseURL: '/api' })

export const errorMessage = (e) =>
    e.response?.data?.message ??
    (e.response?.status === 400 ? 'Invalid data' : 'Request failed')

export default api