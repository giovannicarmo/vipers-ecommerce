'use client'; // Add this line at the top

import { useEffect } from 'react';
import { useRouter } from 'next/navigation';
import { useUser } from '../context/UserContext';

const Home = () => {
  const { user } = useUser();
  const router = useRouter();

  useEffect(() => {
    if (user && user.name && user.email) {
      // User is logged in, redirect to products page
      router.push('/products');
    } else {
      // User is not logged in, redirect to login page
      router.push('/login');
    }
  }, [user, router]);

  // You can return a loading indicator or null while the redirect happens
  return (
    <div className="flex justify-center items-center min-h-screen">
      <p>Loading...</p>
    </div>
  );
};

export default Home;
