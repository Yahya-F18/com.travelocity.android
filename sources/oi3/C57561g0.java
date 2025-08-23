package oi3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServerProtocol.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0007¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0006J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\n \u0015*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Loi3/g0;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "", "d", "()Ljava/util/Collection;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "g", "k", "h", "j", PhoneLaunchActivity.TAG, "subdomain", "i", "(Ljava/lang/String;)Ljava/lang/String;", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.g0 */
/* loaded from: classes8.dex */
public final class C57561g0 {

    /* renamed from: a */
    @NotNull
    public static final C57561g0 f228794a = new C57561g0();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C57561g0.class.getName();

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final String m179866a() {
        return "v15.0";
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final String m179867b() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{C18749v.m49451u()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final String m179868c() {
        return "CONNECTION_FAILURE";
    }

    @JvmStatic
    @NotNull
    /* renamed from: d */
    public static final Collection<String> m179869d() {
        return C41063f.m123530q("service_disabled", "AndroidAuthKillSwitchException");
    }

    @JvmStatic
    @NotNull
    /* renamed from: e */
    public static final Collection<String> m179870e() {
        return C41063f.m123530q("access_denied", "OAuthAccessDeniedException");
    }

    @JvmStatic
    @NotNull
    /* renamed from: f */
    public static final String m179871f() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{C18749v.m49451u()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @JvmStatic
    @NotNull
    /* renamed from: g */
    public static final String m179872g() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("%s", Arrays.copyOf(new Object[]{C18749v.m49452v()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @JvmStatic
    @NotNull
    /* renamed from: h */
    public static final String m179873h() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{C18749v.m49454x()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @JvmStatic
    @NotNull
    /* renamed from: i */
    public static final String m179874i(@NotNull String subdomain) {
        Intrinsics.checkNotNullParameter(subdomain, "subdomain");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{subdomain}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @JvmStatic
    @NotNull
    /* renamed from: j */
    public static final String m179875j() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{C18749v.m49454x()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @JvmStatic
    @NotNull
    /* renamed from: k */
    public static final String m179876k() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{C18749v.m49455y()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }
}
