package volunteer;
import jakarta.persistence.*;

@Entity //이 클래스를 DB 테이블과 연결
@Table(name="volunteers") //테이블 이름 지정
public class Volunteer {

    @Id //id를 기본키로 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) //DB가 ID를 자동 생성, 이제 nextId++ 대신 DB가 1,2,3,... 자동 부여

    private Integer id;
    private String title;
    private String location;
    private boolean recruiting;

    public Volunteer() {
    }

    public Volunteer(Integer id, String title, String location, boolean recruiting) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.recruiting = recruiting;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public boolean isRecruiting() {
        return recruiting;
    }

    public void setRecruiting(boolean recruiting) {
        this.recruiting = recruiting;
    }
}