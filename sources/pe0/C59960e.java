package pe0;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import ce0.InterfaceC8019k;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import ee0.InterfaceC24630u;
import java.security.MessageDigest;
import le0.C43688e;
import xe0.C82587k;

/* compiled from: GifDrawableTransformation.java */
/* renamed from: pe0.e */
/* loaded from: classes17.dex */
public class C59960e implements InterfaceC8019k<GifDrawable> {

    /* renamed from: b */
    public final InterfaceC8019k<Bitmap> f238342b;

    public C59960e(InterfaceC8019k<Bitmap> interfaceC8019k) {
        this.f238342b = (InterfaceC8019k) C82587k.m260876d(interfaceC8019k);
    }

    @Override // ce0.InterfaceC8013e
    /* renamed from: a */
    public void mo33010a(@NonNull MessageDigest messageDigest) {
        this.f238342b.mo33010a(messageDigest);
    }

    @Override // ce0.InterfaceC8019k
    @NonNull
    /* renamed from: b */
    public InterfaceC24630u<GifDrawable> mo33027b(@NonNull Context context, @NonNull InterfaceC24630u<GifDrawable> interfaceC24630u, int i14, int i15) {
        GifDrawable gifDrawable = interfaceC24630u.get();
        InterfaceC24630u<Bitmap> c43688e = new C43688e(gifDrawable.m35333e(), ComponentCallbacks2C8780b.m35156c(context).m35166f());
        InterfaceC24630u<Bitmap> interfaceC24630uMo33027b = this.f238342b.mo33027b(context, c43688e, i14, i15);
        if (!c43688e.equals(interfaceC24630uMo33027b)) {
            c43688e.mo72830a();
        }
        gifDrawable.m35341m(this.f238342b, interfaceC24630uMo33027b.get());
        return interfaceC24630u;
    }

    @Override // ce0.InterfaceC8013e
    public boolean equals(Object obj) {
        if (obj instanceof C59960e) {
            return this.f238342b.equals(((C59960e) obj).f238342b);
        }
        return false;
    }

    @Override // ce0.InterfaceC8013e
    public int hashCode() {
        return this.f238342b.hashCode();
    }
}
