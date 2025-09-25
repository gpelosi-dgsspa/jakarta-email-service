package dgs.group.email.service;



import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

@Service
public class MailSchedulerService {

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private ExternalMailSenderService senderService;

    @Autowired
    public MailSchedulerService(ExternalMailSenderService senderService) {
        this.senderService=senderService;
    }

    @Scheduled(fixedRate = 120000)  // Esegue ogni 2 minuti
    public void sendScheduledEmail() {
        LocalDateTime startLDT = LocalDateTime.now();
        System.out.println("Start NEW Mail Job at "+formatter.format(startLDT));

//        List<ExternalMailSenderEntity> mailsToSend = senderService.getListMailByStatus(MailStatusEnum.NEW);
//        if(mailsToSend!=null && mailsToSend.size()>0){
//            int sentCount=0;
//           for(ExternalMailSenderEntity mailToSend : mailsToSend){
//               try {
//                   senderService.sendEmail(mailToSend);
//                   mailToSend.setStatus(MailStatusEnum.SENT.name());
//                   sentCount++;
//               }catch (MessagingException me){
//                   mailToSend.setStatus(MailStatusEnum.FAILED.name());
//                   mailToSend.setErrorMessage(me.getMessage());
//                   System.out.println("FAILED to Send Mail with ID "+mailToSend.getId());
//                   me.printStackTrace();
//               } finally {
//                   mailToSend.setLastUpdate(LocalDateTime.now());
//                   senderService.updateMailRecord(mailToSend);
//               }
//           }
//            System.out.println("Total mail sent " +sentCount+ " of "+mailsToSend.size());
//        } else {
//            System.out.println("Zero mail to send");
//        }
//
        LocalDateTime endLDT = LocalDateTime.now();
        System.out.println("END NEW Mail Job at - Execution time:"+ Duration.between(startLDT, endLDT).getSeconds()+ " seconds");
    }

    @Scheduled(cron = "0 0 * * * ?")  //eseguito ogni ora
    //@Scheduled(cron = "0 * * * * ?") //eseguito ogni minuto
    public void recoveryMailJob() {
        LocalDateTime startLDT = LocalDateTime.now();
        System.out.println("Start Recovery Mail Job at "+formatter.format(startLDT));
//        List<ExternalMailSenderEntity> mailsToSend = senderService.getListMailByStatus(MailStatusEnum.FAILED);
//        if(mailsToSend!=null && mailsToSend.size()>0){
//            int sentCount=0;
//            int mailToRecovery=0;
//            for(ExternalMailSenderEntity mailToSend : mailsToSend){
//                try {
//                    Duration betweenPeriod = Duration.between(mailToSend.getLastUpdate(), startLDT);
//                    if(betweenPeriod.toDays()<1) {
//                        mailToRecovery++;
//                        senderService.sendEmail(mailToSend);
//                        mailToSend.setStatus(MailStatusEnum.SENT.name());
//                        sentCount++;
//                    }
//                }catch (MessagingException me){
//                    mailToSend.setStatus(MailStatusEnum.FAILED.name());
//                    mailToSend.setErrorMessage(me.getMessage());
//                    System.out.println("FAILED to Send Recovery Mail with ID "+mailToSend.getId());
//                    me.printStackTrace();
//                } finally {
//                    mailToSend.setLastUpdate(LocalDateTime.now());
//                    senderService.updateMailRecord(mailToSend);
//                }
//            }
//            System.out.println("Total recovery mail sent " +sentCount+ " of "+mailToRecovery);
//        } else {
//            System.out.println("Zero mail to recovery");
//        }

        LocalDateTime endLDT = LocalDateTime.now();
        System.out.println("END RECOVERY Mail Job at - Execution time:"+ Duration.between(startLDT, endLDT).toSeconds()+ " seconds");

    }
}
