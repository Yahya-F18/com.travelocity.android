package le0;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import ee0.InterfaceC24626q;
import ee0.InterfaceC24630u;
import xe0.C82587k;

/* compiled from: LazyBitmapDrawableResource.java */
/* renamed from: le0.t */
/* loaded from: classes17.dex */
public final class C43703t implements InterfaceC24630u<BitmapDrawable>, InterfaceC24626q {

    /* renamed from: d */
    public final Resources f174975d;

    /* renamed from: e */
    public final InterfaceC24630u<Bitmap> f174976e;

    public C43703t(@NonNull Resources resources, @NonNull InterfaceC24630u<Bitmap> interfaceC24630u) {
        this.f174975d = (Resources) C82587k.m260876d(resources);
        this.f174976e = (InterfaceC24630u) C82587k.m260876d(interfaceC24630u);
    }

    /* renamed from: d */
    public static InterfaceC24630u<BitmapDrawable> m137204d(@NonNull Resources resources, InterfaceC24630u<Bitmap> interfaceC24630u) {
        if (interfaceC24630u == null) {
            return null;
        }
        return new C43703t(resources, interfaceC24630u);
    }

    @Override // ee0.InterfaceC24630u
    /* renamed from: a */
    public void mo72830a() {
        this.f174976e.mo72830a();
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: b */
    public Class<BitmapDrawable> mo72831b() {
        return BitmapDrawable.class;
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f174975d, this.f174976e.get());
    }

    @Override // ee0.InterfaceC24630u
    public int getSize() {
        return this.f174976e.getSize();
    }

    @Override // ee0.InterfaceC24626q
    public void initialize() {
        InterfaceC24630u<Bitmap> interfaceC24630u = this.f174976e;
        if (interfaceC24630u instanceof InterfaceC24626q) {
            ((InterfaceC24626q) interfaceC24630u).initialize();
        }
    }
}
