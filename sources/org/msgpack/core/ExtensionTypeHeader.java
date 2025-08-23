package org.msgpack.core;

/* loaded from: classes11.dex */
public class ExtensionTypeHeader {
    private final int length;
    private final byte type;

    public ExtensionTypeHeader(byte b14, int i14) {
        Preconditions.checkArgument(i14 >= 0, "length must be >= 0");
        this.type = b14;
        this.length = i14;
    }

    public static byte checkedCastToByte(int i14) {
        Preconditions.checkArgument(-128 <= i14 && i14 <= 127, "Extension type code must be within the range of byte");
        return (byte) i14;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ExtensionTypeHeader) {
            ExtensionTypeHeader extensionTypeHeader = (ExtensionTypeHeader) obj;
            if (this.type == extensionTypeHeader.type && this.length == extensionTypeHeader.length) {
                return true;
            }
        }
        return false;
    }

    public int getLength() {
        return this.length;
    }

    public byte getType() {
        return this.type;
    }

    public int hashCode() {
        return ((this.type + 31) * 31) + this.length;
    }

    public String toString() {
        return String.format("ExtensionTypeHeader(type:%d, length:%,d)", Byte.valueOf(this.type), Integer.valueOf(this.length));
    }
}
