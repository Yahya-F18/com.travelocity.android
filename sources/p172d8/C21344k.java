package p172d8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;

/* compiled from: ViewGroupOverlayApi18.java */
/* renamed from: d8.k */
/* loaded from: classes12.dex */
public class C21344k implements InterfaceC21345l {

    /* renamed from: a */
    public final ViewGroupOverlay f73636a;

    public C21344k(@NonNull ViewGroup viewGroup) {
        this.f73636a = viewGroup.getOverlay();
    }

    @Override // p172d8.InterfaceC21348o
    /* renamed from: a */
    public void mo62714a(@NonNull Drawable drawable) {
        this.f73636a.remove(drawable);
    }

    @Override // p172d8.InterfaceC21348o
    /* renamed from: b */
    public void mo62715b(@NonNull Drawable drawable) {
        this.f73636a.add(drawable);
    }

    @Override // p172d8.InterfaceC21345l
    /* renamed from: c */
    public void mo62716c(@NonNull View view) {
        this.f73636a.add(view);
    }

    @Override // p172d8.InterfaceC21345l
    /* renamed from: d */
    public void mo62717d(@NonNull View view) {
        this.f73636a.remove(view);
    }
}
