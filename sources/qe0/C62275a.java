package qe0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ee0.InterfaceC24630u;
import java.io.ByteArrayOutputStream;
import me0.C52080b;

/* compiled from: BitmapBytesTranscoder.java */
/* renamed from: qe0.a */
/* loaded from: classes17.dex */
public class C62275a implements InterfaceC62279e<Bitmap, byte[]> {

    /* renamed from: a */
    public final Bitmap.CompressFormat f247957a;

    /* renamed from: b */
    public final int f247958b;

    public C62275a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // qe0.InterfaceC62279e
    /* renamed from: a */
    public InterfaceC24630u<byte[]> mo168283a(@NonNull InterfaceC24630u<Bitmap> interfaceC24630u, @NonNull C8015g c8015g) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        interfaceC24630u.get().compress(this.f247957a, this.f247958b, byteArrayOutputStream);
        interfaceC24630u.mo72830a();
        return new C52080b(byteArrayOutputStream.toByteArray());
    }

    public C62275a(@NonNull Bitmap.CompressFormat compressFormat, int i14) {
        this.f247957a = compressFormat;
        this.f247958b = i14;
    }
}
