import React from "react";
import { ProductType } from "../../../../types/ProductType";
import Image from "next/image";

interface ProductCardProps {
    product: ProductType;
}

const ProductCard: React.FC<ProductCardProps> = ({ product }) => (
    <div className="p-4 bg-gray-50/80 flex flex-col justify-between">
    <a key={product.id} className="group block">
        <Image
            alt={product.title}
            src={product.image}
            width={400}
            height={400}
            className="aspect-square w-full rounded-lg bg-gray-200 object-cover group-hover:opacity-75 xl:aspect-7/8"
        />
        <h3 className="mt-4 text-sm">{product.title}</h3>
        <p className="mt-1 text-lg font-medium">{product.price}</p>
    </a>
    <button
            type="button"
            className="mt-2 w-full rounded-md bg-blue-600 px-4 py-2 text-white font-semibold hover:bg-blue-700 transition"
            onClick={(e) => {
                e.preventDefault();
                // Add to cart logic here
                alert(`Added ${product.title} to cart!`);
            }}
        >
            Add to Cart
        </button>
    </div>
);

export default ProductCard;