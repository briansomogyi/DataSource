package org.example;

import java.util.Base64; // Import for Base64 encoding/decoding

public class EncryptionDecorator extends BaseDataSourceDecorator {

    public EncryptionDecorator(DataSource wrappee) {
        // The _wrappee field is inherited from BaseDataSourceDecorator
        super(wrappee);
    }

    @Override
    public void Write(String data) {
        // As requested: call _wrappee.Write(Encrypt(data))
        _decoratedDataSource.Write("encrypted: " + Encrypt(data));
    }

    @Override
    public String Read() {
        // As requested: call Decrypt(_wrappee.Read())
        String dataFromWrappee = _decoratedDataSource.Read();
        return Decrypt(dataFromWrappee);
    }

    /**
     * Private helper method to encrypt data.
     * For this example, we use simple Base64 encoding as a placeholder
     * for a real encryption algorithm.
     */
    private String Encrypt(String data) {
        byte[] dataBytes = data.getBytes();
        return Base64.getEncoder().encodeToString(dataBytes);
    }

    /**
     * Private helper method to decrypt data.
     * This method reverses the operation of Encrypt().
     */
    private String Decrypt(String data) {
        try {
            // Try to decode the data from Base64
            byte[] decodedBytes = Base64.getDecoder().decode(data);
            return new String(decodedBytes);
        } catch (IllegalArgumentException e) {
            // Handle cases where data might not be valid Base64
            // (e.g., reading raw data that was never encrypted)
            System.err.println("Data was not in expected encrypted format: " + e.getMessage());
            return data; // Return the original data
        }
    }
}
