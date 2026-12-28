import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ILesion } from '../lesion.model';
import { LesionService } from '../service/lesion.service';
import { LesionFormService, LesionFormGroup } from './lesion-form.service';

@Component({
  standalone: true,
  selector: 'jhi-lesion-update',
  templateUrl: './lesion-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class LesionUpdateComponent implements OnInit {
  isSaving = false;
  lesion: ILesion | null = null;

  editForm: LesionFormGroup = this.lesionFormService.createLesionFormGroup();

  constructor(
    protected lesionService: LesionService,
    protected lesionFormService: LesionFormService,
    protected activatedRoute: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ lesion }) => {
      this.lesion = lesion;
      if (lesion) {
        this.updateForm(lesion);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const lesion = this.lesionFormService.getLesion(this.editForm);
    if (lesion.id !== null) {
      this.subscribeToSaveResponse(this.lesionService.update(lesion));
    } else {
      this.subscribeToSaveResponse(this.lesionService.create(lesion));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ILesion>>): void {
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

  protected updateForm(lesion: ILesion): void {
    this.lesion = lesion;
    this.lesionFormService.resetForm(this.editForm, lesion);
  }
}
