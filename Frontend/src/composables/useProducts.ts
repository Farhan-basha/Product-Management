import { ref, computed } from "vue";
import type { Product } from "@/types/product";
import * as productService from "@/services/productService";

export function useProducts() {
  const search = ref("");
  const category = ref<string | null>(null);
  const status = ref<"ACTIVE" | "INACTIVE" | null>(null);
  const sortBy = ref("Name");
  const loading = ref(false);
  const error = ref<string | null>(null);

  const products = ref<Product[]>([]);

  const filteredProducts = computed(() => {
    let data = products.value;

    if (search.value)
      data = data.filter((p) =>
        p.name.toLowerCase().includes(search.value.toLowerCase()),
      );

    if (category.value)
      data = data.filter((p) => p.category === category.value);

    if (status.value) data = data.filter((p) => p.status === status.value);

    if (sortBy.value === "Name")
      data = [...data].sort((a, b) => a.name.localeCompare(b.name));

    return data;
  });

  // Basic Stats
  const totalProducts = computed(() => products.value.length);
  const activeProducts = computed(
    () => products.value.filter((p) => p.status === "ACTIVE").length,
  );
  const inactiveProducts = computed(
    () => products.value.filter((p) => p.status === "INACTIVE").length,
  );
  const lowStock = computed(
    () => products.value.filter((p) => p.stock > 0 && p.stock <= 5).length,
  );
  const outOfStock = computed(
    () => products.value.filter((p) => p.stock === 0).length,
  );

  // Value Stats
  const totalValue = computed(() => {
    const total = products.value.reduce((sum, p) => sum + p.price * p.stock, 0);
    return total.toLocaleString("en-US", {
      style: "currency",
      currency: "INR",
      minimumFractionDigits: 2,
      maximumFractionDigits: 2,
    });
  });

  // const averagePrice = computed(() => {
  //   if (products.value.length === 0) return "$0.00";
  //   const avg = products.value.reduce((sum, p) => sum + p.price, 0) / products.value.length;
  //   return `$${avg.toFixed(2)}`;
  // });

  const averagePrice = computed(() => {
    if (products.value.length === 0) {
      return (0).toLocaleString("en-US", {
        style: "currency",
        currency: "INR",
        minimumFractionDigits: 2,
        maximumFractionDigits: 2,
      });
    }

    const avg =
      products.value.reduce((sum, p) => sum + p.price, 0) /
      products.value.length;

    return avg.toLocaleString("en-US", {
      style: "currency",
      currency: "INR",
      minimumFractionDigits: 2,
      maximumFractionDigits: 2,
    });
  });

  const totalRevenuePotential = computed(() => {
    const total = products.value
      .filter((p) => p.status === "ACTIVE")
      .reduce((sum, p) => sum + p.price * p.stock, 0);
    return total.toLocaleString("en-US", {
      style: "currency",
      currency: "INR",
      minimumFractionDigits: 2,
      maximumFractionDigits: 2,
    });
  });

  // Category Stats
  const totalCategories = computed(() => {
    return new Set(products.value.map((p) => p.category)).size;
  });

  const categoryBreakdown = computed(() => {
    const breakdown: Record<string, number> = {};
    products.value.forEach((p) => {
      breakdown[p.category] = (breakdown[p.category] || 0) + 1;
    });
    return breakdown;
  });

  // Stock Stats
  const totalStockUnits = computed(() => {
    return products.value.reduce((sum, p) => sum + p.stock, 0);
  });

  const averageStockPerProduct = computed(() => {
    if (products.value.length === 0) return 0;
    return Math.round(
      products.value.reduce((sum, p) => sum + p.stock, 0) /
        products.value.length,
    );
  });

  const wellStocked = computed(
    () => products.value.filter((p) => p.stock > 5).length,
  );

  // Top Products
  const mostExpensiveProduct = computed(() => {
    if (products.value.length === 0) return null;
    return products.value.reduce((max, p) => (p.price > max.price ? p : max));
  });

  const lowestStockProduct = computed(() => {
    if (products.value.length === 0) return null;
    return products.value.reduce((min, p) => (p.stock < min.stock ? p : min));
  });

  // Helper: Get date range for a week
  const getWeekRange = (weeksAgo: number = 0) => {
    const now = new Date();
    const dayOfWeek = now.getDay();
    const startOfWeek = new Date(now);
    startOfWeek.setDate(now.getDate() - dayOfWeek - weeksAgo * 7);
    startOfWeek.setHours(0, 0, 0, 0);

    const endOfWeek = new Date(startOfWeek);
    endOfWeek.setDate(startOfWeek.getDate() + 6);
    endOfWeek.setHours(23, 59, 59, 999);

    return { start: startOfWeek, end: endOfWeek };
  };

  // Weekly Financial Metrics
  const currentWeekData = computed(() => {
    const { start, end } = getWeekRange(0);
    const weekProducts = products.value.filter((p) => {
      const addedDate = new Date(p.dateAdded);
      return addedDate >= start && addedDate <= end;
    });

    return {
      productsAdded: weekProducts.length,
      totalValue: weekProducts.reduce((sum, p) => sum + p.price * p.stock, 0),
      avgPrice:
        weekProducts.length > 0
          ? weekProducts.reduce((sum, p) => sum + p.price, 0) /
            weekProducts.length
          : 0,
      totalStock: weekProducts.reduce((sum, p) => sum + p.stock, 0),
      categories: new Set(weekProducts.map((p) => p.category)).size,
    };
  });

  const lastWeekData = computed(() => {
    const { start, end } = getWeekRange(1);
    const weekProducts = products.value.filter((p) => {
      const addedDate = new Date(p.dateAdded);
      return addedDate >= start && addedDate <= end;
    });

    return {
      productsAdded: weekProducts.length,
      totalValue: weekProducts.reduce((sum, p) => sum + p.price * p.stock, 0),
      avgPrice:
        weekProducts.length > 0
          ? weekProducts.reduce((sum, p) => sum + p.price, 0) /
            weekProducts.length
          : 0,
      totalStock: weekProducts.reduce((sum, p) => sum + p.stock, 0),
      categories: new Set(weekProducts.map((p) => p.category)).size,
    };
  });

  const weeklyComparison = computed(() => {
    const current = currentWeekData.value;
    const last = lastWeekData.value;

    const calculateChange = (current: number, previous: number) => {
      if (previous === 0) return current > 0 ? 100 : 0;
      return ((current - previous) / previous) * 100;
    };

    return {
      productsChange: calculateChange(
        current.productsAdded,
        last.productsAdded,
      ),
      valueChange: calculateChange(current.totalValue, last.totalValue),
      avgPriceChange: calculateChange(current.avgPrice, last.avgPrice),
      stockChange: calculateChange(current.totalStock, last.totalStock),
    };
  });

  const last4Weeks = computed(() => {
    return [0, 1, 2, 3].map((weeksAgo) => {
      const { start, end } = getWeekRange(weeksAgo);
      const weekProducts = products.value.filter((p) => {
        const addedDate = new Date(p.dateAdded);
        return addedDate >= start && addedDate <= end;
      });

      const weekLabel =
        weeksAgo === 0
          ? "This Week"
          : weeksAgo === 1
            ? "Last Week"
            : `${weeksAgo} Weeks Ago`;

      return {
        week: weekLabel,
        productsAdded: weekProducts.length,
        totalValue: weekProducts.reduce((sum, p) => sum + p.price * p.stock, 0),
        startDate: start.toLocaleDateString("en-US", {
          month: "short",
          day: "numeric",
        }),
        endDate: end.toLocaleDateString("en-US", {
          month: "short",
          day: "numeric",
        }),
      };
    });
  });

  // API Methods
  const fetchProducts = async () => {
    try {
      loading.value = true;
      error.value = null;
      const { data } = await productService.getProducts();
      products.value = data;
    } catch (err: any) {
      error.value = err.message || "Failed to fetch products";
      console.error("Error fetching products:", err);
    } finally {
      loading.value = false;
    }
  };

  const createProduct = async (
    product: Omit<Product, "id" | "dateAdded" | "lastUpdated">,
  ) => {
    try {
      loading.value = true;
      error.value = null;
      const { data: newProduct } = await productService.createProduct(product);
      products.value.push(newProduct);
    } catch (err: any) {
      error.value = err.message || "Failed to create product";
      console.error("Error creating product:", err);
      throw err;
    } finally {
      loading.value = false;
    }
  };

  const updateProduct = async (product: Product) => {
    try {
      loading.value = true;
      error.value = null;
      const { data: updated } = await productService.updateProduct(
        product.id,
        product,
      );
      const index = products.value.findIndex((p) => p.id === product.id);
      if (index !== -1) {
        products.value[index] = updated;
      }
    } catch (err: any) {
      error.value = err.message || "Failed to update product";
      console.error("Error updating product:", err);
      throw err;
    } finally {
      loading.value = false;
    }
  };

  const deleteProduct = async (id: string) => {
    try {
      loading.value = true;
      error.value = null;
      await productService.deleteProduct(id);
      products.value = products.value.filter((p) => p.id !== id);
    } catch (err: any) {
      error.value = err.message || "Failed to delete product";
      console.error("Error deleting product:", err);
      throw err;
    } finally {
      loading.value = false;
    }
  };

  return {
    search,
    category,
    status,
    sortBy,
    products,
    filteredProducts,
    loading,
    error,
    // API Methods
    fetchProducts,
    createProduct,
    updateProduct,
    deleteProduct,
    // Basic Stats
    totalProducts,
    activeProducts,
    inactiveProducts,
    lowStock,
    outOfStock,
    // Value Stats
    totalValue,
    averagePrice,
    totalRevenuePotential,
    // Category Stats
    totalCategories,
    categoryBreakdown,
    // Stock Stats
    totalStockUnits,
    averageStockPerProduct,
    wellStocked,
    // Top Products
    mostExpensiveProduct,
    lowestStockProduct,
    // Weekly Metrics
    currentWeekData,
    lastWeekData,
    weeklyComparison,
    last4Weeks,
  };
}
