package oi3;

import android.R;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.facebook.C18749v;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import oi3.C57576o;
import okhttp3.internal.http2.Http2Connection;
import org.jetbrains.annotations.NotNull;

/* compiled from: FeatureManager.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u0011\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\t\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\rR&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Loi3/l;", "", "<init>", "()V", "Loi3/l$b;", "feature", "Loi3/l$a;", "callback", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loi3/l$b;Loi3/l$a;)V", "", "g", "(Loi3/l$b;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loi3/l$b;)V", "", "className", "d", "(Ljava/lang/String;)Loi3/l$b;", PhoneLaunchActivity.TAG, "e", "b", "", "", "Ljava/util/Map;", "featureMapping", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.l */
/* loaded from: classes8.dex */
public final class C57570l {

    /* renamed from: a */
    @NotNull
    public static final C57570l f228827a = new C57570l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<b, String[]> featureMapping = new HashMap();

    /* compiled from: FeatureManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Loi3/l$a;", "", "", "enabled", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.l$a */
    public interface a {
        /* renamed from: a */
        void mo49002a(boolean enabled);
    }

    /* compiled from: FeatureManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b&\b\u0086\u0001\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\fj\u0002\b\u0014j\u0002\b\u0015j\u0002\b\tj\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+¨\u0006,"}, m122960d2 = {"Loi3/l$b;", "", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "<init>", "(Ljava/lang/String;II)V", "", "toString", "()Ljava/lang/String;", "l", "d", "I", "i", "()Loi3/l$b;", LocalState.JSON_PROPERTY_PARENT, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.l$b */
    public enum b {
        Unknown(-1),
        Core(0),
        AppEvents(65536),
        CodelessEvents(65792),
        CloudBridge(67584),
        RestrictiveDataFiltering(66048),
        AAM(66304),
        PrivacyProtection(66560),
        SuggestedEvents(66561),
        IntelligentIntegrity(66562),
        ModelRequest(66563),
        EventDeactivation(66816),
        OnDeviceEventProcessing(67072),
        OnDevicePostInstallEventProcessing(67073),
        IapLogging(67328),
        IapLoggingLib2(67329),
        Instrument(131072),
        CrashReport(131328),
        CrashShield(131329),
        ThreadCheck(131330),
        ErrorReport(131584),
        AnrReport(131840),
        Monitoring(196608),
        ServiceUpdateCompliance(196864),
        Login(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE),
        ChromeCustomTabsPrefetching(R.attr.theme),
        IgnoreAppSwitchToLoggedOut(R.id.background),
        BypassAppSwitch(R.style.Animation),
        Share(33554432);


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        public final int code;

        /* compiled from: FeatureManager.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Loi3/l$b$a;", "", "<init>", "()V", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "Loi3/l$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Loi3/l$b;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: oi3.l$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final b m179990a(int code) {
                b[] bVarArrValuesCustom = b.valuesCustom();
                int length = bVarArrValuesCustom.length;
                int i14 = 0;
                while (i14 < length) {
                    b bVar = bVarArrValuesCustom[i14];
                    i14++;
                    if (bVar.code == code) {
                        return bVar;
                    }
                }
                return b.Unknown;
            }

            public Companion() {
            }
        }

        /* compiled from: FeatureManager.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: oi3.l$b$b, reason: collision with other inner class name */
        public /* synthetic */ class C90032b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f228861a;

            static {
                int[] iArr = new int[b.valuesCustom().length];
                iArr[b.Core.ordinal()] = 1;
                iArr[b.AppEvents.ordinal()] = 2;
                iArr[b.CodelessEvents.ordinal()] = 3;
                iArr[b.RestrictiveDataFiltering.ordinal()] = 4;
                iArr[b.Instrument.ordinal()] = 5;
                iArr[b.CrashReport.ordinal()] = 6;
                iArr[b.CrashShield.ordinal()] = 7;
                iArr[b.ThreadCheck.ordinal()] = 8;
                iArr[b.ErrorReport.ordinal()] = 9;
                iArr[b.AnrReport.ordinal()] = 10;
                iArr[b.AAM.ordinal()] = 11;
                iArr[b.CloudBridge.ordinal()] = 12;
                iArr[b.PrivacyProtection.ordinal()] = 13;
                iArr[b.SuggestedEvents.ordinal()] = 14;
                iArr[b.IntelligentIntegrity.ordinal()] = 15;
                iArr[b.ModelRequest.ordinal()] = 16;
                iArr[b.EventDeactivation.ordinal()] = 17;
                iArr[b.OnDeviceEventProcessing.ordinal()] = 18;
                iArr[b.OnDevicePostInstallEventProcessing.ordinal()] = 19;
                iArr[b.IapLogging.ordinal()] = 20;
                iArr[b.IapLoggingLib2.ordinal()] = 21;
                iArr[b.Monitoring.ordinal()] = 22;
                iArr[b.ServiceUpdateCompliance.ordinal()] = 23;
                iArr[b.Login.ordinal()] = 24;
                iArr[b.ChromeCustomTabsPrefetching.ordinal()] = 25;
                iArr[b.IgnoreAppSwitchToLoggedOut.ordinal()] = 26;
                iArr[b.BypassAppSwitch.ordinal()] = 27;
                iArr[b.Share.ordinal()] = 28;
                f228861a = iArr;
            }
        }

        b(int i14) {
            this.code = i14;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static b[] valuesCustom() {
            b[] bVarArrValuesCustom = values();
            return (b[]) Arrays.copyOf(bVarArrValuesCustom, bVarArrValuesCustom.length);
        }

        @NotNull
        /* renamed from: i */
        public final b m179988i() {
            int i14 = this.code;
            return (i14 & SuggestionResultType.REGION) > 0 ? INSTANCE.m179990a(i14 & (-256)) : (65280 & i14) > 0 ? INSTANCE.m179990a(i14 & (-65536)) : (16711680 & i14) > 0 ? INSTANCE.m179990a(i14 & DefaultPolylineConfiguration.color) : INSTANCE.m179990a(0);
        }

        @NotNull
        /* renamed from: l */
        public final String m179989l() {
            return Intrinsics.m123821p("FBSDKFeature", this);
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            switch (C90032b.f228861a[ordinal()]) {
                case 1:
                    return "CoreKit";
                case 2:
                    return "AppEvents";
                case 3:
                    return "CodelessEvents";
                case 4:
                    return "RestrictiveDataFiltering";
                case 5:
                    return "Instrument";
                case 6:
                    return "CrashReport";
                case 7:
                    return "CrashShield";
                case 8:
                    return "ThreadCheck";
                case 9:
                    return "ErrorReport";
                case 10:
                    return "AnrReport";
                case 11:
                    return "AAM";
                case 12:
                    return "AppEventsCloudbridge";
                case 13:
                    return "PrivacyProtection";
                case 14:
                    return "SuggestedEvents";
                case 15:
                    return "IntelligentIntegrity";
                case 16:
                    return "ModelRequest";
                case 17:
                    return "EventDeactivation";
                case 18:
                    return "OnDeviceEventProcessing";
                case 19:
                    return "OnDevicePostInstallEventProcessing";
                case 20:
                    return "IAPLogging";
                case 21:
                    return "IAPLoggingLib2";
                case 22:
                    return "Monitoring";
                case ConnectionResult.API_DISABLED /* 23 */:
                    return "ServiceUpdateCompliance";
                case 24:
                    return "LoginKit";
                case 25:
                    return "ChromeCustomTabsPrefetching";
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    return "IgnoreAppSwitchToLoggedOut";
                case 27:
                    return "BypassAppSwitch";
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    return "ShareKit";
                default:
                    return "unknown";
            }
        }
    }

    /* compiled from: FeatureManager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.l$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f228862a;

        static {
            int[] iArr = new int[b.valuesCustom().length];
            iArr[b.RestrictiveDataFiltering.ordinal()] = 1;
            iArr[b.Instrument.ordinal()] = 2;
            iArr[b.CrashReport.ordinal()] = 3;
            iArr[b.CrashShield.ordinal()] = 4;
            iArr[b.ThreadCheck.ordinal()] = 5;
            iArr[b.ErrorReport.ordinal()] = 6;
            iArr[b.AnrReport.ordinal()] = 7;
            iArr[b.AAM.ordinal()] = 8;
            iArr[b.CloudBridge.ordinal()] = 9;
            iArr[b.PrivacyProtection.ordinal()] = 10;
            iArr[b.SuggestedEvents.ordinal()] = 11;
            iArr[b.IntelligentIntegrity.ordinal()] = 12;
            iArr[b.ModelRequest.ordinal()] = 13;
            iArr[b.EventDeactivation.ordinal()] = 14;
            iArr[b.OnDeviceEventProcessing.ordinal()] = 15;
            iArr[b.OnDevicePostInstallEventProcessing.ordinal()] = 16;
            iArr[b.IapLogging.ordinal()] = 17;
            iArr[b.IapLoggingLib2.ordinal()] = 18;
            iArr[b.ChromeCustomTabsPrefetching.ordinal()] = 19;
            iArr[b.Monitoring.ordinal()] = 20;
            iArr[b.IgnoreAppSwitchToLoggedOut.ordinal()] = 21;
            iArr[b.BypassAppSwitch.ordinal()] = 22;
            f228862a = iArr;
        }
    }

    /* compiled from: FeatureManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"oi3/l$d", "Loi3/o$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.l$d */
    public static final class d implements C57576o.a {

        /* renamed from: a */
        public final /* synthetic */ a f228863a;

        /* renamed from: b */
        public final /* synthetic */ b f228864b;

        public d(a aVar, b bVar) {
            this.f228863a = aVar;
            this.f228864b = bVar;
        }

        @Override // oi3.C57576o.a
        /* renamed from: a */
        public void mo179991a() {
            a aVar = this.f228863a;
            C57570l c57570l = C57570l.f228827a;
            aVar.mo49002a(C57570l.m179982g(this.f228864b));
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m179979a(@NotNull b feature, @NotNull a callback) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C57576o c57576o = C57576o.f228872a;
        C57576o.m180007h(new d(callback, feature));
    }

    @JvmStatic
    /* renamed from: c */
    public static final void m179980c(@NotNull b feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        C18749v.m49442l().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString(feature.m179989l(), C18749v.m49410B()).apply();
    }

    @JvmStatic
    @NotNull
    /* renamed from: d */
    public static final b m179981d(@NotNull String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        f228827a.m179985f();
        for (Map.Entry<b, String[]> entry : featureMapping.entrySet()) {
            b key = entry.getKey();
            String[] value = entry.getValue();
            int length = value.length;
            int i14 = 0;
            while (i14 < length) {
                String str = value[i14];
                i14++;
                if (C41405k.m130413P(className, str, false, 2, null)) {
                    return key;
                }
            }
        }
        return b.Unknown;
    }

    @JvmStatic
    /* renamed from: g */
    public static final boolean m179982g(@NotNull b feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (b.Unknown == feature) {
            return false;
        }
        if (b.Core == feature) {
            return true;
        }
        String string = C18749v.m49442l().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString(feature.m179989l(), null);
        if (string != null && Intrinsics.m123810e(string, C18749v.m49410B())) {
            return false;
        }
        b bVarM179988i = feature.m179988i();
        return bVarM179988i == feature ? f228827a.m179984e(feature) : m179982g(bVarM179988i) && f228827a.m179984e(feature);
    }

    /* renamed from: b */
    public final boolean m179983b(b feature) {
        switch (c.f228862a[feature.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                return false;
            default:
                return true;
        }
    }

    /* renamed from: e */
    public final boolean m179984e(b feature) {
        boolean zM179983b = m179983b(feature);
        C57576o c57576o = C57576o.f228872a;
        return C57576o.m180006d(feature.m179989l(), C18749v.m49443m(), zM179983b);
    }

    /* renamed from: f */
    public final synchronized void m179985f() {
        Map<b, String[]> map = featureMapping;
        if (map.isEmpty()) {
            map.put(b.AAM, new String[]{"com.facebook.appevents.aam."});
            map.put(b.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});
            map.put(b.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});
            map.put(b.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});
            map.put(b.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});
            map.put(b.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});
            map.put(b.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});
            map.put(b.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
            map.put(b.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
            map.put(b.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});
            map.put(b.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});
            map.put(b.IapLogging, new String[]{"com.facebook.appevents.iap."});
            map.put(b.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});
        }
    }
}
