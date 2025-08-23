package p172d8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;

/* compiled from: ViewOverlayApi18.java */
/* renamed from: d8.n */
/* loaded from: classes12.dex */
public class C21347n implements InterfaceC21348o {

    /* renamed from: a */
    public final ViewOverlay f73637a;

    public C21347n(@NonNull View view) {
        this.f73637a = view.getOverlay();
    }

    @Override // p172d8.InterfaceC21348o
    /* renamed from: a */
    public void mo62714a(@NonNull Drawable drawable) {
        this.f73637a.remove(drawable);
    }

    @Override // p172d8.InterfaceC21348o
    /* renamed from: b */
    public void mo62715b(@NonNull Drawable drawable) {
        this.f73637a.add(drawable);
    }
}
