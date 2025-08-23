package p690w2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: DependencyNode.java */
/* renamed from: w2.f */
/* loaded from: classes.dex */
public class C78686f implements InterfaceC78684d {

    /* renamed from: d */
    public AbstractC78696p f322636d;

    /* renamed from: f */
    public int f322638f;

    /* renamed from: g */
    public int f322639g;

    /* renamed from: a */
    public InterfaceC78684d f322633a = null;

    /* renamed from: b */
    public boolean f322634b = false;

    /* renamed from: c */
    public boolean f322635c = false;

    /* renamed from: e */
    public a f322637e = a.UNKNOWN;

    /* renamed from: h */
    public int f322640h = 1;

    /* renamed from: i */
    public C78687g f322641i = null;

    /* renamed from: j */
    public boolean f322642j = false;

    /* renamed from: k */
    public List<InterfaceC78684d> f322643k = new ArrayList();

    /* renamed from: l */
    public List<C78686f> f322644l = new ArrayList();

    /* compiled from: DependencyNode.java */
    /* renamed from: w2.f$a */
    public enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public C78686f(AbstractC78696p abstractC78696p) {
        this.f322636d = abstractC78696p;
    }

    @Override // p690w2.InterfaceC78684d
    /* renamed from: a */
    public void mo247041a(InterfaceC78684d interfaceC78684d) {
        Iterator<C78686f> it = this.f322644l.iterator();
        while (it.hasNext()) {
            if (!it.next().f322642j) {
                return;
            }
        }
        this.f322635c = true;
        InterfaceC78684d interfaceC78684d2 = this.f322633a;
        if (interfaceC78684d2 != null) {
            interfaceC78684d2.mo247041a(this);
        }
        if (this.f322634b) {
            this.f322636d.mo247041a(this);
            return;
        }
        C78686f c78686f = null;
        int i14 = 0;
        for (C78686f c78686f2 : this.f322644l) {
            if (!(c78686f2 instanceof C78687g)) {
                i14++;
                c78686f = c78686f2;
            }
        }
        if (c78686f != null && i14 == 1 && c78686f.f322642j) {
            C78687g c78687g = this.f322641i;
            if (c78687g != null) {
                if (!c78687g.f322642j) {
                    return;
                } else {
                    this.f322638f = this.f322640h * c78687g.f322639g;
                }
            }
            mo247066d(c78686f.f322639g + this.f322638f);
        }
        InterfaceC78684d interfaceC78684d3 = this.f322633a;
        if (interfaceC78684d3 != null) {
            interfaceC78684d3.mo247041a(this);
        }
    }

    /* renamed from: b */
    public void m247064b(InterfaceC78684d interfaceC78684d) {
        this.f322643k.add(interfaceC78684d);
        if (this.f322642j) {
            interfaceC78684d.mo247041a(interfaceC78684d);
        }
    }

    /* renamed from: c */
    public void m247065c() {
        this.f322644l.clear();
        this.f322643k.clear();
        this.f322642j = false;
        this.f322639g = 0;
        this.f322635c = false;
        this.f322634b = false;
    }

    /* renamed from: d */
    public void mo247066d(int i14) {
        if (this.f322642j) {
            return;
        }
        this.f322642j = true;
        this.f322639g = i14;
        for (InterfaceC78684d interfaceC78684d : this.f322643k) {
            interfaceC78684d.mo247041a(interfaceC78684d);
        }
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f322636d.f322687b.m242045t());
        sb4.append(":");
        sb4.append(this.f322637e);
        sb4.append("(");
        sb4.append(this.f322642j ? Integer.valueOf(this.f322639g) : "unresolved");
        sb4.append(") <t=");
        sb4.append(this.f322644l.size());
        sb4.append(":d=");
        sb4.append(this.f322643k.size());
        sb4.append(">");
        return sb4.toString();
    }
}
