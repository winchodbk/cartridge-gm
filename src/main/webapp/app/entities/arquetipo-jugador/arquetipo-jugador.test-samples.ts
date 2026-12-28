import { IArquetipoJugador, NewArquetipoJugador } from './arquetipo-jugador.model';

export const sampleWithRequiredData: IArquetipoJugador = {
  id: 16395,
  codigo: 'why',
  posicion: 'PG',
  nombreEs: 'indicator stacking',
  nombreEn: 'yesterday veil',
  pesoAparicion: 79,
  alturaMinCm: 233,
  alturaMaxCm: 209,
  pesoMinKg: 105,
  pesoMaxKg: 85,
  pesoTiroExt: 17,
  pesoTiroInt: 36,
  pesoPase: 22,
  pesoDefensa: 59,
  pesoRebote: 6,
  pesoFisico: 43,
};

export const sampleWithPartialData: IArquetipoJugador = {
  id: 24717,
  codigo: 'so greedily',
  posicion: 'C',
  nombreEs: 'influx',
  nombreEn: 'underneath lively',
  pesoAparicion: 4,
  alturaMinCm: 185,
  alturaMaxCm: 226,
  pesoMinKg: 102,
  pesoMaxKg: 137,
  pesoTiroExt: 78,
  pesoTiroInt: 100,
  pesoPase: 93,
  pesoDefensa: 33,
  pesoRebote: 23,
  pesoFisico: 13,
};

export const sampleWithFullData: IArquetipoJugador = {
  id: 20101,
  codigo: 'phew yahoo probable',
  posicion: 'PF',
  nombreEs: 'wildly',
  nombreEn: 'correctly ack controvert',
  pesoAparicion: 79,
  alturaMinCm: 217,
  alturaMaxCm: 196,
  pesoMinKg: 144,
  pesoMaxKg: 66,
  pesoTiroExt: 68,
  pesoTiroInt: 32,
  pesoPase: 59,
  pesoDefensa: 6,
  pesoRebote: 31,
  pesoFisico: 93,
  activo: true,
};

export const sampleWithNewData: NewArquetipoJugador = {
  codigo: 'gladly',
  posicion: 'PG',
  nombreEs: 'when majestic yahoo',
  nombreEn: 'offensively across',
  pesoAparicion: 8,
  alturaMinCm: 184,
  alturaMaxCm: 222,
  pesoMinKg: 109,
  pesoMaxKg: 127,
  pesoTiroExt: 10,
  pesoTiroInt: 43,
  pesoPase: 49,
  pesoDefensa: 88,
  pesoRebote: 27,
  pesoFisico: 17,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
