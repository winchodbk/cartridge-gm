import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IEstiloJuego, NewEstiloJuego } from '../estilo-juego.model';

export type PartialUpdateEstiloJuego = Partial<IEstiloJuego> & Pick<IEstiloJuego, 'id'>;

export type EntityResponseType = HttpResponse<IEstiloJuego>;
export type EntityArrayResponseType = HttpResponse<IEstiloJuego[]>;

@Injectable({ providedIn: 'root' })
export class EstiloJuegoService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/estilo-juegos');

  constructor(
    protected http: HttpClient,
    protected applicationConfigService: ApplicationConfigService,
  ) {}

  create(estiloJuego: NewEstiloJuego): Observable<EntityResponseType> {
    return this.http.post<IEstiloJuego>(this.resourceUrl, estiloJuego, { observe: 'response' });
  }

  update(estiloJuego: IEstiloJuego): Observable<EntityResponseType> {
    return this.http.put<IEstiloJuego>(`${this.resourceUrl}/${this.getEstiloJuegoIdentifier(estiloJuego)}`, estiloJuego, {
      observe: 'response',
    });
  }

  partialUpdate(estiloJuego: PartialUpdateEstiloJuego): Observable<EntityResponseType> {
    return this.http.patch<IEstiloJuego>(`${this.resourceUrl}/${this.getEstiloJuegoIdentifier(estiloJuego)}`, estiloJuego, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IEstiloJuego>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IEstiloJuego[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getEstiloJuegoIdentifier(estiloJuego: Pick<IEstiloJuego, 'id'>): number {
    return estiloJuego.id;
  }

  compareEstiloJuego(o1: Pick<IEstiloJuego, 'id'> | null, o2: Pick<IEstiloJuego, 'id'> | null): boolean {
    return o1 && o2 ? this.getEstiloJuegoIdentifier(o1) === this.getEstiloJuegoIdentifier(o2) : o1 === o2;
  }

  addEstiloJuegoToCollectionIfMissing<Type extends Pick<IEstiloJuego, 'id'>>(
    estiloJuegoCollection: Type[],
    ...estiloJuegosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const estiloJuegos: Type[] = estiloJuegosToCheck.filter(isPresent);
    if (estiloJuegos.length > 0) {
      const estiloJuegoCollectionIdentifiers = estiloJuegoCollection.map(
        estiloJuegoItem => this.getEstiloJuegoIdentifier(estiloJuegoItem)!,
      );
      const estiloJuegosToAdd = estiloJuegos.filter(estiloJuegoItem => {
        const estiloJuegoIdentifier = this.getEstiloJuegoIdentifier(estiloJuegoItem);
        if (estiloJuegoCollectionIdentifiers.includes(estiloJuegoIdentifier)) {
          return false;
        }
        estiloJuegoCollectionIdentifiers.push(estiloJuegoIdentifier);
        return true;
      });
      return [...estiloJuegosToAdd, ...estiloJuegoCollection];
    }
    return estiloJuegoCollection;
  }
}
