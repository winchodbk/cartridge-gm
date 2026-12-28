import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { LesionDetailComponent } from './lesion-detail.component';

describe('Lesion Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LesionDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: LesionDetailComponent,
              resolve: { lesion: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(LesionDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load lesion on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', LesionDetailComponent);

      // THEN
      expect(instance.lesion).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
