import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IApellido } from '../apellido.model';
import { ApellidoService } from '../service/apellido.service';
import { ApellidoFormService, ApellidoFormGroup } from './apellido-form.service';

@Component({
  standalone: true,
  selector: 'jhi-apellido-update',
  templateUrl: './apellido-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ApellidoUpdateComponent implements OnInit {
  isSaving = false;
  apellido: IApellido | null = null;

  editForm: ApellidoFormGroup = this.apellidoFormService.createApellidoFormGroup();

  constructor(
    protected apellidoService: ApellidoService,
    protected apellidoFormService: ApellidoFormService,
    protected activatedRoute: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ apellido }) => {
      this.apellido = apellido;
      if (apellido) {
        this.updateForm(apellido);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const apellido = this.apellidoFormService.getApellido(this.editForm);
    if (apellido.id !== null) {
      this.subscribeToSaveResponse(this.apellidoService.update(apellido));
    } else {
      this.subscribeToSaveResponse(this.apellidoService.create(apellido));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IApellido>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(apellido: IApellido): void {
    this.apellido = apellido;
    this.apellidoFormService.resetForm(this.editForm, apellido);
  }
}
