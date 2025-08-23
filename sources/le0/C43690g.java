package le0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferBitmapDecoder.java */
/* renamed from: le0.g */
/* loaded from: classes17.dex */
public class C43690g implements InterfaceC8017i<ByteBuffer, Bitmap> {

    /* renamed from: a */
    public final C43695l f174920a;

    public C43690g(C43695l c43695l) {
        this.f174920a = c43695l;
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<Bitmap> mo33024a(@NonNull ByteBuffer byteBuffer, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
        return this.f174920a.m137175f(byteBuffer, i14, i15, c8015g);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull ByteBuffer byteBuffer, @NonNull C8015g c8015g) {
        return this.f174920a.m137180q(byteBuffer);
    }
}
