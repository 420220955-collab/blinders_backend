# Support Guide

This document provides comprehensive support information for the Blinders English Course Application.

## Getting Help

### Quick Start
If you're new to the project, start with:
1. [README.md](README.md) - Project overview
2. [HELP.md](HELP.md) - Setup instructions
3. [API.md](API.md) - API documentation

### Common Issues

#### Setup Issues

**Problem**: Application won't start
**Solutions**:
- Check Java version (requires Java 17+)
- Verify MySQL is running
- Check database credentials in `application.properties`
- Ensure port 8080 is available

**Problem**: Database connection failed
**Solutions**:
- Verify MySQL is running
- Check database credentials
- Ensure database `blinders_db` exists
- Check network connectivity

**Problem**: Maven build fails
**Solutions**:
- Check Java version
- Clear Maven cache: `mvn clean`
- Update Maven dependencies
- Check internet connectivity

#### Runtime Issues

**Problem**: 404 errors
**Solutions**:
- Check API endpoint URLs
- Verify server is running on correct port
- Check context path configuration
- Review API documentation

**Problem**: Authentication errors
**Solutions**:
- Check JWT token validity
- Verify user credentials
- Check token expiration
- Review authentication flow

**Problem**: Database errors
**Solutions**:
- Check database connection
- Verify table structure
- Check data integrity
- Review error logs

### Accessibility Issues

**Problem**: Screen reader not working
**Solutions**:
- Check ARIA labels
- Verify semantic HTML
- Test with different screen readers
- Review accessibility guidelines

**Problem**: Keyboard navigation issues
**Solutions**:
- Check tab order
- Verify focus management
- Test with keyboard only
- Review keyboard shortcuts

**Problem**: Voice commands not working
**Solutions**:
- Check microphone permissions
- Verify speech recognition setup
- Test with different browsers
- Review voice command configuration

## Support Channels

### GitHub Issues
- **Bug Reports**: [Create an issue](https://github.com/your-username/blinders/issues/new?template=bug_report.md)
- **Feature Requests**: [Create an issue](https://github.com/your-username/blinders/issues/new?template=feature_request.md)
- **Questions**: [Create an issue](https://github.com/your-username/blinders/issues/new?template=question.md)

### Community Forums
- **Discord**: [Join our Discord server](https://discord.gg/blinders-app)
- **Reddit**: [r/blinders-app](https://reddit.com/r/blinders-app)
- **Stack Overflow**: Tag questions with `blinders-app`

### Email Support
- **General Support**: [support@blinders-app.com](mailto:support@blinders-app.com)
- **Technical Issues**: [tech@blinders-app.com](mailto:tech@blinders-app.com)
- **Accessibility Support**: [accessibility@blinders-app.com](mailto:accessibility@blinders-app.com)
- **Security Issues**: [security@blinders-app.com](mailto:security@blinders-app.com)

### Documentation
- **API Documentation**: [API.md](API.md)
- **Architecture Guide**: [ARCHITECTURE.md](ARCHITECTURE.md)
- **Testing Guide**: [TESTING.md](TESTING.md)
- **Deployment Guide**: [DEPLOYMENT.md](DEPLOYMENT.md)

## Troubleshooting

### Application Startup

#### Check Prerequisites
```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Check MySQL status
systemctl status mysql
```

#### Verify Configuration
```bash
# Check application properties
cat src/main/resources/application.properties

# Check database connection
mysql -u root -p -e "SHOW DATABASES;"
```

#### Review Logs
```bash
# Check application logs
tail -f logs/application.log

# Check database logs
tail -f /var/log/mysql/error.log
```

### Database Issues

#### Connection Problems
```sql
-- Check database exists
SHOW DATABASES;

-- Check user permissions
SHOW GRANTS FOR 'root'@'localhost';

-- Check table structure
USE blinders_db;
SHOW TABLES;
```

#### Data Issues
```sql
-- Check table data
SELECT COUNT(*) FROM users;
SELECT COUNT(*) FROM contents;
SELECT COUNT(*) FROM roadmaps;

-- Check for errors
SHOW WARNINGS;
SHOW ERRORS;
```

### Performance Issues

#### Memory Issues
```bash
# Check Java memory usage
jps -v

# Check system memory
free -h

# Check disk space
df -h
```

#### Database Performance
```sql
-- Check slow queries
SHOW VARIABLES LIKE 'slow_query_log';
SHOW VARIABLES LIKE 'long_query_time';

-- Check table sizes
SELECT 
    table_name,
    ROUND(((data_length + index_length) / 1024 / 1024), 2) AS 'Size (MB)'
FROM information_schema.tables
WHERE table_schema = 'blinders_db';
```

### Accessibility Issues

#### Screen Reader Testing
```bash
# Test with NVDA (Windows)
# Download from: https://www.nvaccess.org/

# Test with JAWS (Windows)
# Download from: https://www.freedomscientific.com/

# Test with VoiceOver (macOS)
# Enable in System Preferences > Accessibility
```

#### Keyboard Navigation Testing
```bash
# Test tab navigation
# Use Tab key to navigate through interface

# Test keyboard shortcuts
# Use Ctrl+Alt+[key] combinations

# Test focus management
# Use Tab and Shift+Tab to move focus
```

## FAQ

### General Questions

**Q: What is the Blinders application?**
A: Blinders is an English learning application specifically designed for blind and visually impaired users, featuring audio-first content and comprehensive accessibility features.

**Q: Who can use this application?**
A: The application is designed for blind and visually impaired users learning English, but it's also accessible to sighted users who prefer audio-based learning.

**Q: Is the application free?**
A: Yes, the application is open source and free to use under the MIT license.

**Q: What languages are supported?**
A: Currently, the application supports English learning content, with plans to add support for other languages.

### Technical Questions

**Q: What are the system requirements?**
A: The application requires Java 17+, MySQL 8.0+, and a modern web browser with accessibility features.

**Q: Can I run this on my own server?**
A: Yes, the application is designed to be self-hosted. See [DEPLOYMENT.md](DEPLOYMENT.md) for detailed instructions.

**Q: How do I update the application?**
A: Updates can be installed by pulling the latest code and rebuilding the application. See [CONTRIBUTING.md](CONTRIBUTING.md) for details.

**Q: Is there a mobile app?**
A: A mobile app is planned for future releases. See [ROADMAP.md](ROADMAP.md) for the development timeline.

### Accessibility Questions

**Q: Which screen readers are supported?**
A: The application is tested with NVDA, JAWS, and VoiceOver, with plans to support additional screen readers.

**Q: Can I use voice commands?**
A: Voice command support is planned for future releases. See [ROADMAP.md](ROADMAP.md) for details.

**Q: Is the application keyboard accessible?**
A: Yes, the application is fully keyboard accessible with comprehensive keyboard navigation support.

**Q: Does it support high contrast themes?**
A: Yes, the application supports high contrast themes and other accessibility preferences.

### Content Questions

**Q: What type of content is available?**
A: The application includes lessons, exercises, assessments, and audio resources for English learning.

**Q: Can I create my own content?**
A: Content creation features are planned for future releases. See [ROADMAP.md](ROADMAP.md) for details.

**Q: Is there a progress tracking system?**
A: Yes, the application includes comprehensive progress tracking and analytics.

**Q: Can I take assessments?**
A: Yes, the application includes various types of assessments including audio-based tests.

## Reporting Issues

### Bug Reports

When reporting bugs, please include:

1. **Description**: Clear description of the issue
2. **Steps to Reproduce**: Detailed steps to reproduce the issue
3. **Expected Behavior**: What should happen
4. **Actual Behavior**: What actually happens
5. **Environment**: OS, Java version, browser, etc.
6. **Screenshots**: If applicable
7. **Logs**: Relevant log files
8. **Accessibility Info**: Screen reader, assistive technology used

### Feature Requests

When requesting features, please include:

1. **Use Case**: Why is this feature needed?
2. **User Story**: How would users interact with this feature?
3. **Acceptance Criteria**: What defines the feature as complete?
4. **Mockups**: Visual representations if applicable
5. **Priority**: How important is this feature?

### Security Issues

For security issues, please:

1. **Email**: Send details to [security@blinders-app.com](mailto:security@blinders-app.com)
2. **Don't**: Create public issues for security problems
3. **Include**: Detailed description and steps to reproduce
4. **Wait**: Allow time for response and fix

## Contributing

### How to Contribute

1. **Fork**: Fork the repository
2. **Branch**: Create a feature branch
3. **Code**: Make your changes
4. **Test**: Add tests for your changes
5. **Document**: Update documentation if needed
6. **Submit**: Submit a pull request

### Contribution Guidelines

- Follow the [Code of Conduct](CODE_OF_CONDUCT.md)
- Read the [Contributing Guide](CONTRIBUTING.md)
- Write tests for new features
- Update documentation
- Follow coding standards
- Be respectful and inclusive

### Getting Help with Contributing

- **Documentation**: [CONTRIBUTING.md](CONTRIBUTING.md)
- **Discord**: Join our Discord server
- **Issues**: Create a question issue
- **Email**: [contributors@blinders-app.com](mailto:contributors@blinders-app.com)

## Community

### Join the Community

- **Discord**: [Join our Discord server](https://discord.gg/blinders-app)
- **Reddit**: [r/blinders-app](https://reddit.com/r/blinders-app)
- **Twitter**: [@blinders_app](https://twitter.com/blinders_app)
- **LinkedIn**: [Blinders App](https://linkedin.com/company/blinders-app)

### Community Guidelines

- Be respectful and inclusive
- Help others learn and grow
- Share knowledge and experiences
- Follow the [Code of Conduct](CODE_OF_CONDUCT.md)
- Report inappropriate behavior

### Events and Meetups

- **Monthly Meetups**: Virtual accessibility workshops
- **Conferences**: Present at accessibility conferences
- **Hackathons**: Participate in accessibility hackathons
- **Webinars**: Attend educational webinars

## Resources

### Learning Resources

- **Accessibility Guidelines**: [WCAG 2.1](https://www.w3.org/WAI/WCAG21/quickref/)
- **Screen Reader Testing**: [Screen Reader Testing Guide](https://webaim.org/articles/screenreader_testing/)
- **Keyboard Navigation**: [Keyboard Navigation Guide](https://webaim.org/techniques/keyboard/)
- **Voice Commands**: [Voice Command Best Practices](https://www.w3.org/WAI/WCAG21/Understanding/speech-input.html)

### Development Resources

- **Spring Boot**: [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- **JPA/Hibernate**: [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- **MySQL**: [MySQL Documentation](https://dev.mysql.com/doc/)
- **Docker**: [Docker Documentation](https://docs.docker.com/)

### Accessibility Resources

- **ARIA**: [ARIA Authoring Practices](https://www.w3.org/WAI/ARIA/apg/)
- **Screen Readers**: [Screen Reader Testing](https://webaim.org/articles/screenreader_testing/)
- **Voice Commands**: [Voice Command Implementation](https://www.w3.org/WAI/WCAG21/Understanding/speech-input.html)
- **Testing Tools**: [Accessibility Testing Tools](https://webaim.org/resources/tools/)

## Contact Information

### General Support
- **Email**: [support@blinders-app.com](mailto:support@blinders-app.com)
- **Discord**: [Join our Discord server](https://discord.gg/blinders-app)
- **GitHub**: [Create an issue](https://github.com/your-username/blinders/issues)

### Technical Support
- **Email**: [tech@blinders-app.com](mailto:tech@blinders-app.com)
- **GitHub**: [Technical issues](https://github.com/your-username/blinders/issues?q=is%3Aissue+is%3Aopen+label%3Atechnical)

### Accessibility Support
- **Email**: [accessibility@blinders-app.com](mailto:accessibility@blinders-app.com)
- **GitHub**: [Accessibility issues](https://github.com/your-username/blinders/issues?q=is%3Aissue+is%3Aopen+label%3Aaccessibility)

### Security Issues
- **Email**: [security@blinders-app.com](mailto:security@blinders-app.com)
- **PGP Key**: Available upon request

---

*Last updated: January 2024*
*For the most up-to-date information, please check the [GitHub repository](https://github.com/your-username/blinders)*
