import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IApellido, NewApellido } from '../apellido.model';

export type PartialUpdateApellido = Partial<IApellido> & Pick<IApellido, 'id'>;

export type EntityResponseType = HttpResponse<IApellido>;
export type EntityArrayResponseType = HttpResponse<IApellido[]>;

@Injectable({ providedIn: 'root' })
export class ApellidoService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/apellidos');

  constructor(
    protected http: HttpClient,
    protected applicationConfigService: ApplicationConfigService,
  ) {}

  create(apellido: NewApellido): Observable<EntityResponseType> {
    return this.http.post<IApellido>(this.resourceUrl, apellido, { observe: 'response' });
  }

  update(apellido: IApellido): Observable<EntityResponseType> {
    return this.http.put<IApellido>(`${this.resourceUrl}/${this.getApellidoIdentifier(apellido)}`, apellido, { observe: 'response' });
  }

  partialUpdate(apellido: PartialUpdateApellido): Observable<EntityResponseType> {
    return this.http.patch<IApellido>(`${this.resourceUrl}/${this.getApellidoIdentifier(apellido)}`, apellido, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IApellido>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IApellido[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getApellidoIdentifier(apellido: Pick<IApellido, 'id'>): number {
    return apellido.id;
  }

  compareApellido(o1: Pick<IApellido, 'id'> | null, o2: Pick<IApellido, 'id'> | null): boolean {
    return o1 && o2 ? this.getApellidoIdentifier(o1) === this.getApellidoIdentifier(o2) : o1 === o2;
  }

  addApellidoToCollectionIfMissing<Type extends Pick<IApellido, 'id'>>(
    apellidoCollection: Type[],
    ...apellidosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const apellidos: Type[] = apellidosToCheck.filter(isPresent);
    if (apellidos.length > 0) {
      const apellidoCollectionIdentifiers = apellidoCollection.map(apellidoItem => this.getApellidoIdentifier(apellidoItem)!);
      const apellidosToAdd = apellidos.filter(apellidoItem => {
        const apellidoIdentifier = this.getApellidoIdentifier(apellidoItem);
        if (apellidoCollectionIdentifiers.includes(apellidoIdentifier)) {
          return false;
        }
        apellidoCollectionIdentifiers.push(apellidoIdentifier);
        return true;
      });
      return [...apellidosToAdd, ...apellidoCollection];
    }
    return apellidoCollection;
  }
}
