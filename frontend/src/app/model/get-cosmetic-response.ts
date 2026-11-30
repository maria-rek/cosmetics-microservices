export interface GetCosmeticResponse {
  id: string;
  name: string;
  price: number;
  volume: number;
  brand: {
    id: string;
    name: string;
  };
}
