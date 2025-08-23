package pe0;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import be0.C6430c;
import be0.C6431d;
import be0.C6432e;
import be0.InterfaceC6428a;
import ce0.C8015g;
import ce0.EnumC8010b;
import ce0.InterfaceC8017i;
import com.bumptech.glide.load.C8792a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import fe0.InterfaceC27039b;
import fe0.InterfaceC27041d;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import ke0.C40276c;
import xe0.C82583g;
import xe0.C82588l;

/* compiled from: ByteBufferGifDecoder.java */
/* renamed from: pe0.a */
/* loaded from: classes17.dex */
public class C59956a implements InterfaceC8017i<ByteBuffer, GifDrawable> {

    /* renamed from: f */
    public static final a f238332f = new a();

    /* renamed from: g */
    public static final b f238333g = new b();

    /* renamed from: a */
    public final Context f238334a;

    /* renamed from: b */
    public final List<ImageHeaderParser> f238335b;

    /* renamed from: c */
    public final b f238336c;

    /* renamed from: d */
    public final a f238337d;

    /* renamed from: e */
    public final C59957b f238338e;

    /* compiled from: ByteBufferGifDecoder.java */
    /* renamed from: pe0.a$a */
    public static class a {
        /* renamed from: a */
        public InterfaceC6428a m187332a(InterfaceC6428a.a aVar, C6430c c6430c, ByteBuffer byteBuffer, int i14) {
            return new C6432e(aVar, c6430c, byteBuffer, i14);
        }
    }

    /* compiled from: ByteBufferGifDecoder.java */
    /* renamed from: pe0.a$b */
    public static class b {

        /* renamed from: a */
        public final Queue<C6431d> f238339a = C82588l.m260882e(0);

        /* renamed from: a */
        public synchronized C6431d m187333a(ByteBuffer byteBuffer) {
            C6431d c6431dPoll;
            try {
                c6431dPoll = this.f238339a.poll();
                if (c6431dPoll == null) {
                    c6431dPoll = new C6431d();
                }
            } catch (Throwable th4) {
                throw th4;
            }
            return c6431dPoll.m27981p(byteBuffer);
        }

        /* renamed from: b */
        public synchronized void m187334b(C6431d c6431d) {
            c6431d.m27966a();
            this.f238339a.offer(c6431d);
        }
    }

    public C59956a(Context context, List<ImageHeaderParser> list, InterfaceC27041d interfaceC27041d, InterfaceC27039b interfaceC27039b) {
        this(context, list, interfaceC27041d, interfaceC27039b, f238333g, f238332f);
    }

    /* renamed from: e */
    public static int m187328e(C6430c c6430c, int i14, int i15) {
        int iMin = Math.min(c6430c.m27962a() / i15, c6430c.m27965d() / i14);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i14 + "x" + i15 + "], actual dimens: [" + c6430c.m27965d() + "x" + c6430c.m27962a() + "]");
        }
        return iMax;
    }

    /* renamed from: c */
    public final C59959d m187329c(ByteBuffer byteBuffer, int i14, int i15, C6431d c6431d, C8015g c8015g) {
        StringBuilder sb4;
        long jM260862b = C82583g.m260862b();
        try {
            C6430c c6430cM27968c = c6431d.m27968c();
            if (c6430cM27968c.m27963b() > 0 && c6430cM27968c.m27964c() == 0) {
                Bitmap.Config config = c8015g.m33020c(C59962g.f238344a) == EnumC8010b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                InterfaceC6428a interfaceC6428aM187332a = this.f238337d.m187332a(this.f238338e, c6430cM27968c, byteBuffer, m187328e(c6430cM27968c, i14, i15));
                interfaceC6428aM187332a.mo27948a(config);
                interfaceC6428aM187332a.mo27953f();
                Bitmap bitmapMo27952e = interfaceC6428aM187332a.mo27952e();
                if (bitmapMo27952e == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb4 = new StringBuilder();
                    }
                    return null;
                }
                C59959d c59959d = new C59959d(new GifDrawable(this.f238334a, interfaceC6428aM187332a, C40276c.m121007c(), i14, i15, bitmapMo27952e));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C82583g.m260861a(jM260862b));
                }
                return c59959d;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb4 = new StringBuilder();
            sb4.append("Decoded GIF from stream in ");
            sb4.append(C82583g.m260861a(jM260862b));
            Log.v("BufferGifDecoder", sb4.toString());
            return null;
        } catch (Throwable th4) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C82583g.m260861a(jM260862b));
            }
            throw th4;
        }
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C59959d mo33024a(@NonNull ByteBuffer byteBuffer, int i14, int i15, @NonNull C8015g c8015g) {
        C6431d c6431dM187333a = this.f238336c.m187333a(byteBuffer);
        try {
            return m187329c(byteBuffer, i14, i15, c6431dM187333a, c8015g);
        } finally {
            this.f238336c.m187334b(c6431dM187333a);
        }
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull ByteBuffer byteBuffer, @NonNull C8015g c8015g) throws IOException {
        return !((Boolean) c8015g.m33020c(C59962g.f238345b)).booleanValue() && C8792a.m35249g(this.f238335b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    public C59956a(Context context, List<ImageHeaderParser> list, InterfaceC27041d interfaceC27041d, InterfaceC27039b interfaceC27039b, b bVar, a aVar) {
        this.f238334a = context.getApplicationContext();
        this.f238335b = list;
        this.f238337d = aVar;
        this.f238338e = new C59957b(interfaceC27041d, interfaceC27039b);
        this.f238336c = bVar;
    }
}
