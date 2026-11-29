import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { CosmeticService } from '../../service/cosmetic.service';
import { GetCosmeticResponse } from '../../model/get-cosmetic-response';

@Component({
  selector: 'app-cosmetic-details',
  standalone: false,
  changeDetection: ChangeDetectionStrategy.Eager,
  styleUrl: './cosmetic-details.component.css',
  templateUrl: './cosmetic-details.component.html',
})
export class CosmeticDetailsComponent implements OnInit {
  brandId = '';

  cosmetic?: GetCosmeticResponse;

  loadError = '';

  constructor(
    private service: CosmeticService,
    private route: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.brandId = this.route.snapshot.paramMap.get('brandId')!;
    const cosmeticId = this.route.snapshot.paramMap.get('cosmeticId')!;
    this.service.getCosmetic(cosmeticId).subscribe({
      next: (response) => {
        if (response.brand.id === this.brandId) {
          this.cosmetic = response;
        } else {
          this.loadError = 'Cosmetic not found.';
        }
      },
      error: (error: HttpErrorResponse) =>
        (this.loadError =
          error.status === 404 ? 'Cosmetic not found.' : 'Could not load the cosmetic.'),
    });
  }
}
