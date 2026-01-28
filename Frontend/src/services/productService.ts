// import axios from "axios"
// import type { Product } from "@/types/product"

// const API_URL = "http://localhost:8080/products"

// export const getProducts = async () => {
//   const response = await axios.get<Product[]>(API_URL)
//   return response.data
// }

// export const createProduct = async (product: Omit<Product, "id" | "dateAdded" | "lastUpdated">) => {
//   const response = await axios.post<Product>(API_URL, product)
//   return response.data
// }

// export const updateProduct = async (id: string, product: Partial<Product>) => {
//   const response = await axios.put<Product>(`${API_URL}/${id}`, product)
//   return response.data
// }

// export const deleteProduct = async (id: string) => {
//   await axios.delete(`${API_URL}/${id}`)
// }


import axios from "axios"
import type { Product } from "@/types/product"

const API_BASE_URL = "http://localhost:8080/api/products"

export function getProducts() {
  return axios.get<Product[]>(API_BASE_URL)
}

export function createProduct(product: Partial<Product>) {
  return axios.post<Product>(API_BASE_URL, product)
}

export function updateProduct(id: string, product: Product) {
  return axios.put<Product>(`${API_BASE_URL}/${id}`, product)
}

export function deleteProduct(id: string) {
  return axios.delete(`${API_BASE_URL}/${id}`)
}
