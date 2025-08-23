package ne0;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import ee0.InterfaceC24630u;

/* compiled from: NonOwnedDrawableResource.java */
/* renamed from: ne0.d */
/* loaded from: classes17.dex */
public final class C54984d extends AbstractC54983c<Drawable> {
    public C54984d(Drawable drawable) {
        super(drawable);
    }

    /* renamed from: d */
    public static InterfaceC24630u<Drawable> m171139d(Drawable drawable) {
        if (drawable != null) {
            return new C54984d(drawable);
        }
        return null;
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: b */
    public Class<Drawable> mo72831b() {
        return this.f217523d.getClass();
    }

    @Override // ee0.InterfaceC24630u
    public int getSize() {
        return Math.max(1, this.f217523d.getIntrinsicWidth() * this.f217523d.getIntrinsicHeight() * 4);
    }

    @Override // ee0.InterfaceC24630u
    /* renamed from: a */
    public void mo72830a() {
    }
}
