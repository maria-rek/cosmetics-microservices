import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { GetCosmeticsResponse } from '../model/get-cosmetics-response';
import { GetCosmeticResponse } from '../model/get-cosmetic-response';
import { PutCosmeticRequest } from '../model/put-cosmetic-request';

@Injectable()
export class CosmeticService {
  constructor(private http: HttpClient) {}

  getBrandCosmetics(brandId: string): Observable<GetCosmeticsResponse> {
    return this.http.get<GetCosmeticsResponse>(`api/brands/${brandId}/cosmetics`);
  }

  getCosmetic(id: string): Observable<GetCosmeticResponse> {
    return this.http.get<GetCosmeticResponse>(`api/cosmetics/${id}`);
  }

  putCosmetic(brandId: string, cosmeticId: string, request: PutCosmeticRequest): Observable<void> {
    return this.http.put<void>(`api/brands/${brandId}/cosmetics/${cosmeticId}`, request);
  }

  deleteCosmetic(id: string): Observable<void> {
    return this.http.delete<void>(`api/cosmetics/${id}`);
  }
}
