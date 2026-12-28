import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IApodoEquipo } from '../apodo-equipo.model';
import { ApodoEquipoService } from '../service/apodo-equipo.service';
import { ApodoEquipoFormService, ApodoEquipoFormGroup } from './apodo-equipo-form.service';

@Component({
  standalone: true,
  selector: 'jhi-apodo-equipo-update',
  templateUrl: './apodo-equipo-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ApodoEquipoUpdateComponent implements OnInit {
  isSaving = false;
  apodoEquipo: IApodoEquipo | null = null;

  editForm: ApodoEquipoFormGroup = this.apodoEquipoFormService.createApodoEquipoFormGroup();

  constructor(
    protected apodoEquipoService: ApodoEquipoService,
    protected apodoEquipoFormService: ApodoEquipoFormService,
    protected activatedRoute: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ apodoEquipo }) => {
      this.apodoEquipo = apodoEquipo;
      if (apodoEquipo) {
        this.updateForm(apodoEquipo);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const apodoEquipo = this.apodoEquipoFormService.getApodoEquipo(this.editForm);
    if (apodoEquipo.id !== null) {
      this.subscribeToSaveResponse(this.apodoEquipoService.update(apodoEquipo));
    } else {
      this.subscribeToSaveResponse(this.apodoEquipoService.create(apodoEquipo));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IApodoEquipo>>): void {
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

  protected updateForm(apodoEquipo: IApodoEquipo): void {
    this.apodoEquipo = apodoEquipo;
    this.apodoEquipoFormService.resetForm(this.editForm, apodoEquipo);
  }
}
