import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { ApellidoDetailComponent } from './apellido-detail.component';

describe('Apellido Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ApellidoDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: ApellidoDetailComponent,
              resolve: { apellido: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(ApellidoDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load apellido on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', ApellidoDetailComponent);

      // THEN
      expect(instance.apellido).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
