import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import { IEstiloJuego, NewEstiloJuego } from '../estilo-juego.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEstiloJuego for edit and NewEstiloJuegoFormGroupInput for create.
 */
type EstiloJuegoFormGroupInput = IEstiloJuego | PartialWithRequiredKeyOf<NewEstiloJuego>;

type EstiloJuegoFormDefaults = Pick<NewEstiloJuego, 'id' | 'activo'>;

type EstiloJuegoFormGroupContent = {
  id: FormControl<IEstiloJuego['id'] | NewEstiloJuego['id']>;
  codigo: FormControl<IEstiloJuego['codigo']>;
  nombreEs: FormControl<IEstiloJuego['nombreEs']>;
  nombreEn: FormControl<IEstiloJuego['nombreEn']>;
  descripcionEs: FormControl<IEstiloJuego['descripcionEs']>;
  descripcionEn: FormControl<IEstiloJuego['descripcionEn']>;
  ritmo: FormControl<IEstiloJuego['ritmo']>;
  multiplicadorDefensa: FormControl<IEstiloJuego['multiplicadorDefensa']>;
  pesoAtaqueTiroExt: FormControl<IEstiloJuego['pesoAtaqueTiroExt']>;
  pesoAtaqueTiroInt: FormControl<IEstiloJuego['pesoAtaqueTiroInt']>;
  pesoAtaquePase: FormControl<IEstiloJuego['pesoAtaquePase']>;
  pesoAtaqueRebote: FormControl<IEstiloJuego['pesoAtaqueRebote']>;
  pesoPuntosTiroExt: FormControl<IEstiloJuego['pesoPuntosTiroExt']>;
  pesoPuntosTiroInt: FormControl<IEstiloJuego['pesoPuntosTiroInt']>;
  activo: FormControl<IEstiloJuego['activo']>;
};

export type EstiloJuegoFormGroup = FormGroup<EstiloJuegoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EstiloJuegoFormService {
  createEstiloJuegoFormGroup(estiloJuego: EstiloJuegoFormGroupInput = { id: null }): EstiloJuegoFormGroup {
    const estiloJuegoRawValue = {
      ...this.getFormDefaults(),
      ...estiloJuego,
    };
    return new FormGroup<EstiloJuegoFormGroupContent>({
      id: new FormControl(
        { value: estiloJuegoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigo: new FormControl(estiloJuegoRawValue.codigo, {
        validators: [Validators.required],
      }),
      nombreEs: new FormControl(estiloJuegoRawValue.nombreEs, {
        validators: [Validators.required],
      }),
      nombreEn: new FormControl(estiloJuegoRawValue.nombreEn, {
        validators: [Validators.required],
      }),
      descripcionEs: new FormControl(estiloJuegoRawValue.descripcionEs, {
        validators: [Validators.required, Validators.maxLength(500)],
      }),
      descripcionEn: new FormControl(estiloJuegoRawValue.descripcionEn, {
        validators: [Validators.required, Validators.maxLength(500)],
      }),
      ritmo: new FormControl(estiloJuegoRawValue.ritmo, {
        validators: [Validators.required, Validators.min(0.5), Validators.max(2)],
      }),
      multiplicadorDefensa: new FormControl(estiloJuegoRawValue.multiplicadorDefensa, {
        validators: [Validators.required, Validators.min(0.5), Validators.max(2)],
      }),
      pesoAtaqueTiroExt: new FormControl(estiloJuegoRawValue.pesoAtaqueTiroExt, {
        validators: [Validators.required, Validators.min(0), Validators.max(100)],
      }),
      pesoAtaqueTiroInt: new FormControl(estiloJuegoRawValue.pesoAtaqueTiroInt, {
        validators: [Validators.required, Validators.min(0), Validators.max(100)],
      }),
      pesoAtaquePase: new FormControl(estiloJuegoRawValue.pesoAtaquePase, {
        validators: [Validators.required, Validators.min(0), Validators.max(100)],
      }),
      pesoAtaqueRebote: new FormControl(estiloJuegoRawValue.pesoAtaqueRebote, {
        validators: [Validators.required, Validators.min(0), Validators.max(100)],
      }),
      pesoPuntosTiroExt: new FormControl(estiloJuegoRawValue.pesoPuntosTiroExt, {
        validators: [Validators.required, Validators.min(0), Validators.max(100)],
      }),
      pesoPuntosTiroInt: new FormControl(estiloJuegoRawValue.pesoPuntosTiroInt, {
        validators: [Validators.required, Validators.min(0), Validators.max(100)],
      }),
      activo: new FormControl(estiloJuegoRawValue.activo),
    });
  }

  getEstiloJuego(form: EstiloJuegoFormGroup): IEstiloJuego | NewEstiloJuego {
    return form.getRawValue() as IEstiloJuego | NewEstiloJuego;
  }

  resetForm(form: EstiloJuegoFormGroup, estiloJuego: EstiloJuegoFormGroupInput): void {
    const estiloJuegoRawValue = { ...this.getFormDefaults(), ...estiloJuego };
    form.reset(
      {
        ...estiloJuegoRawValue,
        id: { value: estiloJuegoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): EstiloJuegoFormDefaults {
    return {
      id: null,
      activo: false,
    };
  }
}
