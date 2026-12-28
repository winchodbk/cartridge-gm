import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../arquetipo-jugador.test-samples';

import { ArquetipoJugadorFormService } from './arquetipo-jugador-form.service';

describe('ArquetipoJugador Form Service', () => {
  let service: ArquetipoJugadorFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ArquetipoJugadorFormService);
  });

  describe('Service methods', () => {
    describe('createArquetipoJugadorFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createArquetipoJugadorFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigo: expect.any(Object),
            posicion: expect.any(Object),
            nombreEs: expect.any(Object),
            nombreEn: expect.any(Object),
            pesoAparicion: expect.any(Object),
            alturaMinCm: expect.any(Object),
            alturaMaxCm: expect.any(Object),
            pesoMinKg: expect.any(Object),
            pesoMaxKg: expect.any(Object),
            pesoTiroExt: expect.any(Object),
            pesoTiroInt: expect.any(Object),
            pesoPase: expect.any(Object),
            pesoDefensa: expect.any(Object),
            pesoRebote: expect.any(Object),
            pesoFisico: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });

      it('passing IArquetipoJugador should create a new form with FormGroup', () => {
        const formGroup = service.createArquetipoJugadorFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigo: expect.any(Object),
            posicion: expect.any(Object),
            nombreEs: expect.any(Object),
            nombreEn: expect.any(Object),
            pesoAparicion: expect.any(Object),
            alturaMinCm: expect.any(Object),
            alturaMaxCm: expect.any(Object),
            pesoMinKg: expect.any(Object),
            pesoMaxKg: expect.any(Object),
            pesoTiroExt: expect.any(Object),
            pesoTiroInt: expect.any(Object),
            pesoPase: expect.any(Object),
            pesoDefensa: expect.any(Object),
            pesoRebote: expect.any(Object),
            pesoFisico: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });
    });

    describe('getArquetipoJugador', () => {
      it('should return NewArquetipoJugador for default ArquetipoJugador initial value', () => {
        const formGroup = service.createArquetipoJugadorFormGroup(sampleWithNewData);

        const arquetipoJugador = service.getArquetipoJugador(formGroup) as any;

        expect(arquetipoJugador).toMatchObject(sampleWithNewData);
      });

      it('should return NewArquetipoJugador for empty ArquetipoJugador initial value', () => {
        const formGroup = service.createArquetipoJugadorFormGroup();

        const arquetipoJugador = service.getArquetipoJugador(formGroup) as any;

        expect(arquetipoJugador).toMatchObject({});
      });

      it('should return IArquetipoJugador', () => {
        const formGroup = service.createArquetipoJugadorFormGroup(sampleWithRequiredData);

        const arquetipoJugador = service.getArquetipoJugador(formGroup) as any;

        expect(arquetipoJugador).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IArquetipoJugador should not enable id FormControl', () => {
        const formGroup = service.createArquetipoJugadorFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewArquetipoJugador should disable id FormControl', () => {
        const formGroup = service.createArquetipoJugadorFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
