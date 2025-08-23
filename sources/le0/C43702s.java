package le0;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import java.io.IOException;
import java.io.InputStream;
import xe0.C82577a;

/* compiled from: InputStreamBitmapImageDecoderResourceDecoder.java */
/* renamed from: le0.s */
/* loaded from: classes17.dex */
public final class C43702s implements InterfaceC8017i<InputStream, Bitmap> {

    /* renamed from: a */
    public final C43687d f174974a = new C43687d();

    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<Bitmap> mo33024a(@NonNull InputStream inputStream, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
        return this.f174974a.mo33024a(ImageDecoder.createSource(C82577a.m260847b(inputStream)), i14, i15, c8015g);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull InputStream inputStream, @NonNull C8015g c8015g) throws IOException {
        return true;
    }
}
