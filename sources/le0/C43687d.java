package le0;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import fe0.C27042e;
import fe0.InterfaceC27041d;
import java.io.IOException;
import ke0.C40274a;

/* compiled from: BitmapImageDecoderResourceDecoder.java */
/* renamed from: le0.d */
/* loaded from: classes17.dex */
public final class C43687d implements InterfaceC8017i<ImageDecoder.Source, Bitmap> {

    /* renamed from: a */
    public final InterfaceC27041d f174917a = new C27042e();

    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<Bitmap> mo33024a(@NonNull ImageDecoder.Source source, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new C40274a(i14, i15, c8015g));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i14 + "x" + i15 + "]");
        }
        return new C43688e(bitmapDecodeBitmap, this.f174917a);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull ImageDecoder.Source source, @NonNull C8015g c8015g) throws IOException {
        return true;
    }
}
