package of0;

import bf0.InterfaceC6448a;
import cg0.InterfaceC8160i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import gg0.C29924b;
import if0.InterfaceC34193h;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lf0.InterfaceC43732a;
import org.jetbrains.annotations.NotNull;
import tf0.InterfaceC72510c;
import uf0.InterfaceC75590o;

/* compiled from: DataUploadScheduler.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lof0/c;", "Lof0/j;", "", "featureName", "Luf0/o;", PlaceTypes.STORAGE, "Lof0/d;", "dataUploader", "Llf0/a;", "contextProvider", "Ltf0/c;", "networkInfoProvider", "Lcg0/i;", "systemInfoProvider", "Lif0/h;", "uploadSchedulerStrategy", "", "maxBatchesPerJob", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "scheduledThreadPoolExecutor", "Lbf0/a;", "internalLogger", "<init>", "(Ljava/lang/String;Luf0/o;Lof0/d;Llf0/a;Ltf0/c;Lcg0/i;Lif0/h;ILjava/util/concurrent/ScheduledThreadPoolExecutor;Lbf0/a;)V", "", "b", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbf0/a;", "Lof0/b;", "d", "Lof0/b;", "getRunnable$dd_sdk_android_core_release", "()Lof0/b;", "runnable", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: of0.c */
/* loaded from: classes17.dex */
public final class C57453c implements InterfaceC57460j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String featureName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RunnableC57452b runnable;

    public C57453c(@NotNull String featureName, @NotNull InterfaceC75590o storage, @NotNull InterfaceC57454d dataUploader, @NotNull InterfaceC43732a contextProvider, @NotNull InterfaceC72510c networkInfoProvider, @NotNull InterfaceC8160i systemInfoProvider, @NotNull InterfaceC34193h uploadSchedulerStrategy, int i14, @NotNull ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(dataUploader, "dataUploader");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(networkInfoProvider, "networkInfoProvider");
        Intrinsics.checkNotNullParameter(systemInfoProvider, "systemInfoProvider");
        Intrinsics.checkNotNullParameter(uploadSchedulerStrategy, "uploadSchedulerStrategy");
        Intrinsics.checkNotNullParameter(scheduledThreadPoolExecutor, "scheduledThreadPoolExecutor");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.featureName = featureName;
        this.scheduledThreadPoolExecutor = scheduledThreadPoolExecutor;
        this.internalLogger = internalLogger;
        this.runnable = new RunnableC57452b(featureName, scheduledThreadPoolExecutor, storage, dataUploader, contextProvider, networkInfoProvider, systemInfoProvider, uploadSchedulerStrategy, i14, internalLogger, null, 1024, null);
    }

    @Override // of0.InterfaceC57460j
    /* renamed from: a */
    public void mo179482a() {
        this.scheduledThreadPoolExecutor.remove(this.runnable);
    }

    @Override // of0.InterfaceC57460j
    /* renamed from: b */
    public void mo179483b() {
        C29924b.m89288a(this.scheduledThreadPoolExecutor, this.featureName + ": data upload", this.internalLogger, this.runnable);
    }
}
