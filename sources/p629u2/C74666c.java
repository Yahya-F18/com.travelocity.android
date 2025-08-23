package p629u2;

import p608t2.C71362a;
import p608t2.C71364c;
import p608t2.C71366e;
import p660v2.C77127a;
import p660v2.C77136j;

/* compiled from: BarrierReference.java */
/* renamed from: u2.c */
/* loaded from: classes.dex */
public class C74666c extends C71364c {

    /* renamed from: n0 */
    public C71366e.d f301888n0;

    /* renamed from: o0 */
    public int f301889o0;

    /* renamed from: p0 */
    public C77127a f301890p0;

    /* compiled from: BarrierReference.java */
    /* renamed from: u2.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f301891a;

        static {
            int[] iArr = new int[C71366e.d.values().length];
            f301891a = iArr;
            try {
                iArr[C71366e.d.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f301891a[C71366e.d.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f301891a[C71366e.d.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f301891a[C71366e.d.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f301891a[C71366e.d.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f301891a[C71366e.d.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C74666c(C71366e c71366e) {
        super(c71366e, C71366e.e.BARRIER);
    }

    @Override // p608t2.C71362a
    /* renamed from: H */
    public C71362a mo223149H(int i14) {
        this.f301889o0 = i14;
        return this;
    }

    @Override // p608t2.C71362a
    /* renamed from: I */
    public C71362a mo223150I(Object obj) {
        mo223149H(this.f285953j0.mo15737d(obj));
        return this;
    }

    @Override // p608t2.C71364c, p608t2.C71362a, p608t2.InterfaceC71365d
    public void apply() {
        mo223230r0();
        int i14 = a.f301891a[this.f301888n0.ordinal()];
        int i15 = 3;
        if (i14 == 3 || i14 == 4) {
            i15 = 1;
        } else if (i14 == 5) {
            i15 = 2;
        } else if (i14 != 6) {
            i15 = 0;
        }
        this.f301890p0.m241906C1(i15);
        this.f301890p0.m241907D1(this.f301889o0);
    }

    @Override // p608t2.C71364c
    /* renamed from: r0 */
    public C77136j mo223230r0() {
        if (this.f301890p0 == null) {
            this.f301890p0 = new C77127a();
        }
        return this.f301890p0;
    }

    /* renamed from: s0 */
    public void m234847s0(C71366e.d dVar) {
        this.f301888n0 = dVar;
    }
}
