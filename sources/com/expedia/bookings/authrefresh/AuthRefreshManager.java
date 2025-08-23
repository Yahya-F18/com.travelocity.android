package com.expedia.bookings.authrefresh;

import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AuthRefreshManager.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/authrefresh/AuthRefreshManager;", "", "Lcom/expedia/bookings/authrefresh/AuthRefreshService;", "authRefreshService", "Lxv3/k0;", "mainCoroutineDispatcher", "ioCoroutineDispatcher", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lvt3/e;", "Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "authRefreshStatusSubject", "<init>", "(Lcom/expedia/bookings/authrefresh/AuthRefreshService;Lxv3/k0;Lxv3/k0;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lvt3/e;)V", "Lkotlin/Function1;", "", "refreshStatusCallback", "refresh", "(Lkotlin/jvm/functions/Function1;)V", "cancelRefresh", "()V", "Lcom/expedia/bookings/authrefresh/AuthRefreshService;", "Lxv3/k0;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lvt3/e;", "Lxv3/b2;", "currentJob", "Lxv3/b2;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AuthRefreshManager {
    public static final int $stable = 8;

    @NotNull
    private final AuthRefreshService authRefreshService;

    @NotNull
    private final AbstractC78335e<AuthRefreshStatus> authRefreshStatusSubject;

    @NotNull
    private final CoroutineHelper coroutineHelper;
    private InterfaceC84046b2 currentJob;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;

    /* compiled from: AuthRefreshManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.authrefresh.AuthRefreshManager$refresh$1", m123675f = "AuthRefreshManager.kt", m123676l = {29, 31}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.authrefresh.AuthRefreshManager$refresh$1 */
    public static final class C106741 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<AuthRefreshStatus, Unit> $refreshStatusCallback;
        int label;

        /* compiled from: AuthRefreshManager.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.authrefresh.AuthRefreshManager$refresh$1$1", m123675f = "AuthRefreshManager.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.authrefresh.AuthRefreshManager$refresh$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<AuthRefreshStatus, Unit> $refreshStatusCallback;
            final /* synthetic */ AuthRefreshStatus $status;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Function1<? super AuthRefreshStatus, Unit> function1, AuthRefreshStatus authRefreshStatus, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$refreshStatusCallback = function1;
                this.$status = authRefreshStatus;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$refreshStatusCallback, this.$status, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.$refreshStatusCallback.invoke(this.$status);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C106741(Function1<? super AuthRefreshStatus, Unit> function1, Continuation<? super C106741> continuation) {
            super(2, continuation);
            this.$refreshStatusCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthRefreshManager.this.new C106741(this.$refreshStatusCallback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        
            if (xv3.C84078i.m264606g(r1, r3, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L52
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L30
            L1e:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.bookings.authrefresh.AuthRefreshManager r7 = com.expedia.bookings.authrefresh.AuthRefreshManager.this
                com.expedia.bookings.authrefresh.AuthRefreshService r7 = com.expedia.bookings.authrefresh.AuthRefreshManager.access$getAuthRefreshService$p(r7)
                r6.label = r3
                java.lang.Object r7 = r7.refreshAndGetStatus(r6)
                if (r7 != r0) goto L30
                goto L51
            L30:
                com.expedia.bookings.platformfeatures.user.AuthRefreshStatus r7 = (com.expedia.bookings.platformfeatures.user.AuthRefreshStatus) r7
                com.expedia.bookings.authrefresh.AuthRefreshManager r1 = com.expedia.bookings.authrefresh.AuthRefreshManager.this
                vt3.e r1 = com.expedia.bookings.authrefresh.AuthRefreshManager.access$getAuthRefreshStatusSubject$p(r1)
                r1.onNext(r7)
                com.expedia.bookings.authrefresh.AuthRefreshManager r1 = com.expedia.bookings.authrefresh.AuthRefreshManager.this
                xv3.k0 r1 = com.expedia.bookings.authrefresh.AuthRefreshManager.access$getMainCoroutineDispatcher$p(r1)
                com.expedia.bookings.authrefresh.AuthRefreshManager$refresh$1$1 r3 = new com.expedia.bookings.authrefresh.AuthRefreshManager$refresh$1$1
                kotlin.jvm.functions.Function1<com.expedia.bookings.platformfeatures.user.AuthRefreshStatus, kotlin.Unit> r4 = r6.$refreshStatusCallback
                r5 = 0
                r3.<init>(r4, r7, r5)
                r6.label = r2
                java.lang.Object r6 = xv3.C84078i.m264606g(r1, r3, r6)
                if (r6 != r0) goto L52
            L51:
                return r0
            L52:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.authrefresh.AuthRefreshManager.C106741.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C106741) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AuthRefreshManager(@NotNull AuthRefreshService authRefreshService, @NotNull AbstractC84087k0 mainCoroutineDispatcher, @NotNull AbstractC84087k0 ioCoroutineDispatcher, @NotNull CoroutineHelper coroutineHelper, @NotNull AbstractC78335e<AuthRefreshStatus> authRefreshStatusSubject) {
        Intrinsics.checkNotNullParameter(authRefreshService, "authRefreshService");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(authRefreshStatusSubject, "authRefreshStatusSubject");
        this.authRefreshService = authRefreshService;
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
        this.coroutineHelper = coroutineHelper;
        this.authRefreshStatusSubject = authRefreshStatusSubject;
    }

    public final void cancelRefresh() {
        this.coroutineHelper.cancelJob(this.currentJob);
    }

    public final void refresh(@NotNull Function1<? super AuthRefreshStatus, Unit> refreshStatusCallback) {
        Intrinsics.checkNotNullParameter(refreshStatusCallback, "refreshStatusCallback");
        if (this.coroutineHelper.isJobActive(this.currentJob)) {
            return;
        }
        Log.m40552d("AUTH_REFRESH", "User is authenticated, performing refresh...");
        this.currentJob = C84086k.m264625d(C84107p0.m264714a(this.ioCoroutineDispatcher), null, null, new C106741(refreshStatusCallback, null), 3, null);
    }
}
