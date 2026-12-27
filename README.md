# Best Buy Restock Utility
![Bot Preview](preview.png)

**Copyright &copy; 2020 Kyler Tran**

The Best Buy Restock Utility is a Java application designed to help users monitor product availability at Best Buy. This utility checks periodically for restocks of specified items and notifies the user via email and text message when those items are back in stock, using the SendGrid API for reliable notification delivery.

## Features

- **Product Monitoring**: Automatically checks for restocks of any Best Buy item at user-defined intervals.
- **Notifications**: Sends alerts through both email and text message, utilizing the SendGrid API.
- **User Customization**: Allows users to specify which items to monitor and how frequently to check for updates.

## Prerequisites

- Java JDK 8 or higher.
- A SendGrid API key.

## Configuration

Set these environment variables before running:

- **Email**: `SMTP_HOST`, `SMTP_USERNAME`, `SMTP_PASSWORD`, `EMAIL_FROM`, `EMAIL_TO`
- **Text messages (Twilio)**: `TWILIO_ACCOUNT_SID`, `TWILIO_AUTH_TOKEN`, `SMS_FROM`, `SMS_TO`

## Contact
Kyler Tran

**Email**: [contact@kylertran.com](mailto:contact@kylertran.com)
