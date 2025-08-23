package ga;

import java.io.IOException;
import p284ha.AbstractC31649c;
import p341ja.C36311d;

/* compiled from: ScaleXYParser.java */
/* renamed from: ga.g0 */
/* loaded from: classes12.dex */
public class C29172g0 implements InterfaceC29186n0<C36311d> {

    /* renamed from: a */
    public static final C29172g0 f108299a = new C29172g0();

    @Override // ga.InterfaceC29186n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C36311d mo86816a(AbstractC31649c abstractC31649c, float f14) throws IOException {
        boolean z14 = abstractC31649c.mo94026g() == AbstractC31649c.b.BEGIN_ARRAY;
        if (z14) {
            abstractC31649c.mo94022b();
        }
        float fNextDouble = (float) abstractC31649c.nextDouble();
        float fNextDouble2 = (float) abstractC31649c.nextDouble();
        while (abstractC31649c.hasNext()) {
            abstractC31649c.skipValue();
        }
        if (z14) {
            abstractC31649c.mo94024d();
        }
        return new C36311d((fNextDouble / 100.0f) * f14, (fNextDouble2 / 100.0f) * f14);
    }
}
