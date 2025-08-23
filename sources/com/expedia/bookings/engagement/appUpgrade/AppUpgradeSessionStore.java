package com.expedia.bookings.engagement.appUpgrade;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.account.presenter.Presenter;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.appUpgrade.AppUpgradeRemoteDataSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.webview.WebViewConstants;
import e12.SDUIAppUpgradeData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: AppUpgradeSessionStore.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeSessionStore;", "", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lxv3/k0;", "ioDispatcher", "Lcom/expedia/bookings/services/appUpgrade/AppUpgradeRemoteDataSource;", "appUpgradeRemoteDataSource", "Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeDataMapper;", "mapper", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "traceProvider", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lxv3/k0;Lcom/expedia/bookings/services/appUpgrade/AppUpgradeRemoteDataSource;Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeDataMapper;Lcom/expedia/analytics/tracking/trace/BexTraceProvider;)V", "", "shouldFetch", "()Z", "", "onLoad", "()V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lxv3/k0;", "Lcom/expedia/bookings/services/appUpgrade/AppUpgradeRemoteDataSource;", "Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeDataMapper;", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "Law3/d0;", "Le12/d;", "_appUpgradeSessionData", "Law3/d0;", "Law3/i0;", "getAppUpgradeSessionData", "()Law3/i0;", "appUpgradeSessionData", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppUpgradeSessionStore {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<SDUIAppUpgradeData> _appUpgradeSessionData;

    @NotNull
    private final AppUpgradeRemoteDataSource appUpgradeRemoteDataSource;

    @NotNull
    private final AbstractC84087k0 ioDispatcher;

    @NotNull
    private final AppUpgradeDataMapper mapper;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final BexTraceProvider traceProvider;

    /* compiled from: AppUpgradeSessionStore.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore$onLoad$1", m123675f = "AppUpgradeSessionStore.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME, WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT, 40}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore$onLoad$1 */
    public static final class C111821 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public C111821(Continuation<? super C111821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppUpgradeSessionStore.this.new C111821(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ba, code lost:
        
            if (r10.emit(null, r9) == r0) goto L43;
         */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0085 A[Catch: all -> 0x008e, TryCatch #1 {all -> 0x008e, blocks: (B:27:0x007d, B:29:0x0085, B:33:0x0094, B:23:0x0061), top: B:48:0x0061 }] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L43
                if (r1 == r4) goto L2b
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r10)
                goto Lbd
            L17:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1f:
                java.lang.Object r9 = r9.L$0
                com.expedia.analytics.tracking.trace.BexTrace r9 = (com.expedia.analytics.tracking.trace.BexTrace) r9
                kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Throwable -> L28
                goto La4
            L28:
                r10 = move-exception
                goto Laa
            L2b:
                java.lang.Object r1 = r9.L$2
                aw3.d0 r1 = (aw3.InterfaceC5595d0) r1
                java.lang.Object r2 = r9.L$1
                com.expedia.analytics.tracking.trace.BexTrace r2 = (com.expedia.analytics.tracking.trace.BexTrace) r2
                java.lang.Object r4 = r9.L$0
                com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore r4 = (com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore) r4
                kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Throwable -> L3f
                r8 = r4
                r4 = r10
                r10 = r2
                r2 = r8
                goto L7d
            L3f:
                r10 = move-exception
                r9 = r2
                goto Laa
            L43:
                kotlin.ResultKt.m122984b(r10)
                com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore r10 = com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.this
                boolean r10 = com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.access$shouldFetch(r10)
                if (r10 == 0) goto Lae
                com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore r10 = com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.this
                com.expedia.analytics.tracking.trace.BexTraceProvider r10 = com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.access$getTraceProvider$p(r10)
                com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore r1 = com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.this
                java.lang.String r2 = "AppStartupMeasurementEvent"
                java.lang.String r6 = "app_startup_bps_upgrade_fetch"
                com.expedia.analytics.tracking.trace.BexTrace r10 = r10.newTrace(r2, r6)
                r10.start()
                aw3.d0 r2 = com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.access$get_appUpgradeSessionData$p(r1)     // Catch: java.lang.Throwable -> L8e
                com.expedia.bookings.services.appUpgrade.AppUpgradeRemoteDataSource r6 = com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.access$getAppUpgradeRemoteDataSource$p(r1)     // Catch: java.lang.Throwable -> L8e
                kotlin.Unit r7 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L8e
                r9.L$0 = r1     // Catch: java.lang.Throwable -> L8e
                r9.L$1 = r10     // Catch: java.lang.Throwable -> L8e
                r9.L$2 = r2     // Catch: java.lang.Throwable -> L8e
                r9.label = r4     // Catch: java.lang.Throwable -> L8e
                java.lang.Object r4 = r6.fetch(r7, r9)     // Catch: java.lang.Throwable -> L8e
                if (r4 != r0) goto L7a
                goto Lbc
            L7a:
                r8 = r2
                r2 = r1
                r1 = r8
            L7d:
                ma.e r4 = (ma.C46469e) r4     // Catch: java.lang.Throwable -> L8e
                D extends ma.u0$a r4 = r4.data     // Catch: java.lang.Throwable -> L8e
                gl.a$i r4 = (gl.UpdateNotificationQuery.Data) r4     // Catch: java.lang.Throwable -> L8e
                if (r4 == 0) goto L93
                com.expedia.bookings.engagement.appUpgrade.AppUpgradeDataMapper r2 = com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.access$getMapper$p(r2)     // Catch: java.lang.Throwable -> L8e
                e12.d r2 = r2.mapToSDUIAppUpgradeData$engagement_release(r4)     // Catch: java.lang.Throwable -> L8e
                goto L94
            L8e:
                r9 = move-exception
                r8 = r10
                r10 = r9
                r9 = r8
                goto Laa
            L93:
                r2 = r5
            L94:
                r9.L$0 = r10     // Catch: java.lang.Throwable -> L8e
                r9.L$1 = r5     // Catch: java.lang.Throwable -> L8e
                r9.L$2 = r5     // Catch: java.lang.Throwable -> L8e
                r9.label = r3     // Catch: java.lang.Throwable -> L8e
                java.lang.Object r9 = r1.emit(r2, r9)     // Catch: java.lang.Throwable -> L8e
                if (r9 != r0) goto La3
                goto Lbc
            La3:
                r9 = r10
            La4:
                kotlin.Unit r10 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L28
                r9.stop()
                goto Lbd
            Laa:
                r9.stop()
                throw r10
            Lae:
                com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore r10 = com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.this
                aw3.d0 r10 = com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.access$get_appUpgradeSessionData$p(r10)
                r9.label = r2
                java.lang.Object r9 = r10.emit(r5, r9)
                if (r9 != r0) goto Lbd
            Lbc:
                return r0
            Lbd:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore.C111821.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C111821) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AppUpgradeSessionStore(@NotNull TnLEvaluator tnLEvaluator, @NotNull AbstractC84087k0 ioDispatcher, @NotNull AppUpgradeRemoteDataSource appUpgradeRemoteDataSource, @NotNull AppUpgradeDataMapper mapper, @NotNull BexTraceProvider traceProvider) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(appUpgradeRemoteDataSource, "appUpgradeRemoteDataSource");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(traceProvider, "traceProvider");
        this.tnLEvaluator = tnLEvaluator;
        this.ioDispatcher = ioDispatcher;
        this.appUpgradeRemoteDataSource = appUpgradeRemoteDataSource;
        this.mapper = mapper;
        this.traceProvider = traceProvider;
        this._appUpgradeSessionData = C5609k0.m25715b(1, 0, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldFetch() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.FORCE_UPGRADE_APP, true) || this.tnLEvaluator.isVariant(TnLMVTValue.RECOMMENDED_UPGRADE_APP, true);
    }

    @NotNull
    public final InterfaceC5605i0<SDUIAppUpgradeData> getAppUpgradeSessionData() {
        return this._appUpgradeSessionData;
    }

    public final void onLoad() {
        C84086k.m264625d(C84107p0.m264714a(this.ioDispatcher), null, null, new C111821(null), 3, null);
    }
}
