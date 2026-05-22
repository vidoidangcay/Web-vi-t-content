# QUICKSTART GUIDE - AI Content Generator

## 🚀 Quick Start (5 minutes)

### Step 1: Get API Key (2 minutes)
```
1. Go to https://ai.google.dev/
2. Click "Get API Key"
3. Copy your API key
```

### Step 2: Set Environment Variable (1 minute)
**Windows PowerShell:**
```powershell
$env:GOOGLE_AI_API_KEY="your_api_key_here"
```

**Command Prompt:**
```cmd
set GOOGLE_AI_API_KEY=your_api_key_here
```

**Linux/Mac:**
```bash
export GOOGLE_AI_API_KEY=your_api_key_here
```

### Step 3: Build & Run (2 minutes)
```bash
cd ai-content-generator

# Build
mvn clean install

# Run
mvn spring-boot:run
```

### Step 4: Access Application
Open browser: **http://localhost:8080**

---

## 📝 How to Use

### 1. Generate Blog Post
- **Content Type**: BLOG_POST
- **Topic**: "AI in Marketing"
- **Audience**: "Marketing Managers"
- **Tone**: Professional
- **Language**: English
- **Length**: 1500 words
- Click: **Generate Content**

### 2. Generate Social Caption
- **Content Type**: CAPTION
- **Topic**: "New Product Launch"
- **Audience**: "Young Professionals"
- **Tone**: Creative
- Click: **Generate Content**

### 3. View Generated Content
- Click **View** button
- Copy text with **Copy to Clipboard** button
- Delete if needed

### 4. View History
- Click **History** menu
- See all generated content
- Search by keyword

---

## 🔌 API Usage (Optional)

### Generate Content via API
```bash
curl -X POST http://localhost:8080/api/content/generate \
  -H "Content-Type: application/json" \
  -d '{
    "contentType": "BLOG_POST",
    "topic": "Digital Marketing",
    "targetAudience": "Entrepreneurs",
    "tone": "Professional",
    "language": "en",
    "length": 1000
  }'
```

### Get All Content
```bash
curl http://localhost:8080/api/content
```

### Search Content
```bash
curl http://localhost:8080/api/content/search?keyword=marketing
```

---

## ⚙️ Configuration

Edit `src/main/resources/application.properties` to change:

```properties
# Server Port
server.port=8080

# Database
spring.datasource.url=jdbc:h2:mem:aicontentdb

# Gemini API
google.ai.api.key=your_key_here

# Logging
logging.level.root=INFO
```

---

## 🎯 Content Type Examples

### Blog Post
✅ Educational articles, How-to guides, Industry insights

### Social Caption
✅ Instagram posts, LinkedIn updates, Twitter threads

### Email Marketing
✅ Promotional emails, Newsletter content, Announcements

### Slogan
✅ Brand taglines, Marketing slogans, Ad copy

### SEO
✅ Meta descriptions, Keywords, Title tags

---

## 📊 Limits

**Google Gemini Free Tier:**
- ✅ 60 requests/minute
- ✅ 1,500 requests/day
- ✅ No credit card needed
- ✅ Completely FREE

---

## 🐛 Troubleshooting

**Problem**: Port 8080 already in use
```
Solution: Change port in application.properties
server.port=8081
```

**Problem**: API Key error
```
Solution: 
1. Check https://ai.google.dev/
2. Verify GOOGLE_AI_API_KEY environment variable
3. Restart the application
```

**Problem**: Maven not found
```
Solution:
1. Install Maven from https://maven.apache.org/
2. Add Maven to PATH
3. Restart terminal/IDE
```

---

## 💡 Tips for Best Results

1. **Be Specific** - "How to grow Instagram following for SaaS startups" = Better
2. **Target Clear** - Specify audience clearly
3. **Choose Tone** - Match your brand voice
4. **Edit Content** - Use AI output as starting point
5. **Save Often** - All content auto-saves

---

## 🎓 Learn More

- Spring Boot: https://spring.io/projects/spring-boot
- Gemini API: https://ai.google.dev/
- Bootstrap: https://getbootstrap.com/
- Thymeleaf: https://www.thymeleaf.org/

---

**Happy Content Generation! 🎉**

Need help? Check README.md for full documentation.
