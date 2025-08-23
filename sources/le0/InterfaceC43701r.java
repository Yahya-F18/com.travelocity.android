package le0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C8792a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C8804k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import fe0.InterfaceC27039b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import xe0.C82577a;
import xe0.C82587k;

/* compiled from: ImageReader.java */
/* renamed from: le0.r */
/* loaded from: classes17.dex */
public interface InterfaceC43701r {

    /* compiled from: ImageReader.java */
    /* renamed from: le0.r$b */
    public static final class b implements InterfaceC43701r {

        /* renamed from: a */
        public final C8804k f174968a;

        /* renamed from: b */
        public final InterfaceC27039b f174969b;

        /* renamed from: c */
        public final List<ImageHeaderParser> f174970c;

        public b(InputStream inputStream, List<ImageHeaderParser> list, InterfaceC27039b interfaceC27039b) {
            this.f174969b = (InterfaceC27039b) C82587k.m260876d(interfaceC27039b);
            this.f174970c = (List) C82587k.m260876d(list);
            this.f174968a = new C8804k(inputStream, interfaceC27039b);
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: a */
        public void mo137197a() {
            this.f174968a.m35285b();
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: b */
        public int mo137198b() throws IOException {
            return C8792a.m35244b(this.f174970c, this.f174968a.mo35254a(), this.f174969b);
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: c */
        public Bitmap mo137199c(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f174968a.mo35254a(), null, options);
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo137200d() throws IOException {
            return C8792a.m35248f(this.f174970c, this.f174968a.mo35254a(), this.f174969b);
        }
    }

    /* renamed from: a */
    void mo137197a();

    /* renamed from: b */
    int mo137198b() throws IOException;

    /* renamed from: c */
    Bitmap mo137199c(BitmapFactory.Options options) throws IOException;

    /* renamed from: d */
    ImageHeaderParser.ImageType mo137200d() throws IOException;

    /* compiled from: ImageReader.java */
    /* renamed from: le0.r$a */
    public static final class a implements InterfaceC43701r {

        /* renamed from: a */
        public final ByteBuffer f174965a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f174966b;

        /* renamed from: c */
        public final InterfaceC27039b f174967c;

        public a(ByteBuffer byteBuffer, List<ImageHeaderParser> list, InterfaceC27039b interfaceC27039b) {
            this.f174965a = byteBuffer;
            this.f174966b = list;
            this.f174967c = interfaceC27039b;
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: b */
        public int mo137198b() throws IOException {
            return C8792a.m35245c(this.f174966b, C82577a.m260849d(this.f174965a), this.f174967c);
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: c */
        public Bitmap mo137199c(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(m137201e(), null, options);
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo137200d() throws IOException {
            return C8792a.m35249g(this.f174966b, C82577a.m260849d(this.f174965a));
        }

        /* renamed from: e */
        public final InputStream m137201e() {
            return C82577a.m260852g(C82577a.m260849d(this.f174965a));
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: a */
        public void mo137197a() {
        }
    }

    /* compiled from: ImageReader.java */
    /* renamed from: le0.r$c */
    public static final class c implements InterfaceC43701r {

        /* renamed from: a */
        public final InterfaceC27039b f174971a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f174972b;

        /* renamed from: c */
        public final ParcelFileDescriptorRewinder f174973c;

        public c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, InterfaceC27039b interfaceC27039b) {
            this.f174971a = (InterfaceC27039b) C82587k.m260876d(interfaceC27039b);
            this.f174972b = (List) C82587k.m260876d(list);
            this.f174973c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: b */
        public int mo137198b() throws IOException {
            return C8792a.m35243a(this.f174972b, this.f174973c, this.f174971a);
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: c */
        public Bitmap mo137199c(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f174973c.mo35254a().getFileDescriptor(), null, options);
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo137200d() throws IOException {
            return C8792a.m35247e(this.f174972b, this.f174973c, this.f174971a);
        }

        @Override // le0.InterfaceC43701r
        /* renamed from: a */
        public void mo137197a() {
        }
    }
}
