package org.example;

public class CompressDecompressDecorator extends BaseDataSourceDecorator {
    public CompressDecompressDecorator(DataSource wrappee) {
        super(wrappee);
    }

    @Override
    public void Write(String data) {
        _decoratedDataSource.Write("Compress:" + data);
    }

    @Override
    public String Read() {
        return _decoratedDataSource.Read();
    }
}
