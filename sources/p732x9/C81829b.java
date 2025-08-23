package p732x9;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p315ia.C33944h;

/* compiled from: CompoundTrimPathContent.java */
/* renamed from: x9.b */
/* loaded from: classes12.dex */
public class C81829b {

    /* renamed from: a */
    public final List<C81848u> f338426a = new ArrayList();

    /* renamed from: a */
    public void m259214a(C81848u c81848u) {
        this.f338426a.add(c81848u);
    }

    /* renamed from: b */
    public void m259215b(Path path) {
        for (int size = this.f338426a.size() - 1; size >= 0; size--) {
            C33944h.m101005b(path, this.f338426a.get(size));
        }
    }
}
