package op3;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.math.BigDecimal;

/* compiled from: LazilyParsedNumber.java */
/* renamed from: op3.g */
/* loaded from: classes10.dex */
public final class C58190g extends Number {

    /* renamed from: d */
    public final String f231469d;

    public C58190g(String str) {
        this.f231469d = str;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() throws ObjectStreamException {
        return new BigDecimal(this.f231469d);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f231469d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C58190g)) {
            return false;
        }
        String str = this.f231469d;
        String str2 = ((C58190g) obj).f231469d;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f231469d);
    }

    public int hashCode() {
        return this.f231469d.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f231469d);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f231469d);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f231469d).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f231469d);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f231469d).longValue();
        }
    }

    public String toString() {
        return this.f231469d;
    }
}
