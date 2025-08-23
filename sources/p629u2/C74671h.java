package p629u2;

import java.util.Iterator;
import p608t2.C71362a;
import p608t2.C71366e;

/* compiled from: VerticalChainReference.java */
/* renamed from: u2.h */
/* loaded from: classes.dex */
public class C74671h extends C74667d {

    /* compiled from: VerticalChainReference.java */
    /* renamed from: u2.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f301902a;

        static {
            int[] iArr = new int[C71366e.b.values().length];
            f301902a = iArr;
            try {
                iArr[C71366e.b.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f301902a[C71366e.b.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f301902a[C71366e.b.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C74671h(C71366e c71366e) {
        super(c71366e, C71366e.e.VERTICAL_CHAIN);
    }

    @Override // p608t2.C71364c, p608t2.C71362a, p608t2.InterfaceC71365d
    public void apply() {
        Iterator<Object> it = this.f285955l0.iterator();
        while (it.hasNext()) {
            this.f285953j0.m223233c(it.next()).m223202s();
        }
        Iterator<Object> it4 = this.f285955l0.iterator();
        C71362a c71362a = null;
        C71362a c71362a2 = null;
        while (it4.hasNext()) {
            C71362a c71362aM223233c = this.f285953j0.m223233c(it4.next());
            if (c71362a2 == null) {
                Object obj = this.f285895S;
                if (obj != null) {
                    c71362aM223233c.m223187j0(obj).mo223149H(this.f285926o).m223151J(this.f285932u);
                } else {
                    Object obj2 = this.f285896T;
                    if (obj2 != null) {
                        c71362aM223233c.m223185i0(obj2).mo223149H(this.f285926o).m223151J(this.f285932u);
                    } else {
                        c71362aM223233c.m223187j0(C71366e.f285957f);
                    }
                }
                c71362a2 = c71362aM223233c;
            }
            if (c71362a != null) {
                c71362a.m223196o(c71362aM223233c.getKey());
                c71362aM223233c.m223185i0(c71362a.getKey());
            }
            c71362a = c71362aM223233c;
        }
        if (c71362a != null) {
            Object obj3 = this.f285897U;
            if (obj3 != null) {
                c71362a.m223196o(obj3).mo223149H(this.f285927p).m223151J(this.f285933v);
            } else {
                Object obj4 = this.f285898V;
                if (obj4 != null) {
                    c71362a.m223194n(obj4).mo223149H(this.f285927p).m223151J(this.f285933v);
                } else {
                    c71362a.m223194n(C71366e.f285957f);
                }
            }
        }
        if (c71362a2 == null) {
            return;
        }
        float f14 = this.f301892n0;
        if (f14 != 0.5f) {
            c71362a2.m223195n0(f14);
        }
        int i14 = a.f301902a[this.f301893o0.ordinal()];
        if (i14 == 1) {
            c71362a2.m223169a0(0);
        } else if (i14 == 2) {
            c71362a2.m223169a0(1);
        } else {
            if (i14 != 3) {
                return;
            }
            c71362a2.m223169a0(2);
        }
    }
}
