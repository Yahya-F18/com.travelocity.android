package le0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27039b;
import fe0.InterfaceC27041d;
import java.io.IOException;
import java.io.InputStream;
import le0.C43695l;
import xe0.C82580d;
import xe0.C82585i;

/* compiled from: StreamBitmapDecoder.java */
/* renamed from: le0.x */
/* loaded from: classes17.dex */
public class C43707x implements InterfaceC8017i<InputStream, Bitmap> {

    /* renamed from: a */
    public final C43695l f174986a;

    /* renamed from: b */
    public final InterfaceC27039b f174987b;

    /* compiled from: StreamBitmapDecoder.java */
    /* renamed from: le0.x$a */
    public static class a implements C43695l.b {

        /* renamed from: a */
        public final C43705v f174988a;

        /* renamed from: b */
        public final C82580d f174989b;

        public a(C43705v c43705v, C82580d c82580d) {
            this.f174988a = c43705v;
            this.f174989b = c82580d;
        }

        @Override // le0.C43695l.b
        /* renamed from: a */
        public void mo137182a() {
            this.f174988a.m137211b();
        }

        @Override // le0.C43695l.b
        /* renamed from: b */
        public void mo137183b(InterfaceC27041d interfaceC27041d, Bitmap bitmap) throws IOException {
            IOException iOExceptionM260856a = this.f174989b.m260856a();
            if (iOExceptionM260856a != null) {
                if (bitmap == null) {
                    throw iOExceptionM260856a;
                }
                interfaceC27041d.mo80243c(bitmap);
                throw iOExceptionM260856a;
            }
        }
    }

    public C43707x(C43695l c43695l, InterfaceC27039b interfaceC27039b) {
        this.f174986a = c43695l;
        this.f174987b = interfaceC27039b;
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<Bitmap> mo33024a(@NonNull InputStream inputStream, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
        boolean z14;
        C43705v c43705v;
        if (inputStream instanceof C43705v) {
            c43705v = (C43705v) inputStream;
            z14 = false;
        } else {
            z14 = true;
            c43705v = new C43705v(inputStream, this.f174987b);
        }
        C82580d c82580dM260855b = C82580d.m260855b(c43705v);
        try {
            InterfaceC24630u<Bitmap> interfaceC24630uM137174e = this.f174986a.m137174e(new C82585i(c82580dM260855b), i14, i15, c8015g, new a(c43705v, c82580dM260855b));
            c82580dM260855b.release();
            if (z14) {
                c43705v.release();
            }
            return interfaceC24630uM137174e;
        } finally {
        }
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull InputStream inputStream, @NonNull C8015g c8015g) {
        return this.f174986a.m137179p(inputStream);
    }
}
