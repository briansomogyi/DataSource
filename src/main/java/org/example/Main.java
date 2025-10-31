package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        DataSource apiDs = new ApiDataSource();
        DataSource storageDs = new StorageDataSource();

        apiDs.Write("something");
        storageDs.Write("storage");

        DataSource encryptionDecorator =
                new EncryptionDecorator(storageDs);
        encryptionDecorator.Write("storage");

        DataSource compressDecorator =
                new CompressDecompressDecorator(encryptionDecorator);
        compressDecorator.Write("storage");
    }
}
