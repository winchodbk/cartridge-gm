import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { PresetLigaDetailComponent } from './preset-liga-detail.component';

describe('PresetLiga Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PresetLigaDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: PresetLigaDetailComponent,
              resolve: { presetLiga: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(PresetLigaDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load presetLiga on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', PresetLigaDetailComponent);

      // THEN
      expect(instance.presetLiga).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
