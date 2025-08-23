package cg0;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.view.Display;
import cf0.EnumC8118c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultAndroidInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001\rB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0015\u001a\u00020\u00048VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00048VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001d\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u001e\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001c\u0010\u0014R\u001a\u0010 \u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001f\u0010\u0014R\u001b\u0010\"\u001a\u00020\u00048VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u000e\u001a\u0004\b\u0018\u0010\u0014R\u001b\u0010#\u001a\u00020\u00048VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\r\u0010\u0014R\u001d\u0010'\u001a\u0004\u0018\u00010$8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u000e\u001a\u0004\b!\u0010&¨\u0006)"}, m122960d2 = {"Lcg0/d;", "Lcg0/a;", "Landroid/content/Context;", "appContext", "", "rawDeviceBrand", "rawDeviceModel", "rawDeviceId", "rawOsVersion", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Landroid/content/Context;)V", "Lcf0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", "getDeviceType", "()Lcf0/c;", "deviceType", "b", "i", "()Ljava/lang/String;", "deviceName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "deviceBrand", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "deviceModel", "e", "deviceBuildId", "osName", "g", "osVersion", "h", "osMajorVersion", "architecture", "", "j", "()Ljava/lang/Integer;", "numberOfDisplays", "k", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: cg0.d */
/* loaded from: classes17.dex */
public final class C8155d implements InterfaceC8152a {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy deviceType;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy deviceName;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy deviceBrand;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String deviceModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String deviceBuildId;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String osName;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String osVersion;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy osMajorVersion;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy architecture;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy numberOfDisplays;

    /* compiled from: DefaultAndroidInfoProvider.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcg0/d$a;", "", "<init>", "()V", "", "model", "Landroid/content/Context;", "appContext", "Lcf0/c;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroid/content/Context;)Lcf0/c;", "", "e", "(Landroid/content/Context;)Z", "Landroid/content/pm/PackageManager;", "packageManager", "b", "(Landroid/content/pm/PackageManager;)Z", "d", "(Ljava/lang/String;Landroid/content/Context;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "FEATURE_GOOGLE_ANDROID_TV", "Ljava/lang/String;", "", "MIN_TABLET_WIDTH_DP", "I", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: cg0.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final boolean m33469b(PackageManager packageManager) {
            return packageManager.hasSystemFeature("android.software.leanback") || packageManager.hasSystemFeature("com.google.android.tv");
        }

        /* renamed from: c */
        public final boolean m33470c(String model, Context appContext) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = model.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean z14 = false;
            if (StringsKt.m130301U(lowerCase, ULScreensKt.PHONE, false, 2, null)) {
                return true;
            }
            Object systemService = appContext.getSystemService(ULScreensKt.PHONE);
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager != null && telephonyManager.getPhoneType() == 0) {
                z14 = true;
            }
            return !z14;
        }

        /* renamed from: d */
        public final boolean m33471d(String model, Context appContext) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = model.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.m130301U(lowerCase, "tablet", false, 2, null) || StringsKt.m130301U(lowerCase, "sm-t", false, 2, null) || appContext.getResources().getConfiguration().smallestScreenWidthDp >= 800;
        }

        /* renamed from: e */
        public final boolean m33472e(Context appContext) {
            Object systemService = appContext.getSystemService("uimode");
            UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
            if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
                return true;
            }
            PackageManager packageManager = appContext.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "appContext.packageManager");
            return m33469b(packageManager);
        }

        /* renamed from: f */
        public final EnumC8118c m33473f(String model, Context appContext) {
            return m33472e(appContext) ? EnumC8118c.TV : m33471d(model, appContext) ? EnumC8118c.TABLET : m33470c(model, appContext) ? EnumC8118c.MOBILE : EnumC8118c.OTHER;
        }

        public Companion() {
        }
    }

    /* compiled from: DefaultAndroidInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: cg0.d$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f41863d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String property = System.getProperty("os.arch");
            return property == null ? "unknown" : property;
        }
    }

    /* compiled from: DefaultAndroidInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: cg0.d$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f41864d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f41864d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String strValueOf;
            String str = this.f41864d;
            if (str.length() <= 0) {
                return str;
            }
            StringBuilder sb4 = new StringBuilder();
            char cCharAt = str.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                strValueOf = CharsKt.m130184c(cCharAt, US);
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb4.append((Object) strValueOf);
            String strSubstring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb4.append(strSubstring);
            return sb4.toString();
        }
    }

    /* compiled from: DefaultAndroidInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: cg0.d$d */
    public static final class d extends Lambda implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            if (StringsKt.m130339n0(C8155d.this.getDeviceBrand())) {
                return C8155d.this.getDeviceModel();
            }
            if (StringsKt.m130301U(C8155d.this.getDeviceModel(), C8155d.this.getDeviceBrand(), false, 2, null)) {
                return C8155d.this.getDeviceModel();
            }
            return C8155d.this.getDeviceBrand() + " " + C8155d.this.getDeviceModel();
        }
    }

    /* compiled from: DefaultAndroidInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lcf0/c;", "g", "()Lcf0/c;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: cg0.d$e */
    public static final class e extends Lambda implements Function0<EnumC8118c> {

        /* renamed from: d */
        public final /* synthetic */ String f41866d;

        /* renamed from: e */
        public final /* synthetic */ Context f41867e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Context context) {
            super(0);
            this.f41866d = str;
            this.f41867e = context;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final EnumC8118c invoke() {
            return C8155d.INSTANCE.m33473f(this.f41866d, this.f41867e);
        }
    }

    /* compiled from: DefaultAndroidInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 7, 0})
    @SourceDebugExtension
    /* renamed from: cg0.d$f */
    public static final class f extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ Context f41868d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.f41868d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            Object systemService = this.f41868d.getSystemService(LayoutGridElement.JSON_PROPERTY_DISPLAY);
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager == null) {
                return null;
            }
            Display[] displays = displayManager.getDisplays();
            Intrinsics.checkNotNullExpressionValue(displays, "displayManager.displays");
            int i14 = 0;
            for (Display display : displays) {
                if (!C41081x.m123634j(1, 0).contains(Integer.valueOf(display.getState()))) {
                    i14++;
                }
            }
            return Integer.valueOf(i14);
        }
    }

    /* compiled from: DefaultAndroidInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: cg0.d$g */
    public static final class g extends Lambda implements Function0<String> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return (String) CollectionsKt.m123361v0(StringsKt.m130298S0(C8155d.this.getOsVersion(), new char[]{'.'}, false, 0, 6, null));
        }
    }

    public C8155d(@NotNull Context appContext, @NotNull String rawDeviceBrand, @NotNull String rawDeviceModel, @NotNull String rawDeviceId, @NotNull String rawOsVersion) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(rawDeviceBrand, "rawDeviceBrand");
        Intrinsics.checkNotNullParameter(rawDeviceModel, "rawDeviceModel");
        Intrinsics.checkNotNullParameter(rawDeviceId, "rawDeviceId");
        Intrinsics.checkNotNullParameter(rawOsVersion, "rawOsVersion");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f159890e;
        this.deviceType = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new e(rawDeviceModel, appContext));
        this.deviceName = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new d());
        this.deviceBrand = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new c(rawDeviceBrand));
        this.deviceModel = rawDeviceModel;
        this.deviceBuildId = rawDeviceId;
        this.osName = "Android";
        this.osVersion = rawOsVersion;
        this.osMajorVersion = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new g());
        this.architecture = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, b.f41863d);
        this.numberOfDisplays = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new f(appContext));
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: a */
    public String getArchitecture() {
        return (String) this.architecture.getValue();
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getDeviceBuildId() {
        return this.deviceBuildId;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: c */
    public String getDeviceBrand() {
        return (String) this.deviceBrand.getValue();
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: d */
    public String getOsMajorVersion() {
        return (String) this.osMajorVersion.getValue();
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: e, reason: from getter */
    public String getOsName() {
        return this.osName;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: f, reason: from getter */
    public String getDeviceModel() {
        return this.deviceModel;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: g, reason: from getter */
    public String getOsVersion() {
        return this.osVersion;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    public EnumC8118c getDeviceType() {
        return (EnumC8118c) this.deviceType.getValue();
    }

    @Override // cg0.InterfaceC8152a
    /* renamed from: h */
    public Integer getNumberOfDisplays() {
        return (Integer) this.numberOfDisplays.getValue();
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: i */
    public String getDeviceName() {
        return (String) this.deviceName.getValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C8155d(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = Build.BRAND;
        String str2 = str == null ? "" : str;
        String str3 = Build.MODEL;
        String str4 = str3 == null ? "" : str3;
        String str5 = Build.ID;
        String str6 = str5 == null ? "" : str5;
        String str7 = Build.VERSION.RELEASE;
        this(appContext, str2, str4, str6, str7 == null ? "" : str7);
    }
}
