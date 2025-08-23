package xq3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.lyft.kronos.internal.ntp.NTPSyncException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vq3.InterfaceC78252b;
import vq3.InterfaceC78257g;
import vq3.KronosTime;
import xq3.C83607e;

/* compiled from: SntpService.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0015Ba\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!R\"\u0010&\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010#0#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010(R\u001c\u0010,\u001a\n $*\u0004\u0018\u00010*0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00101R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00102R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00106R\u0016\u0010<\u001a\u0004\u0018\u00010:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010;R\u0014\u0010>\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010=¨\u0006?"}, m122960d2 = {"Lxq3/i;", "Lxq3/h;", "Lxq3/e;", "sntpClient", "Lvq3/b;", "deviceClock", "Lxq3/f;", "responseCache", "Lvq3/g;", "ntpSyncListener", "", "", "ntpHosts", "", "requestTimeoutMs", "minWaitTimeBetweenSyncMs", "cacheExpirationMs", "maxNtpResponseTimeMs", "<init>", "(Lxq3/e;Lvq3/b;Lxq3/f;Lvq3/g;Ljava/util/List;JJJJ)V", "Lvq3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvq3/f;", "", "b", "()V", "shutdown", "", PhoneLaunchActivity.TAG, "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "host", "g", "(Ljava/lang/String;)Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Lxq3/i$a;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/atomic/AtomicReference;", "state", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "cachedSyncTime", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "executor", "d", "Lxq3/e;", "e", "Lvq3/b;", "Lxq3/f;", "Lvq3/g;", "h", "Ljava/util/List;", "i", "J", "j", "k", "l", "Lxq3/e$b;", "()Lxq3/e$b;", ReqResponseLog.KEY_RESPONSE, "()J", "cacheSyncAge", "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: xq3.i */
/* loaded from: classes11.dex */
public final class C83611i implements InterfaceC83610h {

    /* renamed from: a, reason: from kotlin metadata */
    public final AtomicReference<a> state;

    /* renamed from: b, reason: from kotlin metadata */
    public final AtomicLong cachedSyncTime;

    /* renamed from: c, reason: from kotlin metadata */
    public final ExecutorService executor;

    /* renamed from: d, reason: from kotlin metadata */
    public final C83607e sntpClient;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC78252b deviceClock;

    /* renamed from: f, reason: from kotlin metadata */
    public final InterfaceC83608f responseCache;

    /* renamed from: g, reason: from kotlin metadata */
    public final InterfaceC78257g ntpSyncListener;

    /* renamed from: h, reason: from kotlin metadata */
    public final List<String> ntpHosts;

    /* renamed from: i, reason: from kotlin metadata */
    public final long requestTimeoutMs;

    /* renamed from: j, reason: from kotlin metadata */
    public final long minWaitTimeBetweenSyncMs;

    /* renamed from: k, reason: from kotlin metadata */
    public final long cacheExpirationMs;

    /* renamed from: l, reason: from kotlin metadata */
    public final long maxNtpResponseTimeMs;

    /* compiled from: SntpService.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lxq3/i$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
    /* renamed from: xq3.i$a */
    public enum a {
        IDLE,
        SYNCING,
        STOPPED
    }

    /* compiled from: SntpService.kt */
    @Metadata(m122958bv = {1, 0, 3}, m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "Ljava/lang/Thread;", "kotlin.jvm.PlatformType", "it", "Ljava/lang/Runnable;", "newThread"}, m122961k = 3, m122962mv = {1, 4, 0})
    /* renamed from: xq3.i$b */
    public static final class b implements ThreadFactory {

        /* renamed from: d */
        public static final b f344759d = new b();

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "kronos-android");
        }
    }

    /* compiled from: SntpService.kt */
    @Metadata(m122958bv = {1, 0, 3}, m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "run"}, m122961k = 3, m122962mv = {1, 4, 0})
    /* renamed from: xq3.i$c */
    public static final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C83611i.this.m263548f();
        }
    }

    @JvmOverloads
    public C83611i(@NotNull C83607e sntpClient, @NotNull InterfaceC78252b deviceClock, @NotNull InterfaceC83608f responseCache, InterfaceC78257g interfaceC78257g, @NotNull List<String> ntpHosts, long j14, long j15, long j16, long j17) {
        Intrinsics.checkNotNullParameter(sntpClient, "sntpClient");
        Intrinsics.checkNotNullParameter(deviceClock, "deviceClock");
        Intrinsics.checkNotNullParameter(responseCache, "responseCache");
        Intrinsics.checkNotNullParameter(ntpHosts, "ntpHosts");
        this.sntpClient = sntpClient;
        this.deviceClock = deviceClock;
        this.responseCache = responseCache;
        this.ntpSyncListener = interfaceC78257g;
        this.ntpHosts = ntpHosts;
        this.requestTimeoutMs = j14;
        this.minWaitTimeBetweenSyncMs = j15;
        this.cacheExpirationMs = j16;
        this.maxNtpResponseTimeMs = j17;
        this.state = new AtomicReference<>(a.IDLE);
        this.cachedSyncTime = new AtomicLong(0L);
        this.executor = Executors.newSingleThreadExecutor(b.f344759d);
    }

    @Override // xq3.InterfaceC83610h
    /* renamed from: a */
    public KronosTime mo263543a() {
        m263545c();
        C83607e.b bVarM263547e = m263547e();
        if (bVarM263547e == null) {
            if (m263546d() < this.minWaitTimeBetweenSyncMs) {
                return null;
            }
            mo263544b();
            return null;
        }
        long jM263540e = bVarM263547e.m263540e();
        if (jM263540e >= this.cacheExpirationMs && m263546d() >= this.minWaitTimeBetweenSyncMs) {
            mo263544b();
        }
        return new KronosTime(bVarM263547e.m263536a(), Long.valueOf(jM263540e));
    }

    @Override // xq3.InterfaceC83610h
    /* renamed from: b */
    public void mo263544b() {
        m263545c();
        if (this.state.get() != a.SYNCING) {
            this.executor.submit(new c());
        }
    }

    /* renamed from: c */
    public final void m263545c() {
        if (this.state.get() == a.STOPPED) {
            throw new IllegalStateException("Service already shutdown");
        }
    }

    /* renamed from: d */
    public final long m263546d() {
        return this.deviceClock.mo245803d() - this.cachedSyncTime.get();
    }

    /* renamed from: e */
    public final C83607e.b m263547e() {
        C83607e.b bVar = this.responseCache.get();
        if (this.state.get() != a.IDLE || bVar == null || bVar.m263541f()) {
            return bVar;
        }
        this.responseCache.clear();
        return null;
    }

    /* renamed from: f */
    public boolean m263548f() {
        m263545c();
        Iterator<String> it = this.ntpHosts.iterator();
        while (it.hasNext()) {
            if (m263549g(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m263549g(String host) {
        AtomicReference<a> atomicReference = this.state;
        a aVar = a.SYNCING;
        if (atomicReference.getAndSet(aVar) == aVar) {
            return false;
        }
        long jMo245803d = this.deviceClock.mo245803d();
        InterfaceC78257g interfaceC78257g = this.ntpSyncListener;
        if (interfaceC78257g != null) {
            interfaceC78257g.mo73369a(host);
        }
        try {
            C83607e.b response = this.sntpClient.m263535d(host, Long.valueOf(this.requestTimeoutMs));
            Intrinsics.checkNotNullExpressionValue(response, "response");
            if (response.m263536a() < 0) {
                throw new NTPSyncException("Invalid time " + response.m263536a() + " received from " + host);
            }
            long jMo245803d2 = this.deviceClock.mo245803d() - jMo245803d;
            if (jMo245803d2 <= this.maxNtpResponseTimeMs) {
                this.responseCache.mo263542a(response);
                long jM263539d = response.m263539d();
                InterfaceC78257g interfaceC78257g2 = this.ntpSyncListener;
                if (interfaceC78257g2 != null) {
                    interfaceC78257g2.mo73371c(jM263539d, jMo245803d2);
                }
                this.state.set(a.IDLE);
                this.cachedSyncTime.set(this.deviceClock.mo245803d());
                return true;
            }
            throw new NTPSyncException("Ignoring response from " + host + " because the network latency (" + jMo245803d2 + " ms) is longer than the required value (" + this.maxNtpResponseTimeMs + " ms");
        } catch (Throwable th4) {
            try {
                InterfaceC78257g interfaceC78257g3 = this.ntpSyncListener;
                if (interfaceC78257g3 != null) {
                    interfaceC78257g3.mo73370b(host, th4);
                }
                return false;
            } finally {
                this.state.set(a.IDLE);
                this.cachedSyncTime.set(this.deviceClock.mo245803d());
            }
        }
    }

    @Override // xq3.InterfaceC83610h
    public void shutdown() {
        m263545c();
        this.state.set(a.STOPPED);
        this.executor.shutdown();
    }
}
