import { UserType } from '@/types/UserType';
import { create } from 'zustand';
import { persist } from 'zustand/middleware';

const USER_STORAGE_KEY = 'user-storage';

type UserState = {
    user: UserType | null;
    login: (user: UserType) => void;
    logout: () => void;
};

export const useUserStore = create<UserState>()(
    persist(
        set => ({
            user: null,
            login: (user: UserType) => set({ user }),
            logout: () => { alert(`You have been logged out`); set({ user: null })},
        }),
        {
            name: USER_STORAGE_KEY
        }
    )
);