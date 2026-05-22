# AI Content Generator 🚀

AI-powered marketing content generator using Google Gemini API - Free and Unlimited

## Features ✨

- **Blog Post Generation** - Create engaging, SEO-optimized blog articles
- **Social Media Captions** - Generate Instagram captions with hashtags and emojis
- **Email Marketing** - Professional email marketing templates
- **Slogans/Taglines** - Catchy brand slogans and memorable taglines
- **SEO Optimization** - Meta descriptions, SEO titles, and optimization tips
- **Multi-language Support** - Vietnamese & English content
- **Multiple Tones** - Professional, Casual, Formal, Creative
- **Content History** - Save and manage all generated content
- **Search & Filter** - Find previously generated content
- **Responsive Design** - Works on desktop, tablet, and mobile

## Tech Stack 🛠️

- **Backend**: Java Spring Boot 3.2
- **Frontend**: Thymeleaf + Bootstrap 5
- **Database**: H2 (Development) / MySQL (Production)
- **AI**: Google Gemini API (Free tier)
- **Build Tool**: Maven

## Prerequisites 📋

- Java 17 or higher
- Maven 3.6+
- Google Gemini API Key (Free from https://ai.google.dev/)

## Installation & Setup ⚙️

### 1. Clone/Download the project

```bash
cd ai-content-generator
```

### 2. Get Google Gemini API Key

1. Visit https://ai.google.dev/
2. Click "Get API Key"
3. Create a new Google Cloud project (or use existing)
4. Copy your API Key

### 3. Set API Key

**Option A - Environment Variable (Recommended)**
```bash
# Windows
set GOOGLE_AI_API_KEY=your_api_key_here

# Linux/Mac
export GOOGLE_AI_API_KEY=your_api_key_here
```

**Option B - application.properties**
Edit `src/main/resources/application.properties`:
```properties
google.ai.api.key=your_api_key_here
```

### 4. Build & Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

Or use Java directly:
```bash
java -jar target/ai-content-generator-1.0.0.jar
```

### 5. Access the Application

Open your browser and visit: **http://localhost:8080**

## API Documentation 📚

### Generate Content

**Endpoint**: `POST /api/content/generate`

**Request Body**:
```json
{
  "contentType": "BLOG_POST",
  "topic": "Digital Marketing Trends 2024",
  "targetAudience": "Young Entrepreneurs",
  "tone": "Professional",
  "language": "en",
  "length": 1500,
  "keywords": "digital marketing, AI, trends"
}
```

**Response**:
```json
{
  "id": 1,
  "contentType": "BLOG_POST",
  "generatedText": "...",
  "topic": "Digital Marketing Trends 2024",
  "status": "SUCCESS",
  "message": "Content generated successfully",
  "success": true
}
```

### Get Content

**Endpoint**: `GET /api/content/{id}`

### Get All Content

**Endpoint**: `GET /api/content`

### Search Content

**Endpoint**: `GET /api/content/search?keyword=digital`

### Get by Type

**Endpoint**: `GET /api/content/type/{contentType}`

### Delete Content

**Endpoint**: `DELETE /api/content/{id}`

## Content Types 📝

| Type | Description | Use Case |
|------|-------------|----------|
| BLOG_POST | Long-form blog articles | Website content, thought leadership |
| CAPTION | Social media captions | Instagram, Facebook, LinkedIn |
| EMAIL | Marketing emails | Email campaigns, newsletters |
| SLOGAN | Catchy taglines | Brand messaging, advertising |
| SEO | SEO optimization tips | Meta descriptions, keywords |

## Tones 🎯

- **Professional** - Business-like, authoritative
- **Casual** - Friendly, conversational
- **Formal** - Official, technical
- **Creative** - Imaginative, entertaining

## Languages 🌍

- **en** - English
- **vi** - Tiếng Việt (Vietnamese)

## Project Structure 📁

```
ai-content-generator/
├── src/main/
│   ├── java/com/marketing/ai/
│   │   ├── controller/
│   │   │   ├── ContentApiController.java
│   │   │   └── WebController.java
│   │   ├── service/
│   │   │   └── ContentGeneratorService.java
│   │   ├── model/
│   │   │   ├── GeneratedContent.java
│   │   │   ├── ContentRequest.java
│   │   │   └── ContentResponse.java
│   │   ├── repository/
│   │   │   └── GeneratedContentRepository.java
│   │   └── AiContentGeneratorApplication.java
│   └── resources/
│       ├── templates/
│       │   ├── index.html
│       │   ├── view.html
│       │   ├── history.html
│       │   └── search-results.html
│       └── application.properties
├── pom.xml
└── README.md
```

## Database

### H2 Console (Development)

Access H2 console at: **http://localhost:8080/h2-console**

- URL: `jdbc:h2:mem:aicontentdb`
- Username: `sa`
- Password: (leave empty)

### MySQL (Production)

Update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ai_content_db
spring.datasource.username=root
spring.datasource.password=password
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

## Troubleshooting 🔧

### API Key Error

**Error**: "API Key not valid"

**Solution**: 
1. Check your API key at https://ai.google.dev/
2. Ensure environment variable is set correctly
3. Try restarting the application

### Database Connection Error

**Solution**:
1. Ensure Java 17+ is installed
2. Check Maven installation
3. Clear Maven cache: `mvn clean`

### Port Already in Use

**Solution**: Change port in `application.properties`:
```properties
server.port=8081
```

## API Rate Limits 📊

Google Gemini Free Tier:
- **60 requests per minute**
- **1,500 requests per day**

Sufficient for most marketing teams!

## Best Practices 💡

1. **Be Specific** - Detailed topic and audience = better content
2. **Use Tone** - Select appropriate tone for your brand
3. **Save Often** - All content is automatically saved
4. **Search History** - Find and reuse previous content
5. **Customize** - Edit generated content before using

## Performance Tips ⚡

- **H2 Database**: Suitable for development, not recommended for production
- **MySQL/PostgreSQL**: Use for production deployments
- **Caching**: Consider adding Redis for better performance
- **Async Processing**: Long content generation can be moved to async jobs

## Future Enhancements 🚀

- [ ] User authentication & multi-tenant support
- [ ] Content templates library
- [ ] Scheduling & automation
- [ ] Analytics & reporting
- [ ] Mobile app
- [ ] Multiple AI provider support
- [ ] Content quality scoring
- [ ] A/B testing suggestions

## Contributing 🤝

Contributions welcome! Please:
1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push and create a Pull Request

## License 📄

MIT License - Feel free to use for your projects!

## Support 📞

For issues and questions:
1. Check the Troubleshooting section
2. Review Google Gemini API documentation
3. Check Spring Boot documentation

## Credits ✅

- Built with [Spring Boot](https://spring.io/projects/spring-boot)
- AI powered by [Google Gemini](https://ai.google.dev/)
- Frontend by [Bootstrap 5](https://getbootstrap.com/)

---

**Happy Content Generation! 🎉**

Made with ❤️ for Marketing Teams
