far# E-Agribusiness App Development TODO

## Phase 1: Core Setup
- [x] Update build.gradle.kts (root and app) for dependencies: Room, Retrofit, Compose Navigation, Location services
- [x] Configure AndroidManifest.xml for permissions: INTERNET, ACCESS_FINE_LOCATION, CAMERA, READ_EXTERNAL_STORAGE
- [x] Create data models: User, CropListing, etc.
- [x] Set up Room database and DAOs for SQLite storage

## Phase 2: Authentication
- [x] Implement local authentication with SQLite (User table)
- [x] Create Login/Signup screens with role selection (Farmer/Buyer)
- [x] Integrate auth flow in MainActivity

## Phase 3: Navigation and UI Structure
- [x] Set up Compose Navigation
- [x] Implement navigation drawer with role-based menus

## Phase 4: Farmer Module
- [x] Farmer Dashboard: List active listings
- [x] Add/Edit Listing screen: Form for crop details, image upload, location tagging

## Phase 5: Buyer Module
- [x] Browse screen: List view of listings, search/filter by type, price, distance
- [x] Listing details screen: View farmer info, contact

## Phase 6: Location Services
- [ ] Integrate Fused Location Provider for GPS tagging and proximity filtering

## Phase 7: Networking
- [ ] Implement Retrofit for live pricing API (simulate if needed)
- [ ] Create pricing screen

## Phase 8: Testing and Build
- [ ] Test authentication and basic flows on emulator
- [ ] Build APK for demo
- [ ] Add Phase 2 features if time: In-app messaging, notifications
