import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IEstiloJuego } from '../estilo-juego.model';
import { EstiloJuegoService } from '../service/estilo-juego.service';
import { EstiloJuegoFormService, EstiloJuegoFormGroup } from './estilo-juego-form.service';

@Component({
  standalone: true,
  selector: 'jhi-estilo-juego-update',
  templateUrl: './estilo-juego-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class EstiloJuegoUpdateComponent implements OnInit {
  isSaving = false;
  estiloJuego: IEstiloJuego | null = null;

  editForm: EstiloJuegoFormGroup = this.estiloJuegoFormService.createEstiloJuegoFormGroup();

  constructor(
    protected estiloJuegoService: EstiloJuegoService,
    protected estiloJuegoFormService: EstiloJuegoFormService,
    protected activatedRoute: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ estiloJuego }) => {
      this.estiloJuego = estiloJuego;
      if (estiloJuego) {
        this.updateForm(estiloJuego);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const estiloJuego = this.estiloJuegoFormService.getEstiloJuego(this.editForm);
    if (estiloJuego.id !== null) {
      this.subscribeToSaveResponse(this.estiloJuegoService.update(estiloJuego));
    } else {
      this.subscribeToSaveResponse(this.estiloJuegoService.create(estiloJuego));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IEstiloJuego>>): void {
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

  protected updateForm(estiloJuego: IEstiloJuego): void {
    this.estiloJuego = estiloJuego;
    this.estiloJuegoFormService.resetForm(this.editForm, estiloJuego);
  }
}
