package le0;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferBitmapImageDecoderResourceDecoder.java */
/* renamed from: le0.h */
/* loaded from: classes17.dex */
public final class C43691h implements InterfaceC8017i<ByteBuffer, Bitmap> {

    /* renamed from: a */
    public final C43687d f174921a = new C43687d();

    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<Bitmap> mo33024a(@NonNull ByteBuffer byteBuffer, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
        return this.f174921a.mo33024a(ImageDecoder.createSource(byteBuffer), i14, i15, c8015g);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull ByteBuffer byteBuffer, @NonNull C8015g c8015g) throws IOException {
        return true;
    }
}
