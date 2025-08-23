package sm3;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import zm3.C88016c0;
import zm3.EnumC88028i0;

/* compiled from: CryptoFormat.java */
/* renamed from: sm3.c */
/* loaded from: classes10.dex */
public final class C69387c {

    /* renamed from: a */
    public static final byte[] f278103a = new byte[0];

    /* compiled from: CryptoFormat.java */
    /* renamed from: sm3.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f278104a;

        static {
            int[] iArr = new int[EnumC88028i0.values().length];
            f278104a = iArr;
            try {
                iArr[EnumC88028i0.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f278104a[EnumC88028i0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f278104a[EnumC88028i0.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f278104a[EnumC88028i0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static byte[] m216675a(C88016c0.c cVar) throws GeneralSecurityException {
        int i14 = a.f278104a[cVar.m276843J().ordinal()];
        if (i14 == 1 || i14 == 2) {
            return ByteBuffer.allocate(5).put((byte) 0).putInt(cVar.m276842I()).array();
        }
        if (i14 == 3) {
            return ByteBuffer.allocate(5).put((byte) 1).putInt(cVar.m276842I()).array();
        }
        if (i14 == 4) {
            return f278103a;
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }
}
