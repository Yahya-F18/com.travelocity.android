package le0;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import fe0.InterfaceC27039b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p439n4.C53672a;
import xe0.C82577a;

/* compiled from: ExifInterfaceImageHeaderParser.java */
/* renamed from: le0.o */
/* loaded from: classes17.dex */
public final class C43698o implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public int mo35239a(@NonNull InputStream inputStream, @NonNull InterfaceC27039b interfaceC27039b) throws IOException {
        int iM168306c = new C53672a(inputStream).m168306c("Orientation", 1);
        if (iM168306c == 0) {
            return -1;
        }
        return iM168306c;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public int mo35240b(@NonNull ByteBuffer byteBuffer, @NonNull InterfaceC27039b interfaceC27039b) throws IOException {
        return mo35239a(C82577a.m260852g(byteBuffer), interfaceC27039b);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: c */
    public ImageHeaderParser.ImageType mo35241c(@NonNull InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: d */
    public ImageHeaderParser.ImageType mo35242d(@NonNull ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
