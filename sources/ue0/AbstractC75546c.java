package ue0;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import te0.InterfaceC72485d;
import xe0.C82588l;

/* compiled from: CustomTarget.java */
/* renamed from: ue0.c */
/* loaded from: classes17.dex */
public abstract class AbstractC75546c<T> implements InterfaceC75551h<T> {

    /* renamed from: d */
    public final int f306097d;

    /* renamed from: e */
    public final int f306098e;

    /* renamed from: f */
    public InterfaceC72485d f306099f;

    public AbstractC75546c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: a */
    public final InterfaceC72485d mo236758a() {
        return this.f306099f;
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: b */
    public final void mo236759b(@NonNull InterfaceC75550g interfaceC75550g) {
        interfaceC75550g.mo35457e(this.f306097d, this.f306098e);
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: g */
    public final void mo236761g(InterfaceC72485d interfaceC72485d) {
        this.f306099f = interfaceC72485d;
    }

    public AbstractC75546c(int i14, int i15) {
        if (C82588l.m260896s(i14, i15)) {
            this.f306097d = i14;
            this.f306098e = i15;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i14 + " and height: " + i15);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public void onStop() {
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: e */
    public final void mo236760e(@NonNull InterfaceC75550g interfaceC75550g) {
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: f */
    public void mo236754f(Drawable drawable) {
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: h */
    public void mo236755h(Drawable drawable) {
    }
}
