import { IEstiloJuego, NewEstiloJuego } from './estilo-juego.model';

export const sampleWithRequiredData: IEstiloJuego = {
  id: 27979,
  codigo: 'er towards whack',
  nombreEs: 'a able',
  nombreEn: 'exactly that if',
  descripcionEs: 'hmph visualize jaggedly',
  descripcionEn: 'opposite meh joke',
  ritmo: 0.24,
  multiplicadorDefensa: 0.02,
  pesoAtaqueTiroExt: 1,
  pesoAtaqueTiroInt: 7,
  pesoAtaquePase: 46,
  pesoAtaqueRebote: 26,
  pesoPuntosTiroExt: 97,
  pesoPuntosTiroInt: 86,
};

export const sampleWithPartialData: IEstiloJuego = {
  id: 29758,
  codigo: 'springboard quintessential',
  nombreEs: 'wide-eyed misspend eek',
  nombreEn: 'tuber',
  descripcionEs: 'happily',
  descripcionEn: 'jovially embolden beautifully',
  ritmo: 0.31,
  multiplicadorDefensa: 0.15,
  pesoAtaqueTiroExt: 14,
  pesoAtaqueTiroInt: 76,
  pesoAtaquePase: 25,
  pesoAtaqueRebote: 94,
  pesoPuntosTiroExt: 70,
  pesoPuntosTiroInt: 80,
};

export const sampleWithFullData: IEstiloJuego = {
  id: 4256,
  codigo: 'considering',
  nombreEs: 'till',
  nombreEn: 'cruelly ill-informed hateful',
  descripcionEs: 'real verbally',
  descripcionEn: 'without uh-huh distinguish',
  ritmo: 1.29,
  multiplicadorDefensa: 0.44,
  pesoAtaqueTiroExt: 42,
  pesoAtaqueTiroInt: 45,
  pesoAtaquePase: 58,
  pesoAtaqueRebote: 58,
  pesoPuntosTiroExt: 58,
  pesoPuntosTiroInt: 64,
  activo: false,
};

export const sampleWithNewData: NewEstiloJuego = {
  codigo: 'zowie breakfast',
  nombreEs: 'incidentally instead',
  nombreEn: 'clot pure spiteful',
  descripcionEs: 'eyelids ew',
  descripcionEn: 'unruly supposing',
  ritmo: 0.59,
  multiplicadorDefensa: 1.77,
  pesoAtaqueTiroExt: 42,
  pesoAtaqueTiroInt: 44,
  pesoAtaquePase: 47,
  pesoAtaqueRebote: 95,
  pesoPuntosTiroExt: 67,
  pesoPuntosTiroInt: 13,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
