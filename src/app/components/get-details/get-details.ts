import { HttpClient } from '@angular/common/http';
import { Component, inject, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-get-details',
  imports: [FormsModule],
  templateUrl: './get-details.html',
  styleUrl: './get-details.css',
})
export class GetDetails implements OnInit {
  http = inject(HttpClient);

  // Selected IDs
  selectedCountryId: number | null = null;
  selectedDivisionId: number | null = null;
  selectedDistrictId: number | null = null;
  selectedThanaId: number | null = null;

  // Lists
  countriesList = signal<any[]>([]);
  divisionsList = signal<any[]>([]);
  districtsList = signal<any[]>([]);
  thanasList = signal<any[]>([]);

  ngOnInit(): void {
    this.getCountries();
  }

  getCountries() {
    this.http
      .get<any[]>('http://localhost:8081/api/lookup/countries')
      .subscribe({
        next: (data) => {
          console.log('Countries response:', data);
          this.countriesList.set(data);
        },
        error: (err) => console.error('Error loading countries:', err)
      });
  }

  getDivisions(countryId: number) {
    this.http
      .get<any[]>(`http://localhost:8081/api/lookup/divisions/${countryId}`)
      .subscribe({
        next: (data) => {
          console.log('Divisions response:', data);
          this.divisionsList.set(data);
        },
        error: (err) => console.error('Error loading divisions:', err)
      });
  }

  getDistricts(divisionId: number) {
    this.http
      .get<any[]>(`http://localhost:8081/api/lookup/districts/${divisionId}`)
      .subscribe({
        next: (data) => {
          console.log('Districts response:', data);
          this.districtsList.set(data);
        },
        error: (err) => console.error('Error loading districts:', err)
      });
  }

  getThanas(districtId: number) {
    this.http
      .get<any[]>(`http://localhost:8081/api/lookup/thanas/${districtId}`)
      .subscribe({
        next: (data) => {
          console.log('Thanas response:', data);
          this.thanasList.set(data);
        },
        error: (err) => console.error('Error loading thanas:', err)
      });
  }

  // Event handlers for cascading dropdowns
  onCountryChange() {
    // Reset dependent fields
    this.selectedDivisionId = null;
    this.selectedDistrictId = null;
    this.selectedThanaId = null;
    
    // Clear dependent lists
    this.divisionsList.set([]);
    this.districtsList.set([]);
    this.thanasList.set([]);

    // Load divisions if country is selected
    if (this.selectedCountryId) {
      this.getDivisions(this.selectedCountryId);
    }
  }

  onDivisionChange() {
    // Reset dependent fields
    this.selectedDistrictId = null;
    this.selectedThanaId = null;
    
    // Clear dependent lists
    this.districtsList.set([]);
    this.thanasList.set([]);

    // Load districts if division is selected
    if (this.selectedDivisionId) {
      this.getDistricts(this.selectedDivisionId);
    }
  }

  onDistrictChange() {
    // Reset dependent field
    this.selectedThanaId = null;
    
    // Clear dependent list
    this.thanasList.set([]);

    // Load thanas if district is selected
    if (this.selectedDistrictId) {
      this.getThanas(this.selectedDistrictId);
    }
  }
}