package ne0;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import com.bumptech.glide.load.C8792a;
import com.bumptech.glide.load.ImageHeaderParser;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27039b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import ke0.C40274a;
import xe0.C82577a;
import xe0.C82588l;

/* compiled from: AnimatedImageDecoder.java */
/* renamed from: ne0.a */
/* loaded from: classes17.dex */
public final class C54981a {

    /* renamed from: a */
    public final List<ImageHeaderParser> f217517a;

    /* renamed from: b */
    public final InterfaceC27039b f217518b;

    /* compiled from: AnimatedImageDecoder.java */
    /* renamed from: ne0.a$a */
    public static final class a implements InterfaceC24630u<Drawable> {

        /* renamed from: d */
        public final AnimatedImageDrawable f217519d;

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.f217519d = animatedImageDrawable;
        }

        @Override // ee0.InterfaceC24630u
        /* renamed from: a */
        public void mo72830a() {
            this.f217519d.stop();
            this.f217519d.clearAnimationCallbacks();
        }

        @Override // ee0.InterfaceC24630u
        @NonNull
        /* renamed from: b */
        public Class<Drawable> mo72831b() {
            return Drawable.class;
        }

        @Override // ee0.InterfaceC24630u
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f217519d;
        }

        @Override // ee0.InterfaceC24630u
        public int getSize() {
            return this.f217519d.getIntrinsicWidth() * this.f217519d.getIntrinsicHeight() * C82588l.m260885h(Bitmap.Config.ARGB_8888) * 2;
        }
    }

    /* compiled from: AnimatedImageDecoder.java */
    /* renamed from: ne0.a$b */
    public static final class b implements InterfaceC8017i<ByteBuffer, Drawable> {

        /* renamed from: a */
        public final C54981a f217520a;

        public b(C54981a c54981a) {
            this.f217520a = c54981a;
        }

        @Override // ce0.InterfaceC8017i
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC24630u<Drawable> mo33024a(@NonNull ByteBuffer byteBuffer, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
            return this.f217520a.m171124b(ImageDecoder.createSource(byteBuffer), i14, i15, c8015g);
        }

        @Override // ce0.InterfaceC8017i
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo33025b(@NonNull ByteBuffer byteBuffer, @NonNull C8015g c8015g) throws IOException {
            return this.f217520a.m171126d(byteBuffer);
        }
    }

    /* compiled from: AnimatedImageDecoder.java */
    /* renamed from: ne0.a$c */
    public static final class c implements InterfaceC8017i<InputStream, Drawable> {

        /* renamed from: a */
        public final C54981a f217521a;

        public c(C54981a c54981a) {
            this.f217521a = c54981a;
        }

        @Override // ce0.InterfaceC8017i
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC24630u<Drawable> mo33024a(@NonNull InputStream inputStream, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
            return this.f217521a.m171124b(ImageDecoder.createSource(C82577a.m260847b(inputStream)), i14, i15, c8015g);
        }

        @Override // ce0.InterfaceC8017i
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo33025b(@NonNull InputStream inputStream, @NonNull C8015g c8015g) throws IOException {
            return this.f217521a.m171125c(inputStream);
        }
    }

    public C54981a(List<ImageHeaderParser> list, InterfaceC27039b interfaceC27039b) {
        this.f217517a = list;
        this.f217518b = interfaceC27039b;
    }

    /* renamed from: a */
    public static InterfaceC8017i<ByteBuffer, Drawable> m171122a(List<ImageHeaderParser> list, InterfaceC27039b interfaceC27039b) {
        return new b(new C54981a(list, interfaceC27039b));
    }

    /* renamed from: f */
    public static InterfaceC8017i<InputStream, Drawable> m171123f(List<ImageHeaderParser> list, InterfaceC27039b interfaceC27039b) {
        return new c(new C54981a(list, interfaceC27039b));
    }

    /* renamed from: b */
    public InterfaceC24630u<Drawable> m171124b(@NonNull ImageDecoder.Source source, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new C40274a(i14, i15, c8015g));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new a((AnimatedImageDrawable) drawableDecodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    /* renamed from: c */
    public boolean m171125c(InputStream inputStream) throws IOException {
        return m171127e(C8792a.m35248f(this.f217517a, inputStream, this.f217518b));
    }

    /* renamed from: d */
    public boolean m171126d(ByteBuffer byteBuffer) throws IOException {
        return m171127e(C8792a.m35249g(this.f217517a, byteBuffer));
    }

    /* renamed from: e */
    public final boolean m171127e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }
}
