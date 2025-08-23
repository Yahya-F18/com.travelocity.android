package p629u2;

import java.util.Iterator;
import p608t2.C71362a;
import p608t2.C71366e;

/* compiled from: HorizontalChainReference.java */
/* renamed from: u2.g */
/* loaded from: classes.dex */
public class C74670g extends C74667d {

    /* compiled from: HorizontalChainReference.java */
    /* renamed from: u2.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f301901a;

        static {
            int[] iArr = new int[C71366e.b.values().length];
            f301901a = iArr;
            try {
                iArr[C71366e.b.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f301901a[C71366e.b.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f301901a[C71366e.b.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C74670g(C71366e c71366e) {
        super(c71366e, C71366e.e.HORIZONTAL_CHAIN);
    }

    @Override // p608t2.C71364c, p608t2.C71362a, p608t2.InterfaceC71365d
    public void apply() {
        Iterator<Object> it = this.f285955l0.iterator();
        while (it.hasNext()) {
            this.f285953j0.m223233c(it.next()).m223201r();
        }
        Iterator<Object> it4 = this.f285955l0.iterator();
        C71362a c71362a = null;
        C71362a c71362a2 = null;
        while (it4.hasNext()) {
            C71362a c71362aM223233c = this.f285953j0.m223233c(it4.next());
            if (c71362a2 == null) {
                Object obj = this.f285891O;
                if (obj != null) {
                    c71362aM223233c.m223181g0(obj).mo223149H(this.f285924m).m223151J(this.f285930s);
                } else {
                    Object obj2 = this.f285892P;
                    if (obj2 != null) {
                        c71362aM223233c.m223179f0(obj2).mo223149H(this.f285924m).m223151J(this.f285930s);
                    } else {
                        Object obj3 = this.f285887K;
                        if (obj3 != null) {
                            c71362aM223233c.m223181g0(obj3).mo223149H(this.f285922k).m223151J(this.f285928q);
                        } else {
                            Object obj4 = this.f285888L;
                            if (obj4 != null) {
                                c71362aM223233c.m223179f0(obj4).mo223149H(this.f285922k).m223151J(this.f285928q);
                            } else {
                                c71362aM223233c.m223181g0(C71366e.f285957f);
                            }
                        }
                    }
                }
                c71362a2 = c71362aM223233c;
            }
            if (c71362a != null) {
                c71362a.m223207x(c71362aM223233c.getKey());
                c71362aM223233c.m223179f0(c71362a.getKey());
            }
            c71362a = c71362aM223233c;
        }
        if (c71362a != null) {
            Object obj5 = this.f285893Q;
            if (obj5 != null) {
                c71362a.m223207x(obj5).mo223149H(this.f285925n).m223151J(this.f285931t);
            } else {
                Object obj6 = this.f285894R;
                if (obj6 != null) {
                    c71362a.m223206w(obj6).mo223149H(this.f285925n).m223151J(this.f285931t);
                } else {
                    Object obj7 = this.f285889M;
                    if (obj7 != null) {
                        c71362a.m223207x(obj7).mo223149H(this.f285923l).m223151J(this.f285929r);
                    } else {
                        Object obj8 = this.f285890N;
                        if (obj8 != null) {
                            c71362a.m223206w(obj8).mo223149H(this.f285923l).m223151J(this.f285929r);
                        } else {
                            c71362a.m223206w(C71366e.f285957f);
                        }
                    }
                }
            }
        }
        if (c71362a2 == null) {
            return;
        }
        float f14 = this.f301892n0;
        if (f14 != 0.5f) {
            c71362a2.m223145D(f14);
        }
        int i14 = a.f301901a[this.f301893o0.ordinal()];
        if (i14 == 1) {
            c71362a2.m223165X(0);
        } else if (i14 == 2) {
            c71362a2.m223165X(1);
        } else {
            if (i14 != 3) {
                return;
            }
            c71362a2.m223165X(2);
        }
    }
}
