package org.example;

public abstract class BaseDataSourceDecorator
        implements DataSource {
    protected DataSource _decoratedDataSource;

    protected BaseDataSourceDecorator(DataSource wrappee) {
        _decoratedDataSource = wrappee;
    }

    @Override
    public abstract void Write(String data);

    @Override
    public abstract String Read();
}
