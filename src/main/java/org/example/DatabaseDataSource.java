package org.example;

public class DatabaseDataSource implements DataSource {
    @Override
    public void read() {
        System.out.println("reading from the database datasource");
    }

    @Override
    public void write() {
        System.out.println("writing to the database datasource");
    }
}
