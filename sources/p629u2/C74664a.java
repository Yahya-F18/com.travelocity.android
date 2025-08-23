package p629u2;

import java.util.Iterator;
import p608t2.C71362a;
import p608t2.C71364c;
import p608t2.C71366e;

/* compiled from: AlignHorizontallyReference.java */
/* renamed from: u2.a */
/* loaded from: classes.dex */
public class C74664a extends C71364c {

    /* renamed from: n0 */
    public float f301886n0;

    public C74664a(C71366e c71366e) {
        super(c71366e, C71366e.e.ALIGN_VERTICALLY);
        this.f301886n0 = 0.5f;
    }

    @Override // p608t2.C71364c, p608t2.C71362a, p608t2.InterfaceC71365d
    public void apply() {
        Iterator<Object> it = this.f285955l0.iterator();
        while (it.hasNext()) {
            C71362a c71362aM223233c = this.f285953j0.m223233c(it.next());
            c71362aM223233c.m223201r();
            Object obj = this.f285891O;
            if (obj != null) {
                c71362aM223233c.m223181g0(obj);
            } else {
                Object obj2 = this.f285892P;
                if (obj2 != null) {
                    c71362aM223233c.m223179f0(obj2);
                } else {
                    c71362aM223233c.m223181g0(C71366e.f285957f);
                }
            }
            Object obj3 = this.f285893Q;
            if (obj3 != null) {
                c71362aM223233c.m223207x(obj3);
            } else {
                Object obj4 = this.f285894R;
                if (obj4 != null) {
                    c71362aM223233c.m223206w(obj4);
                } else {
                    c71362aM223233c.m223206w(C71366e.f285957f);
                }
            }
            float f14 = this.f301886n0;
            if (f14 != 0.5f) {
                c71362aM223233c.m223145D(f14);
            }
        }
    }
}
