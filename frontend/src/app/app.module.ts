import {
  NgModule,
  provideBrowserGlobalErrorListeners,
  provideZoneChangeDetection,
} from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { provideHttpClient } from '@angular/common/http';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { BrandListComponent } from './component/brand-list/brand-list.component';
import { BrandFormComponent } from './component/brand-form/brand-form.component';
import { BrandDetailsComponent } from './component/brand-details/brand-details.component';
import { CosmeticFormComponent } from './component/cosmetic-form/cosmetic-form.component';
import { CosmeticDetailsComponent } from './component/cosmetic-details/cosmetic-details.component';
import { BrandService } from './service/brand.service';
import { CosmeticService } from './service/cosmetic.service';

@NgModule({
  declarations: [
    AppComponent,
    BrandListComponent,
    BrandFormComponent,
    BrandDetailsComponent,
    CosmeticFormComponent,
    CosmeticDetailsComponent,
  ],
  imports: [BrowserModule, AppRoutingModule, FormsModule],
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideHttpClient(),
    BrandService,
    CosmeticService,
  ],
  bootstrap: [AppComponent],
})
export class AppModule {}
