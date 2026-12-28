import { ILesion, NewLesion } from './lesion.model';

export const sampleWithRequiredData: ILesion = {
  id: 31309,
  codigo: 'unexpectedly when over',
  nombreEs: 'flight',
  nombreEn: 'smug joyfully meh',
  probabilidad: 0.81,
  duracionMinJornadas: 27,
  duracionMaxJornadas: 18,
  penalizacionRating: 22,
};

export const sampleWithPartialData: ILesion = {
  id: 589,
  codigo: 'pace',
  nombreEs: 'barring anticodon disdain',
  nombreEn: 'diligently authorise disappear',
  probabilidad: 0.33,
  duracionMinJornadas: 33,
  duracionMaxJornadas: 23,
  penalizacionRating: 24,
  activo: true,
};

export const sampleWithFullData: ILesion = {
  id: 7491,
  codigo: 'ripen fairly pace',
  nombreEs: 'compass unethically',
  nombreEn: 'righteously',
  probabilidad: 0.49,
  duracionMinJornadas: 27,
  duracionMaxJornadas: 23,
  penalizacionRating: 1,
  activo: false,
};

export const sampleWithNewData: NewLesion = {
  codigo: 'alongside',
  nombreEs: 'scary oversleep bond',
  nombreEn: 'paramedic smirk consequently',
  probabilidad: 0.91,
  duracionMinJornadas: 54,
  duracionMaxJornadas: 49,
  penalizacionRating: 17,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
