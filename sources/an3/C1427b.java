package an3;

import com.expedia.bookings.data.SuggestionResultType;
import com.quantummetric.instrument.BuildConfig;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import sm3.InterfaceC69385a;

/* compiled from: AesEaxJce.java */
/* renamed from: an3.b */
/* loaded from: classes10.dex */
public final class C1427b implements InterfaceC69385a {

    /* renamed from: e */
    public static final ThreadLocal<Cipher> f7070e = new a();

    /* renamed from: f */
    public static final ThreadLocal<Cipher> f7071f = new b();

    /* renamed from: a */
    public final byte[] f7072a;

    /* renamed from: b */
    public final byte[] f7073b;

    /* renamed from: c */
    public final SecretKeySpec f7074c;

    /* renamed from: d */
    public final int f7075d;

    /* compiled from: AesEaxJce.java */
    /* renamed from: an3.b$a */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return C1438m.f7110f.m4560a("AES/ECB/NOPADDING");
            } catch (GeneralSecurityException e14) {
                throw new IllegalStateException(e14);
            }
        }
    }

    /* compiled from: AesEaxJce.java */
    /* renamed from: an3.b$b */
    public class b extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return C1438m.f7110f.m4560a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e14) {
                throw new IllegalStateException(e14);
            }
        }
    }

    public C1427b(byte[] bArr, int i14) throws GeneralSecurityException {
        if (i14 != 12 && i14 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f7075d = i14;
        C1448w.m4591a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f7074c = secretKeySpec;
        Cipher cipher = f7070e.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrM4512c = m4512c(cipher.doFinal(new byte[16]));
        this.f7072a = bArrM4512c;
        this.f7073b = m4512c(bArrM4512c);
    }

    /* renamed from: c */
    public static byte[] m4512c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i14 = 0;
        while (i14 < 15) {
            int i15 = i14 + 1;
            bArr2[i14] = (byte) (((bArr[i14] << 1) ^ ((bArr[i15] & 255) >>> 7)) & SuggestionResultType.REGION);
            i14 = i15;
        }
        bArr2[15] = (byte) ((bArr[15] << 1) ^ ((bArr[0] & 128) != 0 ? BuildConfig.VERSION_CODE : 0));
        return bArr2;
    }

    /* renamed from: f */
    public static byte[] m4513f(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i14 = 0; i14 < length; i14++) {
            bArr3[i14] = (byte) (bArr[i14] ^ bArr2[i14]);
        }
        return bArr3;
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: a */
    public byte[] mo4514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i14 = this.f7075d;
        if (length > 2147483631 - i14) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i14 + 16];
        byte[] bArrM4587c = C1446u.m4587c(i14);
        System.arraycopy(bArrM4587c, 0, bArr3, 0, this.f7075d);
        Cipher cipher = f7070e.get();
        cipher.init(1, this.f7074c);
        byte[] bArrM4516d = m4516d(cipher, 0, bArrM4587c, 0, bArrM4587c.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM4516d2 = m4516d(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = f7071f.get();
        cipher2.init(1, this.f7074c, new IvParameterSpec(bArrM4516d));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.f7075d);
        byte[] bArrM4516d3 = m4516d(cipher, 2, bArr3, this.f7075d, bArr.length);
        int length2 = bArr.length + this.f7075d;
        for (int i15 = 0; i15 < 16; i15++) {
            bArr3[length2 + i15] = (byte) ((bArrM4516d2[i15] ^ bArrM4516d[i15]) ^ bArrM4516d3[i15]);
        }
        return bArr3;
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: b */
    public byte[] mo4515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = (bArr.length - this.f7075d) - 16;
        if (length < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Cipher cipher = f7070e.get();
        cipher.init(1, this.f7074c);
        byte[] bArrM4516d = m4516d(cipher, 0, bArr, 0, this.f7075d);
        byte[] bArr3 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM4516d2 = m4516d(cipher, 1, bArr3, 0, bArr3.length);
        byte[] bArrM4516d3 = m4516d(cipher, 2, bArr, this.f7075d, length);
        int length2 = bArr.length - 16;
        byte b14 = 0;
        for (int i14 = 0; i14 < 16; i14++) {
            b14 = (byte) (b14 | (((bArr[length2 + i14] ^ bArrM4516d2[i14]) ^ bArrM4516d[i14]) ^ bArrM4516d3[i14]));
        }
        if (b14 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = f7071f.get();
        cipher2.init(1, this.f7074c, new IvParameterSpec(bArrM4516d));
        return cipher2.doFinal(bArr, this.f7075d, length);
    }

    /* renamed from: d */
    public final byte[] m4516d(Cipher cipher, int i14, byte[] bArr, int i15, int i16) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i14;
        if (i16 == 0) {
            return cipher.doFinal(m4513f(bArr2, this.f7072a));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i17 = 0;
        while (i16 - i17 > 16) {
            for (int i18 = 0; i18 < 16; i18++) {
                bArrDoFinal[i18] = (byte) (bArrDoFinal[i18] ^ bArr[(i15 + i17) + i18]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i17 += 16;
        }
        return cipher.doFinal(m4513f(bArrDoFinal, m4517e(Arrays.copyOfRange(bArr, i17 + i15, i15 + i16))));
    }

    /* renamed from: e */
    public final byte[] m4517e(byte[] bArr) {
        if (bArr.length == 16) {
            return m4513f(bArr, this.f7072a);
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.f7073b, 16);
        for (int i14 = 0; i14 < bArr.length; i14++) {
            bArrCopyOf[i14] = (byte) (bArrCopyOf[i14] ^ bArr[i14]);
        }
        bArrCopyOf[bArr.length] = (byte) (bArrCopyOf[bArr.length] ^ 128);
        return bArrCopyOf;
    }
}
