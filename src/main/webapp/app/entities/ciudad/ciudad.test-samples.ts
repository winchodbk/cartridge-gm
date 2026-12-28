import { ICiudad, NewCiudad } from './ciudad.model';

export const sampleWithRequiredData: ICiudad = {
  id: 28645,
  nombre: 'as vastly',
  abreviatura: 'up fe',
  conferencia: 'OESTE',
};

export const sampleWithPartialData: ICiudad = {
  id: 16315,
  nombre: 'pace since',
  abreviatura: 'revol',
  conferencia: 'OESTE',
  activa: true,
};

export const sampleWithFullData: ICiudad = {
  id: 15179,
  nombre: 'loosen huzzah',
  abreviatura: 'staid',
  conferencia: 'OESTE',
  activa: true,
};

export const sampleWithNewData: NewCiudad = {
  nombre: 'posh rarely staff',
  abreviatura: 'baseb',
  conferencia: 'OESTE',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
