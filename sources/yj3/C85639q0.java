package yj3;

import ak3.C1280y;
import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.util.UUID;
import wj3.InterfaceC79581i;

/* compiled from: UUIDSerializer.java */
/* renamed from: yj3.q0 */
/* loaded from: classes10.dex */
public class C85639q0 extends AbstractC85623i0<UUID> implements InterfaceC79581i {

    /* renamed from: g */
    public static final char[] f353215g = "0123456789abcdef".toCharArray();

    /* renamed from: f */
    public final Boolean f353216f;

    public C85639q0() {
        this(null);
    }

    /* renamed from: w */
    public static final void m269019w(int i14, byte[] bArr, int i15) {
        bArr[i15] = (byte) (i14 >> 24);
        bArr[i15 + 1] = (byte) (i14 >> 16);
        bArr[i15 + 2] = (byte) (i14 >> 8);
        bArr[i15 + 3] = (byte) i14;
    }

    /* renamed from: x */
    public static void m269020x(int i14, char[] cArr, int i15) {
        m269021y(i14 >> 16, cArr, i15);
        m269021y(i14, cArr, i15 + 4);
    }

    /* renamed from: y */
    public static void m269021y(int i14, char[] cArr, int i15) {
        char[] cArr2 = f353215g;
        cArr[i15] = cArr2[(i14 >> 12) & 15];
        cArr[i15 + 1] = cArr2[(i14 >> 8) & 15];
        cArr[i15 + 2] = cArr2[(i14 >> 4) & 15];
        cArr[i15 + 3] = cArr2[i14 & 15];
    }

    /* renamed from: z */
    public static final byte[] m269022z(UUID uuid) {
        byte[] bArr = new byte[16];
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        m269019w((int) (mostSignificantBits >> 32), bArr, 0);
        m269019w((int) mostSignificantBits, bArr, 4);
        m269019w((int) (leastSignificantBits >> 32), bArr, 8);
        m269019w((int) leastSignificantBits, bArr, 12);
        return bArr;
    }

    /* renamed from: A */
    public boolean m269023A(AbstractC6655f abstractC6655f) {
        Boolean bool = this.f353216f;
        return bool != null ? bool.booleanValue() : !(abstractC6655f instanceof C1280y) && abstractC6655f.mo4073f();
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, UUID uuid) {
        return uuid.getLeastSignificantBits() == 0 && uuid.getMostSignificantBits() == 0;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void mo74322f(UUID uuid, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (m269023A(abstractC6655f)) {
            abstractC6655f.m28897l0(m269022z(uuid));
            return;
        }
        char[] cArr = new char[36];
        long mostSignificantBits = uuid.getMostSignificantBits();
        m269020x((int) (mostSignificantBits >> 32), cArr, 0);
        cArr[8] = '-';
        int i14 = (int) mostSignificantBits;
        m269021y(i14 >>> 16, cArr, 9);
        cArr[13] = '-';
        m269021y(i14, cArr, 14);
        cArr[18] = '-';
        long leastSignificantBits = uuid.getLeastSignificantBits();
        m269021y((int) (leastSignificantBits >>> 48), cArr, 19);
        cArr[23] = '-';
        m269021y((int) (leastSignificantBits >>> 32), cArr, 24);
        m269020x((int) leastSignificantBits, cArr, 28);
        abstractC6655f.mo4096t1(cArr, 0, 36);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34825n<?> mo74321a(ij3.AbstractC34812a0 r2, ij3.InterfaceC34815d r3) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r1 = this;
            java.lang.Class r0 = r1.mo104078c()
            aj3.k$d r2 = r1.m268990q(r2, r3, r0)
            if (r2 == 0) goto L1c
            aj3.k$c r2 = r2.m3661i()
            aj3.k$c r3 = aj3.InterfaceC1146k.c.BINARY
            if (r2 != r3) goto L15
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            goto L1d
        L15:
            aj3.k$c r3 = aj3.InterfaceC1146k.c.STRING
            if (r2 != r3) goto L1c
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            goto L1d
        L1c:
            r2 = 0
        L1d:
            java.lang.Boolean r3 = r1.f353216f
            boolean r3 = java.util.Objects.equals(r2, r3)
            if (r3 != 0) goto L2a
            yj3.q0 r1 = new yj3.q0
            r1.<init>(r2)
        L2a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yj3.C85639q0.mo74321a(ij3.a0, ij3.d):ij3.n");
    }

    public C85639q0(Boolean bool) {
        super(UUID.class);
        this.f353216f = bool;
    }
}
