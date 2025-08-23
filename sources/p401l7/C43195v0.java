package p401l7;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SingleRunner.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0003\u000f\f\u0012B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m122960d2 = {"Ll7/v0;", "", "", "cancelPreviousInEqualPriority", "<init>", "(Z)V", "", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "b", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll7/v0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/v0$c;", "holder", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.v0 */
/* loaded from: classes12.dex */
public final class C43195v0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final c holder;

    /* compiled from: SingleRunner.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ll7/v0$a;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Ll7/v0;", "runner", "<init>", "(Ll7/v0;)V", "d", "Ll7/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll7/v0;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.v0$a */
    public static final class a extends CancellationException {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C43195v0 runner;

        public a(@NotNull C43195v0 runner) {
            Intrinsics.checkNotNullParameter(runner, "runner");
            this.runner = runner;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final C43195v0 getRunner() {
            return this.runner;
        }
    }

    /* compiled from: SingleRunner.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m122960d2 = {"Ll7/v0$c;", "", "Ll7/v0;", "singleRunner", "", "cancelPreviousInEqualPriority", "<init>", "(Ll7/v0;Z)V", "", "priority", "Lxv3/b2;", "job", "b", "(ILxv3/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll7/v0;", "Z", "Liw3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Liw3/a;", "mutex", "d", "Lxv3/b2;", "previous", "e", "I", "previousPriority", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l7.v0$c */
    public static final class c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C43195v0 singleRunner;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean cancelPreviousInEqualPriority;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC35699a mutex;

        /* renamed from: d, reason: from kotlin metadata */
        public InterfaceC84046b2 previous;

        /* renamed from: e, reason: from kotlin metadata */
        public int previousPriority;

        /* compiled from: SingleRunner.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.paging.SingleRunner$Holder", m123675f = "SingleRunner.kt", m123676l = {129}, m123677m = "onFinish")
        /* renamed from: l7.v0$c$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f172668d;

            /* renamed from: e */
            public Object f172669e;

            /* renamed from: f */
            public Object f172670f;

            /* renamed from: g */
            public /* synthetic */ Object f172671g;

            /* renamed from: i */
            public int f172673i;

            public a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f172671g = obj;
                this.f172673i |= Integer.MIN_VALUE;
                return c.this.m136353a(null, this);
            }
        }

        /* compiled from: SingleRunner.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.paging.SingleRunner$Holder", m123675f = "SingleRunner.kt", m123676l = {129, 100}, m123677m = "tryEnqueue")
        /* renamed from: l7.v0$c$b */
        public static final class b extends ContinuationImpl {

            /* renamed from: d */
            public Object f172674d;

            /* renamed from: e */
            public Object f172675e;

            /* renamed from: f */
            public Object f172676f;

            /* renamed from: g */
            public int f172677g;

            /* renamed from: h */
            public /* synthetic */ Object f172678h;

            /* renamed from: j */
            public int f172680j;

            public b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f172678h = obj;
                this.f172680j |= Integer.MIN_VALUE;
                return c.this.m136354b(0, null, this);
            }
        }

        public c(@NotNull C43195v0 singleRunner, boolean z14) {
            Intrinsics.checkNotNullParameter(singleRunner, "singleRunner");
            this.singleRunner = singleRunner;
            this.cancelPreviousInEqualPriority = z14;
            this.mutex = C35705g.m106817b(false, 1, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object m136353a(@org.jetbrains.annotations.NotNull xv3.InterfaceC84046b2 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof p401l7.C43195v0.c.a
                if (r0 == 0) goto L13
                r0 = r7
                l7.v0$c$a r0 = (p401l7.C43195v0.c.a) r0
                int r1 = r0.f172673i
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f172673i = r1
                goto L18
            L13:
                l7.v0$c$a r0 = new l7.v0$c$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f172671g
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f172673i
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L40
                if (r2 != r3) goto L38
                java.lang.Object r5 = r0.f172670f
                iw3.a r5 = (iw3.InterfaceC35699a) r5
                java.lang.Object r6 = r0.f172669e
                xv3.b2 r6 = (xv3.InterfaceC84046b2) r6
                java.lang.Object r0 = r0.f172668d
                l7.v0$c r0 = (p401l7.C43195v0.c) r0
                kotlin.ResultKt.m122984b(r7)
                r7 = r5
                r5 = r0
                goto L54
            L38:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L40:
                kotlin.ResultKt.m122984b(r7)
                iw3.a r7 = r5.mutex
                r0.f172668d = r5
                r0.f172669e = r6
                r0.f172670f = r7
                r0.f172673i = r3
                java.lang.Object r0 = r7.mo106785d(r4, r0)
                if (r0 != r1) goto L54
                return r1
            L54:
                xv3.b2 r0 = r5.previous     // Catch: java.lang.Throwable -> L5b
                if (r6 != r0) goto L5d
                r5.previous = r4     // Catch: java.lang.Throwable -> L5b
                goto L5d
            L5b:
                r5 = move-exception
                goto L65
            L5d:
                kotlin.Unit r5 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L5b
                r7.mo106786e(r4)
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            L65:
                r7.mo106786e(r4)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: p401l7.C43195v0.c.m136353a(xv3.b2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object m136354b(int r9, @org.jetbrains.annotations.NotNull xv3.InterfaceC84046b2 r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 194
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p401l7.C43195v0.c.m136354b(int, xv3.b2, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SingleRunner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.SingleRunner", m123675f = "SingleRunner.kt", m123676l = {49}, m123677m = "runInIsolation")
    /* renamed from: l7.v0$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f172681d;

        /* renamed from: e */
        public /* synthetic */ Object f172682e;

        /* renamed from: g */
        public int f172684g;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f172682e = obj;
            this.f172684g |= Integer.MIN_VALUE;
            return C43195v0.this.m136351b(0, null, this);
        }
    }

    /* compiled from: SingleRunner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.SingleRunner$runInIsolation$2", m123675f = "SingleRunner.kt", m123676l = {53, 59, Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE, Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: l7.v0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172685d;

        /* renamed from: e */
        public /* synthetic */ Object f172686e;

        /* renamed from: g */
        public final /* synthetic */ int f172688g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f172689h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(int i14, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f172688g = i14;
            this.f172689h = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            e eVar = C43195v0.this.new e(this.f172688g, this.f172689h, continuation);
            eVar.f172686e = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
        
            if (r8 != r0) goto L37;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [xv3.b2] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v8, types: [xv3.b2] */
        /* JADX WARN: Type inference failed for: r3v2, types: [l7.v0$c] */
        /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, kotlin.coroutines.Continuation, l7.v0$e] */
        /* JADX WARN: Type inference failed for: r8v1, types: [kotlin.coroutines.Continuation, l7.v0$e] */
        /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v15, types: [l7.v0$c] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f172685d
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L3c
                if (r1 == r5) goto L34
                if (r1 == r4) goto L2a
                if (r1 == r3) goto L25
                if (r1 == r2) goto L1c
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1c:
                java.lang.Object r8 = r8.f172686e
                java.lang.Throwable r8 = (java.lang.Throwable) r8
                kotlin.ResultKt.m122984b(r9)
                goto La0
            L25:
                kotlin.ResultKt.m122984b(r9)
                goto La1
            L2a:
                java.lang.Object r1 = r8.f172686e
                xv3.b2 r1 = (xv3.InterfaceC84046b2) r1
                kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L32
                goto L7c
            L32:
                r9 = move-exception
                goto L8e
            L34:
                java.lang.Object r1 = r8.f172686e
                xv3.b2 r1 = (xv3.InterfaceC84046b2) r1
                kotlin.ResultKt.m122984b(r9)
                goto L67
            L3c:
                kotlin.ResultKt.m122984b(r9)
                java.lang.Object r9 = r8.f172686e
                xv3.o0 r9 = (xv3.InterfaceC84103o0) r9
                kotlin.coroutines.CoroutineContext r9 = r9.getCoroutineContext()
                xv3.b2$b r1 = xv3.InterfaceC84046b2.INSTANCE
                kotlin.coroutines.CoroutineContext$Element r9 = r9.get(r1)
                if (r9 == 0) goto La4
                xv3.b2 r9 = (xv3.InterfaceC84046b2) r9
                l7.v0 r1 = p401l7.C43195v0.this
                l7.v0$c r1 = p401l7.C43195v0.m136349a(r1)
                int r6 = r8.f172688g
                r8.f172686e = r9
                r8.f172685d = r5
                java.lang.Object r1 = r1.m136354b(r6, r9, r8)
                if (r1 != r0) goto L64
                goto L9e
            L64:
                r7 = r1
                r1 = r9
                r9 = r7
            L67:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto La1
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r9 = r8.f172689h     // Catch: java.lang.Throwable -> L32
                r8.f172686e = r1     // Catch: java.lang.Throwable -> L32
                r8.f172685d = r4     // Catch: java.lang.Throwable -> L32
                java.lang.Object r9 = r9.invoke(r8)     // Catch: java.lang.Throwable -> L32
                if (r9 != r0) goto L7c
                goto L9e
            L7c:
                l7.v0 r9 = p401l7.C43195v0.this
                l7.v0$c r9 = p401l7.C43195v0.m136349a(r9)
                r2 = 0
                r8.f172686e = r2
                r8.f172685d = r3
                java.lang.Object r8 = r9.m136353a(r1, r8)
                if (r8 != r0) goto La1
                goto L9e
            L8e:
                l7.v0 r3 = p401l7.C43195v0.this
                l7.v0$c r3 = p401l7.C43195v0.m136349a(r3)
                r8.f172686e = r9
                r8.f172685d = r2
                java.lang.Object r8 = r3.m136353a(r1, r8)
                if (r8 != r0) goto L9f
            L9e:
                return r0
            L9f:
                r8 = r9
            La0:
                throw r8
            La1:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            La4:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "Internal error. coroutineScope should've created a job."
                r8.<init>(r9)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: p401l7.C43195v0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C43195v0() {
        this(false, 1, null);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m136350c(C43195v0 c43195v0, int i14, Function1 function1, Continuation continuation, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return c43195v0.m136351b(i14, function1, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m136351b(int r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof p401l7.C43195v0.d
            if (r0 == 0) goto L13
            r0 = r7
            l7.v0$d r0 = (p401l7.C43195v0.d) r0
            int r1 = r0.f172684g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f172684g = r1
            goto L18
        L13:
            l7.v0$d r0 = new l7.v0$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f172682e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f172684g
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f172681d
            l7.v0 r4 = (p401l7.C43195v0) r4
            kotlin.ResultKt.m122984b(r7)     // Catch: p401l7.C43195v0.a -> L2d
            goto L51
        L2d:
            r5 = move-exception
            goto L4b
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.m122984b(r7)
            l7.v0$e r7 = new l7.v0$e     // Catch: p401l7.C43195v0.a -> L2d
            r2 = 0
            r7.<init>(r5, r6, r2)     // Catch: p401l7.C43195v0.a -> L2d
            r0.f172681d = r4     // Catch: p401l7.C43195v0.a -> L2d
            r0.f172684g = r3     // Catch: p401l7.C43195v0.a -> L2d
            java.lang.Object r4 = xv3.C84107p0.m264718e(r7, r0)     // Catch: p401l7.C43195v0.a -> L2d
            if (r4 != r1) goto L51
            return r1
        L4b:
            l7.v0 r6 = r5.getRunner()
            if (r6 != r4) goto L54
        L51:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L54:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p401l7.C43195v0.m136351b(int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public C43195v0(boolean z14) {
        this.holder = new c(this, z14);
    }

    public /* synthetic */ C43195v0(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14);
    }
}
