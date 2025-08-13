"use client";

import React, { createContext, useContext, useState, ReactNode } from 'react';
import { userInitialState, UserType } from '../../types/UserType';

type UserContextType = {
    user: UserType | null;
    login: (name: string, email: string) => void;
    logout: () => void;
};

const UserContext = createContext<UserContextType | undefined>(undefined);

export const UserProvider = ({ children }: { children: ReactNode }) => {

    const [user, setUser] = useState<UserType | null>(userInitialState);

    const login = (name: string, email: string) => {
        setUser({ name, email });
    };

    const logout = () => {
        setUser(null);
    };

    return (
        <UserContext.Provider value={{ user, login, logout }}>
            {children}
        </UserContext.Provider>
    );
};

export const useUser = () => {
    const context = useContext(UserContext);
    if (!context) {
        throw new Error('useUser must be used within a UserProvider');
    }
    return context;
};