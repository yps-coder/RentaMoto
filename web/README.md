# RENTAMOTO Web Monitor

## 🌐 Real-Time System Monitoring Dashboard

A beautiful, real-time web-based monitoring dashboard for the RENTAMOTO Bike Rental Management System.

## Features

### 📊 Live Statistics
- **Database Status** - Real-time connection monitoring
- **Active Users** - Current logged-in users
- **Available Bikes** - Bikes ready for rent
- **Active Rentals** - Ongoing rental transactions

### 📋 System Logs
- Real-time event logging
- Color-coded log levels (Info, Success, Warning, Error)
- Auto-scrolling log viewer
- Clear logs functionality

### 🔌 Connection Details
- Database host, port, and name
- Connection driver information
- System uptime tracking
- Last check timestamp

### 📊 Database Tables
- Real-time row counts for:
  - Users table
  - Bikes table
  - Rentals table

### 🕐 Activity Timeline
- Recent system events
- Timestamped activities
- Visual timeline display

## 🚀 How to Use

### 1. Start the Application
```bash
cd d:\RentaMoto-main
java -cp "bin;lib/*" Main
```

### 2. Open the Dashboard
The web monitor automatically starts on port 8080. Open your browser and navigate to:
```
http://localhost:8080
```

### 3. Monitor Your System
The dashboard auto-refreshes every 5 seconds, showing:
- Real-time database statistics
- System logs
- Connection status
- Activity timeline

## 📁 File Structure

```
web/
├── index.html      # Main dashboard HTML
├── styles.css      # Modern styling
└── script.js       # Real-time data handling

src/monitor/
└── WebMonitor.java # HTTP server & API endpoints
```

## 🎨 Features

- **Modern UI** - Beautiful gradient design with smooth animations
- **Responsive** - Works on desktop, tablet, and mobile
- **Real-time** - Auto-refreshing data every 5 seconds
- **Live Logs** - See system events as they happen
- **Demo Mode** - Works even without backend (simulated data)

## 🔧 API Endpoints

### GET /api/status
Returns connection status
```json
{
  "status": "ok",
  "database": "connected",
  "timestamp": 1699012345678
}
```

### GET /api/stats
Returns system statistics
```json
{
  "activeUsers": 1,
  "availableBikes": 20,
  "activeRentals": 5,
  "usersCount": 25,
  "bikesCount": 30,
  "rentalsCount": 45,
  "timestamp": 1699012345678
}
```

## 🎯 Key Benefits

1. **Real-time Monitoring** - See what's happening in your system instantly
2. **Easy Debugging** - Detailed logs help identify issues quickly
3. **System Health** - Monitor database connections and performance
4. **Professional** - Impress stakeholders with a modern dashboard
5. **No Extra Setup** - Automatically starts with your application

## 🌟 Screenshots

The dashboard includes:
- ✅ Gradient purple header with RENTAMOTO branding
- ✅ 4 stat cards showing key metrics
- ✅ Real-time scrolling logs
- ✅ Connection details panel
- ✅ Database tables summary
- ✅ Activity timeline
- ✅ Auto-refresh indicator

## 💡 Tips

- **Clear Logs**: Click the "Clear" button to reset the log viewer
- **Refresh**: Click "Refresh" to manually update connection status
- **Auto-Update**: Dashboard automatically refreshes every 5 seconds
- **Mobile**: Fully responsive design works on all devices

## 🔒 Security Note

This monitor runs on localhost (127.0.0.1) and is only accessible from your local machine. Perfect for development and testing!

## 🛠️ Troubleshooting

**Dashboard won't load?**
- Check if port 8080 is available
- Make sure the Java application is running
- Try refreshing your browser

**No real data showing?**
- Dashboard works in demo mode with simulated data
- Real data appears when database is connected
- Check console logs for any errors

## 📝 Future Enhancements

- User session tracking
- Detailed rental analytics
- Performance metrics graphs
- Export logs to file
- Email notifications
- Custom alerts

---

**Made with ❤️ for RENTAMOTO**
