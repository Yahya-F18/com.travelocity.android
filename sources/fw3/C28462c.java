package fw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import du3.C23268a;
import fw3.C28462c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80857y;
import xs3.InterfaceC83962c;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84039a0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;
import zv3.InterfaceC88764w;

/* compiled from: RxScheduler.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001fJ+\u0010\n\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u000b\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¨\u0006 "}, m122960d2 = {"Lfw3/c;", "Lws3/y;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "delay", "Ljava/util/concurrent/TimeUnit;", "unit", "Lxs3/c;", PhoneLaunchActivity.TAG, "(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lxs3/c;", "Lws3/y$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lws3/y$c;", "", "toString", "()Ljava/lang/String;", "Lxv3/k0;", "Lxv3/k0;", "dispatcher", "Lxv3/a0;", "d", "Lxv3/a0;", "schedulerJob", "Lxv3/o0;", "e", "Lxv3/o0;", "scope", "", "workerCounter", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlinx-coroutines-rx3"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fw3.c */
/* loaded from: classes11.dex */
public final class C28462c extends AbstractC80857y {

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f105546f = AtomicLongFieldUpdater.newUpdater(C28462c.class, "workerCounter$volatile");

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84039a0 schedulerJob;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;
    private volatile /* synthetic */ long workerCounter$volatile;

    /* compiled from: RxScheduler.kt */
    @Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R0\u0010.\u001a\u001e\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160*\u0012\u0006\u0012\u0004\u0018\u00010+0)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lfw3/c$a;", "Lws3/y$c;", "", "counter", "Lxv3/k0;", "dispatcher", "Lxv3/b2;", "parentJob", "<init>", "(JLxv3/k0;Lxv3/b2;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "delay", "Ljava/util/concurrent/TimeUnit;", "unit", "Lxs3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lxs3/c;", "", "isDisposed", "()Z", "", "dispose", "()V", "", "toString", "()Ljava/lang/String;", "d", "J", "e", "Lxv3/k0;", "Lxv3/a0;", PhoneLaunchActivity.TAG, "Lxv3/a0;", "workerJob", "Lxv3/o0;", "g", "Lxv3/o0;", "workerScope", "Lzv3/g;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "h", "Lzv3/g;", "blockChannel", "kotlinx-coroutines-rx3"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fw3.c$a */
    public static final class a extends AbstractC80857y.c {

        /* renamed from: d, reason: from kotlin metadata */
        public final long counter;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final AbstractC84087k0 dispatcher;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84039a0 workerJob;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84103o0 workerScope;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC88748g<Function1<Continuation<? super Unit>, Object>> blockChannel;

        /* compiled from: RxScheduler.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "kotlinx.coroutines.rx3.DispatcherScheduler$DispatcherWorker$1", m123675f = "RxScheduler.kt", m123676l = {183, 78}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: fw3.c$a$a, reason: collision with other inner class name */
        public static final class C89706a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f105555d;

            /* renamed from: e */
            public Object f105556e;

            /* renamed from: f */
            public int f105557f;

            public C89706a(Continuation<? super C89706a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new C89706a(continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
            
                if (r7.invoke(r6) == r0) goto L26;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[Catch: all -> 0x001b, TryCatch #1 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x003e, B:22:0x004e, B:24:0x0056, B:27:0x0069, B:14:0x002d, B:17:0x003a), top: B:36:0x0008 }] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0069 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #1 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x003e, B:22:0x004e, B:24:0x0056, B:27:0x0069, B:14:0x002d, B:17:0x003a), top: B:36:0x0008 }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0066 -> B:8:0x0019). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r6.f105557f
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L31
                    if (r1 == r3) goto L25
                    if (r1 != r2) goto L1d
                    java.lang.Object r1 = r6.f105556e
                    zv3.i r1 = (zv3.InterfaceC88750i) r1
                    java.lang.Object r4 = r6.f105555d
                    zv3.v r4 = (zv3.InterfaceC88763v) r4
                    kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L1b
                L19:
                    r7 = r1
                    goto L3e
                L1b:
                    r6 = move-exception
                    goto L72
                L1d:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L25:
                    java.lang.Object r1 = r6.f105556e
                    zv3.i r1 = (zv3.InterfaceC88750i) r1
                    java.lang.Object r4 = r6.f105555d
                    zv3.v r4 = (zv3.InterfaceC88763v) r4
                    kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L1b
                    goto L4e
                L31:
                    kotlin.ResultKt.m122984b(r7)
                    fw3.c$a r7 = fw3.C28462c.a.this
                    zv3.g r4 = fw3.C28462c.a.m84791f(r7)
                    zv3.i r7 = r4.iterator()     // Catch: java.lang.Throwable -> L1b
                L3e:
                    r6.f105555d = r4     // Catch: java.lang.Throwable -> L1b
                    r6.f105556e = r7     // Catch: java.lang.Throwable -> L1b
                    r6.f105557f = r3     // Catch: java.lang.Throwable -> L1b
                    java.lang.Object r1 = r7.mo278881a(r6)     // Catch: java.lang.Throwable -> L1b
                    if (r1 != r0) goto L4b
                    goto L68
                L4b:
                    r5 = r1
                    r1 = r7
                    r7 = r5
                L4e:
                    java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L1b
                    boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L1b
                    if (r7 == 0) goto L69
                    java.lang.Object r7 = r1.next()     // Catch: java.lang.Throwable -> L1b
                    kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7     // Catch: java.lang.Throwable -> L1b
                    r6.f105555d = r4     // Catch: java.lang.Throwable -> L1b
                    r6.f105556e = r1     // Catch: java.lang.Throwable -> L1b
                    r6.f105557f = r2     // Catch: java.lang.Throwable -> L1b
                    java.lang.Object r7 = r7.invoke(r6)     // Catch: java.lang.Throwable -> L1b
                    if (r7 != r0) goto L19
                L68:
                    return r0
                L69:
                    kotlin.Unit r6 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L1b
                    r6 = 0
                    zv3.C88755n.m278954a(r4, r6)
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                L72:
                    throw r6     // Catch: java.lang.Throwable -> L73
                L73:
                    r7 = move-exception
                    zv3.C88755n.m278954a(r4, r6)
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: fw3.C28462c.a.C89706a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89706a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: Runnable.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: fw3.c$a$b */
        public static final class b implements Runnable {

            /* renamed from: e */
            public final /* synthetic */ Function1 f105560e;

            public b(Function1 function1) {
                this.f105560e = function1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.blockChannel.mo136338j(this.f105560e);
            }
        }

        public a(long j14, @NotNull AbstractC84087k0 abstractC84087k0, @NotNull InterfaceC84046b2 interfaceC84046b2) {
            this.counter = j14;
            this.dispatcher = abstractC84087k0;
            InterfaceC84039a0 interfaceC84039a0M264751a = C84137w2.m264751a(interfaceC84046b2);
            this.workerJob = interfaceC84039a0M264751a;
            InterfaceC84103o0 interfaceC84103o0M264714a = C84107p0.m264714a(interfaceC84039a0M264751a.plus(abstractC84087k0));
            this.workerScope = interfaceC84103o0M264714a;
            this.blockChannel = C88751j.m278926b(Integer.MAX_VALUE, null, null, 6, null);
            C84086k.m264625d(interfaceC84103o0M264714a, null, null, new C89706a(null), 3, null);
        }

        /* renamed from: g */
        public static final Runnable m84792g(a aVar, Function1 function1) {
            return aVar.new b(function1);
        }

        @Override // ws3.AbstractC80857y.c
        @NotNull
        /* renamed from: c */
        public InterfaceC83962c mo84793c(@NotNull Runnable block, long delay, @NotNull TimeUnit unit) {
            return C28472m.m84812f(this.workerScope, block, unit.toMillis(delay), new Function1() { // from class: fw3.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C28462c.a.m84792g(this.f105545d, (Function1) obj);
                }
            });
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            InterfaceC88764w.a.m278969a(this.blockChannel, null, 1, null);
            InterfaceC84046b2.a.m264439a(this.workerJob, null, 1, null);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return !C84107p0.m264720g(this.workerScope);
        }

        @NotNull
        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.dispatcher);
            sb4.append(" (worker ");
            sb4.append(this.counter);
            sb4.append(", ");
            sb4.append(isDisposed() ? "disposed" : AppMeasurementSdk.ConditionalUserProperty.ACTIVE);
            sb4.append(')');
            return sb4.toString();
        }
    }

    /* compiled from: RxScheduler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.rx3.DispatcherScheduler$scheduleDirect$1$1$1", m123675f = "RxScheduler.kt", m123676l = {56}, m123677m = "invokeSuspend")
    /* renamed from: fw3.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f105561d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f105562e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f105562e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f105562e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f105561d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.f105562e;
                this.f105561d = 1;
                if (function1.invoke(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Runnable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fw3.c$c */
    public static final class c implements Runnable {

        /* renamed from: e */
        public final /* synthetic */ Function1 f105564e;

        public c(Function1 function1) {
            this.f105564e = function1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C84086k.m264625d(C28462c.this.scope, null, null, new b(this.f105564e, null), 3, null);
        }
    }

    /* renamed from: k */
    public static final Runnable m84787k(C28462c c28462c, Function1 function1) {
        return c28462c.new c(function1);
    }

    @Override // ws3.AbstractC80857y
    @NotNull
    /* renamed from: c */
    public AbstractC80857y.c mo84788c() {
        return new a(f105546f.getAndIncrement(this), this.dispatcher, this.schedulerJob);
    }

    @Override // ws3.AbstractC80857y
    @NotNull
    /* renamed from: f */
    public InterfaceC83962c mo84789f(@NotNull Runnable block, long delay, @NotNull TimeUnit unit) {
        return C28472m.m84812f(this.scope, block, unit.toMillis(delay), new Function1() { // from class: fw3.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C28462c.m84787k(this.f105544d, (Function1) obj);
            }
        });
    }

    @NotNull
    public String toString() {
        return this.dispatcher.getName();
    }
}
