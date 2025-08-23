package aj0;

import zi0.C87435e;

/* compiled from: ForceManualDropDecorator.java */
/* renamed from: aj0.c */
/* loaded from: classes17.dex */
public class C1049c extends AbstractC1047a {
    public C1049c() {
        m3413e("manual.drop");
    }

    @Override // aj0.AbstractC1047a
    /* renamed from: f */
    public boolean mo3414f(C87435e c87435e, String str, Object obj) {
        if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            c87435e.m274690x(-1);
            return false;
        }
        if (!(obj instanceof String) || !Boolean.parseBoolean((String) obj)) {
            return false;
        }
        c87435e.m274690x(-1);
        return false;
    }
}
