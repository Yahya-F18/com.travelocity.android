package on3;

import android.os.Looper;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.ExecutorService;
import kn3.C40948g;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashlyticsWorkers.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00112\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\t¨\u0006\u0012"}, m122960d2 = {"Lon3/f;", "", "Ljava/util/concurrent/ExecutorService;", "backgroundExecutorService", "blockingExecutorService", "<init>", "(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V", "Lon3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lon3/e;", "common", "b", "diskWrite", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dataCollect", "d", "network", "e", "com.google.firebase-firebase-crashlytics"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: on3.f */
/* loaded from: classes10.dex */
public final class C57977f {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static boolean f230561f;

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final ExecutorC57976e common;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final ExecutorC57976e diskWrite;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final ExecutorC57976e dataCollect;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final ExecutorC57976e network;

    /* compiled from: CrashlyticsWorkers.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ+\u0010\u0011\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001c\u001a\n \u0019*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lon3/f$a;", "", "<init>", "()V", "", "g", PhoneLaunchActivity.TAG, "e", "", "m", "()Z", "l", "k", "Lkotlin/Function0;", "isCorrectThread", "", "failureMessage", "h", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "enforcement", "Z", "i", "n", "(Z)V", "getEnforcement$annotations", "kotlin.jvm.PlatformType", "j", "()Ljava/lang/String;", "threadName", "com.google.firebase-firebase-crashlytics"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: on3.f$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: CrashlyticsWorkers.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: on3.f$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90034a extends FunctionReferenceImpl implements Function0<Boolean> {
            public C90034a(Object obj) {
                super(0, obj, Companion.class, "isBackgroundThread", "isBackgroundThread()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((Companion) this.receiver).m181343k());
            }
        }

        /* compiled from: CrashlyticsWorkers.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: on3.f$a$b */
        public static final class b extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final b f230566d = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Must be called on a background thread, was called on " + C57977f.INSTANCE.m181342j() + '.';
            }
        }

        /* compiled from: CrashlyticsWorkers.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: on3.f$a$c */
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Boolean> {
            public c(Object obj) {
                super(0, obj, Companion.class, "isBlockingThread", "isBlockingThread()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((Companion) this.receiver).m181344l());
            }
        }

        /* compiled from: CrashlyticsWorkers.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: on3.f$a$d */
        public static final class d extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final d f230567d = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Must be called on a blocking thread, was called on " + C57977f.INSTANCE.m181342j() + '.';
            }
        }

        /* compiled from: CrashlyticsWorkers.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: on3.f$a$e */
        public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Boolean> {
            public e(Object obj) {
                super(0, obj, Companion.class, "isNotMainThread", "isNotMainThread()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((Companion) this.receiver).m181345m());
            }
        }

        /* compiled from: CrashlyticsWorkers.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: on3.f$a$f */
        public static final class f extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final f f230568d = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Must not be called on a main thread, was called on " + C57977f.INSTANCE.m181342j() + '.';
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: e */
        public final void m181337e() {
            m181340h(new C90034a(this), b.f230566d);
        }

        @JvmStatic
        /* renamed from: f */
        public final void m181338f() {
            m181340h(new c(this), d.f230567d);
        }

        @JvmStatic
        /* renamed from: g */
        public final void m181339g() {
            m181340h(new e(this), f.f230568d);
        }

        /* renamed from: h */
        public final void m181340h(Function0<Boolean> isCorrectThread, Function0<String> failureMessage) {
            if (isCorrectThread.invoke().booleanValue()) {
                return;
            }
            C40948g.m122788f().m122790b(failureMessage.invoke());
            m181341i();
        }

        /* renamed from: i */
        public final boolean m181341i() {
            return C57977f.f230561f;
        }

        /* renamed from: j */
        public final String m181342j() {
            return Thread.currentThread().getName();
        }

        /* renamed from: k */
        public final boolean m181343k() {
            String threadName = m181342j();
            Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
            return StringsKt.m130301U(threadName, "Firebase Background Thread #", false, 2, null);
        }

        /* renamed from: l */
        public final boolean m181344l() {
            String threadName = m181342j();
            Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
            return StringsKt.m130301U(threadName, "Firebase Blocking Thread #", false, 2, null);
        }

        /* renamed from: m */
        public final boolean m181345m() {
            return !Looper.getMainLooper().isCurrentThread();
        }

        /* renamed from: n */
        public final void m181346n(boolean z14) {
            C57977f.f230561f = z14;
        }

        public Companion() {
        }
    }

    public C57977f(@NotNull ExecutorService backgroundExecutorService, @NotNull ExecutorService blockingExecutorService) {
        Intrinsics.checkNotNullParameter(backgroundExecutorService, "backgroundExecutorService");
        Intrinsics.checkNotNullParameter(blockingExecutorService, "blockingExecutorService");
        this.common = new ExecutorC57976e(backgroundExecutorService);
        this.diskWrite = new ExecutorC57976e(backgroundExecutorService);
        this.dataCollect = new ExecutorC57976e(backgroundExecutorService);
        this.network = new ExecutorC57976e(blockingExecutorService);
    }

    @JvmStatic
    /* renamed from: c */
    public static final void m181329c() {
        INSTANCE.m181337e();
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m181330d() {
        INSTANCE.m181338f();
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m181331e() {
        INSTANCE.m181339g();
    }

    /* renamed from: f */
    public static final void m181332f(boolean z14) {
        INSTANCE.m181346n(z14);
    }
}
