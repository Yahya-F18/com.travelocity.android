package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* compiled from: CardViewApi21Impl.java */
/* renamed from: androidx.cardview.widget.a */
/* loaded from: classes.dex */
public class C1734a implements InterfaceC1736c {
    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: a */
    public float mo5957a(InterfaceC1735b interfaceC1735b) {
        return m5972p(interfaceC1735b).m5949d();
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: b */
    public float mo5958b(InterfaceC1735b interfaceC1735b) {
        return m5972p(interfaceC1735b).m5948c();
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: c */
    public float mo5959c(InterfaceC1735b interfaceC1735b) {
        return mo5957a(interfaceC1735b) * 2.0f;
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: d */
    public float mo5960d(InterfaceC1735b interfaceC1735b) {
        return interfaceC1735b.mo5945f().getElevation();
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: e */
    public void mo5961e(InterfaceC1735b interfaceC1735b) {
        if (!interfaceC1735b.mo5941b()) {
            interfaceC1735b.mo5940a(0, 0, 0, 0);
            return;
        }
        float fMo5958b = mo5958b(interfaceC1735b);
        float fMo5957a = mo5957a(interfaceC1735b);
        int iCeil = (int) Math.ceil(RoundRectDrawableWithShadow.m5955a(fMo5958b, fMo5957a, interfaceC1735b.mo5944e()));
        int iCeil2 = (int) Math.ceil(RoundRectDrawableWithShadow.m5956b(fMo5958b, fMo5957a, interfaceC1735b.mo5944e()));
        interfaceC1735b.mo5940a(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: f */
    public float mo5962f(InterfaceC1735b interfaceC1735b) {
        return mo5957a(interfaceC1735b) * 2.0f;
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: g */
    public void mo5963g(InterfaceC1735b interfaceC1735b, float f14) {
        m5972p(interfaceC1735b).m5952g(f14, interfaceC1735b.mo5941b(), interfaceC1735b.mo5944e());
        mo5961e(interfaceC1735b);
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: h */
    public void mo5964h(InterfaceC1735b interfaceC1735b, float f14) {
        m5972p(interfaceC1735b).m5953h(f14);
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: i */
    public void mo5965i(InterfaceC1735b interfaceC1735b, float f14) {
        interfaceC1735b.mo5945f().setElevation(f14);
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: j */
    public ColorStateList mo5966j(InterfaceC1735b interfaceC1735b) {
        return m5972p(interfaceC1735b).m5947b();
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: k */
    public void mo5967k(InterfaceC1735b interfaceC1735b) {
        mo5963g(interfaceC1735b, mo5958b(interfaceC1735b));
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: l */
    public void mo5968l(InterfaceC1735b interfaceC1735b, Context context, ColorStateList colorStateList, float f14, float f15, float f16) {
        interfaceC1735b.mo5942c(new RoundRectDrawable(colorStateList, f14));
        View viewMo5945f = interfaceC1735b.mo5945f();
        viewMo5945f.setClipToOutline(true);
        viewMo5945f.setElevation(f15);
        mo5963g(interfaceC1735b, f16);
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: m */
    public void mo5969m(InterfaceC1735b interfaceC1735b) {
        mo5963g(interfaceC1735b, mo5958b(interfaceC1735b));
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: o */
    public void mo5971o(InterfaceC1735b interfaceC1735b, ColorStateList colorStateList) {
        m5972p(interfaceC1735b).m5951f(colorStateList);
    }

    /* renamed from: p */
    public final RoundRectDrawable m5972p(InterfaceC1735b interfaceC1735b) {
        return (RoundRectDrawable) interfaceC1735b.mo5943d();
    }

    @Override // androidx.cardview.widget.InterfaceC1736c
    /* renamed from: n */
    public void mo5970n() {
    }
}
