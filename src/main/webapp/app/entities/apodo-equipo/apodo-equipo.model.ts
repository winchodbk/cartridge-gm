export interface IApodoEquipo {
  id: number;
  nombre?: string | null;
  activo?: boolean | null;
}

export type NewApodoEquipo = Omit<IApodoEquipo, 'id'> & { id: null };
