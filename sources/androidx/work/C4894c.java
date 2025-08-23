package androidx.work;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p397l3.InterfaceC42819b;
import p567r8.C63825e;

/* compiled from: Configuration.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0003\u0007\f\u0010B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0007\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010)\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001a\u0010(R\u001f\u0010,\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010(R\u0019\u00101\u001a\u0004\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u0010\u00100R\u0017\u00106\u001a\u0002028G¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u0017\u00107\u001a\u0002028\u0006¢\u0006\f\n\u0004\b!\u00104\u001a\u0004\b.\u00105R\u0017\u00108\u001a\u0002028\u0006¢\u0006\f\n\u0004\b+\u00104\u001a\u0004\b&\u00105R\u0017\u00109\u001a\u0002028\u0006¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b\f\u00105R\u0017\u0010:\u001a\u0002028G¢\u0006\f\n\u0004\b\u0016\u00104\u001a\u0004\b*\u00105R\u0017\u0010>\u001a\u00020;8G¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006A"}, m122960d2 = {"Landroidx/work/c;", "", "Landroidx/work/c$a;", "builder", "<init>", "(Landroidx/work/c$a;)V", "Ljava/util/concurrent/Executor;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/concurrent/Executor;", "d", "()Ljava/util/concurrent/Executor;", "executor", "b", "m", "taskExecutor", "Landroidx/work/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/work/b;", "()Landroidx/work/b;", "clock", "Landroidx/work/j0;", "Landroidx/work/j0;", "n", "()Landroidx/work/j0;", "workerFactory", "Landroidx/work/o;", "e", "Landroidx/work/o;", PhoneLaunchActivity.TAG, "()Landroidx/work/o;", "inputMergerFactory", "Landroidx/work/d0;", "Landroidx/work/d0;", "k", "()Landroidx/work/d0;", "runnableScheduler", "Ll3/b;", "", "g", "Ll3/b;", "()Ll3/b;", "initializationExceptionHandler", "h", "l", "schedulingExceptionHandler", "", "i", "Ljava/lang/String;", "()Ljava/lang/String;", "defaultProcessName", "", "j", "I", "()I", "minimumLoggingLevel", "minJobSchedulerId", "maxJobSchedulerId", "contentUriTriggerWorkersLimit", "maxSchedulerLimit", "", "o", "Z", "isUsingDefaultTaskExecutor", "()Z", "p", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.c */
/* loaded from: classes12.dex */
public final class C4894c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Executor executor;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Executor taskExecutor;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4892b clock;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4942j0 workerFactory;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4948o inputMergerFactory;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4897d0 runnableScheduler;

    /* renamed from: g, reason: from kotlin metadata */
    public final InterfaceC42819b<Throwable> initializationExceptionHandler;

    /* renamed from: h, reason: from kotlin metadata */
    public final InterfaceC42819b<Throwable> schedulingExceptionHandler;

    /* renamed from: i, reason: from kotlin metadata */
    public final String defaultProcessName;

    /* renamed from: j, reason: from kotlin metadata */
    public final int minimumLoggingLevel;

    /* renamed from: k, reason: from kotlin metadata */
    public final int minJobSchedulerId;

    /* renamed from: l, reason: from kotlin metadata */
    public final int maxJobSchedulerId;

    /* renamed from: m, reason: from kotlin metadata */
    public final int contentUriTriggerWorkersLimit;

    /* renamed from: n, reason: from kotlin metadata */
    public final int maxSchedulerLimit;

    /* renamed from: o, reason: from kotlin metadata */
    public final boolean isUsingDefaultTaskExecutor;

    /* compiled from: Configuration.kt */
    @Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010#\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010\f\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010R$\u0010)\u001a\u0004\u0018\u00010$8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010%\u001a\u0004\b\u0012\u0010&\"\u0004\b'\u0010(R$\u00101\u001a\u0004\u0018\u00010*8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00108\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u00104\u001a\u0004\b+\u00105\"\u0004\b6\u00107R*\u0010<\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u00104\u001a\u0004\b:\u00105\"\u0004\b;\u00107R$\u0010C\u001a\u0004\u0018\u00010=8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b \u0010@\"\u0004\bA\u0010BR\"\u0010J\u001a\u00020D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\b9\u0010G\"\u0004\bH\u0010IR\"\u0010M\u001a\u00020D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010F\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR\"\u0010O\u001a\u00020D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010F\u001a\u0004\b>\u0010G\"\u0004\bN\u0010IR\"\u0010Q\u001a\u00020D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b:\u0010F\u001a\u0004\bE\u0010G\"\u0004\bP\u0010IR\"\u0010S\u001a\u00020D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010F\u001a\u0004\b\u0019\u0010G\"\u0004\bR\u0010I¨\u0006T"}, m122960d2 = {"Landroidx/work/c$a;", "", "<init>", "()V", "Landroidx/work/j0;", "workerFactory", "p", "(Landroidx/work/j0;)Landroidx/work/c$a;", "Landroidx/work/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/work/c;", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "e", "()Ljava/util/concurrent/Executor;", "setExecutor$work_runtime_release", "(Ljava/util/concurrent/Executor;)V", "executor", "b", "Landroidx/work/j0;", "o", "()Landroidx/work/j0;", "setWorkerFactory$work_runtime_release", "(Landroidx/work/j0;)V", "Landroidx/work/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/work/o;", "g", "()Landroidx/work/o;", "setInputMergerFactory$work_runtime_release", "(Landroidx/work/o;)V", "inputMergerFactory", "d", "n", "setTaskExecutor$work_runtime_release", "taskExecutor", "Landroidx/work/b;", "Landroidx/work/b;", "()Landroidx/work/b;", "setClock$work_runtime_release", "(Landroidx/work/b;)V", "clock", "Landroidx/work/d0;", PhoneLaunchActivity.TAG, "Landroidx/work/d0;", "l", "()Landroidx/work/d0;", "setRunnableScheduler$work_runtime_release", "(Landroidx/work/d0;)V", "runnableScheduler", "Ll3/b;", "", "Ll3/b;", "()Ll3/b;", "setInitializationExceptionHandler$work_runtime_release", "(Ll3/b;)V", "initializationExceptionHandler", "h", "m", "setSchedulingExceptionHandler$work_runtime_release", "schedulingExceptionHandler", "", "i", "Ljava/lang/String;", "()Ljava/lang/String;", "setDefaultProcessName$work_runtime_release", "(Ljava/lang/String;)V", "defaultProcessName", "", "j", "I", "()I", "setLoggingLevel$work_runtime_release", "(I)V", "loggingLevel", "k", "setMinJobSchedulerId$work_runtime_release", "minJobSchedulerId", "setMaxJobSchedulerId$work_runtime_release", "maxJobSchedulerId", "setMaxSchedulerLimit$work_runtime_release", "maxSchedulerLimit", "setContentUriTriggerWorkersLimit$work_runtime_release", "contentUriTriggerWorkersLimit", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.work.c$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public Executor executor;

        /* renamed from: b, reason: from kotlin metadata */
        public AbstractC4942j0 workerFactory;

        /* renamed from: c, reason: from kotlin metadata */
        public AbstractC4948o inputMergerFactory;

        /* renamed from: d, reason: from kotlin metadata */
        public Executor taskExecutor;

        /* renamed from: e, reason: from kotlin metadata */
        public InterfaceC4892b clock;

        /* renamed from: f, reason: from kotlin metadata */
        public InterfaceC4897d0 runnableScheduler;

        /* renamed from: g, reason: from kotlin metadata */
        public InterfaceC42819b<Throwable> initializationExceptionHandler;

        /* renamed from: h, reason: from kotlin metadata */
        public InterfaceC42819b<Throwable> schedulingExceptionHandler;

        /* renamed from: i, reason: from kotlin metadata */
        public String defaultProcessName;

        /* renamed from: k, reason: from kotlin metadata */
        public int minJobSchedulerId;

        /* renamed from: j, reason: from kotlin metadata */
        public int loggingLevel = 4;

        /* renamed from: l, reason: from kotlin metadata */
        public int maxJobSchedulerId = Integer.MAX_VALUE;

        /* renamed from: m, reason: from kotlin metadata */
        public int maxSchedulerLimit = 20;

        /* renamed from: n, reason: from kotlin metadata */
        public int contentUriTriggerWorkersLimit = C4896d.m23365c();

        @NotNull
        /* renamed from: a */
        public final C4894c m23346a() {
            return new C4894c(this);
        }

        /* renamed from: b, reason: from getter */
        public final InterfaceC4892b getClock() {
            return this.clock;
        }

        /* renamed from: c, reason: from getter */
        public final int getContentUriTriggerWorkersLimit() {
            return this.contentUriTriggerWorkersLimit;
        }

        /* renamed from: d, reason: from getter */
        public final String getDefaultProcessName() {
            return this.defaultProcessName;
        }

        /* renamed from: e, reason: from getter */
        public final Executor getExecutor() {
            return this.executor;
        }

        /* renamed from: f */
        public final InterfaceC42819b<Throwable> m23351f() {
            return this.initializationExceptionHandler;
        }

        /* renamed from: g, reason: from getter */
        public final AbstractC4948o getInputMergerFactory() {
            return this.inputMergerFactory;
        }

        /* renamed from: h, reason: from getter */
        public final int getLoggingLevel() {
            return this.loggingLevel;
        }

        /* renamed from: i, reason: from getter */
        public final int getMaxJobSchedulerId() {
            return this.maxJobSchedulerId;
        }

        /* renamed from: j, reason: from getter */
        public final int getMaxSchedulerLimit() {
            return this.maxSchedulerLimit;
        }

        /* renamed from: k, reason: from getter */
        public final int getMinJobSchedulerId() {
            return this.minJobSchedulerId;
        }

        /* renamed from: l, reason: from getter */
        public final InterfaceC4897d0 getRunnableScheduler() {
            return this.runnableScheduler;
        }

        /* renamed from: m */
        public final InterfaceC42819b<Throwable> m23358m() {
            return this.schedulingExceptionHandler;
        }

        /* renamed from: n, reason: from getter */
        public final Executor getTaskExecutor() {
            return this.taskExecutor;
        }

        /* renamed from: o, reason: from getter */
        public final AbstractC4942j0 getWorkerFactory() {
            return this.workerFactory;
        }

        @NotNull
        /* renamed from: p */
        public final a m23361p(@NotNull AbstractC4942j0 workerFactory) {
            Intrinsics.checkNotNullParameter(workerFactory, "workerFactory");
            this.workerFactory = workerFactory;
            return this;
        }
    }

    /* compiled from: Configuration.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m122960d2 = {"Landroidx/work/c$c;", "", "Landroidx/work/c;", "getWorkManagerConfiguration", "()Landroidx/work/c;", "workManagerConfiguration", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.work.c$c */
    public interface c {
        @NotNull
        C4894c getWorkManagerConfiguration();
    }

    public C4894c(@NotNull a builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Executor executor = builder.getExecutor();
        this.executor = executor == null ? C4896d.m23364b(false) : executor;
        this.isUsingDefaultTaskExecutor = builder.getTaskExecutor() == null;
        Executor taskExecutor = builder.getTaskExecutor();
        this.taskExecutor = taskExecutor == null ? C4896d.m23364b(true) : taskExecutor;
        InterfaceC4892b clock = builder.getClock();
        this.clock = clock == null ? new C4899e0() : clock;
        AbstractC4942j0 workerFactory = builder.getWorkerFactory();
        if (workerFactory == null) {
            workerFactory = AbstractC4942j0.getDefaultWorkerFactory();
            Intrinsics.checkNotNullExpressionValue(workerFactory, "getDefaultWorkerFactory()");
        }
        this.workerFactory = workerFactory;
        AbstractC4948o inputMergerFactory = builder.getInputMergerFactory();
        this.inputMergerFactory = inputMergerFactory == null ? C4959x.f27065a : inputMergerFactory;
        InterfaceC4897d0 runnableScheduler = builder.getRunnableScheduler();
        this.runnableScheduler = runnableScheduler == null ? new C63825e() : runnableScheduler;
        this.minimumLoggingLevel = builder.getLoggingLevel();
        this.minJobSchedulerId = builder.getMinJobSchedulerId();
        this.maxJobSchedulerId = builder.getMaxJobSchedulerId();
        this.maxSchedulerLimit = builder.getMaxSchedulerLimit();
        this.initializationExceptionHandler = builder.m23351f();
        this.schedulingExceptionHandler = builder.m23358m();
        this.defaultProcessName = builder.getDefaultProcessName();
        this.contentUriTriggerWorkersLimit = builder.getContentUriTriggerWorkersLimit();
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC4892b getClock() {
        return this.clock;
    }

    /* renamed from: b, reason: from getter */
    public final int getContentUriTriggerWorkersLimit() {
        return this.contentUriTriggerWorkersLimit;
    }

    /* renamed from: c, reason: from getter */
    public final String getDefaultProcessName() {
        return this.defaultProcessName;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Executor getExecutor() {
        return this.executor;
    }

    /* renamed from: e */
    public final InterfaceC42819b<Throwable> m23336e() {
        return this.initializationExceptionHandler;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final AbstractC4948o getInputMergerFactory() {
        return this.inputMergerFactory;
    }

    /* renamed from: g, reason: from getter */
    public final int getMaxJobSchedulerId() {
        return this.maxJobSchedulerId;
    }

    /* renamed from: h, reason: from getter */
    public final int getMaxSchedulerLimit() {
        return this.maxSchedulerLimit;
    }

    /* renamed from: i, reason: from getter */
    public final int getMinJobSchedulerId() {
        return this.minJobSchedulerId;
    }

    /* renamed from: j, reason: from getter */
    public final int getMinimumLoggingLevel() {
        return this.minimumLoggingLevel;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final InterfaceC4897d0 getRunnableScheduler() {
        return this.runnableScheduler;
    }

    /* renamed from: l */
    public final InterfaceC42819b<Throwable> m23343l() {
        return this.schedulingExceptionHandler;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final Executor getTaskExecutor() {
        return this.taskExecutor;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final AbstractC4942j0 getWorkerFactory() {
        return this.workerFactory;
    }
}
