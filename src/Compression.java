public interface Compression {
    public byte[] compress(String data);
    public String decompress(byte[] data);
}