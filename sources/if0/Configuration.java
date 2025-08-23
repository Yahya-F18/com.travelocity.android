package if0;

import af0.EnumC0756c;
import bi0.EnumC6596d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ig0.InterfaceC34214b;
import java.net.Proxy;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.Authenticator;
import org.jetbrains.annotations.NotNull;
import yh0.InterfaceC85432a;

/* compiled from: Configuration.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0003\u0019!\u001eBO\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJd\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b#\u0010\u0012R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b%\u0010&R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b!\u0010(¨\u0006)"}, m122960d2 = {"Lif0/e;", "", "Lif0/e$e;", "coreConfig", "", "clientToken", "env", "variant", "service", "", "crashReportsEnabled", "", "additionalConfig", "<init>", "(Lif0/e$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;)V", "b", "(Lif0/e$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;)Lif0/e;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lif0/e$e;", PhoneLaunchActivity.TAG, "()Lif0/e$e;", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "d", "j", "i", "Z", "g", "()Z", "Ljava/util/Map;", "()Ljava/util/Map;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: if0.e, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class Configuration {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    @NotNull
    public static final BackPressureStrategy f129833i;

    /* renamed from: j */
    @NotNull
    public static final Core f129834j;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Core coreConfig;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String clientToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String env;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String variant;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String service;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean crashReportsEnabled;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Object> additionalConfig;

    /* compiled from: Configuration.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: if0.e$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final b f129850d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: Configuration.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: if0.e$c */
    public static final class c extends Lambda implements Function1<Object, Unit> {

        /* renamed from: d */
        public static final c f129851d = new c();

        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m101878a(@NotNull Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m101878a(obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: Configuration.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lif0/e$d;", "", "<init>", "()V", "Lif0/e$e;", "DEFAULT_CORE_CONFIG", "Lif0/e$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lif0/e$e;", "", "DEFAULT_BACKPRESSURE_THRESHOLD", "I", "", "NETWORK_REQUESTS_TRACKING_FEATURE_NAME", "Ljava/lang/String;", "NO_VARIANT", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: if0.e$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Core m101879a() {
            return Configuration.f129834j;
        }

        public Companion() {
        }
    }

    /* compiled from: Configuration.kt */
    @Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b,\b\u0080\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ¬\u0001\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R)\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00058\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b5\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b.\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b1\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b+\u0010D\u001a\u0004\b3\u0010ER\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b/\u0010HR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b;\u0010I\u001a\u0004\bJ\u0010KR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010L\u001a\u0004\b=\u0010MR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010N\u001a\u0004\bF\u0010O¨\u0006P"}, m122960d2 = {"Lif0/e$e;", "", "", "needsClearTextHttp", "enableDeveloperModeWhenDebuggable", "", "", "", "Lbi0/d;", "firstPartyHostsWithHeaderTypes", "Lif0/d;", "batchSize", "Lif0/g;", "uploadFrequency", "Ljava/net/Proxy;", "proxy", "Lokhttp3/Authenticator;", "proxyAuth", "Lyh0/a;", "encryption", "Laf0/c;", "site", "Lif0/c;", "batchProcessingLevel", "Lig0/b$b;", "persistenceStrategyFactory", "Lif0/b;", "backpressureStrategy", "Lif0/h;", "uploadSchedulerStrategy", "<init>", "(ZZLjava/util/Map;Lif0/d;Lif0/g;Ljava/net/Proxy;Lokhttp3/Authenticator;Lyh0/a;Laf0/c;Lif0/c;Lig0/b$b;Lif0/b;Lif0/h;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLjava/util/Map;Lif0/d;Lif0/g;Ljava/net/Proxy;Lokhttp3/Authenticator;Lyh0/a;Laf0/c;Lif0/c;Lig0/b$b;Lif0/b;Lif0/h;)Lif0/e$e;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "i", "()Z", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", "h", "()Ljava/util/Map;", "d", "Lif0/d;", "e", "()Lif0/d;", "Lif0/g;", "n", "()Lif0/g;", "Ljava/net/Proxy;", "k", "()Ljava/net/Proxy;", "g", "Lokhttp3/Authenticator;", "l", "()Lokhttp3/Authenticator;", "Laf0/c;", "m", "()Laf0/c;", "Lif0/c;", "()Lif0/c;", "j", "Lif0/b;", "()Lif0/b;", "Lif0/h;", "o", "()Lif0/h;", "Lyh0/a;", "()Lyh0/a;", "Lig0/b$b;", "()Lig0/b$b;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: if0.e$e, reason: from toString */
    public static final /* data */ class Core {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean needsClearTextHttp;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean enableDeveloperModeWhenDebuggable;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Set<EnumC6596d>> firstPartyHostsWithHeaderTypes;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC34189d batchSize;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC34192g uploadFrequency;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Proxy proxy;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Authenticator proxyAuth;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC0756c site;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC34188c batchProcessingLevel;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final BackPressureStrategy backpressureStrategy;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final InterfaceC34193h uploadSchedulerStrategy;

        /* JADX WARN: Multi-variable type inference failed */
        public Core(boolean z14, boolean z15, @NotNull Map<String, ? extends Set<? extends EnumC6596d>> firstPartyHostsWithHeaderTypes, @NotNull EnumC34189d batchSize, @NotNull EnumC34192g uploadFrequency, Proxy proxy, @NotNull Authenticator proxyAuth, InterfaceC85432a interfaceC85432a, @NotNull EnumC0756c site, @NotNull EnumC34188c batchProcessingLevel, InterfaceC34214b.b bVar, @NotNull BackPressureStrategy backpressureStrategy, InterfaceC34193h interfaceC34193h) {
            Intrinsics.checkNotNullParameter(firstPartyHostsWithHeaderTypes, "firstPartyHostsWithHeaderTypes");
            Intrinsics.checkNotNullParameter(batchSize, "batchSize");
            Intrinsics.checkNotNullParameter(uploadFrequency, "uploadFrequency");
            Intrinsics.checkNotNullParameter(proxyAuth, "proxyAuth");
            Intrinsics.checkNotNullParameter(site, "site");
            Intrinsics.checkNotNullParameter(batchProcessingLevel, "batchProcessingLevel");
            Intrinsics.checkNotNullParameter(backpressureStrategy, "backpressureStrategy");
            this.needsClearTextHttp = z14;
            this.enableDeveloperModeWhenDebuggable = z15;
            this.firstPartyHostsWithHeaderTypes = firstPartyHostsWithHeaderTypes;
            this.batchSize = batchSize;
            this.uploadFrequency = uploadFrequency;
            this.proxy = proxy;
            this.proxyAuth = proxyAuth;
            this.site = site;
            this.batchProcessingLevel = batchProcessingLevel;
            this.backpressureStrategy = backpressureStrategy;
            this.uploadSchedulerStrategy = interfaceC34193h;
        }

        /* renamed from: b */
        public static /* synthetic */ Core m101880b(Core core, boolean z14, boolean z15, Map map, EnumC34189d enumC34189d, EnumC34192g enumC34192g, Proxy proxy, Authenticator authenticator, InterfaceC85432a interfaceC85432a, EnumC0756c enumC0756c, EnumC34188c enumC34188c, InterfaceC34214b.b bVar, BackPressureStrategy backPressureStrategy, InterfaceC34193h interfaceC34193h, int i14, Object obj) {
            InterfaceC85432a interfaceC85432a2;
            if ((i14 & 1) != 0) {
                z14 = core.needsClearTextHttp;
            }
            boolean z16 = (i14 & 2) != 0 ? core.enableDeveloperModeWhenDebuggable : z15;
            Map map2 = (i14 & 4) != 0 ? core.firstPartyHostsWithHeaderTypes : map;
            EnumC34189d enumC34189d2 = (i14 & 8) != 0 ? core.batchSize : enumC34189d;
            EnumC34192g enumC34192g2 = (i14 & 16) != 0 ? core.uploadFrequency : enumC34192g;
            Proxy proxy2 = (i14 & 32) != 0 ? core.proxy : proxy;
            Authenticator authenticator2 = (i14 & 64) != 0 ? core.proxyAuth : authenticator;
            InterfaceC34214b.b bVar2 = null;
            if ((i14 & 128) != 0) {
                core.getClass();
                interfaceC85432a2 = null;
            } else {
                interfaceC85432a2 = interfaceC85432a;
            }
            EnumC0756c enumC0756c2 = (i14 & 256) != 0 ? core.site : enumC0756c;
            EnumC34188c enumC34188c2 = (i14 & 512) != 0 ? core.batchProcessingLevel : enumC34188c;
            if ((i14 & 1024) != 0) {
                core.getClass();
            } else {
                bVar2 = bVar;
            }
            return core.m101881a(z14, z16, map2, enumC34189d2, enumC34192g2, proxy2, authenticator2, interfaceC85432a2, enumC0756c2, enumC34188c2, bVar2, (i14 & 2048) != 0 ? core.backpressureStrategy : backPressureStrategy, (i14 & 4096) != 0 ? core.uploadSchedulerStrategy : interfaceC34193h);
        }

        @NotNull
        /* renamed from: a */
        public final Core m101881a(boolean needsClearTextHttp, boolean enableDeveloperModeWhenDebuggable, @NotNull Map<String, ? extends Set<? extends EnumC6596d>> firstPartyHostsWithHeaderTypes, @NotNull EnumC34189d batchSize, @NotNull EnumC34192g uploadFrequency, Proxy proxy, @NotNull Authenticator proxyAuth, InterfaceC85432a encryption, @NotNull EnumC0756c site, @NotNull EnumC34188c batchProcessingLevel, InterfaceC34214b.b persistenceStrategyFactory, @NotNull BackPressureStrategy backpressureStrategy, InterfaceC34193h uploadSchedulerStrategy) {
            Intrinsics.checkNotNullParameter(firstPartyHostsWithHeaderTypes, "firstPartyHostsWithHeaderTypes");
            Intrinsics.checkNotNullParameter(batchSize, "batchSize");
            Intrinsics.checkNotNullParameter(uploadFrequency, "uploadFrequency");
            Intrinsics.checkNotNullParameter(proxyAuth, "proxyAuth");
            Intrinsics.checkNotNullParameter(site, "site");
            Intrinsics.checkNotNullParameter(batchProcessingLevel, "batchProcessingLevel");
            Intrinsics.checkNotNullParameter(backpressureStrategy, "backpressureStrategy");
            return new Core(needsClearTextHttp, enableDeveloperModeWhenDebuggable, firstPartyHostsWithHeaderTypes, batchSize, uploadFrequency, proxy, proxyAuth, encryption, site, batchProcessingLevel, persistenceStrategyFactory, backpressureStrategy, uploadSchedulerStrategy);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final BackPressureStrategy getBackpressureStrategy() {
            return this.backpressureStrategy;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EnumC34188c getBatchProcessingLevel() {
            return this.batchProcessingLevel;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final EnumC34189d getBatchSize() {
            return this.batchSize;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Core)) {
                return false;
            }
            Core core = (Core) other;
            return this.needsClearTextHttp == core.needsClearTextHttp && this.enableDeveloperModeWhenDebuggable == core.enableDeveloperModeWhenDebuggable && Intrinsics.m123810e(this.firstPartyHostsWithHeaderTypes, core.firstPartyHostsWithHeaderTypes) && this.batchSize == core.batchSize && this.uploadFrequency == core.uploadFrequency && Intrinsics.m123810e(this.proxy, core.proxy) && Intrinsics.m123810e(this.proxyAuth, core.proxyAuth) && Intrinsics.m123810e(null, null) && this.site == core.site && this.batchProcessingLevel == core.batchProcessingLevel && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.backpressureStrategy, core.backpressureStrategy) && Intrinsics.m123810e(this.uploadSchedulerStrategy, core.uploadSchedulerStrategy);
        }

        /* renamed from: f, reason: from getter */
        public final boolean getEnableDeveloperModeWhenDebuggable() {
            return this.enableDeveloperModeWhenDebuggable;
        }

        /* renamed from: g */
        public final InterfaceC85432a m101886g() {
            return null;
        }

        @NotNull
        /* renamed from: h */
        public final Map<String, Set<EnumC6596d>> m101887h() {
            return this.firstPartyHostsWithHeaderTypes;
        }

        public int hashCode() {
            int iHashCode = ((((((((Boolean.hashCode(this.needsClearTextHttp) * 31) + Boolean.hashCode(this.enableDeveloperModeWhenDebuggable)) * 31) + this.firstPartyHostsWithHeaderTypes.hashCode()) * 31) + this.batchSize.hashCode()) * 31) + this.uploadFrequency.hashCode()) * 31;
            Proxy proxy = this.proxy;
            int iHashCode2 = (((((((((iHashCode + (proxy == null ? 0 : proxy.hashCode())) * 31) + this.proxyAuth.hashCode()) * 961) + this.site.hashCode()) * 31) + this.batchProcessingLevel.hashCode()) * 961) + this.backpressureStrategy.hashCode()) * 31;
            InterfaceC34193h interfaceC34193h = this.uploadSchedulerStrategy;
            return iHashCode2 + (interfaceC34193h != null ? interfaceC34193h.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final boolean getNeedsClearTextHttp() {
            return this.needsClearTextHttp;
        }

        /* renamed from: j */
        public final InterfaceC34214b.b m101889j() {
            return null;
        }

        /* renamed from: k, reason: from getter */
        public final Proxy getProxy() {
            return this.proxy;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final Authenticator getProxyAuth() {
            return this.proxyAuth;
        }

        @NotNull
        /* renamed from: m, reason: from getter */
        public final EnumC0756c getSite() {
            return this.site;
        }

        @NotNull
        /* renamed from: n, reason: from getter */
        public final EnumC34192g getUploadFrequency() {
            return this.uploadFrequency;
        }

        /* renamed from: o, reason: from getter */
        public final InterfaceC34193h getUploadSchedulerStrategy() {
            return this.uploadSchedulerStrategy;
        }

        @NotNull
        public String toString() {
            return "Core(needsClearTextHttp=" + this.needsClearTextHttp + ", enableDeveloperModeWhenDebuggable=" + this.enableDeveloperModeWhenDebuggable + ", firstPartyHostsWithHeaderTypes=" + this.firstPartyHostsWithHeaderTypes + ", batchSize=" + this.batchSize + ", uploadFrequency=" + this.uploadFrequency + ", proxy=" + this.proxy + ", proxyAuth=" + this.proxyAuth + ", encryption=" + ((Object) null) + ", site=" + this.site + ", batchProcessingLevel=" + this.batchProcessingLevel + ", persistenceStrategyFactory=" + ((Object) null) + ", backpressureStrategy=" + this.backpressureStrategy + ", uploadSchedulerStrategy=" + this.uploadSchedulerStrategy + ")";
        }
    }

    static {
        BackPressureStrategy backPressureStrategy = new BackPressureStrategy(1024, b.f129850d, c.f129851d, EnumC34186a.IGNORE_NEWEST);
        f129833i = backPressureStrategy;
        f129834j = new Core(false, false, C41077t.m123590j(), EnumC34189d.MEDIUM, EnumC34192g.AVERAGE, null, Authenticator.NONE, null, EnumC0756c.US1, EnumC34188c.MEDIUM, null, backPressureStrategy, null);
    }

    public Configuration(@NotNull Core coreConfig, @NotNull String clientToken, @NotNull String env, @NotNull String variant, String str, boolean z14, @NotNull Map<String, ? extends Object> additionalConfig) {
        Intrinsics.checkNotNullParameter(coreConfig, "coreConfig");
        Intrinsics.checkNotNullParameter(clientToken, "clientToken");
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(additionalConfig, "additionalConfig");
        this.coreConfig = coreConfig;
        this.clientToken = clientToken;
        this.env = env;
        this.variant = variant;
        this.service = str;
        this.crashReportsEnabled = z14;
        this.additionalConfig = additionalConfig;
    }

    /* renamed from: c */
    public static /* synthetic */ Configuration m101865c(Configuration configuration, Core core, String str, String str2, String str3, String str4, boolean z14, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            core = configuration.coreConfig;
        }
        if ((i14 & 2) != 0) {
            str = configuration.clientToken;
        }
        if ((i14 & 4) != 0) {
            str2 = configuration.env;
        }
        if ((i14 & 8) != 0) {
            str3 = configuration.variant;
        }
        if ((i14 & 16) != 0) {
            str4 = configuration.service;
        }
        if ((i14 & 32) != 0) {
            z14 = configuration.crashReportsEnabled;
        }
        if ((i14 & 64) != 0) {
            map = configuration.additionalConfig;
        }
        boolean z15 = z14;
        Map map2 = map;
        String str5 = str4;
        String str6 = str2;
        return configuration.m101866b(core, str, str6, str3, str5, z15, map2);
    }

    @NotNull
    /* renamed from: b */
    public final Configuration m101866b(@NotNull Core coreConfig, @NotNull String clientToken, @NotNull String env, @NotNull String variant, String service, boolean crashReportsEnabled, @NotNull Map<String, ? extends Object> additionalConfig) {
        Intrinsics.checkNotNullParameter(coreConfig, "coreConfig");
        Intrinsics.checkNotNullParameter(clientToken, "clientToken");
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(additionalConfig, "additionalConfig");
        return new Configuration(coreConfig, clientToken, env, variant, service, crashReportsEnabled, additionalConfig);
    }

    @NotNull
    /* renamed from: d */
    public final Map<String, Object> m101867d() {
        return this.additionalConfig;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getClientToken() {
        return this.clientToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        Configuration configuration = (Configuration) other;
        return Intrinsics.m123810e(this.coreConfig, configuration.coreConfig) && Intrinsics.m123810e(this.clientToken, configuration.clientToken) && Intrinsics.m123810e(this.env, configuration.env) && Intrinsics.m123810e(this.variant, configuration.variant) && Intrinsics.m123810e(this.service, configuration.service) && this.crashReportsEnabled == configuration.crashReportsEnabled && Intrinsics.m123810e(this.additionalConfig, configuration.additionalConfig);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Core getCoreConfig() {
        return this.coreConfig;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getCrashReportsEnabled() {
        return this.crashReportsEnabled;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getEnv() {
        return this.env;
    }

    public int hashCode() {
        int iHashCode = ((((((this.coreConfig.hashCode() * 31) + this.clientToken.hashCode()) * 31) + this.env.hashCode()) * 31) + this.variant.hashCode()) * 31;
        String str = this.service;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.crashReportsEnabled)) * 31) + this.additionalConfig.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final String getService() {
        return this.service;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    @NotNull
    public String toString() {
        return "Configuration(coreConfig=" + this.coreConfig + ", clientToken=" + this.clientToken + ", env=" + this.env + ", variant=" + this.variant + ", service=" + this.service + ", crashReportsEnabled=" + this.crashReportsEnabled + ", additionalConfig=" + this.additionalConfig + ")";
    }

    /* compiled from: Configuration.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\"\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010*\u001a\u00020#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lif0/e$a;", "", "", "clientToken", "env", "variant", "service", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lif0/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lif0/e;", "", "hosts", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Lif0/e$a;", "Laf0/c;", "site", "d", "(Laf0/c;)Lif0/e$a;", "", "crashReportsEnabled", "b", "(Z)Lif0/e$a;", "Ljava/lang/String;", "", "e", "Ljava/util/Map;", "additionalConfig", "Lif0/e$e;", PhoneLaunchActivity.TAG, "Lif0/e$e;", "coreConfig", "g", "Z", "Lif0/f;", "h", "Lif0/f;", "getHostsSanitizer$dd_sdk_android_core_release", "()Lif0/f;", "setHostsSanitizer$dd_sdk_android_core_release", "(Lif0/f;)V", "hostsSanitizer", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: if0.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String clientToken;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String env;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String variant;

        /* renamed from: d, reason: from kotlin metadata */
        public final String service;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public Map<String, ? extends Object> additionalConfig;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public Core coreConfig;

        /* renamed from: g, reason: from kotlin metadata */
        public boolean crashReportsEnabled;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public C34191f hostsSanitizer;

        @JvmOverloads
        public a(@NotNull String clientToken, @NotNull String env, @NotNull String variant, String str) {
            Intrinsics.checkNotNullParameter(clientToken, "clientToken");
            Intrinsics.checkNotNullParameter(env, "env");
            Intrinsics.checkNotNullParameter(variant, "variant");
            this.clientToken = clientToken;
            this.env = env;
            this.variant = variant;
            this.service = str;
            this.additionalConfig = C41077t.m123590j();
            this.coreConfig = Configuration.INSTANCE.m101879a();
            this.crashReportsEnabled = true;
            this.hostsSanitizer = new C34191f();
        }

        @NotNull
        /* renamed from: a */
        public final Configuration m101874a() {
            return new Configuration(this.coreConfig, this.clientToken, this.env, this.variant, this.service, this.crashReportsEnabled, this.additionalConfig);
        }

        @NotNull
        /* renamed from: b */
        public final a m101875b(boolean crashReportsEnabled) {
            this.crashReportsEnabled = crashReportsEnabled;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m101876c(@NotNull List<String> hosts) {
            Intrinsics.checkNotNullParameter(hosts, "hosts");
            List<String> listM101895a = this.hostsSanitizer.m101895a(hosts, "Network requests");
            Core core = this.coreConfig;
            List<String> list = listM101895a;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(obj, C41081x.m123634j(EnumC6596d.DATADOG, EnumC6596d.TRACECONTEXT));
            }
            this.coreConfig = Core.m101880b(core, false, false, linkedHashMap, null, null, null, null, null, null, null, null, null, null, 8187, null);
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m101877d(@NotNull EnumC0756c site) {
            Intrinsics.checkNotNullParameter(site, "site");
            this.coreConfig = Core.m101880b(this.coreConfig, false, false, null, null, null, null, null, null, site, null, null, null, null, 7934, null);
            return this;
        }

        public /* synthetic */ a(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? "" : str3, (i14 & 8) != 0 ? null : str4);
        }
    }
}
