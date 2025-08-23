package p629u2;

import java.util.Iterator;
import p608t2.C71362a;
import p608t2.C71364c;
import p608t2.C71366e;

/* compiled from: AlignVerticallyReference.java */
/* renamed from: u2.b */
/* loaded from: classes.dex */
public class C74665b extends C71364c {

    /* renamed from: n0 */
    public float f301887n0;

    public C74665b(C71366e c71366e) {
        super(c71366e, C71366e.e.ALIGN_VERTICALLY);
        this.f301887n0 = 0.5f;
    }

    @Override // p608t2.C71364c, p608t2.C71362a, p608t2.InterfaceC71365d
    public void apply() {
        Iterator<Object> it = this.f285955l0.iterator();
        while (it.hasNext()) {
            C71362a c71362aM223233c = this.f285953j0.m223233c(it.next());
            c71362aM223233c.m223202s();
            Object obj = this.f285895S;
            if (obj != null) {
                c71362aM223233c.m223187j0(obj);
            } else {
                Object obj2 = this.f285896T;
                if (obj2 != null) {
                    c71362aM223233c.m223185i0(obj2);
                } else {
                    c71362aM223233c.m223187j0(C71366e.f285957f);
                }
            }
            Object obj3 = this.f285897U;
            if (obj3 != null) {
                c71362aM223233c.m223196o(obj3);
            } else {
                Object obj4 = this.f285898V;
                if (obj4 != null) {
                    c71362aM223233c.m223194n(obj4);
                } else {
                    c71362aM223233c.m223194n(C71366e.f285957f);
                }
            }
            float f14 = this.f301887n0;
            if (f14 != 0.5f) {
                c71362aM223233c.m223195n0(f14);
            }
        }
    }
}
