package sm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import zm3.C88012a0;
import zm3.EnumC88028i0;

/* compiled from: KeyTemplate.java */
/* renamed from: sm3.g */
/* loaded from: classes10.dex */
public final class C69391g {

    /* renamed from: a */
    public final C88012a0 f278108a;

    /* compiled from: KeyTemplate.java */
    /* renamed from: sm3.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f278109a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f278110b;

        static {
            int[] iArr = new int[b.values().length];
            f278110b = iArr;
            try {
                iArr[b.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f278110b[b.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f278110b[b.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f278110b[b.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[EnumC88028i0.values().length];
            f278109a = iArr2;
            try {
                iArr2[EnumC88028i0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f278109a[EnumC88028i0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f278109a[EnumC88028i0.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f278109a[EnumC88028i0.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: KeyTemplate.java */
    /* renamed from: sm3.g$b */
    public enum b {
        TINK,
        LEGACY,
        RAW,
        CRUNCHY
    }

    public C69391g(C88012a0 c88012a0) {
        this.f278108a = c88012a0;
    }

    /* renamed from: a */
    public static C69391g m216685a(String str, byte[] bArr, b bVar) {
        return new C69391g(C88012a0.m276799K().m276807p(str).m276808q(AbstractC19241i.m52678m(bArr)).m276806o(m216686c(bVar)).build());
    }

    /* renamed from: c */
    public static EnumC88028i0 m216686c(b bVar) {
        int i14 = a.f278110b[bVar.ordinal()];
        if (i14 == 1) {
            return EnumC88028i0.TINK;
        }
        if (i14 == 2) {
            return EnumC88028i0.LEGACY;
        }
        if (i14 == 3) {
            return EnumC88028i0.RAW;
        }
        if (i14 == 4) {
            return EnumC88028i0.CRUNCHY;
        }
        throw new IllegalArgumentException("Unknown output prefix type");
    }

    /* renamed from: b */
    public C88012a0 m216687b() {
        return this.f278108a;
    }
}
