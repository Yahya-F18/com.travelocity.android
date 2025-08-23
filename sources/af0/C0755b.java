package af0;

import android.content.Context;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg0.C29930h;
import if0.Configuration;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import lf0.C43740i;
import lf0.C43743l;
import lf0.C43744m;
import lf0.C43746o;
import lf0.InterfaceC43741j;
import org.jetbrains.annotations.NotNull;
import qg0.C62323d;
import yg0.EnumC85379a;

/* compiled from: Datadog.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJQ\u0010#\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010 2\b\b\u0002\u0010\"\u001a\u00020\fH\u0007¢\u0006\u0004\b#\u0010$R\u001a\u0010*\u001a\u00020%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\"\u00101\u001a\u00020+8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00105\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u00102\u001a\u0004\b3\u0010\u001c\"\u0004\b4\u0010\u001a¨\u00066"}, m122960d2 = {"Laf0/b;", "", "<init>", "()V", "", "instanceName", "Landroid/content/Context;", "context", "Lif0/e;", "configuration", "Lyg0/a;", "trackingConsent", "Lbf0/b;", "e", "(Ljava/lang/String;Landroid/content/Context;Lif0/e;Lyg0/a;)Lbf0/b;", "d", "(Landroid/content/Context;Lif0/e;Lyg0/a;)Lbf0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lbf0/b;", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Z", "", BranchConstants.BRANCH_EVENT_LEVEL, "", "j", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "id", "name", "email", "", "extraInfo", "sdkCore", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lbf0/b;)V", "Llf0/m;", "b", "Llf0/m;", "getRegistry$dd_sdk_android_core_release", "()Llf0/m;", "registry", "Llf0/j;", "Llf0/j;", "getHashGenerator$dd_sdk_android_core_release", "()Llf0/j;", "setHashGenerator$dd_sdk_android_core_release", "(Llf0/j;)V", "hashGenerator", "I", "getLibraryVerbosity$dd_sdk_android_core_release", "setLibraryVerbosity$dd_sdk_android_core_release", "libraryVerbosity", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: af0.b */
/* loaded from: classes17.dex */
public final class C0755b {

    /* renamed from: a */
    @NotNull
    public static final C0755b f3838a = new C0755b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C43744m registry = new C43744m(C29930h.m89303a());

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC43741j hashGenerator = new C43746o();

    /* renamed from: d, reason: from kotlin metadata */
    public static int libraryVerbosity = Integer.MAX_VALUE;

    /* compiled from: Datadog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: af0.b$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f3842d;

        /* renamed from: e */
        public final /* synthetic */ Throwable f3843e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Throwable th4) {
            super(0);
            this.f3842d = str;
            this.f3843e = th4;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            Locale locale = Locale.US;
            String str = this.f3842d;
            Throwable stackCapture = this.f3843e;
            Intrinsics.checkNotNullExpressionValue(stackCapture, "stackCapture");
            String str2 = String.format(locale, "SDK instance with name %s is not found, returning no-op implementation. Please make sure to call Datadog.initialize([instanceName]) before getting the instance. SDK instance was requested from:\n%s", Arrays.copyOf(new Object[]{str, CollectionsKt.m123302E0(CollectionsKt.m123343m0(StringsKt.m130355v0(C62323d.m194186a(stackCapture)), 1), "\n", null, null, 0, null, null, 62, null)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
    }

    /* compiled from: Datadog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: af0.b$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f3844d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The Datadog library has already been initialized.";
        }
    }

    /* compiled from: Datadog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: af0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f3845d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Cannot create SDK instance ID, stopping SDK initialization.";
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public static final InterfaceC6449b m2487a(String instanceName) {
        InterfaceC6449b interfaceC6449bM137428a;
        C43744m c43744m = registry;
        synchronized (c43744m) {
            if (instanceName == null) {
                instanceName = "_dd.sdk_core.default";
            }
            try {
                interfaceC6449bM137428a = c43744m.m137428a(instanceName);
                if (interfaceC6449bM137428a == null) {
                    InterfaceC6448a.b.m28025a(C29930h.m89303a(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new a(instanceName, new Throwable().fillInStackTrace()), null, false, null, 56, null);
                    interfaceC6449bM137428a = C43743l.f175223a;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC6449bM137428a;
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC6449b m2488b(String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        return m2487a(str);
    }

    @JvmStatic
    /* renamed from: c */
    public static final int m2489c() {
        return libraryVerbosity;
    }

    @JvmStatic
    /* renamed from: d */
    public static final InterfaceC6449b m2490d(@NotNull Context context, @NotNull Configuration configuration, @NotNull EnumC85379a trackingConsent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(trackingConsent, "trackingConsent");
        return m2491e(null, context, configuration, trackingConsent);
    }

    @JvmStatic
    /* renamed from: e */
    public static final InterfaceC6449b m2491e(String instanceName, @NotNull Context context, @NotNull Configuration configuration, @NotNull EnumC85379a trackingConsent) {
        String str = instanceName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(trackingConsent, "trackingConsent");
        C43744m c43744m = registry;
        synchronized (c43744m) {
            InterfaceC6449b interfaceC6449bM137428a = c43744m.m137428a(str);
            if (interfaceC6449bM137428a != null) {
                InterfaceC6448a.b.m28025a(C29930h.m89303a(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, b.f3844d, null, false, null, 56, null);
                return interfaceC6449bM137428a;
            }
            String strMo137426a = hashGenerator.mo137426a(str + AgentHeaderCreator.AGENT_DIVIDER + configuration.getCoreConfig().getSite().getSiteName());
            if (strMo137426a == null) {
                InterfaceC6448a.b.m28025a(C29930h.m89303a(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, c.f3845d, null, false, null, 56, null);
                return null;
            }
            if (str == null) {
                str = "_dd.sdk_core.default";
            }
            String str2 = str;
            C43740i c43740i = new C43740i(context, strMo137426a, str2, null, null, null, 56, null);
            c43740i.m137411G(configuration);
            c43740i.mo28034w(trackingConsent);
            c43744m.m137429b(str2, c43740i);
            return c43740i;
        }
    }

    @JvmStatic
    @JvmOverloads
    /* renamed from: f */
    public static final boolean m2492f(String instanceName) {
        boolean z14;
        C43744m c43744m = registry;
        synchronized (c43744m) {
            z14 = c43744m.m137428a(instanceName) != null;
        }
        return z14;
    }

    /* renamed from: g */
    public static /* synthetic */ boolean m2493g(String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        return m2492f(str);
    }

    @JvmStatic
    @JvmOverloads
    /* renamed from: h */
    public static final void m2494h(@NotNull String id4, String name, String email, @NotNull Map<String, ? extends Object> extraInfo, @NotNull InterfaceC6449b sdkCore) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        sdkCore.mo28032j(id4, name, email, extraInfo);
    }

    /* renamed from: i */
    public static /* synthetic */ void m2495i(String str, String str2, String str3, Map map, InterfaceC6449b interfaceC6449b, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 4) != 0) {
            str3 = null;
        }
        if ((i14 & 8) != 0) {
            map = C41077t.m123590j();
        }
        if ((i14 & 16) != 0) {
            interfaceC6449b = m2488b(null, 1, null);
        }
        m2494h(str, str2, str3, map, interfaceC6449b);
    }

    @JvmStatic
    /* renamed from: j */
    public static final void m2496j(int level) {
        libraryVerbosity = level;
    }
}
