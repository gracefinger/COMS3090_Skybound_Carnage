package onetomany.Chat;

import java.util.Date;

import javax.persistence.*;

import lombok.Data;

@Entity
@Table(name = "messages")
@Data
public class Message {
        @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String userName;

    @Lob
    private String content;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "sent")
    private Date sent = new Date();

        public Message() {};

        public Message(String userName, String content) {
            this.userName = userName;
            this.content = content;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getUsername() {
            return userName;
        }
        public void setUsername(String userName){
            this.userName = userName;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String Content){
            this.content = Content;
        }

        public Date getSent() {
            return sent;
        }

        public void setSent(Date sent) {
            this.sent = sent;
        }
}

