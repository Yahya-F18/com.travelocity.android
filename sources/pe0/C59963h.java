package pe0;

import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import com.bumptech.glide.load.C8792a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27039b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import okhttp3.internal.http2.Http2;

/* compiled from: StreamGifDecoder.java */
/* renamed from: pe0.h */
/* loaded from: classes17.dex */
public class C59963h implements InterfaceC8017i<InputStream, GifDrawable> {

    /* renamed from: a */
    public final List<ImageHeaderParser> f238346a;

    /* renamed from: b */
    public final InterfaceC8017i<ByteBuffer, GifDrawable> f238347b;

    /* renamed from: c */
    public final InterfaceC27039b f238348c;

    public C59963h(List<ImageHeaderParser> list, InterfaceC8017i<ByteBuffer, GifDrawable> interfaceC8017i, InterfaceC27039b interfaceC27039b) {
        this.f238346a = list;
        this.f238347b = interfaceC8017i;
        this.f238348c = interfaceC27039b;
    }

    /* renamed from: e */
    public static byte[] m187338e(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Http2.INITIAL_MAX_FRAME_SIZE);
        try {
            byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
            while (true) {
                int i14 = inputStream.read(bArr);
                if (i14 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i14);
            }
        } catch (IOException e14) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e14);
            return null;
        }
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<GifDrawable> mo33024a(@NonNull InputStream inputStream, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
        byte[] bArrM187338e = m187338e(inputStream);
        if (bArrM187338e == null) {
            return null;
        }
        return this.f238347b.mo33024a(ByteBuffer.wrap(bArrM187338e), i14, i15, c8015g);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull InputStream inputStream, @NonNull C8015g c8015g) throws IOException {
        return !((Boolean) c8015g.m33020c(C59962g.f238345b)).booleanValue() && C8792a.m35248f(this.f238346a, inputStream, this.f238348c) == ImageHeaderParser.ImageType.GIF;
    }
}
