package zi0;

import java.math.BigInteger;
import java.util.Random;

/* compiled from: StringCachingBigInteger.java */
/* renamed from: zi0.v */
/* loaded from: classes17.dex */
public class C87452v extends BigInteger {

    /* renamed from: d */
    public String f362110d;

    public C87452v(String str, int i14) {
        super(str, i14);
    }

    @Override // java.math.BigInteger
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.math.BigInteger
    public int hashCode() {
        return super.hashCode();
    }

    @Override // java.math.BigInteger
    public String toString() {
        if (this.f362110d == null) {
            this.f362110d = super.toString();
        }
        return this.f362110d;
    }

    public C87452v(int i14, Random random) {
        super(i14, random);
    }
}
