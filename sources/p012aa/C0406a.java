package p012aa;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import ba.C6260c;
import ba.C6266i;
import com.airbnb.lottie.C8604a;
import java.util.HashMap;
import java.util.Map;
import p315ia.C33940d;

/* compiled from: FontAssetManager.java */
/* renamed from: aa.a */
/* loaded from: classes12.dex */
public class C0406a {

    /* renamed from: d */
    public final AssetManager f1954d;

    /* renamed from: a */
    public final C6266i<String> f1951a = new C6266i<>();

    /* renamed from: b */
    public final Map<C6266i<String>, Typeface> f1952b = new HashMap();

    /* renamed from: c */
    public final Map<String, Typeface> f1953c = new HashMap();

    /* renamed from: e */
    public String f1955e = ".ttf";

    public C0406a(Drawable.Callback callback, C8604a c8604a) {
        if (callback instanceof View) {
            this.f1954d = ((View) callback).getContext().getAssets();
        } else {
            C33940d.m100966c("LottieDrawable must be inside of a view for images to work.");
            this.f1954d = null;
        }
    }

    /* renamed from: a */
    public final Typeface m1198a(C6260c c6260c) {
        String strM27517a = c6260c.m27517a();
        Typeface typeface = this.f1953c.get(strM27517a);
        if (typeface != null) {
            return typeface;
        }
        c6260c.m27519c();
        c6260c.m27518b();
        if (c6260c.m27520d() != null) {
            return c6260c.m27520d();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f1954d, "fonts/" + strM27517a + this.f1955e);
        this.f1953c.put(strM27517a, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    /* renamed from: b */
    public Typeface m1199b(C6260c c6260c) {
        this.f1951a.m27542b(c6260c.m27517a(), c6260c.m27519c());
        Typeface typeface = this.f1952b.get(this.f1951a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM1202e = m1202e(m1198a(c6260c), c6260c.m27519c());
        this.f1952b.put(this.f1951a, typefaceM1202e);
        return typefaceM1202e;
    }

    /* renamed from: c */
    public void m1200c(String str) {
        this.f1955e = str;
    }

    /* renamed from: e */
    public final Typeface m1202e(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i14 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i14 ? typeface : Typeface.create(typeface, i14);
    }

    /* renamed from: d */
    public void m1201d(C8604a c8604a) {
    }
}
