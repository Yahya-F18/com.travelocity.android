package ca;

import android.graphics.PointF;
import java.util.List;
import p341ja.C36308a;
import p769y9.AbstractC85093a;
import p769y9.C85106n;

/* compiled from: AnimatableSplitDimensionPathValue.java */
/* renamed from: ca.i */
/* loaded from: classes12.dex */
public class C7788i implements InterfaceC7792m<PointF, PointF> {

    /* renamed from: a */
    public final C7781b f39938a;

    /* renamed from: b */
    public final C7781b f39939b;

    public C7788i(C7781b c7781b, C7781b c7781b2) {
        this.f39938a = c7781b;
        this.f39939b = c7781b2;
    }

    @Override // ca.InterfaceC7792m
    /* renamed from: h */
    public boolean mo32147h() {
        return this.f39938a.mo32147h() && this.f39939b.mo32147h();
    }

    @Override // ca.InterfaceC7792m
    /* renamed from: i */
    public AbstractC85093a<PointF, PointF> mo32148i() {
        return new C85106n(this.f39938a.mo32148i(), this.f39939b.mo32148i());
    }

    @Override // ca.InterfaceC7792m
    /* renamed from: j */
    public List<C36308a<PointF>> mo32149j() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
