package p615t9;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Looper;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import coil.base.C8484R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p265g9.InterfaceC29137c;
import p283h9.EnumC31553d;
import p314i9.InterfaceC33914a;
import p375k9.C38885c;
import p375k9.InterfaceC38884b;
import p469o9.Parameters;
import p469o9.Tags;
import p469o9.ViewOnAttachStateChangeListenerC57190u;
import p509p9.AbstractC59710c;
import p509p9.EnumC59715h;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u0005*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u00020\t*\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u00020\f*\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0010\u001a\u00020\u000f*\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0017\u001a\u00020\u0015*\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001a\u001a\u00020\u0001*\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001c\u001a\u00020\u0012*\u00020\u0015H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010!\u001a\u00020\u0015*\u00020\u001e2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010)\u001a\u00020'*\u00020'2\u0006\u0010(\u001a\u00020\u0005H\u0000¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0000¢\u0006\u0004\b.\u0010/\u001a\u001f\u00101\u001a\u00020\u00152\u0006\u0010,\u001a\u00020+2\u0006\u00100\u001a\u00020-H\u0000¢\u0006\u0004\b1\u00102\" \u00108\u001a\b\u0012\u0004\u0012\u000204038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u00105\u001a\u0004\b6\u00107\"\u001a\u0010<\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u00109\u001a\u0004\b:\u0010;\"\u001a\u0010@\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010=\u001a\u0004\b>\u0010?\"\u0018\u0010E\u001a\u00020B*\u00020A8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D\"\u0018\u0010I\u001a\u00020\u0015*\u00020F8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H\"\u0018\u0010K\u001a\u00020\u0015*\u00020F8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010H\"\u0018\u0010N\u001a\u00020\u0012*\u00020F8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M\"\u0018\u0010 \u001a\u00020\u001f*\u00020O8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q\"\u001a\u0010T\u001a\u0004\u0018\u00010\u0005*\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S\"\u0018\u0010X\u001a\u00020\u0015*\u00020U8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bV\u0010W\"\u0018\u0010\\\u001a\u00020Y*\u00020+8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[\"\u0018\u0010`\u001a\u00020\u0012*\u00020]8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_\"\u0018\u0010d\u001a\u00020a*\u00020]8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010c¨\u0006e"}, m122960d2 = {"Ljava/io/Closeable;", "", "d", "(Ljava/io/Closeable;)V", "Landroid/webkit/MimeTypeMap;", "", "url", "j", "(Landroid/webkit/MimeTypeMap;Ljava/lang/String;)Ljava/lang/String;", "Lokhttp3/Headers;", "x", "(Lokhttp3/Headers;)Lokhttp3/Headers;", "Lo9/r;", "w", "(Lo9/r;)Lo9/r;", "Lo9/n;", Defaults.ABLY_VERSION_PARAM, "(Lo9/n;)Lo9/n;", "", "r", "()Z", "", "defaultValue", "y", "(Ljava/lang/String;I)I", "Li9/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li9/a$b;)V", "s", "(I)Z", "Lp9/c;", "Lp9/h;", "scale", "z", "(Lp9/c;Lp9/h;)I", "Landroid/net/Uri;", "uri", "q", "(Landroid/net/Uri;)Z", "Lokhttp3/Headers$Builder;", "line", "b", "(Lokhttp3/Headers$Builder;Ljava/lang/String;)Lokhttp3/Headers$Builder;", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)D", "percent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;D)I", "", "Landroid/graphics/Bitmap$Config;", "[Landroid/graphics/Bitmap$Config;", "o", "()[Landroid/graphics/Bitmap$Config;", "VALID_TRANSFORMATION_CONFIGS", "Landroid/graphics/Bitmap$Config;", PhoneLaunchActivity.TAG, "()Landroid/graphics/Bitmap$Config;", "DEFAULT_BITMAP_CONFIG", "Lokhttp3/Headers;", "getEMPTY_HEADERS", "()Lokhttp3/Headers;", "EMPTY_HEADERS", "Landroid/view/View;", "Lo9/u;", "l", "(Landroid/view/View;)Lo9/u;", "requestManager", "Landroid/graphics/drawable/Drawable;", "p", "(Landroid/graphics/drawable/Drawable;)I", OTUXParamsKeys.OT_UX_WIDTH, "i", OTUXParamsKeys.OT_UX_HEIGHT, "u", "(Landroid/graphics/drawable/Drawable;)Z", "isVector", "Landroid/widget/ImageView;", "n", "(Landroid/widget/ImageView;)Lp9/h;", "h", "(Landroid/net/Uri;)Ljava/lang/String;", "firstPathSegment", "Landroid/content/res/Configuration;", "k", "(Landroid/content/res/Configuration;)I", "nightMode", "Ljava/io/File;", "m", "(Landroid/content/Context;)Ljava/io/File;", "safeCacheDir", "Lk9/b$a;", "t", "(Lk9/b$a;)Z", "isPlaceholderCached", "Lg9/c;", "g", "(Lk9/b$a;)Lg9/c;", "eventListener", "coil-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: t9.m */
/* loaded from: classes12.dex */
public final class C71915m {

    /* renamed from: a */
    @NotNull
    public static final Bitmap.Config[] f288319a = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};

    /* renamed from: b */
    @NotNull
    public static final Bitmap.Config f288320b = Bitmap.Config.HARDWARE;

    /* renamed from: c */
    @NotNull
    public static final Headers f288321c = new Headers.Builder().build();

    /* compiled from: Utils.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: t9.m$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f288322a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f288323b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f288324c;

        static {
            int[] iArr = new int[EnumC31553d.values().length];
            try {
                iArr[EnumC31553d.MEMORY_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC31553d.MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC31553d.DISK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC31553d.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f288322a = iArr;
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            try {
                iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f288323b = iArr2;
            int[] iArr3 = new int[EnumC59715h.values().length];
            try {
                iArr3[EnumC59715h.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC59715h.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            f288324c = iArr3;
        }
    }

    /* renamed from: a */
    public static final void m224459a(@NotNull InterfaceC33914a.b bVar) {
        try {
            bVar.abort();
        } catch (Exception unused) {
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Headers.Builder m224460b(@NotNull Headers.Builder builder, @NotNull String str) {
        int iK0 = StringsKt.m130333k0(str, ':', 0, false, 6, null);
        if (iK0 == -1) {
            throw new IllegalArgumentException(("Unexpected header: " + str).toString());
        }
        String strSubstring = str.substring(0, iK0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String string = StringsKt.m130352t1(strSubstring).toString();
        String strSubstring2 = str.substring(iK0 + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
        builder.addUnsafeNonAscii(string, strSubstring2);
        return builder;
    }

    /* renamed from: c */
    public static final int m224461c(@NotNull Context context, double d14) {
        int largeMemoryClass;
        try {
            Object systemService = C0149a.getSystemService(context, ActivityManager.class);
            Intrinsics.m123812g(systemService);
            ActivityManager activityManager = (ActivityManager) systemService;
            largeMemoryClass = (context.getApplicationInfo().flags & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
        } catch (Exception unused) {
            largeMemoryClass = 256;
        }
        double d15 = 1024;
        return (int) (d14 * largeMemoryClass * d15 * d15);
    }

    /* renamed from: d */
    public static final void m224462d(@NotNull Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (RuntimeException e14) {
            throw e14;
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public static final double m224463e(@NotNull Context context) {
        try {
            Object systemService = C0149a.getSystemService(context, ActivityManager.class);
            Intrinsics.m123812g(systemService);
            return ((ActivityManager) systemService).isLowRamDevice() ? 0.15d : 0.2d;
        } catch (Exception unused) {
            return 0.2d;
        }
    }

    @NotNull
    /* renamed from: f */
    public static final Bitmap.Config m224464f() {
        return f288320b;
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC29137c m224465g(@NotNull InterfaceC38884b.a aVar) {
        return aVar instanceof C38885c ? ((C38885c) aVar).getEventListener() : InterfaceC29137c.f108160b;
    }

    /* renamed from: h */
    public static final String m224466h(@NotNull Uri uri) {
        return (String) CollectionsKt.firstOrNull(uri.getPathSegments());
    }

    /* renamed from: i */
    public static final int m224467i(@NotNull Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicHeight() : bitmap.getHeight();
    }

    /* renamed from: j */
    public static final String m224468j(@NotNull MimeTypeMap mimeTypeMap, String str) {
        if (str == null || StringsKt.m130339n0(str)) {
            return null;
        }
        return mimeTypeMap.getMimeTypeFromExtension(StringsKt.m130324f1(StringsKt.m130328h1(StringsKt.m130344p1(StringsKt.m130344p1(str, '#', null, 2, null), '?', null, 2, null), '/', null, 2, null), '.', ""));
    }

    /* renamed from: k */
    public static final int m224469k(@NotNull Configuration configuration) {
        return configuration.uiMode & 48;
    }

    @NotNull
    /* renamed from: l */
    public static final ViewOnAttachStateChangeListenerC57190u m224470l(@NotNull View view) {
        ViewOnAttachStateChangeListenerC57190u viewOnAttachStateChangeListenerC57190u;
        Object tag = view.getTag(C8484R.id.coil_request_manager);
        ViewOnAttachStateChangeListenerC57190u viewOnAttachStateChangeListenerC57190u2 = tag instanceof ViewOnAttachStateChangeListenerC57190u ? (ViewOnAttachStateChangeListenerC57190u) tag : null;
        if (viewOnAttachStateChangeListenerC57190u2 != null) {
            return viewOnAttachStateChangeListenerC57190u2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(C8484R.id.coil_request_manager);
                viewOnAttachStateChangeListenerC57190u = tag2 instanceof ViewOnAttachStateChangeListenerC57190u ? (ViewOnAttachStateChangeListenerC57190u) tag2 : null;
                if (viewOnAttachStateChangeListenerC57190u == null) {
                    viewOnAttachStateChangeListenerC57190u = new ViewOnAttachStateChangeListenerC57190u(view);
                    view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC57190u);
                    view.setTag(C8484R.id.coil_request_manager, viewOnAttachStateChangeListenerC57190u);
                }
            } finally {
            }
        }
        return viewOnAttachStateChangeListenerC57190u;
    }

    @NotNull
    /* renamed from: m */
    public static final File m224471m(@NotNull Context context) {
        File cacheDir = context.getCacheDir();
        cacheDir.mkdirs();
        return cacheDir;
    }

    @NotNull
    /* renamed from: n */
    public static final EnumC59715h m224472n(@NotNull ImageView imageView) {
        ImageView.ScaleType scaleType = imageView.getScaleType();
        int i14 = scaleType == null ? -1 : a.f288323b[scaleType.ordinal()];
        return (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) ? EnumC59715h.FIT : EnumC59715h.FILL;
    }

    @NotNull
    /* renamed from: o */
    public static final Bitmap.Config[] m224473o() {
        return f288319a;
    }

    /* renamed from: p */
    public static final int m224474p(@NotNull Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicWidth() : bitmap.getWidth();
    }

    /* renamed from: q */
    public static final boolean m224475q(@NotNull Uri uri) {
        return Intrinsics.m123810e(uri.getScheme(), "file") && Intrinsics.m123810e(m224466h(uri), "android_asset");
    }

    /* renamed from: r */
    public static final boolean m224476r() {
        return Intrinsics.m123810e(Looper.myLooper(), Looper.getMainLooper());
    }

    /* renamed from: s */
    public static final boolean m224477s(int i14) {
        return i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE;
    }

    /* renamed from: t */
    public static final boolean m224478t(@NotNull InterfaceC38884b.a aVar) {
        return (aVar instanceof C38885c) && ((C38885c) aVar).getIsPlaceholderCached();
    }

    /* renamed from: u */
    public static final boolean m224479u(@NotNull Drawable drawable) {
        return (drawable instanceof VectorDrawable) || (drawable instanceof VectorDrawableCompat);
    }

    @NotNull
    /* renamed from: v */
    public static final Parameters m224480v(Parameters parameters) {
        return parameters == null ? Parameters.f226761f : parameters;
    }

    @NotNull
    /* renamed from: w */
    public static final Tags m224481w(Tags tags) {
        return tags == null ? Tags.f226770c : tags;
    }

    @NotNull
    /* renamed from: x */
    public static final Headers m224482x(Headers headers) {
        return headers == null ? f288321c : headers;
    }

    /* renamed from: y */
    public static final int m224483y(@NotNull String str, int i14) {
        Long lQ = StringsKt.m130275q(str);
        if (lQ == null) {
            return i14;
        }
        long jLongValue = lQ.longValue();
        if (jLongValue > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (jLongValue < 0) {
            return 0;
        }
        return (int) jLongValue;
    }

    /* renamed from: z */
    public static final int m224484z(@NotNull AbstractC59710c abstractC59710c, @NotNull EnumC59715h enumC59715h) {
        if (abstractC59710c instanceof AbstractC59710c.a) {
            return ((AbstractC59710c.a) abstractC59710c).px;
        }
        int i14 = a.f288324c[enumC59715h.ordinal()];
        if (i14 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i14 == 2) {
            return Integer.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
