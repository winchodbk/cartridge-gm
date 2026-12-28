import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../preset-liga.test-samples';

import { PresetLigaFormService } from './preset-liga-form.service';

describe('PresetLiga Form Service', () => {
  let service: PresetLigaFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(PresetLigaFormService);
  });

  describe('Service methods', () => {
    describe('createPresetLigaFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createPresetLigaFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigo: expect.any(Object),
            nombreEs: expect.any(Object),
            nombreEn: expect.any(Object),
            numEquipos: expect.any(Object),
            tamanoPlantilla: expect.any(Object),
            limiteEstrellas: expect.any(Object),
            rondasDraft: expect.any(Object),
            rookiesExtra: expect.any(Object),
            minJugadoresPlantilla: expect.any(Object),
            maxAnosContrato: expect.any(Object),
            diasMercado: expect.any(Object),
            nombreCopaEs: expect.any(Object),
            nombreCopaEn: expect.any(Object),
            plazasCopa: expect.any(Object),
            plazasPlayoffs: expect.any(Object),
            mejorDePlayoffs: expect.any(Object),
            ajusteNivelJugadores: expect.any(Object),
            ajusteNivelRookies: expect.any(Object),
            mediaPrimeraEstrella: expect.any(Object),
            mediaPorEstrella: expect.any(Object),
            edadFinProgresion: expect.any(Object),
            edadInicioDeclive: expect.any(Object),
            edadMinRetiro: expect.any(Object),
            factorRetiro: expect.any(Object),
            exponenteAnotacion: expect.any(Object),
            esDefecto: expect.any(Object),
          }),
        );
      });

      it('passing IPresetLiga should create a new form with FormGroup', () => {
        const formGroup = service.createPresetLigaFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigo: expect.any(Object),
            nombreEs: expect.any(Object),
            nombreEn: expect.any(Object),
            numEquipos: expect.any(Object),
            tamanoPlantilla: expect.any(Object),
            limiteEstrellas: expect.any(Object),
            rondasDraft: expect.any(Object),
            rookiesExtra: expect.any(Object),
            minJugadoresPlantilla: expect.any(Object),
            maxAnosContrato: expect.any(Object),
            diasMercado: expect.any(Object),
            nombreCopaEs: expect.any(Object),
            nombreCopaEn: expect.any(Object),
            plazasCopa: expect.any(Object),
            plazasPlayoffs: expect.any(Object),
            mejorDePlayoffs: expect.any(Object),
            ajusteNivelJugadores: expect.any(Object),
            ajusteNivelRookies: expect.any(Object),
            mediaPrimeraEstrella: expect.any(Object),
            mediaPorEstrella: expect.any(Object),
            edadFinProgresion: expect.any(Object),
            edadInicioDeclive: expect.any(Object),
            edadMinRetiro: expect.any(Object),
            factorRetiro: expect.any(Object),
            exponenteAnotacion: expect.any(Object),
            esDefecto: expect.any(Object),
          }),
        );
      });
    });

    describe('getPresetLiga', () => {
      it('should return NewPresetLiga for default PresetLiga initial value', () => {
        const formGroup = service.createPresetLigaFormGroup(sampleWithNewData);

        const presetLiga = service.getPresetLiga(formGroup) as any;

        expect(presetLiga).toMatchObject(sampleWithNewData);
      });

      it('should return NewPresetLiga for empty PresetLiga initial value', () => {
        const formGroup = service.createPresetLigaFormGroup();

        const presetLiga = service.getPresetLiga(formGroup) as any;

        expect(presetLiga).toMatchObject({});
      });

      it('should return IPresetLiga', () => {
        const formGroup = service.createPresetLigaFormGroup(sampleWithRequiredData);

        const presetLiga = service.getPresetLiga(formGroup) as any;

        expect(presetLiga).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IPresetLiga should not enable id FormControl', () => {
        const formGroup = service.createPresetLigaFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewPresetLiga should disable id FormControl', () => {
        const formGroup = service.createPresetLigaFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
