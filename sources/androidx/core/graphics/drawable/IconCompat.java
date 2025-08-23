package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.Charset;
import p397l3.C42821d;
import p397l3.C42826i;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k */
    public static final PorterDuff.Mode f21201k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a */
    public int f21202a;

    /* renamed from: b */
    public Object f21203b;

    /* renamed from: c */
    public byte[] f21204c;

    /* renamed from: d */
    public Parcelable f21205d;

    /* renamed from: e */
    public int f21206e;

    /* renamed from: f */
    public int f21207f;

    /* renamed from: g */
    public ColorStateList f21208g;

    /* renamed from: h */
    public PorterDuff.Mode f21209h;

    /* renamed from: i */
    public String f21210i;

    /* renamed from: j */
    public String f21211j;

    /* renamed from: androidx.core.graphics.drawable.IconCompat$a */
    public static class C3760a {
        /* renamed from: a */
        public static IconCompat m16526a(@NonNull Object obj) {
            C42826i.m135060g(obj);
            int iM16529d = m16529d(obj);
            if (iM16529d == 2) {
                return IconCompat.m16514i(null, m16528c(obj), m16527b(obj));
            }
            if (iM16529d == 4) {
                return IconCompat.m16511f(m16530e(obj));
            }
            if (iM16529d == 6) {
                return IconCompat.m16508c(m16530e(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f21203b = obj;
            return iconCompat;
        }

        /* renamed from: b */
        public static int m16527b(@NonNull Object obj) {
            return C3762c.m16535a(obj);
        }

        /* renamed from: c */
        public static String m16528c(@NonNull Object obj) {
            return C3762c.m16536b(obj);
        }

        /* renamed from: d */
        public static int m16529d(@NonNull Object obj) {
            return C3762c.m16537c(obj);
        }

        /* renamed from: e */
        public static Uri m16530e(@NonNull Object obj) {
            return C3762c.m16538d(obj);
        }

        /* renamed from: f */
        public static Drawable m16531f(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        /* renamed from: g */
        public static Icon m16532g(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f21202a) {
                case -1:
                    return (Icon) iconCompat.f21203b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f21203b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.m16518l(), iconCompat.f21206e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f21203b, iconCompat.f21206e, iconCompat.f21207f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f21203b);
                    break;
                case 5:
                    iconCreateWithBitmap = C3761b.m16534b((Bitmap) iconCompat.f21203b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = C3763d.m16539a(iconCompat.m16520n());
                        break;
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m16520n());
                        }
                        InputStream inputStreamM16521o = iconCompat.m16521o(context);
                        if (inputStreamM16521o == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m16520n());
                        }
                        iconCreateWithBitmap = C3761b.m16534b(BitmapFactory.decodeStream(inputStreamM16521o));
                        break;
                    }
            }
            ColorStateList colorStateList = iconCompat.f21208g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f21209h;
            if (mode != IconCompat.f21201k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* renamed from: androidx.core.graphics.drawable.IconCompat$b */
    public static class C3761b {
        /* renamed from: a */
        public static Drawable m16533a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        /* renamed from: b */
        public static Icon m16534b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* renamed from: androidx.core.graphics.drawable.IconCompat$c */
    public static class C3762c {
        /* renamed from: a */
        public static int m16535a(Object obj) {
            return ((Icon) obj).getResId();
        }

        /* renamed from: b */
        public static String m16536b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        /* renamed from: c */
        public static int m16537c(Object obj) {
            return ((Icon) obj).getType();
        }

        /* renamed from: d */
        public static Uri m16538d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* renamed from: androidx.core.graphics.drawable.IconCompat$d */
    public static class C3763d {
        /* renamed from: a */
        public static Icon m16539a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f21202a = -1;
        this.f21204c = null;
        this.f21205d = null;
        this.f21206e = 0;
        this.f21207f = 0;
        this.f21208g = null;
        this.f21209h = f21201k;
        this.f21210i = null;
    }

    /* renamed from: a */
    public static IconCompat m16506a(@NonNull Icon icon) {
        return C3760a.m16526a(icon);
    }

    /* renamed from: b */
    public static Bitmap m16507b(Bitmap bitmap, boolean z14) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f14 = iMin;
        float f15 = 0.5f * f14;
        float f16 = 0.9166667f * f15;
        if (z14) {
            float f17 = 0.010416667f * f14;
            paint.setColor(0);
            paint.setShadowLayer(f17, 0.0f, f14 * 0.020833334f, 1023410176);
            canvas.drawCircle(f15, f15, f16, paint);
            paint.setShadowLayer(f17, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f15, f15, f16, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(DefaultPolylineConfiguration.color);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f15, f15, f16, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    @NonNull
    /* renamed from: c */
    public static IconCompat m16508c(@NonNull Uri uri) {
        C42821d.m135047c(uri);
        return m16509d(uri.toString());
    }

    @NonNull
    /* renamed from: d */
    public static IconCompat m16509d(@NonNull String str) {
        C42821d.m135047c(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.f21203b = str;
        return iconCompat;
    }

    @NonNull
    /* renamed from: e */
    public static IconCompat m16510e(@NonNull Bitmap bitmap) {
        C42821d.m135047c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f21203b = bitmap;
        return iconCompat;
    }

    @NonNull
    /* renamed from: f */
    public static IconCompat m16511f(@NonNull Uri uri) {
        C42821d.m135047c(uri);
        return m16512g(uri.toString());
    }

    @NonNull
    /* renamed from: g */
    public static IconCompat m16512g(@NonNull String str) {
        C42821d.m135047c(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.f21203b = str;
        return iconCompat;
    }

    @NonNull
    /* renamed from: h */
    public static IconCompat m16513h(@NonNull Context context, int i14) {
        C42821d.m135047c(context);
        return m16514i(context.getResources(), context.getPackageName(), i14);
    }

    @NonNull
    /* renamed from: i */
    public static IconCompat m16514i(Resources resources, @NonNull String str, int i14) {
        C42821d.m135047c(str);
        if (i14 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f21206e = i14;
        if (resources != null) {
            try {
                iconCompat.f21203b = resources.getResourceName(i14);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f21203b = str;
        }
        iconCompat.f21211j = str;
        return iconCompat;
    }

    /* renamed from: t */
    public static String m16515t(int i14) {
        switch (i14) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    /* renamed from: j */
    public Bitmap m16516j() {
        int i14 = this.f21202a;
        if (i14 == -1) {
            Object obj = this.f21203b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i14 == 1) {
            return (Bitmap) this.f21203b;
        }
        if (i14 == 5) {
            return m16507b((Bitmap) this.f21203b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    /* renamed from: k */
    public int m16517k() {
        int i14 = this.f21202a;
        if (i14 == -1) {
            return C3760a.m16527b(this.f21203b);
        }
        if (i14 == 2) {
            return this.f21206e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @NonNull
    /* renamed from: l */
    public String m16518l() {
        int i14 = this.f21202a;
        if (i14 == -1) {
            return C3760a.m16528c(this.f21203b);
        }
        if (i14 == 2) {
            String str = this.f21211j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f21203b).split(":", -1)[0] : this.f21211j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    /* renamed from: m */
    public int m16519m() {
        int i14 = this.f21202a;
        return i14 == -1 ? C3760a.m16529d(this.f21203b) : i14;
    }

    @NonNull
    /* renamed from: n */
    public Uri m16520n() {
        int i14 = this.f21202a;
        if (i14 == -1) {
            return C3760a.m16530e(this.f21203b);
        }
        if (i14 == 4 || i14 == 6) {
            return Uri.parse((String) this.f21203b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* renamed from: o */
    public InputStream m16521o(@NonNull Context context) {
        Uri uriM16520n = m16520n();
        String scheme = uriM16520n.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriM16520n);
            } catch (Exception e14) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriM16520n, e14);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f21203b));
        } catch (FileNotFoundException e15) {
            Log.w("IconCompat", "Unable to load image from path: " + uriM16520n, e15);
            return null;
        }
    }

    /* renamed from: p */
    public void m16522p() {
        this.f21209h = PorterDuff.Mode.valueOf(this.f21210i);
        switch (this.f21202a) {
            case -1:
                Parcelable parcelable = this.f21205d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f21203b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f21205d;
                if (parcelable2 != null) {
                    this.f21203b = parcelable2;
                    return;
                }
                byte[] bArr = this.f21204c;
                this.f21203b = bArr;
                this.f21202a = 3;
                this.f21206e = 0;
                this.f21207f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f21204c, Charset.forName("UTF-16"));
                this.f21203b = str;
                if (this.f21202a == 2 && this.f21211j == null) {
                    this.f21211j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f21203b = this.f21204c;
                return;
        }
    }

    /* renamed from: q */
    public void m16523q(boolean z14) {
        this.f21210i = this.f21209h.name();
        switch (this.f21202a) {
            case -1:
                if (z14) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f21205d = (Parcelable) this.f21203b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z14) {
                    this.f21205d = (Parcelable) this.f21203b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f21203b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f21204c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f21204c = ((String) this.f21203b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f21204c = (byte[]) this.f21203b;
                return;
            case 4:
            case 6:
                this.f21204c = this.f21203b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    @NonNull
    @Deprecated
    /* renamed from: r */
    public Icon m16524r() {
        return m16525s(null);
    }

    @NonNull
    /* renamed from: s */
    public Icon m16525s(Context context) {
        return C3760a.m16532g(this, context);
    }

    @NonNull
    public String toString() {
        if (this.f21202a == -1) {
            return String.valueOf(this.f21203b);
        }
        StringBuilder sb4 = new StringBuilder("Icon(typ=");
        sb4.append(m16515t(this.f21202a));
        switch (this.f21202a) {
            case 1:
            case 5:
                sb4.append(" size=");
                sb4.append(((Bitmap) this.f21203b).getWidth());
                sb4.append("x");
                sb4.append(((Bitmap) this.f21203b).getHeight());
                break;
            case 2:
                sb4.append(" pkg=");
                sb4.append(this.f21211j);
                sb4.append(" id=");
                sb4.append(String.format("0x%08x", Integer.valueOf(m16517k())));
                break;
            case 3:
                sb4.append(" len=");
                sb4.append(this.f21206e);
                if (this.f21207f != 0) {
                    sb4.append(" off=");
                    sb4.append(this.f21207f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb4.append(" uri=");
                sb4.append(this.f21203b);
                break;
        }
        if (this.f21208g != null) {
            sb4.append(" tint=");
            sb4.append(this.f21208g);
        }
        if (this.f21209h != f21201k) {
            sb4.append(" mode=");
            sb4.append(this.f21209h);
        }
        sb4.append(")");
        return sb4.toString();
    }

    public IconCompat(int i14) {
        this.f21204c = null;
        this.f21205d = null;
        this.f21206e = 0;
        this.f21207f = 0;
        this.f21208g = null;
        this.f21209h = f21201k;
        this.f21210i = null;
        this.f21202a = i14;
    }
}
