package p593s2;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;

/* compiled from: CLToken.java */
/* renamed from: s2.i */
/* loaded from: classes.dex */
public class C67060i extends C67054c {

    /* renamed from: i */
    public int f268461i;

    /* renamed from: j */
    public b f268462j;

    /* renamed from: k */
    public char[] f268463k;

    /* renamed from: l */
    public char[] f268464l;

    /* renamed from: m */
    public char[] f268465m;

    /* compiled from: CLToken.java */
    /* renamed from: s2.i$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f268466a;

        static {
            int[] iArr = new int[b.values().length];
            f268466a = iArr;
            try {
                iArr[b.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f268466a[b.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f268466a[b.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f268466a[b.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: CLToken.java */
    /* renamed from: s2.i$b */
    public enum b {
        UNKNOWN,
        TRUE,
        FALSE,
        NULL
    }

    public C67060i(char[] cArr) {
        super(cArr);
        this.f268461i = 0;
        this.f268462j = b.UNKNOWN;
        this.f268463k = InterfaceC20301b.a.f69438p.toCharArray();
        this.f268464l = "false".toCharArray();
        this.f268465m = "null".toCharArray();
    }

    /* renamed from: u */
    public static C67054c m210251u(char[] cArr) {
        return new C67060i(cArr);
    }

    @Override // p593s2.C67054c
    /* renamed from: t */
    public String mo210212t() {
        if (!C67058g.f268448d) {
            return m210230b();
        }
        return "<" + m210230b() + ">";
    }

    /* renamed from: v */
    public boolean m210252v(char c14, long j14) {
        int i14 = a.f268466a[this.f268462j.ordinal()];
        if (i14 == 1) {
            char[] cArr = this.f268463k;
            int i15 = this.f268461i;
            z = cArr[i15] == c14;
            if (z && i15 + 1 == cArr.length) {
                m210238p(j14);
            }
        } else if (i14 == 2) {
            char[] cArr2 = this.f268464l;
            int i16 = this.f268461i;
            z = cArr2[i16] == c14;
            if (z && i16 + 1 == cArr2.length) {
                m210238p(j14);
            }
        } else if (i14 == 3) {
            char[] cArr3 = this.f268465m;
            int i17 = this.f268461i;
            z = cArr3[i17] == c14;
            if (z && i17 + 1 == cArr3.length) {
                m210238p(j14);
            }
        } else if (i14 == 4) {
            char[] cArr4 = this.f268463k;
            int i18 = this.f268461i;
            if (cArr4[i18] == c14) {
                this.f268462j = b.TRUE;
            } else if (this.f268464l[i18] == c14) {
                this.f268462j = b.FALSE;
            } else if (this.f268465m[i18] == c14) {
                this.f268462j = b.NULL;
            }
            z = true;
        }
        this.f268461i++;
        return z;
    }
}
