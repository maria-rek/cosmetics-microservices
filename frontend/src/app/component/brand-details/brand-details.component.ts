import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { BrandService } from '../../service/brand.service';
import { CosmeticService } from '../../service/cosmetic.service';
import { GetBrandResponse } from '../../model/get-brand-response';
import { GetCosmeticsResponse } from '../../model/get-cosmetics-response';

@Component({
  selector: 'app-brand-details',
  standalone: false,
  changeDetection: ChangeDetectionStrategy.Eager,
  styleUrl: './brand-details.component.css',
  templateUrl: './brand-details.component.html',
})
export class BrandDetailsComponent implements OnInit {
  id = '';

  brand?: GetBrandResponse;

  cosmetics?: GetCosmeticsResponse;

  loadError = '';

  errorMessage = '';

  constructor(
    private brandService: BrandService,
    private cosmeticService: CosmeticService,
    private route: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.id = this.route.snapshot.paramMap.get('id')!;
    this.brandService.getBrand(this.id).subscribe({
      next: (response) => {
        this.brand = response;
        this.loadCosmetics();
      },
      error: (error: HttpErrorResponse) =>
        (this.loadError = error.status === 404 ? 'Brand not found.' : 'Could not load the brand.'),
    });
  }

  loadCosmetics(): void {
    this.cosmeticService.getBrandCosmetics(this.id).subscribe({
      next: (response) => (this.cosmetics = response),
      error: () => (this.errorMessage = 'Could not load the cosmetics.'),
    });
  }

  onDelete(cosmeticId: string, name: string): void {
    if (!confirm(`Delete cosmetic ${name}?`)) {
      return;
    }
    this.errorMessage = '';
    this.cosmeticService.deleteCosmetic(cosmeticId).subscribe({
      next: () => this.loadCosmetics(),
      error: () => {
        this.errorMessage = 'Could not delete the cosmetic.';
        this.loadCosmetics();
      },
    });
  }
}
