package perssonage;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class PerssonageTest {
    Perssonage p=new Perssonage();
@Test
        public void tourner_nord_vers_est(){
String result=p.tourner(1);
assertThat(result).isEqualTo("EST");}

@Test
    public void tourner_est_vers_sud(){
    String result=p.tourner(2);
    assertThat(result).isEqualTo("sud");
}
}
