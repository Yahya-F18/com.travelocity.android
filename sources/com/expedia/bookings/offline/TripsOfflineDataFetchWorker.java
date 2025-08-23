package com.expedia.bookings.offline;

import android.content.Context;
import androidx.work.AbstractC4956u;
import androidx.work.C4945l;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.expedia.bookings.offline.foregroundinfo.ForegroundNotificationProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.offline.TripsInitiateOfflineResultRefreshHandler;
import com.expedia.offline.util.DeviceStateProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: TripsOfflineDataFetchWorker.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/offline/TripsOfflineDataFetchWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "Lcom/expedia/offline/TripsInitiateOfflineResultRefreshHandler;", "tripsOfflineDataFetchHandler", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/offline/util/DeviceStateProvider;", "deviceStateProvider", "Lcom/expedia/bookings/offline/foregroundinfo/ForegroundNotificationProvider;", "foregroundNotificationProvider", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/expedia/offline/TripsInitiateOfflineResultRefreshHandler;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/offline/util/DeviceStateProvider;Lcom/expedia/bookings/offline/foregroundinfo/ForegroundNotificationProvider;)V", "Landroidx/work/u$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/l;", "getForegroundInfo", "Landroid/content/Context;", "Lcom/expedia/offline/TripsInitiateOfflineResultRefreshHandler;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/offline/util/DeviceStateProvider;", "Lcom/expedia/bookings/offline/foregroundinfo/ForegroundNotificationProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripsOfflineDataFetchWorker extends CoroutineWorker {
    public static final int $stable = 8;

    @NotNull
    private final Context appContext;

    @NotNull
    private final DeviceStateProvider deviceStateProvider;

    @NotNull
    private final ForegroundNotificationProvider foregroundNotificationProvider;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TripsInitiateOfflineResultRefreshHandler tripsOfflineDataFetchHandler;

    /* compiled from: TripsOfflineDataFetchWorker.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.offline.TripsOfflineDataFetchWorker", m123675f = "TripsOfflineDataFetchWorker.kt", m123676l = {36, 42}, m123677m = "doWork")
    /* renamed from: com.expedia.bookings.offline.TripsOfflineDataFetchWorker$doWork$1 */
    public static final class C120631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C120631(Continuation<? super C120631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsOfflineDataFetchWorker.this.doWork(this);
        }
    }

    /* compiled from: TripsOfflineDataFetchWorker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Landroidx/work/u$a;", "<anonymous>", "(Lxv3/o0;)Landroidx/work/u$a;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.offline.TripsOfflineDataFetchWorker$doWork$2", m123675f = "TripsOfflineDataFetchWorker.kt", m123676l = {44, 48}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.offline.TripsOfflineDataFetchWorker$doWork$2 */
    public static final class C120642 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AbstractC4956u.a>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public C120642(Continuation<? super C120642> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsOfflineDataFetchWorker.this.new C120642(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0089 -> B:35:0x00a6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a2 -> B:34:0x00a3). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L37
                if (r1 == r3) goto L2b
                if (r1 != r2) goto L23
                int r1 = r8.I$1
                int r4 = r8.I$0
                java.lang.Object r5 = r8.L$2
                kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref.ObjectRef) r5
                java.lang.Object r6 = r8.L$1
                com.expedia.bookings.offline.TripsOfflineDataFetchWorker r6 = (com.expedia.bookings.offline.TripsOfflineDataFetchWorker) r6
                java.lang.Object r7 = r8.L$0
                kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
                kotlin.ResultKt.m122984b(r9)
                goto La3
            L23:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L2b:
                java.lang.Object r1 = r8.L$1
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r4 = r8.L$0
                kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
                kotlin.ResultKt.m122984b(r9)
                goto L69
            L37:
                kotlin.ResultKt.m122984b(r9)
                com.expedia.bookings.offline.TripsOfflineDataFetchWorker r9 = com.expedia.bookings.offline.TripsOfflineDataFetchWorker.this
                com.expedia.offline.util.DeviceStateProvider r9 = com.expedia.bookings.offline.TripsOfflineDataFetchWorker.access$getDeviceStateProvider$p(r9)
                boolean r9 = r9.isDeviceIdleMode()
                if (r9 == 0) goto L50
                androidx.work.u$a r8 = androidx.work.AbstractC4956u.a.m23594c()
                java.lang.String r9 = "success(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
                return r8
            L50:
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                com.expedia.bookings.offline.TripsOfflineDataFetchWorker r9 = com.expedia.bookings.offline.TripsOfflineDataFetchWorker.this
                com.expedia.offline.TripsInitiateOfflineResultRefreshHandler r9 = com.expedia.bookings.offline.TripsOfflineDataFetchWorker.access$getTripsOfflineDataFetchHandler$p(r9)
                r8.L$0 = r1
                r8.L$1 = r1
                r8.label = r3
                java.lang.Object r9 = r9.initiateOfflineResultRefresh(r8)
                if (r9 != r0) goto L68
                goto La1
            L68:
                r4 = r1
            L69:
                r1.f160328d = r9
                T r9 = r4.f160328d
                boolean r1 = r9 instanceof com.expedia.offline.OfflineResult.OfflineResultRetry
                if (r1 == 0) goto L74
                com.expedia.offline.OfflineResult$OfflineResultRetry r9 = (com.expedia.offline.OfflineResult.OfflineResultRetry) r9
                goto L75
            L74:
                r9 = 0
            L75:
                r1 = 0
                if (r9 == 0) goto L7d
                int r9 = r9.getRetryCount()
                goto L7e
            L7d:
                r9 = r1
            L7e:
                com.expedia.bookings.offline.TripsOfflineDataFetchWorker r5 = com.expedia.bookings.offline.TripsOfflineDataFetchWorker.this
                r6 = r5
                r5 = r4
                r4 = r9
            L83:
                if (r1 >= r4) goto La8
                T r9 = r5.f160328d
                boolean r9 = r9 instanceof com.expedia.offline.OfflineResult.OfflineResultRetry
                if (r9 == 0) goto La6
                com.expedia.offline.TripsInitiateOfflineResultRefreshHandler r9 = com.expedia.bookings.offline.TripsOfflineDataFetchWorker.access$getTripsOfflineDataFetchHandler$p(r6)
                r8.L$0 = r5
                r8.L$1 = r6
                r8.L$2 = r5
                r8.I$0 = r4
                r8.I$1 = r1
                r8.label = r2
                java.lang.Object r9 = r9.initiateOfflineResultRefresh(r8)
                if (r9 != r0) goto La2
            La1:
                return r0
            La2:
                r7 = r5
            La3:
                r5.f160328d = r9
                r5 = r7
            La6:
                int r1 = r1 + r3
                goto L83
            La8:
                T r8 = r5.f160328d
                com.expedia.offline.OfflineResult$OfflineResultSuccess r9 = com.expedia.offline.OfflineResult.OfflineResultSuccess.INSTANCE
                boolean r8 = kotlin.jvm.internal.Intrinsics.m123810e(r8, r9)
                if (r8 == 0) goto Lb7
                androidx.work.u$a r8 = androidx.work.AbstractC4956u.a.m23594c()
                goto Lbb
            Lb7:
                androidx.work.u$a r8 = androidx.work.AbstractC4956u.a.m23592a()
            Lbb:
                kotlin.jvm.internal.Intrinsics.m123812g(r8)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.offline.TripsOfflineDataFetchWorker.C120642.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super AbstractC4956u.a> continuation) {
            return ((C120642) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsOfflineDataFetchWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParams, @NotNull TripsInitiateOfflineResultRefreshHandler tripsOfflineDataFetchHandler, @NotNull SystemEventLogger systemEventLogger, @NotNull DeviceStateProvider deviceStateProvider, @NotNull ForegroundNotificationProvider foregroundNotificationProvider) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        Intrinsics.checkNotNullParameter(tripsOfflineDataFetchHandler, "tripsOfflineDataFetchHandler");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(deviceStateProvider, "deviceStateProvider");
        Intrinsics.checkNotNullParameter(foregroundNotificationProvider, "foregroundNotificationProvider");
        this.appContext = appContext;
        this.tripsOfflineDataFetchHandler = tripsOfflineDataFetchHandler;
        this.systemEventLogger = systemEventLogger;
        this.deviceStateProvider = deviceStateProvider;
        this.foregroundNotificationProvider = foregroundNotificationProvider;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b6, code lost:
    
        if (r0 != r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a> r14) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.offline.TripsOfflineDataFetchWorker.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public Object getForegroundInfo(@NotNull Continuation<? super C4945l> continuation) {
        return this.foregroundNotificationProvider.getForegroundInfo();
    }
}
