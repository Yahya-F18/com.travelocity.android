package an3;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import ym3.InterfaceC85763a;

/* compiled from: PrfHmacJce.java */
/* renamed from: an3.s */
/* loaded from: classes10.dex */
public final class C1444s implements InterfaceC85763a {

    /* renamed from: a */
    public final ThreadLocal<Mac> f7123a;

    /* renamed from: b */
    public final String f7124b;

    /* renamed from: c */
    public final Key f7125c;

    /* renamed from: d */
    public final int f7126d;

    /* compiled from: PrfHmacJce.java */
    /* renamed from: an3.s$a */
    public class a extends ThreadLocal<Mac> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mac initialValue() throws InvalidKeyException {
            try {
                Mac macM4560a = C1438m.f7111g.m4560a(C1444s.this.f7124b);
                macM4560a.init(C1444s.this.f7125c);
                return macM4560a;
            } catch (GeneralSecurityException e14) {
                throw new IllegalStateException(e14);
            }
        }
    }

    public C1444s(String str, Key key) throws GeneralSecurityException {
        a aVar = new a();
        this.f7123a = aVar;
        this.f7124b = str;
        this.f7125c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.getClass();
        switch (str) {
            case "HMACSHA1":
                this.f7126d = 20;
                break;
            case "HMACSHA256":
                this.f7126d = 32;
                break;
            case "HMACSHA384":
                this.f7126d = 48;
                break;
            case "HMACSHA512":
                this.f7126d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: " + str);
        }
        aVar.get();
    }

    @Override // ym3.InterfaceC85763a
    /* renamed from: a */
    public byte[] mo4578a(byte[] bArr, int i14) throws IllegalStateException, GeneralSecurityException {
        if (i14 > this.f7126d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        this.f7123a.get().update(bArr);
        return Arrays.copyOf(this.f7123a.get().doFinal(), i14);
    }
}
