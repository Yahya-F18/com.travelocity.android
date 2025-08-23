package aj0;

import zi0.C87435e;

/* compiled from: ForceManualKeepDecorator.java */
/* renamed from: aj0.d */
/* loaded from: classes17.dex */
public class C1050d extends AbstractC1047a {
    public C1050d() {
        m3413e("manual.keep");
    }

    @Override // aj0.AbstractC1047a
    /* renamed from: f */
    public boolean mo3414f(C87435e c87435e, String str, Object obj) {
        if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            c87435e.m274690x(2);
            return false;
        }
        if (!(obj instanceof String) || !Boolean.parseBoolean((String) obj)) {
            return false;
        }
        c87435e.m274690x(2);
        return false;
    }
}
