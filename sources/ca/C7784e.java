package ca;

import android.graphics.PointF;
import java.util.List;
import p341ja.C36308a;
import p769y9.AbstractC85093a;
import p769y9.C85102j;
import p769y9.C85103k;

/* compiled from: AnimatablePathValue.java */
/* renamed from: ca.e */
/* loaded from: classes12.dex */
public class C7784e implements InterfaceC7792m<PointF, PointF> {

    /* renamed from: a */
    public final List<C36308a<PointF>> f39937a;

    public C7784e(List<C36308a<PointF>> list) {
        this.f39937a = list;
    }

    @Override // ca.InterfaceC7792m
    /* renamed from: h */
    public boolean mo32147h() {
        return this.f39937a.size() == 1 && this.f39937a.get(0).m108592i();
    }

    @Override // ca.InterfaceC7792m
    /* renamed from: i */
    public AbstractC85093a<PointF, PointF> mo32148i() {
        return this.f39937a.get(0).m108592i() ? new C85103k(this.f39937a) : new C85102j(this.f39937a);
    }

    @Override // ca.InterfaceC7792m
    /* renamed from: j */
    public List<C36308a<PointF>> mo32149j() {
        return this.f39937a;
    }
}
