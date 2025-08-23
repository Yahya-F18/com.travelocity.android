package of0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okhttp3.Dns;
import org.jetbrains.annotations.NotNull;

/* compiled from: RotatingDnsResolver.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0002\u0013\u000eB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, m122960d2 = {"Lof0/i;", "Lokhttp3/Dns;", "delegate", "Lkotlin/time/Duration;", "ttl", "<init>", "(Lokhttp3/Dns;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "hostname", "", "Ljava/net/InetAddress;", "lookup", "(Ljava/lang/String;)Ljava/util/List;", "list", "b", "(Ljava/util/List;)Ljava/util/List;", "Lof0/i$b;", "knownHost", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lof0/i$b;)Z", "Lokhttp3/Dns;", "J", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", "knownHosts", "d", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: of0.i */
/* loaded from: classes17.dex */
public final class C57459i implements Dns {

    /* renamed from: e */
    public static final long f228335e;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Dns delegate;

    /* renamed from: b, reason: from kotlin metadata */
    public final long ttl;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ResolvedHost> knownHosts;

    /* compiled from: RotatingDnsResolver.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m122960d2 = {"Lof0/i$b;", "", "", "hostname", "", "Ljava/net/InetAddress;", "addresses", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Lkotlin/time/Duration;", "b", "()J", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getHostname", "Ljava/util/List;", "()Ljava/util/List;", "", "J", "resolutionTimestamp", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.i$b, reason: from toString */
    public static final /* data */ class ResolvedHost {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String hostname;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InetAddress> addresses;

        /* renamed from: c, reason: from kotlin metadata */
        public final long resolutionTimestamp;

        public ResolvedHost(@NotNull String hostname, @NotNull List<InetAddress> addresses) {
            Intrinsics.checkNotNullParameter(hostname, "hostname");
            Intrinsics.checkNotNullParameter(addresses, "addresses");
            this.hostname = hostname;
            this.addresses = addresses;
            this.resolutionTimestamp = System.nanoTime();
        }

        @NotNull
        /* renamed from: a */
        public final List<InetAddress> m179488a() {
            return this.addresses;
        }

        /* renamed from: b */
        public final long m179489b() {
            Duration.Companion companion = Duration.INSTANCE;
            return DurationKt.m130509t(System.nanoTime() - this.resolutionTimestamp, DurationUnit.f164531e);
        }

        /* renamed from: c */
        public final void m179490c() {
            synchronized (this.addresses) {
                try {
                    InetAddress inetAddress = (InetAddress) C41068k.m123553N(this.addresses);
                    if (inetAddress != null) {
                        this.addresses.add(inetAddress);
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResolvedHost)) {
                return false;
            }
            ResolvedHost resolvedHost = (ResolvedHost) other;
            return Intrinsics.m123810e(this.hostname, resolvedHost.hostname) && Intrinsics.m123810e(this.addresses, resolvedHost.addresses);
        }

        public int hashCode() {
            return (this.hostname.hashCode() * 31) + this.addresses.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResolvedHost(hostname=" + this.hostname + ", addresses=" + this.addresses + ")";
        }
    }

    static {
        Duration.Companion companion = Duration.INSTANCE;
        f228335e = DurationKt.m130508s(30, DurationUnit.f164535i);
    }

    public /* synthetic */ C57459i(Dns dns, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(dns, j14);
    }

    /* renamed from: a */
    public final boolean m179486a(ResolvedHost knownHost) {
        return Duration.m130473q(knownHost.m179489b(), this.ttl) < 0 && !knownHost.m179488a().isEmpty();
    }

    /* renamed from: b */
    public final List<InetAddress> m179487b(List<? extends InetAddress> list) {
        List<InetAddress> listQ1;
        synchronized (list) {
            listQ1 = CollectionsKt.m123352q1(list);
        }
        return listQ1;
    }

    @Override // okhttp3.Dns
    @NotNull
    public List<InetAddress> lookup(@NotNull String hostname) throws UnknownHostException {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        ResolvedHost resolvedHost = this.knownHosts.get(hostname);
        if (resolvedHost != null && m179486a(resolvedHost)) {
            resolvedHost.m179490c();
            return m179487b(resolvedHost.m179488a());
        }
        List<InetAddress> listLookup = this.delegate.lookup(hostname);
        this.knownHosts.put(hostname, new ResolvedHost(hostname, CollectionsKt.m123358t1(listLookup)));
        return m179487b(listLookup);
    }

    public C57459i(Dns delegate, long j14) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.ttl = j14;
        this.knownHosts = new LinkedHashMap();
    }

    public /* synthetic */ C57459i(Dns dns, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? Dns.SYSTEM : dns, (i14 & 2) != 0 ? f228335e : j14, null);
    }
}
