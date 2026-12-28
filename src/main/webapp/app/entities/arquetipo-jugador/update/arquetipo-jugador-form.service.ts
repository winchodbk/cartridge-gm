import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import { IArquetipoJugador, NewArquetipoJugador } from '../arquetipo-jugador.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IArquetipoJugador for edit and NewArquetipoJugadorFormGroupInput for create.
 */
type ArquetipoJugadorFormGroupInput = IArquetipoJugador | PartialWithRequiredKeyOf<NewArquetipoJugador>;

type ArquetipoJugadorFormDefaults = Pick<NewArquetipoJugador, 'id' | 'activo'>;

type ArquetipoJugadorFormGroupContent = {
  id: FormControl<IArquetipoJugador['id'] | NewArquetipoJugador['id']>;
  codigo: FormControl<IArquetipoJugador['codigo']>;
  posicion: FormControl<IArquetipoJugador['posicion']>;
  nombreEs: FormControl<IArquetipoJugador['nombreEs']>;
  nombreEn: FormControl<IArquetipoJugador['nombreEn']>;
  pesoAparicion: FormControl<IArquetipoJugador['pesoAparicion']>;
  alturaMinCm: FormControl<IArquetipoJugador['alturaMinCm']>;
  alturaMaxCm: FormControl<IArquetipoJugador['alturaMaxCm']>;
  pesoMinKg: FormControl<IArquetipoJugador['pesoMinKg']>;
  pesoMaxKg: FormControl<IArquetipoJugador['pesoMaxKg']>;
  pesoTiroExt: FormControl<IArquetipoJugador['pesoTiroExt']>;
  pesoTiroInt: FormControl<IArquetipoJugador['pesoTiroInt']>;
  pesoPase: FormControl<IArquetipoJugador['pesoPase']>;
  pesoDefensa: FormControl<IArquetipoJugador['pesoDefensa']>;
  pesoRebote: FormControl<IArquetipoJugador['pesoRebote']>;
  pesoFisico: FormControl<IArquetipoJugador['pesoFisico']>;
  activo: FormControl<IArquetipoJugador['activo']>;
};

export type ArquetipoJugadorFormGroup = FormGroup<ArquetipoJugadorFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ArquetipoJugadorFormService {
  createArquetipoJugadorFormGroup(arquetipoJugador: ArquetipoJugadorFormGroupInput = { id: null }): ArquetipoJugadorFormGroup {
    const arquetipoJugadorRawValue = {
      ...this.getFormDefaults(),
      ...arquetipoJugador,
    };
    return new FormGroup<ArquetipoJugadorFormGroupContent>({
      id: new FormControl(
        { value: arquetipoJugadorRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigo: new FormControl(arquetipoJugadorRawValue.codigo, {
        validators: [Validators.required],
      }),
      posicion: new FormControl(arquetipoJugadorRawValue.posicion, {
        validators: [Validators.required],
      }),
      nombreEs: new FormControl(arquetipoJugadorRawValue.nombreEs, {
        validators: [Validators.required],
      }),
      nombreEn: new FormControl(arquetipoJugadorRawValue.nombreEn, {
        validators: [Validators.required],
      }),
      pesoAparicion: new FormControl(arquetipoJugadorRawValue.pesoAparicion, {
        validators: [Validators.required, Validators.min(1), Validators.max(100)],
      }),
      alturaMinCm: new FormControl(arquetipoJugadorRawValue.alturaMinCm, {
        validators: [Validators.required, Validators.min(170), Validators.max(235)],
      }),
      alturaMaxCm: new FormControl(arquetipoJugadorRawValue.alturaMaxCm, {
        validators: [Validators.required, Validators.min(170), Validators.max(235)],
      }),
      pesoMinKg: new FormControl(arquetipoJugadorRawValue.pesoMinKg, {
        validators: [Validators.required, Validators.min(65), Validators.max(160)],
      }),
      pesoMaxKg: new FormControl(arquetipoJugadorRawValue.pesoMaxKg, {
        validators: [Validators.required, Validators.min(65), Validators.max(160)],
      }),
      pesoTiroExt: new FormControl(arquetipoJugadorRawValue.pesoTiroExt, {
        validators: [Validators.required, Validators.min(1), Validators.max(100)],
      }),
      pesoTiroInt: new FormControl(arquetipoJugadorRawValue.pesoTiroInt, {
        validators: [Validators.required, Validators.min(1), Validators.max(100)],
      }),
      pesoPase: new FormControl(arquetipoJugadorRawValue.pesoPase, {
        validators: [Validators.required, Validators.min(1), Validators.max(100)],
      }),
      pesoDefensa: new FormControl(arquetipoJugadorRawValue.pesoDefensa, {
        validators: [Validators.required, Validators.min(1), Validators.max(100)],
      }),
      pesoRebote: new FormControl(arquetipoJugadorRawValue.pesoRebote, {
        validators: [Validators.required, Validators.min(1), Validators.max(100)],
      }),
      pesoFisico: new FormControl(arquetipoJugadorRawValue.pesoFisico, {
        validators: [Validators.required, Validators.min(1), Validators.max(100)],
      }),
      activo: new FormControl(arquetipoJugadorRawValue.activo),
    });
  }

  getArquetipoJugador(form: ArquetipoJugadorFormGroup): IArquetipoJugador | NewArquetipoJugador {
    return form.getRawValue() as IArquetipoJugador | NewArquetipoJugador;
  }

  resetForm(form: ArquetipoJugadorFormGroup, arquetipoJugador: ArquetipoJugadorFormGroupInput): void {
    const arquetipoJugadorRawValue = { ...this.getFormDefaults(), ...arquetipoJugador };
    form.reset(
      {
        ...arquetipoJugadorRawValue,
        id: { value: arquetipoJugadorRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ArquetipoJugadorFormDefaults {
    return {
      id: null,
      activo: false,
    };
  }
}
