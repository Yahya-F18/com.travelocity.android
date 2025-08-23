package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import fe0.InterfaceC27039b;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import le0.C43705v;
import xe0.C82577a;

/* compiled from: ImageHeaderParserUtils.java */
/* renamed from: com.bumptech.glide.load.a */
/* loaded from: classes17.dex */
public final class C8792a {

    /* compiled from: ImageHeaderParserUtils.java */
    /* renamed from: com.bumptech.glide.load.a$a */
    public class a implements h {

        /* renamed from: a */
        public final /* synthetic */ InputStream f44063a;

        public a(InputStream inputStream) {
            this.f44063a = inputStream;
        }

        @Override // com.bumptech.glide.load.C8792a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo35251a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo35241c(this.f44063a);
            } finally {
                this.f44063a.reset();
            }
        }
    }

    /* compiled from: ImageHeaderParserUtils.java */
    /* renamed from: com.bumptech.glide.load.a$b */
    public class b implements h {

        /* renamed from: a */
        public final /* synthetic */ ByteBuffer f44064a;

        public b(ByteBuffer byteBuffer) {
            this.f44064a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.C8792a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo35251a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo35242d(this.f44064a);
            } finally {
                C82577a.m260849d(this.f44064a);
            }
        }
    }

    /* compiled from: ImageHeaderParserUtils.java */
    /* renamed from: com.bumptech.glide.load.a$c */
    public class c implements h {

        /* renamed from: a */
        public final /* synthetic */ ParcelFileDescriptorRewinder f44065a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC27039b f44066b;

        public c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC27039b interfaceC27039b) {
            this.f44065a = parcelFileDescriptorRewinder;
            this.f44066b = interfaceC27039b;
        }

        @Override // com.bumptech.glide.load.C8792a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo35251a(ImageHeaderParser imageHeaderParser) throws Throwable {
            C43705v c43705v = null;
            try {
                C43705v c43705v2 = new C43705v(new FileInputStream(this.f44065a.mo35254a().getFileDescriptor()), this.f44066b);
                try {
                    ImageHeaderParser.ImageType imageTypeMo35241c = imageHeaderParser.mo35241c(c43705v2);
                    c43705v2.release();
                    this.f44065a.mo35254a();
                    return imageTypeMo35241c;
                } catch (Throwable th4) {
                    th = th4;
                    c43705v = c43705v2;
                    if (c43705v != null) {
                        c43705v.release();
                    }
                    this.f44065a.mo35254a();
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* compiled from: ImageHeaderParserUtils.java */
    /* renamed from: com.bumptech.glide.load.a$d */
    public class d implements g {

        /* renamed from: a */
        public final /* synthetic */ ByteBuffer f44067a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC27039b f44068b;

        public d(ByteBuffer byteBuffer, InterfaceC27039b interfaceC27039b) {
            this.f44067a = byteBuffer;
            this.f44068b = interfaceC27039b;
        }

        @Override // com.bumptech.glide.load.C8792a.g
        /* renamed from: a */
        public int mo35252a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo35240b(this.f44067a, this.f44068b);
            } finally {
                C82577a.m260849d(this.f44067a);
            }
        }
    }

    /* compiled from: ImageHeaderParserUtils.java */
    /* renamed from: com.bumptech.glide.load.a$e */
    public class e implements g {

        /* renamed from: a */
        public final /* synthetic */ InputStream f44069a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC27039b f44070b;

        public e(InputStream inputStream, InterfaceC27039b interfaceC27039b) {
            this.f44069a = inputStream;
            this.f44070b = interfaceC27039b;
        }

        @Override // com.bumptech.glide.load.C8792a.g
        /* renamed from: a */
        public int mo35252a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo35239a(this.f44069a, this.f44070b);
            } finally {
                this.f44069a.reset();
            }
        }
    }

    /* compiled from: ImageHeaderParserUtils.java */
    /* renamed from: com.bumptech.glide.load.a$f */
    public class f implements g {

        /* renamed from: a */
        public final /* synthetic */ ParcelFileDescriptorRewinder f44071a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC27039b f44072b;

        public f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC27039b interfaceC27039b) {
            this.f44071a = parcelFileDescriptorRewinder;
            this.f44072b = interfaceC27039b;
        }

        @Override // com.bumptech.glide.load.C8792a.g
        /* renamed from: a */
        public int mo35252a(ImageHeaderParser imageHeaderParser) throws Throwable {
            C43705v c43705v = null;
            try {
                C43705v c43705v2 = new C43705v(new FileInputStream(this.f44071a.mo35254a().getFileDescriptor()), this.f44072b);
                try {
                    int iMo35239a = imageHeaderParser.mo35239a(c43705v2, this.f44072b);
                    c43705v2.release();
                    this.f44071a.mo35254a();
                    return iMo35239a;
                } catch (Throwable th4) {
                    th = th4;
                    c43705v = c43705v2;
                    if (c43705v != null) {
                        c43705v.release();
                    }
                    this.f44071a.mo35254a();
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* compiled from: ImageHeaderParserUtils.java */
    /* renamed from: com.bumptech.glide.load.a$g */
    public interface g {
        /* renamed from: a */
        int mo35252a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* compiled from: ImageHeaderParserUtils.java */
    /* renamed from: com.bumptech.glide.load.a$h */
    public interface h {
        /* renamed from: a */
        ImageHeaderParser.ImageType mo35251a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* renamed from: a */
    public static int m35243a(@NonNull List<ImageHeaderParser> list, @NonNull ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @NonNull InterfaceC27039b interfaceC27039b) throws IOException {
        return m35246d(list, new f(parcelFileDescriptorRewinder, interfaceC27039b));
    }

    /* renamed from: b */
    public static int m35244b(@NonNull List<ImageHeaderParser> list, InputStream inputStream, @NonNull InterfaceC27039b interfaceC27039b) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C43705v(inputStream, interfaceC27039b);
        }
        inputStream.mark(5242880);
        return m35246d(list, new e(inputStream, interfaceC27039b));
    }

    /* renamed from: c */
    public static int m35245c(@NonNull List<ImageHeaderParser> list, ByteBuffer byteBuffer, @NonNull InterfaceC27039b interfaceC27039b) throws IOException {
        if (byteBuffer == null) {
            return -1;
        }
        return m35246d(list, new d(byteBuffer, interfaceC27039b));
    }

    /* renamed from: d */
    public static int m35246d(@NonNull List<ImageHeaderParser> list, g gVar) throws IOException {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            int iMo35252a = gVar.mo35252a(list.get(i14));
            if (iMo35252a != -1) {
                return iMo35252a;
            }
        }
        return -1;
    }

    @NonNull
    /* renamed from: e */
    public static ImageHeaderParser.ImageType m35247e(@NonNull List<ImageHeaderParser> list, @NonNull ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @NonNull InterfaceC27039b interfaceC27039b) throws IOException {
        return m35250h(list, new c(parcelFileDescriptorRewinder, interfaceC27039b));
    }

    @NonNull
    /* renamed from: f */
    public static ImageHeaderParser.ImageType m35248f(@NonNull List<ImageHeaderParser> list, InputStream inputStream, @NonNull InterfaceC27039b interfaceC27039b) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C43705v(inputStream, interfaceC27039b);
        }
        inputStream.mark(5242880);
        return m35250h(list, new a(inputStream));
    }

    @NonNull
    /* renamed from: g */
    public static ImageHeaderParser.ImageType m35249g(@NonNull List<ImageHeaderParser> list, ByteBuffer byteBuffer) throws IOException {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m35250h(list, new b(byteBuffer));
    }

    @NonNull
    /* renamed from: h */
    public static ImageHeaderParser.ImageType m35250h(@NonNull List<ImageHeaderParser> list, h hVar) throws IOException {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            ImageHeaderParser.ImageType imageTypeMo35251a = hVar.mo35251a(list.get(i14));
            if (imageTypeMo35251a != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeMo35251a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
