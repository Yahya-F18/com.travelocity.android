package le0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import ee0.InterfaceC24626q;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27041d;
import xe0.C82587k;
import xe0.C82588l;

/* compiled from: BitmapResource.java */
/* renamed from: le0.e */
/* loaded from: classes17.dex */
public class C43688e implements InterfaceC24630u<Bitmap>, InterfaceC24626q {

    /* renamed from: d */
    public final Bitmap f174918d;

    /* renamed from: e */
    public final InterfaceC27041d f174919e;

    public C43688e(@NonNull Bitmap bitmap, @NonNull InterfaceC27041d interfaceC27041d) {
        this.f174918d = (Bitmap) C82587k.m260877e(bitmap, "Bitmap must not be null");
        this.f174919e = (InterfaceC27041d) C82587k.m260877e(interfaceC27041d, "BitmapPool must not be null");
    }

    /* renamed from: d */
    public static C43688e m137147d(Bitmap bitmap, @NonNull InterfaceC27041d interfaceC27041d) {
        if (bitmap == null) {
            return null;
        }
        return new C43688e(bitmap, interfaceC27041d);
    }

    @Override // ee0.InterfaceC24630u
    /* renamed from: a */
    public void mo72830a() {
        this.f174919e.mo80243c(this.f174918d);
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: b */
    public Class<Bitmap> mo72831b() {
        return Bitmap.class;
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f174918d;
    }

    @Override // ee0.InterfaceC24630u
    public int getSize() {
        return C82588l.m260884g(this.f174918d);
    }

    @Override // ee0.InterfaceC24626q
    public void initialize() {
        this.f174918d.prepareToDraw();
    }
}
