package of0;

import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import cf0.NetworkInfo;
import cg0.InterfaceC8160i;
import com.datadog.android.core.internal.system.SystemInfo;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import ff0.RawBatchEvent;
import gg0.C29924b;
import if0.InterfaceC34193h;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lf0.InterfaceC43732a;
import of0.AbstractC57461k;
import org.jetbrains.annotations.NotNull;
import rf0.AbstractC65347g;
import rf0.C65343c;
import tf0.InterfaceC72510c;
import uf0.BatchData;
import uf0.BatchId;
import uf0.InterfaceC75590o;

/* compiled from: DataUploadRunnable.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u001d\b\u0000\u0018\u0000 K2\u00020\u0001:\u00011Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010(\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J7\u00101\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020*2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\b\u00100\u001a\u0004\u0018\u00010/H\u0003¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010\u0011\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, m122960d2 = {"Lof0/b;", "", "", "featureName", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "threadPoolExecutor", "Luf0/o;", PlaceTypes.STORAGE, "Lof0/d;", "dataUploader", "Llf0/a;", "contextProvider", "Ltf0/c;", "networkInfoProvider", "Lcg0/i;", "systemInfoProvider", "Lif0/h;", "uploadSchedulerStrategy", "", "maxBatchesPerJob", "Lbf0/a;", "internalLogger", "Lrf0/c;", "benchmarkUploads", "<init>", "(Ljava/lang/String;Ljava/util/concurrent/ScheduledThreadPoolExecutor;Luf0/o;Lof0/d;Llf0/a;Ltf0/c;Lcg0/i;Lif0/h;ILbf0/a;Lrf0/c;)V", "", "run", "()V", "Lcf0/a;", "context", "Lof0/k;", "b", "(Lcf0/a;)Lof0/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "d", "", "delayMs", "e", "(J)V", "Luf0/e;", "batchId", "", "Lff0/f;", "batch", "", "batchMeta", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Luf0/e;Ljava/util/List;[B)Lof0/k;", "Ljava/lang/String;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", PhoneLaunchActivity.TAG, "Luf0/o;", "g", "Lof0/d;", "h", "Llf0/a;", "i", "Ltf0/c;", "j", "Lcg0/i;", "k", "Lif0/h;", "getUploadSchedulerStrategy$dd_sdk_android_core_release", "()Lif0/h;", "l", "I", "getMaxBatchesPerJob$dd_sdk_android_core_release", "()I", "m", "Lbf0/a;", "n", "Lrf0/c;", "o", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: of0.b */
/* loaded from: classes17.dex */
public final class RunnableC57452b implements Runnable {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String featureName;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ScheduledThreadPoolExecutor threadPoolExecutor;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75590o storage;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC57454d dataUploader;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC43732a contextProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC72510c networkInfoProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8160i systemInfoProvider;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC34193h uploadSchedulerStrategy;

    /* renamed from: l, reason: from kotlin metadata */
    public final int maxBatchesPerJob;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C65343c benchmarkUploads;

    public RunnableC57452b(@NotNull String featureName, @NotNull ScheduledThreadPoolExecutor threadPoolExecutor, @NotNull InterfaceC75590o storage, @NotNull InterfaceC57454d dataUploader, @NotNull InterfaceC43732a contextProvider, @NotNull InterfaceC72510c networkInfoProvider, @NotNull InterfaceC8160i systemInfoProvider, @NotNull InterfaceC34193h uploadSchedulerStrategy, int i14, @NotNull InterfaceC6448a internalLogger, @NotNull C65343c benchmarkUploads) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(threadPoolExecutor, "threadPoolExecutor");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(dataUploader, "dataUploader");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(networkInfoProvider, "networkInfoProvider");
        Intrinsics.checkNotNullParameter(systemInfoProvider, "systemInfoProvider");
        Intrinsics.checkNotNullParameter(uploadSchedulerStrategy, "uploadSchedulerStrategy");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(benchmarkUploads, "benchmarkUploads");
        this.featureName = featureName;
        this.threadPoolExecutor = threadPoolExecutor;
        this.storage = storage;
        this.dataUploader = dataUploader;
        this.contextProvider = contextProvider;
        this.networkInfoProvider = networkInfoProvider;
        this.systemInfoProvider = systemInfoProvider;
        this.uploadSchedulerStrategy = uploadSchedulerStrategy;
        this.maxBatchesPerJob = i14;
        this.internalLogger = internalLogger;
        this.benchmarkUploads = benchmarkUploads;
    }

    /* renamed from: a */
    public final AbstractC57461k m179477a(DatadogContext context, BatchId batchId, List<RawBatchEvent> batch, byte[] batchMeta) {
        AbstractC57461k abstractC57461kMo179464a = this.dataUploader.mo179464a(context, batch, batchMeta, batchId);
        if (abstractC57461kMo179464a instanceof AbstractC57461k.i) {
            Iterator<T> it = batch.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += ((RawBatchEvent) it.next()).getData().length;
            }
            this.benchmarkUploads.m204459c(this.featureName, length);
        }
        this.storage.mo236840b(batchId, abstractC57461kMo179464a instanceof AbstractC57461k.h ? AbstractC65347g.b.f261856a : new AbstractC65347g.a(abstractC57461kMo179464a.getCom.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE java.lang.String()), !abstractC57461kMo179464a.getShouldRetry());
        return abstractC57461kMo179464a;
    }

    /* renamed from: b */
    public final AbstractC57461k m179478b(DatadogContext context) {
        BatchData batchDataMo236842d = this.storage.mo236842d();
        if (batchDataMo236842d != null) {
            return m179477a(context, batchDataMo236842d.getId(), batchDataMo236842d.m236852a(), batchDataMo236842d.getMetadata());
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m179479c() {
        return this.networkInfoProvider.getLastNetworkInfo().getConnectivity() != NetworkInfo.b.NETWORK_NOT_CONNECTED;
    }

    /* renamed from: d */
    public final boolean m179480d() {
        SystemInfo systemInfo = this.systemInfoProvider.getSystemInfo();
        return (systemInfo.getBatteryFullOrCharging() || systemInfo.getOnExternalPowerSource() || systemInfo.getBatteryLevel() > 10) && !systemInfo.getPowerSaveMode();
    }

    /* renamed from: e */
    public final void m179481e(long delayMs) {
        this.threadPoolExecutor.remove(this);
        C29924b.m89289b(this.threadPoolExecutor, this.featureName + ": data upload", delayMs, TimeUnit.MILLISECONDS, this.internalLogger, this);
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC57461k abstractC57461kM179478b;
        int i14 = 0;
        if (m179479c() && m179480d()) {
            DatadogContext context = this.contextProvider.getContext();
            int i15 = this.maxBatchesPerJob;
            do {
                this.benchmarkUploads.m204457a(this.featureName);
                i15--;
                abstractC57461kM179478b = m179478b(context);
                if (abstractC57461kM179478b != null) {
                    i14++;
                }
                if (i15 <= 0) {
                    break;
                }
            } while (abstractC57461kM179478b instanceof AbstractC57461k.i);
        } else {
            abstractC57461kM179478b = null;
        }
        m179481e(this.uploadSchedulerStrategy.mo101898a(this.featureName, i14, abstractC57461kM179478b != null ? Integer.valueOf(abstractC57461kM179478b.getCom.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE java.lang.String()) : null, abstractC57461kM179478b != null ? abstractC57461kM179478b.getThrowable() : null));
    }

    public /* synthetic */ RunnableC57452b(String str, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, InterfaceC75590o interfaceC75590o, InterfaceC57454d interfaceC57454d, InterfaceC43732a interfaceC43732a, InterfaceC72510c interfaceC72510c, InterfaceC8160i interfaceC8160i, InterfaceC34193h interfaceC34193h, int i14, InterfaceC6448a interfaceC6448a, C65343c c65343c, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, scheduledThreadPoolExecutor, interfaceC75590o, interfaceC57454d, interfaceC43732a, interfaceC72510c, interfaceC8160i, interfaceC34193h, i14, interfaceC6448a, (i15 & 1024) != 0 ? new C65343c(null, 1, null) : c65343c);
    }
}
