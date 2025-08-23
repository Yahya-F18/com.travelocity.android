package qe0;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import ce0.C8015g;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27041d;
import le0.C43688e;

/* compiled from: DrawableBytesTranscoder.java */
/* renamed from: qe0.c */
/* loaded from: classes17.dex */
public final class C62277c implements InterfaceC62279e<Drawable, byte[]> {

    /* renamed from: a */
    public final InterfaceC27041d f247960a;

    /* renamed from: b */
    public final InterfaceC62279e<Bitmap, byte[]> f247961b;

    /* renamed from: c */
    public final InterfaceC62279e<GifDrawable, byte[]> f247962c;

    public C62277c(@NonNull InterfaceC27041d interfaceC27041d, @NonNull InterfaceC62279e<Bitmap, byte[]> interfaceC62279e, @NonNull InterfaceC62279e<GifDrawable, byte[]> interfaceC62279e2) {
        this.f247960a = interfaceC27041d;
        this.f247961b = interfaceC62279e;
        this.f247962c = interfaceC62279e2;
    }

    @Override // qe0.InterfaceC62279e
    /* renamed from: a */
    public InterfaceC24630u<byte[]> mo168283a(@NonNull InterfaceC24630u<Drawable> interfaceC24630u, @NonNull C8015g c8015g) {
        Drawable drawable = interfaceC24630u.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f247961b.mo168283a(C43688e.m137147d(((BitmapDrawable) drawable).getBitmap(), this.f247960a), c8015g);
        }
        if (drawable instanceof GifDrawable) {
            return this.f247962c.mo168283a(m194026b(interfaceC24630u), c8015g);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: b */
    public static InterfaceC24630u<GifDrawable> m194026b(@NonNull InterfaceC24630u<Drawable> interfaceC24630u) {
        return interfaceC24630u;
    }
}
