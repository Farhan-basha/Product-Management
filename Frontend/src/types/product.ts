export type Product = {
  id: string
  productId: number
  name: string
  category: string
  price: number
  stock: number
  status: "ACTIVE" | "INACTIVE"
  dateAdded: string // ISO date string
  lastUpdated?: string // ISO date string
}
