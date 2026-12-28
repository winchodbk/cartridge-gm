export interface IApellido {
  id: number;
  valor?: string | null;
  activo?: boolean | null;
}

export type NewApellido = Omit<IApellido, 'id'> & { id: null };
