# PowerMet Smart Grid - Frontend Documentation

## Unified Login System

The PowerMet system now features a single, unified login interface that intelligently routes users based on their credentials.

### Login Entry Point
- **Main Login**: `index.html`

### Authentication Logic

#### 1. Smart Meter Consumer Access
- **Format**: `TN_SM_XXXX` (where XXXX is 0001-1000)
- **Examples**: `TN_SM_0001`, `TN_SM_0500`, `TN_SM_1000`
- **Destination**: `consumer-dashboard.html`
- **Features**: Personal consumption analytics, bill viewing, appliance breakdown

#### 2. ESP32 Live Data Access
- **Format**: `TN_MS_ESP32`
- **Destination**: `esp32-live-data.html`
- **Features**: Real-time ESP32 sensor data monitoring

#### 3. DISCOM Control Center Access
- **Format**: Any email address or keywords containing "discom" or "admin"
- **Examples**: `admin@powermet.gov.in`, `operator@discom.com`, `discom_user`
- **Destination**: `discom-control-center.html`
- **Features**: System-wide monitoring, 1000+ meter management, regional analytics

### Additional Features

#### Tamil Nadu Smart Meter Dataset Integration
- **Meters**: 1000 smart meters (TN_SM_0001 to TN_SM_1000)
- **Regions**: Chennai, Coimbatore, Salem, Trichy, Erode, Madurai
- **Zones**: Urban, Semi-Urban, Rural
- **Data**: Real-time consumption, appliance breakdown, cost analytics

#### 3D Network Visualization
- **File**: `3d-network-visualization.html`
- **Features**: Interactive Three.js LoRaWAN network topology
- **Components**: 20 gateways, 1000 smart meters, multi-hop relay paths

### File Structure
```
frontend/
├── index.html                    # Unified login system
├── consumer-dashboard.html       # Smart meter consumer portal
├── discom-control-center.html   # DISCOM management center
├── esp32-live-data.html         # ESP32 real-time monitoring
├── 3d-network-visualization.html # 3D network topology
├── smart-meter-dashboard.html   # Individual meter dashboard
├── grid-monitoring.html         # Grid monitoring interface
├── regional-analytics.html      # Regional analytics dashboard
├── tamper-alerts.html           # Tamper detection alerts
└── README.md                    # This documentation
```

### Quick Start
1. Open `index.html` in a web browser
2. Enter credentials based on your role:
   - Smart meter users: Use meter ID (TN_SM_0001-1000)
   - ESP32 monitoring: Use TN_MS_ESP32
   - DISCOM operators: Use any email address
3. Any password works for demo purposes
4. You'll be automatically routed to the appropriate dashboard

### Demo Credentials
- **Consumer**: TN_SM_0001 (or any number 0001-1000)
- **ESP32**: TN_MS_ESP32
- **DISCOM**: admin@powermet.gov.in (or any email)
- **Password**: Any password (demo mode)

### Features by Role

#### Smart Meter Consumer
- Personal consumption analytics
- Real-time appliance breakdown
- Monthly and daily cost tracking
- Bill viewing and history
- Alert notifications
- Quick access to 3D network view

#### ESP32 Operator
- Live sensor data streaming
- Environmental monitoring
- Communication status
- Data logging and export

#### DISCOM Administrator
- System-wide meter management
- Regional consumption analytics
- Revenue tracking and billing
- Tamper detection alerts
- Network topology monitoring
- Advanced filtering and search

### Technology Stack
- **Frontend**: HTML5, CSS3, JavaScript (ES6+)
- **Visualization**: Three.js (3D), Chart.js (2D charts)
- **Data Management**: DataTables for large datasets
- **Styling**: Modern CSS Grid and Flexbox
- **Responsive**: Mobile-first design approach

### Integration Notes
- All frontend files are organized in a single `frontend/` directory
- Unified login system eliminates multiple entry points
- Role-based access control ensures appropriate feature access
- Session storage maintains user context across pages
- CSV dataset integration for realistic meter data simulation