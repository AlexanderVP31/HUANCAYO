import { License } from "./license";

export class Customer {
    id: string;
    firstName: string;
    lastName: string;
    address: string;
    cellphone: string;
    documentType: string;
    documentNumber: string;
    dateOfBirth: string | Date = '';
    bloodGroup: string;
    organDonation: boolean;
    dateCreated: string;
    dateUpdated: string;

    license: License 
    
  }