package com.tist.service.impl;

import static com.google.common.base.Optional.fromNullable;
import static java.util.Optional.ofNullable;

import java.io.IOException;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

import javax.activation.DataHandler;
import javax.mail.MessagingException;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.google.common.collect.ImmutableMap;
import com.tist.util.EmailToMimeMessage;

import it.ozimov.springboot.templating.mail.model.Email;
import it.ozimov.springboot.templating.mail.model.InlinePicture;
import it.ozimov.springboot.templating.mail.model.impl.EmailAttachmentImpl;
import it.ozimov.springboot.templating.mail.service.EmailService;
import it.ozimov.springboot.templating.mail.service.TemplateService;
import it.ozimov.springboot.templating.mail.service.exception.CannotSendEmailException;
import it.ozimov.springboot.templating.mail.service.exception.TemplateException;

@Primary
@Service("com.tist.service.impl.EmailServiceImpl")
public class EmailServiceImpl implements EmailService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmailServiceImpl.class);
    private JavaMailSender javaMailSender;

    private TemplateService templateService;

    private EmailToMimeMessage emailToMimeMessage;

    @Autowired(required = false)
    public EmailServiceImpl(final JavaMailSender javaMailSender,
        final TemplateService templateService,
        final EmailToMimeMessage emailToMimeMessage) {
        this.javaMailSender = javaMailSender;
        this.templateService = templateService;
        this.emailToMimeMessage = emailToMimeMessage;
    }

    @Autowired(required = false)
    public EmailServiceImpl(final JavaMailSender javaMailSender,
        final EmailToMimeMessage emailToMimeMessage) {
        this(javaMailSender, null, emailToMimeMessage);
    }

    @Override
    public MimeMessage send(final Email email) {
        email.setSentAt(new Date());
        final MimeMessage mimeMessage = toMimeMessage(email);
        javaMailSender.send(mimeMessage);
        return mimeMessage;
    }

    public MimeMessage send(
        final Email email,
        final String template,
        final Map<String, Object> modelObject,
        final InlinePicture... inlinePictures) throws CannotSendEmailException {
        email.setSentAt(new Date());
        final MimeMessage mimeMessage = toMimeMessage(email);
        try {
            final MimeMultipart content = new MimeMultipart("related");

            String text = templateService.mergeTemplateIntoString(
                template,
                fromNullable(modelObject).or(ImmutableMap.of()));

            for (final InlinePicture inlinePicture : inlinePictures) {
                final String cid = UUID.randomUUID().toString();

                // Set the cid in the template
                text = text.replace(inlinePicture.getTemplateName(), "cid:" + cid);

                // Set the image part
                final MimeBodyPart imagePart = new MimeBodyPart();
                imagePart.attachFile(inlinePicture.getFile());
                imagePart.setContentID('<' + cid + '>');
                imagePart.setDisposition(MimeBodyPart.INLINE);
                imagePart.setHeader(
                    "Content-Type",
                    inlinePicture.getImageType().getContentType());
                content.addBodyPart(imagePart);
            }

            // Set the HTML text part
            final MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText(text, email.getEncoding().displayName(), "html");
            content.addBodyPart(textPart);
            mimeMessage.setContent(content);

            if (ofNullable(email.getAttachments()).isPresent()) {
                for (final EmailAttachmentImpl attachment : email.getAttachments()) {
                    MimeBodyPart attachPart = new MimeBodyPart();
                    attachPart.setFileName(attachment.getAttachmentName());
                    attachPart.setDataHandler(
                        new DataHandler(new ByteArrayDataSource(
                            attachment.getAttachmentData(), "application/octet-stream")));
                    content.addBodyPart(attachPart);
                }
            }
            javaMailSender.send(mimeMessage);
        } catch (IOException e) {
            LOGGER.error("The template file cannot be read", e);
            throw new CannotSendEmailException(
                "Error while sending the email due to problems with the template file",
                e);
        } catch (TemplateException e) {
            LOGGER.error("The template file cannot be processed", e);
            throw new CannotSendEmailException(
                "Error while processing the template file with the given model object",
                e);
        } catch (MessagingException e) {
            LOGGER.error("The mime message cannot be created", e);
            throw new CannotSendEmailException(
                "Error while sending the email due to problems with the mime content", e);
        }
        return mimeMessage;
    }

    private MimeMessage toMimeMessage(Email email) {
        return emailToMimeMessage.apply(email);
    }

}
