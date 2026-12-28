import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../estilo-juego.test-samples';

import { EstiloJuegoFormService } from './estilo-juego-form.service';

describe('EstiloJuego Form Service', () => {
  let service: EstiloJuegoFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(EstiloJuegoFormService);
  });

  describe('Service methods', () => {
    describe('createEstiloJuegoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createEstiloJuegoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigo: expect.any(Object),
            nombreEs: expect.any(Object),
            nombreEn: expect.any(Object),
            descripcionEs: expect.any(Object),
            descripcionEn: expect.any(Object),
            ritmo: expect.any(Object),
            multiplicadorDefensa: expect.any(Object),
            pesoAtaqueTiroExt: expect.any(Object),
            pesoAtaqueTiroInt: expect.any(Object),
            pesoAtaquePase: expect.any(Object),
            pesoAtaqueRebote: expect.any(Object),
            pesoPuntosTiroExt: expect.any(Object),
            pesoPuntosTiroInt: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });

      it('passing IEstiloJuego should create a new form with FormGroup', () => {
        const formGroup = service.createEstiloJuegoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigo: expect.any(Object),
            nombreEs: expect.any(Object),
            nombreEn: expect.any(Object),
            descripcionEs: expect.any(Object),
            descripcionEn: expect.any(Object),
            ritmo: expect.any(Object),
            multiplicadorDefensa: expect.any(Object),
            pesoAtaqueTiroExt: expect.any(Object),
            pesoAtaqueTiroInt: expect.any(Object),
            pesoAtaquePase: expect.any(Object),
            pesoAtaqueRebote: expect.any(Object),
            pesoPuntosTiroExt: expect.any(Object),
            pesoPuntosTiroInt: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });
    });

    describe('getEstiloJuego', () => {
      it('should return NewEstiloJuego for default EstiloJuego initial value', () => {
        const formGroup = service.createEstiloJuegoFormGroup(sampleWithNewData);

        const estiloJuego = service.getEstiloJuego(formGroup) as any;

        expect(estiloJuego).toMatchObject(sampleWithNewData);
      });

      it('should return NewEstiloJuego for empty EstiloJuego initial value', () => {
        const formGroup = service.createEstiloJuegoFormGroup();

        const estiloJuego = service.getEstiloJuego(formGroup) as any;

        expect(estiloJuego).toMatchObject({});
      });

      it('should return IEstiloJuego', () => {
        const formGroup = service.createEstiloJuegoFormGroup(sampleWithRequiredData);

        const estiloJuego = service.getEstiloJuego(formGroup) as any;

        expect(estiloJuego).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IEstiloJuego should not enable id FormControl', () => {
        const formGroup = service.createEstiloJuegoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewEstiloJuego should disable id FormControl', () => {
        const formGroup = service.createEstiloJuegoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
