export interface User {
  id: number;
  firstname: string;
  lastname: string;
  username: string;
  email: string;
  bio: string;
}

export type CreateUser = Omit<User, 'id'> & { password: string };
