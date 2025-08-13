import Image from 'next/image';
import { useCart } from '../context/CartContext';

interface Product {
  id: number;
  title: string;
  price: number;
  description: string;
  category: string;
  image: string;
  rating: {
    rate: number;
    count: number;
  };
  quantity?: number; // Added for potential cart usage
}

interface ProductCardProps {
  product: Product;
}

const ProductCard: React.FC<ProductCardProps> = ({ product }) => {
  const { addToCart } = useCart();

  const handleAddToCart = () => {
    addToCart(product);
  };

  return (
    <div className="max-w-sm rounded overflow-hidden shadow-lg p-4 m-4 bg-white flex flex-col">
      <div className="relative h-60 w-full">
        <Image
          src={product.image}
          alt={product.title}
          layout="fill"
          objectFit="contain"
          className="w-full h-auto"
        />
      </div>
      <div className="px-6 py-4 flex-grow">
        <div className="font-bold text-xl mb-2">{product.title}</div>
        <p className="text-gray-700 text-base mb-2">
          {product.description}
        </p>
        <p className="text-gray-900 font-bold text-lg">${product.price.toFixed(2)}</p>
        {product.quantity !== undefined && (
           <p className="text-gray-600 text-sm">Quantity: {product.quantity}</p>
        )}
      </div>
      <div className="px-6 pt-4 pb-2">
        <button
          onClick={handleAddToCart}
          className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline w-full"
        >
          Add to Cart
        </button>
      </div>
    </div>
  );
};

export default ProductCard;