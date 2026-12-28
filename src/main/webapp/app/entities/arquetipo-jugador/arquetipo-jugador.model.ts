import { Posicion } from 'app/entities/enumerations/posicion.model';

export interface IArquetipoJugador {
  id: number;
  codigo?: string | null;
  posicion?: keyof typeof Posicion | null;
  nombreEs?: string | null;
  nombreEn?: string | null;
  pesoAparicion?: number | null;
  alturaMinCm?: number | null;
  alturaMaxCm?: number | null;
  pesoMinKg?: number | null;
  pesoMaxKg?: number | null;
  pesoTiroExt?: number | null;
  pesoTiroInt?: number | null;
  pesoPase?: number | null;
  pesoDefensa?: number | null;
  pesoRebote?: number | null;
  pesoFisico?: number | null;
  activo?: boolean | null;
}

export type NewArquetipoJugador = Omit<IArquetipoJugador, 'id'> & { id: null };
