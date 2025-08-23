package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import be0.InterfaceC6428a;
import ce0.InterfaceC8017i;
import com.bumptech.glide.C8781c;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C8804k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import fe0.InterfaceC27039b;
import fe0.InterfaceC27041d;
import ie0.C34149a;
import ie0.C34150b;
import ie0.C34151c;
import ie0.C34152d;
import ie0.C34153e;
import ie0.C34154f;
import ie0.C34155g;
import ie0.C34159k;
import ie0.C34167s;
import ie0.C34168t;
import ie0.C34169u;
import ie0.C34170v;
import ie0.C34171w;
import ie0.C34172x;
import ie0.C34173y;
import ie0.InterfaceC34163o;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;
import je0.C36555a;
import je0.C36556b;
import je0.C36557c;
import je0.C36558d;
import je0.C36559e;
import le0.C43683a;
import le0.C43684a0;
import le0.C43685b;
import le0.C43686c;
import le0.C43690g;
import le0.C43691h;
import le0.C43695l;
import le0.C43698o;
import le0.C43702s;
import le0.C43704u;
import le0.C43706w;
import le0.C43707x;
import le0.C43709z;
import me0.C52079a;
import ne0.C54981a;
import ne0.C54985e;
import ne0.C54986f;
import oe0.C57390a;
import p057c8.C7614a;
import pe0.C59956a;
import pe0.C59958c;
import pe0.C59961f;
import pe0.C59963h;
import qe0.C62275a;
import qe0.C62276b;
import qe0.C62277c;
import qe0.C62278d;
import re0.AbstractC65304a;
import re0.InterfaceC65305b;
import xe0.C82582f;

/* compiled from: RegistryFactory.java */
/* renamed from: com.bumptech.glide.h */
/* loaded from: classes17.dex */
public final class C8787h {

    /* compiled from: RegistryFactory.java */
    /* renamed from: com.bumptech.glide.h$a */
    public class a implements C82582f.b<Registry> {

        /* renamed from: a */
        public boolean f44021a;

        /* renamed from: b */
        public final /* synthetic */ ComponentCallbacks2C8780b f44022b;

        /* renamed from: c */
        public final /* synthetic */ List f44023c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC65304a f44024d;

        public a(ComponentCallbacks2C8780b componentCallbacks2C8780b, List list, AbstractC65304a abstractC65304a) {
            this.f44022b = componentCallbacks2C8780b;
            this.f44023c = list;
            this.f44024d = abstractC65304a;
        }

        @Override // xe0.C82582f.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.f44021a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            C7614a.m31701a("Glide registry");
            this.f44021a = true;
            try {
                return C8787h.m35190a(this.f44022b, this.f44023c, this.f44024d);
            } finally {
                this.f44021a = false;
                C7614a.m31702b();
            }
        }
    }

    /* renamed from: a */
    public static Registry m35190a(ComponentCallbacks2C8780b componentCallbacks2C8780b, List<InterfaceC65305b> list, AbstractC65304a abstractC65304a) {
        InterfaceC27041d interfaceC27041dM35166f = componentCallbacks2C8780b.m35166f();
        InterfaceC27039b interfaceC27039bM35165e = componentCallbacks2C8780b.m35165e();
        Context applicationContext = componentCallbacks2C8780b.m35169i().getApplicationContext();
        C8783e c8783eM35184g = componentCallbacks2C8780b.m35169i().m35184g();
        Registry registry = new Registry();
        m35191b(applicationContext, registry, interfaceC27041dM35166f, interfaceC27039bM35165e, c8783eM35184g);
        m35192c(applicationContext, componentCallbacks2C8780b, registry, list, abstractC65304a);
        return registry;
    }

    /* renamed from: b */
    public static void m35191b(Context context, Registry registry, InterfaceC27041d interfaceC27041d, InterfaceC27039b interfaceC27039b, C8783e c8783e) {
        InterfaceC8017i c43690g;
        InterfaceC8017i c43707x;
        Registry registry2;
        registry.m35151o(new DefaultImageHeaderParser());
        registry.m35151o(new C43698o());
        Resources resources = context.getResources();
        List<ImageHeaderParser> listM35143g = registry.m35143g();
        C59956a c59956a = new C59956a(context, listM35143g, interfaceC27041d, interfaceC27039b);
        InterfaceC8017i<ParcelFileDescriptor, Bitmap> interfaceC8017iM137127m = C43684a0.m137127m(interfaceC27041d);
        C43695l c43695l = new C43695l(registry.m35143g(), resources.getDisplayMetrics(), interfaceC27041d, interfaceC27039b);
        if (c8783e.m35187a(C8781c.b.class)) {
            c43707x = new C43702s();
            c43690g = new C43691h();
        } else {
            c43690g = new C43690g(c43695l);
            c43707x = new C43707x(c43695l, interfaceC27039b);
        }
        registry.m35141e("Animation", InputStream.class, Drawable.class, C54981a.m171123f(listM35143g, interfaceC27039b));
        registry.m35141e("Animation", ByteBuffer.class, Drawable.class, C54981a.m171122a(listM35143g, interfaceC27039b));
        C54985e c54985e = new C54985e(context);
        C43686c c43686c = new C43686c(interfaceC27039b);
        C62275a c62275a = new C62275a();
        C62278d c62278d = new C62278d();
        ContentResolver contentResolver = context.getContentResolver();
        registry.m35137a(ByteBuffer.class, new C34151c()).m35137a(InputStream.class, new C34169u(interfaceC27039b)).m35141e("Bitmap", ByteBuffer.class, Bitmap.class, c43690g).m35141e("Bitmap", InputStream.class, Bitmap.class, c43707x);
        if (ParcelFileDescriptorRewinder.m35253b()) {
            registry.m35141e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C43704u(c43695l));
        }
        registry.m35141e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, interfaceC8017iM137127m).m35141e("Bitmap", AssetFileDescriptor.class, Bitmap.class, C43684a0.m137119c(interfaceC27041d)).m35140d(Bitmap.class, Bitmap.class, C34171w.a.m101827a()).m35141e("Bitmap", Bitmap.class, Bitmap.class, new C43709z()).m35138b(Bitmap.class, c43686c).m35141e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C43683a(resources, c43690g)).m35141e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C43683a(resources, c43707x)).m35141e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C43683a(resources, interfaceC8017iM137127m)).m35138b(BitmapDrawable.class, new C43685b(interfaceC27041d, c43686c)).m35141e("Animation", InputStream.class, GifDrawable.class, new C59963h(listM35143g, c59956a, interfaceC27039b)).m35141e("Animation", ByteBuffer.class, GifDrawable.class, c59956a).m35138b(GifDrawable.class, new C59958c()).m35140d(InterfaceC6428a.class, InterfaceC6428a.class, C34171w.a.m101827a()).m35141e("Bitmap", InterfaceC6428a.class, Bitmap.class, new C59961f(interfaceC27041d)).m35139c(Uri.class, Drawable.class, c54985e).m35139c(Uri.class, Bitmap.class, new C43706w(c54985e, interfaceC27041d)).m35152p(new C52079a.a()).m35140d(File.class, ByteBuffer.class, new C34152d.b()).m35140d(File.class, InputStream.class, new C34155g.e()).m35139c(File.class, File.class, new C57390a()).m35140d(File.class, ParcelFileDescriptor.class, new C34155g.b()).m35140d(File.class, File.class, C34171w.a.m101827a()).m35152p(new C8804k.a(interfaceC27039b));
        if (ParcelFileDescriptorRewinder.m35253b()) {
            registry2 = registry;
            registry2.m35152p(new ParcelFileDescriptorRewinder.C8793a());
        } else {
            registry2 = registry;
        }
        InterfaceC34163o<Integer, InputStream> interfaceC34163oM101757g = C34154f.m101757g(context);
        InterfaceC34163o<Integer, AssetFileDescriptor> interfaceC34163oM101755c = C34154f.m101755c(context);
        InterfaceC34163o<Integer, Drawable> interfaceC34163oM101756e = C34154f.m101756e(context);
        Class cls = Integer.TYPE;
        registry2.m35140d(cls, InputStream.class, interfaceC34163oM101757g).m35140d(Integer.class, InputStream.class, interfaceC34163oM101757g).m35140d(cls, AssetFileDescriptor.class, interfaceC34163oM101755c).m35140d(Integer.class, AssetFileDescriptor.class, interfaceC34163oM101755c).m35140d(cls, Drawable.class, interfaceC34163oM101756e).m35140d(Integer.class, Drawable.class, interfaceC34163oM101756e).m35140d(Uri.class, InputStream.class, C34168t.m101816f(context)).m35140d(Uri.class, AssetFileDescriptor.class, C34168t.m101815e(context));
        C34167s.c cVar = new C34167s.c(resources);
        C34167s.a aVar = new C34167s.a(resources);
        C34167s.b bVar = new C34167s.b(resources);
        registry2.m35140d(Integer.class, Uri.class, cVar).m35140d(cls, Uri.class, cVar).m35140d(Integer.class, AssetFileDescriptor.class, aVar).m35140d(cls, AssetFileDescriptor.class, aVar).m35140d(Integer.class, InputStream.class, bVar).m35140d(cls, InputStream.class, bVar);
        registry2.m35140d(String.class, InputStream.class, new C34153e.c()).m35140d(Uri.class, InputStream.class, new C34153e.c()).m35140d(String.class, InputStream.class, new C34170v.c()).m35140d(String.class, ParcelFileDescriptor.class, new C34170v.b()).m35140d(String.class, AssetFileDescriptor.class, new C34170v.a()).m35140d(Uri.class, InputStream.class, new C34149a.c(context.getAssets())).m35140d(Uri.class, AssetFileDescriptor.class, new C34149a.b(context.getAssets())).m35140d(Uri.class, InputStream.class, new C36556b.a(context)).m35140d(Uri.class, InputStream.class, new C36557c.a(context));
        registry2.m35140d(Uri.class, InputStream.class, new C36558d.c(context));
        registry2.m35140d(Uri.class, ParcelFileDescriptor.class, new C36558d.b(context));
        registry2.m35140d(Uri.class, InputStream.class, new C34172x.d(contentResolver)).m35140d(Uri.class, ParcelFileDescriptor.class, new C34172x.b(contentResolver)).m35140d(Uri.class, AssetFileDescriptor.class, new C34172x.a(contentResolver)).m35140d(Uri.class, InputStream.class, new C34173y.a()).m35140d(URL.class, InputStream.class, new C36559e.a()).m35140d(Uri.class, File.class, new C34159k.a(context)).m35140d(GlideUrl.class, InputStream.class, new C36555a.a()).m35140d(byte[].class, ByteBuffer.class, new C34150b.a()).m35140d(byte[].class, InputStream.class, new C34150b.d()).m35140d(Uri.class, Uri.class, C34171w.a.m101827a()).m35140d(Drawable.class, Drawable.class, C34171w.a.m101827a()).m35139c(Drawable.class, Drawable.class, new C54986f()).m35153q(Bitmap.class, BitmapDrawable.class, new C62276b(resources)).m35153q(Bitmap.class, byte[].class, c62275a).m35153q(Drawable.class, byte[].class, new C62277c(interfaceC27041d, c62275a, c62278d)).m35153q(GifDrawable.class, byte[].class, c62278d);
        InterfaceC8017i<ByteBuffer, Bitmap> interfaceC8017iM137120d = C43684a0.m137120d(interfaceC27041d);
        registry2.m35139c(ByteBuffer.class, Bitmap.class, interfaceC8017iM137120d);
        registry2.m35139c(ByteBuffer.class, BitmapDrawable.class, new C43683a(resources, interfaceC8017iM137120d));
    }

    /* renamed from: c */
    public static void m35192c(Context context, ComponentCallbacks2C8780b componentCallbacks2C8780b, Registry registry, List<InterfaceC65305b> list, AbstractC65304a abstractC65304a) {
        for (InterfaceC65305b interfaceC65305b : list) {
            try {
                interfaceC65305b.m204315b(context, componentCallbacks2C8780b, registry);
            } catch (AbstractMethodError e14) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + interfaceC65305b.getClass().getName(), e14);
            }
        }
        if (abstractC65304a != null) {
            abstractC65304a.mo35134a(context, componentCallbacks2C8780b, registry);
        }
    }

    /* renamed from: d */
    public static C82582f.b<Registry> m35193d(ComponentCallbacks2C8780b componentCallbacks2C8780b, List<InterfaceC65305b> list, AbstractC65304a abstractC65304a) {
        return new a(componentCallbacks2C8780b, list, abstractC65304a);
    }
}
