package ga;

import android.graphics.PointF;
import java.io.IOException;
import p284ha.AbstractC31649c;

/* compiled from: PointFParser.java */
/* renamed from: ga.b0 */
/* loaded from: classes12.dex */
public class C29162b0 implements InterfaceC29186n0<PointF> {

    /* renamed from: a */
    public static final C29162b0 f108288a = new C29162b0();

    @Override // ga.InterfaceC29186n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo86816a(AbstractC31649c abstractC31649c, float f14) throws IOException {
        AbstractC31649c.b bVarMo94026g = abstractC31649c.mo94026g();
        if (bVarMo94026g == AbstractC31649c.b.BEGIN_ARRAY) {
            return C29191s.m86878e(abstractC31649c, f14);
        }
        if (bVarMo94026g == AbstractC31649c.b.BEGIN_OBJECT) {
            return C29191s.m86878e(abstractC31649c, f14);
        }
        if (bVarMo94026g == AbstractC31649c.b.NUMBER) {
            PointF pointF = new PointF(((float) abstractC31649c.nextDouble()) * f14, ((float) abstractC31649c.nextDouble()) * f14);
            while (abstractC31649c.hasNext()) {
                abstractC31649c.skipValue();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarMo94026g);
    }
}
