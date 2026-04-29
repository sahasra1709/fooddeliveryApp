# 🚀 Render.com Deployment Guide

## Prerequisites
- GitHub account with repository push access
- Render.com account (free tier available)

## Deployment Steps

### Step 1: Push Code to GitHub
```bash
cd c:\Users\sahas\Desktop\FoodDeliveryApp
git add .
git commit -m "Add Render.com deployment configuration"
git push origin main
```

### Step 2: Create Render Service
1. Go to https://dashboard.render.com
2. Click **New +** → **Web Service**
3. Connect your GitHub repository: `sahasra1709/fooddeliveryApp`
4. Configure the service:
   - **Name**: `fooddelivery-app`
   - **Runtime**: `Docker`
   - **Build Command**: (leave default)
   - **Start Command**: (leave default)

### Step 3: Set Environment Variables in Render Dashboard
Add these environment variables in Render:
- `FOODDB_URL`: `jdbc:mysql://your-db-host:3306/fooddb?useSSL=false&serverTimezone=UTC`
- `FOODDB_USER`: Your MySQL username
- `FOODDB_PASSWORD`: Your MySQL password

### Step 4: Connect Database
Option A: Use Render's MySQL Database
- In Render dashboard, create a new MySQL database
- Copy the connection string and environment variables

Option B: Use External MySQL Database
- Update `FOODDB_URL` with your external database connection string

### Step 5: Deploy
- Click **Deploy** button
- Render will:
  1. Build the Docker image
  2. Deploy to a public URL
  3. Run the application on port 8080

## Troubleshooting

### Build Failures
- Check build logs in Render dashboard
- Ensure Maven build works locally: `mvn clean package -DskipTests`

### Database Connection Issues
- Verify environment variables are set correctly
- Check MySQL database is accessible from Render servers
- Whitelist Render's IP addresses in database firewall

### Application Not Starting
- Check Tomcat logs: https://your-app.onrender.com/
- Monitor live logs in Render dashboard

## File Structure
```
FoodDeliveryApp/
├── Dockerfile              # Container configuration
├── render.yaml             # Render deployment config
├── .dockerignore          # Docker build exclusions
├── .env.example           # Environment variables template
├── WebApp/
│   ├── pom.xml           # Maven build configuration
│   ├── src/              # Source code
│   └── database/         # MySQL schema
└── README.md
```

## Accessing Your Deployed App
After deployment, your app will be available at:
```
https://fooddelivery-app.onrender.com
```

## Next Steps
1. Test login with demo credentials: `admin` / `admin123`
2. Add orders and verify database operations
3. Monitor performance in Render dashboard
4. Set up automatic redeployment on GitHub push
