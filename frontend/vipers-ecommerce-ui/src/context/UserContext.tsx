import React, { createContext, useState, useContext, ReactNode } from 'react';

interface UserState {
  name: string | null;
  email: string | null;
}

interface UserContextType {
  user: UserState;
  login: (name: string, email: string) => void;
  logout: () => void;
}

const UserContext = createContext<UserContextType | undefined>(undefined);

interface UserProviderProps {
  children: ReactNode;
}

export const UserProvider: React.FC<UserProviderProps> = ({ children }) => {
  const [user, setUser] = useState<UserState>({ name: null, email: null });

  const login = (name: string, email: string) => {
    setUser({ name, email });
  };

  const logout = () => {
    setUser({ name: null, email: null });
  };

  return (
    <UserContext.Provider value={{ user, login, logout }}>
      {children}
    </UserContext.Provider>
  );
};

export const useUser = () => {
  const context = useContext(UserContext);
  if (context === undefined) {
    throw new Error('useUser must be used within a UserProvider');
  }
  return context;
};