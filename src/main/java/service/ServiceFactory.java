package service;

public class ServiceFactory {
    private static ServiceFactory instsnce;

    private ServiceFactory(){

    }
    public static ServiceFactory getInstance(){
        return instsnce==null? instsnce=new ServiceFactory(): instsnce;
    }

    public <T extends SuperService> T getServiceType(String type) {
        switch (type) {

        }
    }
}
