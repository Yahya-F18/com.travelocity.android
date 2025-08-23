package nj3;

import bj3.C6651b;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import ij3.AbstractC34818g;
import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: UUIDDeserializer.java */
/* renamed from: nj3.m0 */
/* loaded from: classes10.dex */
public class C55337m0 extends AbstractC55340o<UUID> {

    /* renamed from: h */
    public static final int[] f219101h;
    private static final long serialVersionUID = 1;

    static {
        int[] iArr = new int[127];
        f219101h = iArr;
        Arrays.fill(iArr, -1);
        for (int i14 = 0; i14 < 10; i14++) {
            f219101h[i14 + 48] = i14;
        }
        for (int i15 = 0; i15 < 6; i15++) {
            int[] iArr2 = f219101h;
            int i16 = i15 + 10;
            iArr2[i15 + 97] = i16;
            iArr2[i15 + 65] = i16;
        }
    }

    public C55337m0() {
        super(UUID.class);
    }

    /* renamed from: G0 */
    public static int m172286G0(byte[] bArr, int i14) {
        return (bArr[i14 + 3] & 255) | (bArr[i14] << 24) | ((bArr[i14 + 1] & 255) << 16) | ((bArr[i14 + 2] & 255) << 8);
    }

    /* renamed from: H0 */
    public static long m172287H0(byte[] bArr, int i14) {
        return ((m172286G0(bArr, i14 + 4) << 32) >>> 32) | (m172286G0(bArr, i14) << 32);
    }

    /* renamed from: B0 */
    public int m172288B0(String str, int i14, AbstractC34818g abstractC34818g, char c14) throws JsonMappingException {
        throw abstractC34818g.m103973T0(str, handledType(), String.format("Non-hex character '%c' (value 0x%s), not valid for UUID String", Character.valueOf(c14), Integer.toHexString(c14)));
    }

    /* renamed from: C0 */
    public final UUID m172289C0(String str, AbstractC34818g abstractC34818g) throws IOException {
        return (UUID) abstractC34818g.m103997p0(handledType(), str, "UUID has to be represented by standard 36-char representation", new Object[0]);
    }

    @Override // nj3.AbstractC55340o
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public UUID mo172296t0(String str, AbstractC34818g abstractC34818g) throws IOException {
        if (str.length() != 36) {
            return str.length() == 24 ? m172292F0(C6651b.m28847a().m28827f(str), abstractC34818g) : m172289C0(str, abstractC34818g);
        }
        if (str.charAt(8) != '-' || str.charAt(13) != '-' || str.charAt(18) != '-' || str.charAt(23) != '-') {
            m172289C0(str, abstractC34818g);
        }
        return new UUID((m172294J0(str, 0, abstractC34818g) << 32) + ((m172295K0(str, 9, abstractC34818g) << 16) | m172295K0(str, 14, abstractC34818g)), ((m172294J0(str, 28, abstractC34818g) << 32) >>> 32) | ((m172295K0(str, 24, abstractC34818g) | (m172295K0(str, 19, abstractC34818g) << 16)) << 32));
    }

    @Override // nj3.AbstractC55340o
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public UUID mo172297u0(Object obj, AbstractC34818g abstractC34818g) throws IOException {
        return obj instanceof byte[] ? m172292F0((byte[]) obj, abstractC34818g) : (UUID) super.mo172297u0(obj, abstractC34818g);
    }

    /* renamed from: F0 */
    public final UUID m172292F0(byte[] bArr, AbstractC34818g abstractC34818g) throws JsonMappingException {
        if (bArr.length == 16) {
            return new UUID(m172287H0(bArr, 0), m172287H0(bArr, 8));
        }
        throw InvalidFormatException.m49496x(abstractC34818g.m103980Y(), "Can only construct UUIDs from byte[16]; got " + bArr.length + " bytes", bArr, handledType());
    }

    /* renamed from: I0 */
    public int m172293I0(String str, int i14, AbstractC34818g abstractC34818g) throws JsonMappingException {
        char cCharAt = str.charAt(i14);
        int i15 = i14 + 1;
        char cCharAt2 = str.charAt(i15);
        if (cCharAt <= 127 && cCharAt2 <= 127) {
            int[] iArr = f219101h;
            int i16 = iArr[cCharAt2] | (iArr[cCharAt] << 4);
            if (i16 >= 0) {
                return i16;
            }
        }
        return (cCharAt > 127 || f219101h[cCharAt] < 0) ? m172288B0(str, i14, abstractC34818g, cCharAt) : m172288B0(str, i15, abstractC34818g, cCharAt2);
    }

    /* renamed from: J0 */
    public int m172294J0(String str, int i14, AbstractC34818g abstractC34818g) throws JsonMappingException {
        return (m172293I0(str, i14, abstractC34818g) << 24) + (m172293I0(str, i14 + 2, abstractC34818g) << 16) + (m172293I0(str, i14 + 4, abstractC34818g) << 8) + m172293I0(str, i14 + 6, abstractC34818g);
    }

    /* renamed from: K0 */
    public int m172295K0(String str, int i14, AbstractC34818g abstractC34818g) throws JsonMappingException {
        return (m172293I0(str, i14, abstractC34818g) << 8) + m172293I0(str, i14 + 2, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) {
        return new UUID(0L, 0L);
    }
}
