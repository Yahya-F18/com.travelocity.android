package p336j5;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.InterfaceC4223a;
import java.util.ArrayList;

/* compiled from: BaseDataSource.java */
/* renamed from: j5.a */
/* loaded from: classes.dex */
public abstract class AbstractC36132a implements InterfaceC4223a {

    /* renamed from: a */
    public final boolean f138649a;

    /* renamed from: b */
    public final ArrayList<InterfaceC36146o> f138650b = new ArrayList<>(1);

    /* renamed from: c */
    public int f138651c;

    /* renamed from: d */
    public C36137f f138652d;

    public AbstractC36132a(boolean z14) {
        this.f138649a = z14;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: d */
    public final void mo19452d(InterfaceC36146o interfaceC36146o) {
        C4176a.m19074e(interfaceC36146o);
        if (this.f138650b.contains(interfaceC36146o)) {
            return;
        }
        this.f138650b.add(interfaceC36146o);
        this.f138651c++;
    }

    /* renamed from: o */
    public final void m108178o(int i14) {
        C36137f c36137f = (C36137f) C4197k0.m19260i(this.f138652d);
        for (int i15 = 0; i15 < this.f138651c; i15++) {
            this.f138650b.get(i15).mo108211b(this, c36137f, this.f138649a, i14);
        }
    }

    /* renamed from: p */
    public final void m108179p() {
        C36137f c36137f = (C36137f) C4197k0.m19260i(this.f138652d);
        for (int i14 = 0; i14 < this.f138651c; i14++) {
            this.f138650b.get(i14).mo108213g(this, c36137f, this.f138649a);
        }
        this.f138652d = null;
    }

    /* renamed from: q */
    public final void m108180q(C36137f c36137f) {
        for (int i14 = 0; i14 < this.f138651c; i14++) {
            this.f138650b.get(i14).mo108210a(this, c36137f, this.f138649a);
        }
    }

    /* renamed from: r */
    public final void m108181r(C36137f c36137f) {
        this.f138652d = c36137f;
        for (int i14 = 0; i14 < this.f138651c; i14++) {
            this.f138650b.get(i14).mo108212d(this, c36137f, this.f138649a);
        }
    }
}
