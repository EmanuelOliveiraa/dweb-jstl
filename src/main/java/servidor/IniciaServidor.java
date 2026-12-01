package servidor;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

import java.io.File;

public class IniciaServidor {
    public static void main(String[] args) throws LifecycleException{
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8081);
        tomcat.getConnector();

        String webapp = new File("src/main/webapp").getAbsolutePath();
        Context context = tomcat.addWebapp("",webapp);

        System.out.println("Servidor rodando em http://localhost:8081/");
        tomcat.start();
        tomcat.getServer().await();
    }
}
