package gi3;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.facebook.C18749v;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: AppEventUtility.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lgi3/g;", "", "<init>", "()V", "", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "value", "", "g", "(Ljava/lang/String;)D", "", "bytes", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([B)Ljava/lang/String;", "", PhoneLaunchActivity.TAG, "()Z", "d", "()Ljava/lang/String;", "Landroid/app/Activity;", "activity", "Landroid/view/View;", "e", "(Landroid/app/Activity;)Landroid/view/View;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: gi3.g */
/* loaded from: classes7.dex */
public final class C30160g {

    /* renamed from: a */
    @NotNull
    public static final C30160g f112670a = new C30160g();

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final String m90011c(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        StringBuffer stringBuffer = new StringBuffer();
        int length = bytes.length;
        int i14 = 0;
        while (i14 < length) {
            byte b14 = bytes[i14];
            i14++;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b14)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            stringBuffer.append(str);
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    @JvmStatic
    @NotNull
    /* renamed from: d */
    public static final String m90012d() {
        Context contextM49442l = C18749v.m49442l();
        try {
            String str = contextM49442l.getPackageManager().getPackageInfo(contextM49442l.getPackageName(), 0).versionName;
            Intrinsics.checkNotNullExpressionValue(str, "{\n      val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)\n      packageInfo.versionName\n    }");
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final View m90013e(Activity activity) {
        if (C72602a.m228783d(C30160g.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C30160g.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: f */
    public static final boolean m90014f() {
        String FINGERPRINT = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
        if (C41405k.m130413P(FINGERPRINT, "generic", false, 2, null)) {
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
        if (C41405k.m130413P(FINGERPRINT, "unknown", false, 2, null)) {
            return true;
        }
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        if (StringsKt.m130301U(MODEL, "google_sdk", false, 2, null)) {
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        if (StringsKt.m130301U(MODEL, "Emulator", false, 2, null)) {
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        if (StringsKt.m130301U(MODEL, "Android SDK built for x86", false, 2, null)) {
            return true;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        if (StringsKt.m130301U(MANUFACTURER, "Genymotion", false, 2, null)) {
            return true;
        }
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        if (C41405k.m130413P(BRAND, "generic", false, 2, null)) {
            String DEVICE = Build.DEVICE;
            Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
            if (C41405k.m130413P(DEVICE, "generic", false, 2, null)) {
                return true;
            }
        }
        return Intrinsics.m123810e("google_sdk", Build.PRODUCT);
    }

    @JvmStatic
    /* renamed from: g */
    public static final double m90015g(String value) {
        try {
            Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(value);
            if (!matcher.find()) {
                return MapConstants.DEFAULT_COORDINATE;
            }
            return NumberFormat.getNumberInstance(C57569k0.m179958y()).parse(matcher.group(0)).doubleValue();
        } catch (ParseException unused) {
            return MapConstants.DEFAULT_COORDINATE;
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m90009a() {
    }

    @JvmStatic
    /* renamed from: b */
    public static final void m90010b() {
    }
}
