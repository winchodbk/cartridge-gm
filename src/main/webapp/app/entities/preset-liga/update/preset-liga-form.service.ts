import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import { IPresetLiga, NewPresetLiga } from '../preset-liga.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPresetLiga for edit and NewPresetLigaFormGroupInput for create.
 */
type PresetLigaFormGroupInput = IPresetLiga | PartialWithRequiredKeyOf<NewPresetLiga>;

type PresetLigaFormDefaults = Pick<NewPresetLiga, 'id' | 'esDefecto'>;

type PresetLigaFormGroupContent = {
  id: FormControl<IPresetLiga['id'] | NewPresetLiga['id']>;
  codigo: FormControl<IPresetLiga['codigo']>;
  nombreEs: FormControl<IPresetLiga['nombreEs']>;
  nombreEn: FormControl<IPresetLiga['nombreEn']>;
  numEquipos: FormControl<IPresetLiga['numEquipos']>;
  tamanoPlantilla: FormControl<IPresetLiga['tamanoPlantilla']>;
  limiteEstrellas: FormControl<IPresetLiga['limiteEstrellas']>;
  rondasDraft: FormControl<IPresetLiga['rondasDraft']>;
  rookiesExtra: FormControl<IPresetLiga['rookiesExtra']>;
  minJugadoresPlantilla: FormControl<IPresetLiga['minJugadoresPlantilla']>;
  maxAnosContrato: FormControl<IPresetLiga['maxAnosContrato']>;
  diasMercado: FormControl<IPresetLiga['diasMercado']>;
  nombreCopaEs: FormControl<IPresetLiga['nombreCopaEs']>;
  nombreCopaEn: FormControl<IPresetLiga['nombreCopaEn']>;
  plazasCopa: FormControl<IPresetLiga['plazasCopa']>;
  plazasPlayoffs: FormControl<IPresetLiga['plazasPlayoffs']>;
  mejorDePlayoffs: FormControl<IPresetLiga['mejorDePlayoffs']>;
  ajusteNivelJugadores: FormControl<IPresetLiga['ajusteNivelJugadores']>;
  ajusteNivelRookies: FormControl<IPresetLiga['ajusteNivelRookies']>;
  mediaPrimeraEstrella: FormControl<IPresetLiga['mediaPrimeraEstrella']>;
  mediaPorEstrella: FormControl<IPresetLiga['mediaPorEstrella']>;
  edadFinProgresion: FormControl<IPresetLiga['edadFinProgresion']>;
  edadInicioDeclive: FormControl<IPresetLiga['edadInicioDeclive']>;
  edadMinRetiro: FormControl<IPresetLiga['edadMinRetiro']>;
  factorRetiro: FormControl<IPresetLiga['factorRetiro']>;
  exponenteAnotacion: FormControl<IPresetLiga['exponenteAnotacion']>;
  esDefecto: FormControl<IPresetLiga['esDefecto']>;
};

export type PresetLigaFormGroup = FormGroup<PresetLigaFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PresetLigaFormService {
  createPresetLigaFormGroup(presetLiga: PresetLigaFormGroupInput = { id: null }): PresetLigaFormGroup {
    const presetLigaRawValue = {
      ...this.getFormDefaults(),
      ...presetLiga,
    };
    return new FormGroup<PresetLigaFormGroupContent>({
      id: new FormControl(
        { value: presetLigaRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigo: new FormControl(presetLigaRawValue.codigo, {
        validators: [Validators.required],
      }),
      nombreEs: new FormControl(presetLigaRawValue.nombreEs, {
        validators: [Validators.required],
      }),
      nombreEn: new FormControl(presetLigaRawValue.nombreEn, {
        validators: [Validators.required],
      }),
      numEquipos: new FormControl(presetLigaRawValue.numEquipos, {
        validators: [Validators.required, Validators.min(4), Validators.max(40)],
      }),
      tamanoPlantilla: new FormControl(presetLigaRawValue.tamanoPlantilla, {
        validators: [Validators.required, Validators.min(8), Validators.max(18)],
      }),
      limiteEstrellas: new FormControl(presetLigaRawValue.limiteEstrellas, {
        validators: [Validators.required, Validators.min(20), Validators.max(500)],
      }),
      rondasDraft: new FormControl(presetLigaRawValue.rondasDraft, {
        validators: [Validators.required, Validators.min(1), Validators.max(10)],
      }),
      rookiesExtra: new FormControl(presetLigaRawValue.rookiesExtra, {
        validators: [Validators.min(0), Validators.max(100)],
      }),
      minJugadoresPlantilla: new FormControl(presetLigaRawValue.minJugadoresPlantilla, {
        validators: [Validators.min(5), Validators.max(18)],
      }),
      maxAnosContrato: new FormControl(presetLigaRawValue.maxAnosContrato, {
        validators: [Validators.min(1), Validators.max(10)],
      }),
      diasMercado: new FormControl(presetLigaRawValue.diasMercado, {
        validators: [Validators.min(1), Validators.max(30)],
      }),
      nombreCopaEs: new FormControl(presetLigaRawValue.nombreCopaEs, {
        validators: [Validators.maxLength(50)],
      }),
      nombreCopaEn: new FormControl(presetLigaRawValue.nombreCopaEn, {
        validators: [Validators.maxLength(50)],
      }),
      plazasCopa: new FormControl(presetLigaRawValue.plazasCopa, {
        validators: [Validators.min(2), Validators.max(4)],
      }),
      plazasPlayoffs: new FormControl(presetLigaRawValue.plazasPlayoffs, {
        validators: [Validators.min(2), Validators.max(8)],
      }),
      mejorDePlayoffs: new FormControl(presetLigaRawValue.mejorDePlayoffs, {
        validators: [Validators.min(1), Validators.max(7)],
      }),
      ajusteNivelJugadores: new FormControl(presetLigaRawValue.ajusteNivelJugadores, {
        validators: [Validators.min(-20), Validators.max(20)],
      }),
      ajusteNivelRookies: new FormControl(presetLigaRawValue.ajusteNivelRookies, {
        validators: [Validators.min(-20), Validators.max(20)],
      }),
      mediaPrimeraEstrella: new FormControl(presetLigaRawValue.mediaPrimeraEstrella, {
        validators: [Validators.min(50), Validators.max(90)],
      }),
      mediaPorEstrella: new FormControl(presetLigaRawValue.mediaPorEstrella, {
        validators: [Validators.min(1), Validators.max(15)],
      }),
      edadFinProgresion: new FormControl(presetLigaRawValue.edadFinProgresion, {
        validators: [Validators.min(18), Validators.max(40)],
      }),
      edadInicioDeclive: new FormControl(presetLigaRawValue.edadInicioDeclive, {
        validators: [Validators.min(20), Validators.max(45)],
      }),
      edadMinRetiro: new FormControl(presetLigaRawValue.edadMinRetiro, {
        validators: [Validators.min(25), Validators.max(50)],
      }),
      factorRetiro: new FormControl(presetLigaRawValue.factorRetiro, {
        validators: [Validators.min(0), Validators.max(5)],
      }),
      exponenteAnotacion: new FormControl(presetLigaRawValue.exponenteAnotacion, {
        validators: [Validators.min(1), Validators.max(6)],
      }),
      esDefecto: new FormControl(presetLigaRawValue.esDefecto),
    });
  }

  getPresetLiga(form: PresetLigaFormGroup): IPresetLiga | NewPresetLiga {
    return form.getRawValue() as IPresetLiga | NewPresetLiga;
  }

  resetForm(form: PresetLigaFormGroup, presetLiga: PresetLigaFormGroupInput): void {
    const presetLigaRawValue = { ...this.getFormDefaults(), ...presetLiga };
    form.reset(
      {
        ...presetLigaRawValue,
        id: { value: presetLigaRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): PresetLigaFormDefaults {
    return {
      id: null,
      esDefecto: false,
    };
  }
}
