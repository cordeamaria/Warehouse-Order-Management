# Gestiune Comenzi Depozit

Aplicația Java oferă o soluție completă pentru gestionarea comenzilor într-un depozit, cu interfață grafică și conectare la baza de date.

## Funcționalități principale

### Gestiune clienți
- Adăugare / modificare / ștergere clienți  
- Vizualizare listă clienți în tabel

### Gestiune produse
- Adăugare / modificare / ștergere produse  
- Vizualizare stoc disponibil  
- Actualizare automată a stocului la plasarea comenzilor

### Gestiune comenzi
- Creare comenzi prin asociere client-produs  
- Verificare automată a stocului disponibil  
- Generare factură pentru fiecare comandă  
- Export factură în format PDF

### Raportare
- Istoric facturi generat  
- Vizualizare toate tranzacțiile

## Tehnologii utilizate
- Arhitectură stratificată (Presentation - BusinessLogic - DataAccess - Model)  
- Reflection pentru generare dinamică de tabele și interogări SQL  
- Java Records pentru facturi imutabile  
- Swing pentru interfața grafică  
- iTextPDF pentru generarea de facturi PDF

## Cum se folosește

### Configurare baza de date
1. Creează baza de date `orders` în MySQL  
2. Configurează conexiunea în `ConnectionFactory` (user/parolă)

### Rulează aplicația
```bash
java Presentation.MainFrame
