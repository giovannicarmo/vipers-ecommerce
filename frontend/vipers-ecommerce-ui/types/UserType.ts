export type UserType = {
    name: string | null;
    email: string | null;
};

export const userInitialState: UserType = {
    name: null,
    email: null,
};
