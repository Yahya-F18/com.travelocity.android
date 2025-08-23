package com.google.firebase.perf.session.gauges;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import ap3.C5067k;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.Timer;
import cp3.C20433f;
import cp3.C20434g;
import cp3.EnumC20431d;
import go3.InterfaceC30523b;
import hn3.C32519t;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import ro3.C65782a;
import uo3.C76121a;
import zo3.C88101c;
import zo3.C88107i;
import zo3.C88110l;

@Keep
/* loaded from: classes10.dex */
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private EnumC20431d applicationProcessState;
    private final C65782a configResolver;
    private final C32519t<C88101c> cpuGaugeCollector;
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final C32519t<ScheduledExecutorService> gaugeManagerExecutor;
    private C88107i gaugeMetadataManager;
    private final C32519t<C88110l> memoryGaugeCollector;
    private String sessionId;
    private final C5067k transportManager;
    private static final C76121a logger = C76121a.m238306e();
    private static final GaugeManager instance = new GaugeManager();

    /* renamed from: com.google.firebase.perf.session.gauges.GaugeManager$a */
    public static /* synthetic */ class C19405a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64108a;

        static {
            int[] iArr = new int[EnumC20431d.values().length];
            f64108a = iArr;
            try {
                iArr[EnumC20431d.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64108a[EnumC20431d.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    private GaugeManager() {
        this(new C32519t(new InterfaceC30523b() { // from class: zo3.f
            @Override // go3.InterfaceC30523b
            public final Object get() {
                return Executors.newSingleThreadScheduledExecutor();
            }
        }), C5067k.m23968k(), C65782a.m206465g(), null, new C32519t(new InterfaceC30523b() { // from class: zo3.g
            @Override // go3.InterfaceC30523b
            public final Object get() {
                return GaugeManager.m53712c();
            }
        }), new C32519t(new InterfaceC30523b() { // from class: zo3.h
            @Override // go3.InterfaceC30523b
            public final Object get() {
                return GaugeManager.m53711b();
            }
        }));
    }

    /* renamed from: b */
    public static /* synthetic */ C88110l m53711b() {
        return new C88110l();
    }

    /* renamed from: c */
    public static /* synthetic */ C88101c m53712c() {
        return new C88101c();
    }

    private long getCpuGaugeCollectionFrequencyMs(EnumC20431d enumC20431d) {
        int i14 = C19405a.f64108a[enumC20431d.ordinal()];
        long jM206506z = i14 != 1 ? i14 != 2 ? -1L : this.configResolver.m206506z() : this.configResolver.m206505y();
        if (C88101c.m277249f(jM206506z)) {
            return -1L;
        }
        return jM206506z;
    }

    private C20433f getGaugeMetadata() {
        return C20433f.m59461m().m59466h(this.gaugeMetadataManager.m277258a()).m59467i(this.gaugeMetadataManager.m277259b()).m59468j(this.gaugeMetadataManager.m277260c()).build();
    }

    public static synchronized GaugeManager getInstance() {
        return instance;
    }

    private long getMemoryGaugeCollectionFrequencyMs(EnumC20431d enumC20431d) {
        int i14 = C19405a.f64108a[enumC20431d.ordinal()];
        long jM206468C = i14 != 1 ? i14 != 2 ? -1L : this.configResolver.m206468C() : this.configResolver.m206467B();
        if (C88110l.m277263e(jM206468C)) {
            return -1L;
        }
        return jM206468C;
    }

    private boolean startCollectingCpuMetrics(long j14, Timer timer) {
        if (j14 == -1) {
            logger.m238307a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        this.cpuGaugeCollector.get().m277255i(j14, timer);
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j14, Timer timer) {
        if (j14 == -1) {
            logger.m238307a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        this.memoryGaugeCollector.get().m277268h(j14, timer);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncFlush(String str, EnumC20431d enumC20431d) {
        C20434g.b bVarM59475v = C20434g.m59475v();
        while (!this.cpuGaugeCollector.get().f364521a.isEmpty()) {
            bVarM59475v.m59488i(this.cpuGaugeCollector.get().f364521a.poll());
        }
        while (!this.memoryGaugeCollector.get().f364544b.isEmpty()) {
            bVarM59475v.m59487h(this.memoryGaugeCollector.get().f364544b.poll());
        }
        bVarM59475v.m59490k(str);
        this.transportManager.m23986v(bVarM59475v.build(), enumC20431d);
    }

    public void collectGaugeMetricOnce(Timer timer) {
        collectGaugeMetricOnce(this.cpuGaugeCollector.get(), this.memoryGaugeCollector.get(), timer);
    }

    public void initializeGaugeMetadataManager(Context context) {
        this.gaugeMetadataManager = new C88107i(context);
    }

    public boolean logGaugeMetadata(String str, EnumC20431d enumC20431d) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        this.transportManager.m23986v(C20434g.m59475v().m59490k(str).m59489j(getGaugeMetadata()).build(), enumC20431d);
        return true;
    }

    public void startCollectingGauges(PerfSession perfSession, final EnumC20431d enumC20431d) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(enumC20431d, perfSession.m53701d());
        if (jStartCollectingGauges == -1) {
            logger.m238315j("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        final String strM53705h = perfSession.m53705h();
        this.sessionId = strM53705h;
        this.applicationProcessState = enumC20431d;
        try {
            long j14 = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = this.gaugeManagerExecutor.get().scheduleAtFixedRate(new Runnable() { // from class: zo3.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f364530d.syncFlush(strM53705h, enumC20431d);
                }
            }, j14, j14, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e14) {
            logger.m238315j("Unable to start collecting Gauges: " + e14.getMessage());
        }
    }

    public void stopCollectingGauges() {
        final String str = this.sessionId;
        if (str == null) {
            return;
        }
        final EnumC20431d enumC20431d = this.applicationProcessState;
        this.cpuGaugeCollector.get().m277256j();
        this.memoryGaugeCollector.get().m277269i();
        ScheduledFuture scheduledFuture = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.gaugeManagerExecutor.get().schedule(new Runnable() { // from class: zo3.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f364527d.syncFlush(str, enumC20431d);
            }
        }, 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = EnumC20431d.APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    private static void collectGaugeMetricOnce(C88101c c88101c, C88110l c88110l, Timer timer) {
        c88101c.m277250c(timer);
        c88110l.m277264c(timer);
    }

    public GaugeManager(C32519t<ScheduledExecutorService> c32519t, C5067k c5067k, C65782a c65782a, C88107i c88107i, C32519t<C88101c> c32519t2, C32519t<C88110l> c32519t3) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = EnumC20431d.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.gaugeManagerExecutor = c32519t;
        this.transportManager = c5067k;
        this.configResolver = c65782a;
        this.gaugeMetadataManager = c88107i;
        this.cpuGaugeCollector = c32519t2;
        this.memoryGaugeCollector = c32519t3;
    }

    private long startCollectingGauges(EnumC20431d enumC20431d, Timer timer) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(enumC20431d);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, timer)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(enumC20431d);
        return startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, timer) ? cpuGaugeCollectionFrequencyMs == -1 ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs) : cpuGaugeCollectionFrequencyMs;
    }
}
