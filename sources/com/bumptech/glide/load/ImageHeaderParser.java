package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import fe0.InterfaceC27039b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes17.dex */
public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        ANIMATED_AVIF(true),
        UNKNOWN(false);


        /* renamed from: d */
        public final boolean f44061d;

        ImageType(boolean z14) {
            this.f44061d = z14;
        }

        public boolean hasAlpha() {
            return this.f44061d;
        }

        public boolean isWebp() {
            int i14 = C8791a.f44062a[ordinal()];
            return i14 == 1 || i14 == 2 || i14 == 3;
        }
    }

    /* renamed from: com.bumptech.glide.load.ImageHeaderParser$a */
    public static /* synthetic */ class C8791a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f44062a;

        static {
            int[] iArr = new int[ImageType.values().length];
            f44062a = iArr;
            try {
                iArr[ImageType.WEBP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44062a[ImageType.WEBP_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44062a[ImageType.ANIMATED_WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    int mo35239a(@NonNull InputStream inputStream, @NonNull InterfaceC27039b interfaceC27039b) throws IOException;

    /* renamed from: b */
    int mo35240b(@NonNull ByteBuffer byteBuffer, @NonNull InterfaceC27039b interfaceC27039b) throws IOException;

    @NonNull
    /* renamed from: c */
    ImageType mo35241c(@NonNull InputStream inputStream) throws IOException;

    @NonNull
    /* renamed from: d */
    ImageType mo35242d(@NonNull ByteBuffer byteBuffer) throws IOException;
}
