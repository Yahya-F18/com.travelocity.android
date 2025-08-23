package zg0;

import af0.C0755b;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import bh0.C6537j;
import bh0.C6540m;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import gf0.InterfaceC29783a;
import hf0.InterfaceC32015a;
import jh0.C36628c;
import kg0.C40418b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import nh0.C55132f;
import org.jetbrains.annotations.NotNull;
import zh0.C87338b;

/* compiled from: Rum.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lzg0/b;", "", "<init>", "()V", "Lzg0/d;", "rumConfiguration", "Lbf0/b;", "sdkCore", "", "b", "(Lzg0/d;Lbf0/b;)V", "Lhf0/a;", "Lbh0/m;", "rumFeature", "Lnh0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhf0/a;Lbh0/m;)Lnh0/f;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: zg0.b */
/* loaded from: classes17.dex */
public final class C87223b {

    /* renamed from: a */
    @NotNull
    public static final C87223b f361079a = new C87223b();

    /* compiled from: Rum.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zg0.b$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final a f361080d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "SDK instance provided doesn't implement InternalSdkCore.";
        }
    }

    /* compiled from: Rum.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zg0.b$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f361081d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "You're trying to create a RumMonitor instance, but the RUM application id was empty. No RUM data will be sent.";
        }
    }

    /* compiled from: Rum.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zg0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f361082d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "RUM Feature is already enabled in this SDK core, ignoring the call to enable it.";
        }
    }

    @JvmStatic
    @JvmOverloads
    /* renamed from: b */
    public static final void m274019b(@NotNull RumConfiguration rumConfiguration, @NotNull InterfaceC6449b sdkCore) {
        InterfaceC29783a interfaceC29783aMo63808d;
        InterfaceC6448a interfaceC6448aM28024a;
        Intrinsics.checkNotNullParameter(rumConfiguration, "rumConfiguration");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        if (!(sdkCore instanceof InterfaceC32015a)) {
            InterfaceC21725e interfaceC21725e = sdkCore instanceof InterfaceC21725e ? (InterfaceC21725e) sdkCore : null;
            if (interfaceC21725e == null || (interfaceC6448aM28024a = interfaceC21725e.getInternalLogger()) == null) {
                interfaceC6448aM28024a = InterfaceC6448a.INSTANCE.m28024a();
            }
            InterfaceC6448a.b.m28025a(interfaceC6448aM28024a, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, a.f361080d, null, false, null, 56, null);
            return;
        }
        if (StringsKt.m130339n0(rumConfiguration.getApplicationId())) {
            InterfaceC6448a.b.m28025a(((InterfaceC32015a) sdkCore).getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, b.f361081d, null, false, null, 56, null);
            return;
        }
        InterfaceC32015a interfaceC32015a = (InterfaceC32015a) sdkCore;
        if (interfaceC32015a.getFeature("rum") != null) {
            InterfaceC6448a.b.m28025a(interfaceC32015a.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, c.f361082d, null, false, null, 56, null);
            return;
        }
        InterfaceC21725e interfaceC21725e2 = (InterfaceC21725e) sdkCore;
        C6540m c6540m = new C6540m(interfaceC21725e2, rumConfiguration.getApplicationId(), rumConfiguration.getFeatureConfiguration(), null, 8, null);
        interfaceC32015a.mo63817p(c6540m);
        InterfaceC21724d feature = interfaceC32015a.getFeature(c6540m.getName());
        if (feature != null && (interfaceC29783aMo63808d = feature.getDataStore()) != null) {
            new C6537j(interfaceC29783aMo63808d, interfaceC21725e2).m28459e(rumConfiguration.getFeatureConfiguration().getTrackAnonymousUser());
        }
        C55132f c55132fM274021a = f361079a.m274021a(interfaceC32015a, c6540m);
        if (Build.VERSION.SDK_INT >= 30) {
            c6540m.m28495m(c55132fM274021a.getExecutorService());
        }
        C87222a.f361075a.m274017c(c55132fM274021a, sdkCore);
        c55132fM274021a.m171559Q();
    }

    /* renamed from: c */
    public static /* synthetic */ void m274020c(RumConfiguration rumConfiguration, InterfaceC6449b interfaceC6449b, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC6449b = C0755b.m2488b(null, 1, null);
        }
        m274019b(rumConfiguration, interfaceC6449b);
    }

    /* renamed from: a */
    public final C55132f m274021a(InterfaceC32015a sdkCore, C6540m rumFeature) {
        C36628c c36628c = new C36628c(sdkCore.getInternalLogger());
        return new C55132f(rumFeature.getApplicationId(), sdkCore, rumFeature.getSampleRate(), rumFeature.getBackgroundEventTracking(), rumFeature.getTrackFrustrations(), rumFeature.m28503v(), new Handler(Looper.getMainLooper()), new C87338b(sdkCore, new C40418b(rumFeature.getTelemetrySampleRate()), new C40418b(rumFeature.getTelemetryConfigurationSampleRate()), c36628c, 0, 16, null), c36628c, sdkCore.mo94793h(), rumFeature.getCpuVitalMonitor(), rumFeature.getMemoryVitalMonitor(), rumFeature.getFrameRateVitalMonitor(), rumFeature.getSessionListener(), sdkCore.mo63818q("rum-pipeline"), rumFeature.getInitialResourceIdentifier(), rumFeature.getLastInteractionIdentifier(), rumFeature.getSlowFramesListener());
    }
}
