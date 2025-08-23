package p012aa;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.C8618g0;
import com.airbnb.lottie.InterfaceC8606b;
import java.io.IOException;
import java.util.Map;
import p315ia.C33940d;
import p315ia.C33944h;

/* compiled from: ImageAssetManager.java */
/* renamed from: aa.b */
/* loaded from: classes12.dex */
public class C0407b {

    /* renamed from: d */
    public static final Object f1956d = new Object();

    /* renamed from: a */
    public final Context f1957a;

    /* renamed from: b */
    public final String f1958b;

    /* renamed from: c */
    public final Map<String, C8618g0> f1959c;

    public C0407b(Drawable.Callback callback, String str, InterfaceC8606b interfaceC8606b, Map<String, C8618g0> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f1958b = str;
        } else {
            this.f1958b = str + '/';
        }
        this.f1959c = map;
        m1206d(interfaceC8606b);
        if (callback instanceof View) {
            this.f1957a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f1957a = null;
        }
    }

    /* renamed from: a */
    public Bitmap m1203a(String str) {
        C8618g0 c8618g0 = this.f1959c.get(str);
        if (c8618g0 == null) {
            return null;
        }
        Bitmap bitmapM34841a = c8618g0.m34841a();
        if (bitmapM34841a != null) {
            return bitmapM34841a;
        }
        Context context = this.f1957a;
        if (context == null) {
            return null;
        }
        String strM34842b = c8618g0.m34842b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strM34842b.startsWith("data:") && strM34842b.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM34842b.substring(strM34842b.indexOf(44) + 1), 0);
                return m1205c(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e14) {
                C33940d.m100967d("data URL did not have correct base64 format.", e14);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f1958b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f1958b + strM34842b), null, options);
                if (bitmapDecodeStream != null) {
                    return m1205c(str, C33944h.m101015l(bitmapDecodeStream, c8618g0.m34845e(), c8618g0.m34843c()));
                }
                C33940d.m100966c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e15) {
                C33940d.m100967d("Unable to decode image `" + str + "`.", e15);
                return null;
            }
        } catch (IOException e16) {
            C33940d.m100967d("Unable to open asset.", e16);
            return null;
        }
    }

    /* renamed from: b */
    public boolean m1204b(Context context) {
        return (context == null && this.f1957a == null) || this.f1957a.equals(context);
    }

    /* renamed from: c */
    public final Bitmap m1205c(String str, Bitmap bitmap) {
        synchronized (f1956d) {
            this.f1959c.get(str).m34846f(bitmap);
        }
        return bitmap;
    }

    /* renamed from: d */
    public void m1206d(InterfaceC8606b interfaceC8606b) {
    }
}
