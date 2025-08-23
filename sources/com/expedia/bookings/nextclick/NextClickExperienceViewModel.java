package com.expedia.bookings.nextclick;

import android.app.Activity;
import android.content.Context;
import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.action.handler.DeepLinkEGActionHandler;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsKt;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import w62.AbstractC78922j;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import yt.PropertyTypesOffersQuery;

/* compiled from: NextClickExperienceViewModel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R$\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/nextclick/NextClickExperienceViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/nextclick/PropertyTypesOffersRepo;", "repo", "Lcom/expedia/bookings/androidcommon/action/handler/DeepLinkEGActionHandler;", "deepLinkActionHandler", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "Lxv3/k0;", "coroutineDispatcher", "<init>", "(Lcom/expedia/bookings/nextclick/PropertyTypesOffersRepo;Lcom/expedia/bookings/androidcommon/action/handler/DeepLinkEGActionHandler;Lcom/expedia/bookings/analytics/AnalyticsLogger;Lxv3/k0;)V", "Landroid/content/Context;", "context", "", "deepLink", "Lke/l;", "analytics", "", "handleDeepLink", "(Landroid/content/Context;Ljava/lang/String;Lke/l;)V", "propertyType", "requestPropertyTypesOffers", "(Ljava/lang/String;)V", "Lw62/j;", "action", "handleAction", "(Landroid/content/Context;Lw62/j;)V", "Lcom/expedia/bookings/nextclick/PropertyTypesOffersRepo;", "Lcom/expedia/bookings/androidcommon/action/handler/DeepLinkEGActionHandler;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Lxv3/k0;", "Law3/e0;", "Luz2/d;", "Lyt/b$b;", "_state", "Law3/e0;", "Law3/s0;", "state", "Law3/s0;", "getState", "()Law3/s0;", "value", "typeContext", "Ljava/lang/String;", "getTypeContext", "()Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NextClickExperienceViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<PropertyTypesOffersQuery.Data>> _state;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final AbstractC84087k0 coroutineDispatcher;

    @NotNull
    private final DeepLinkEGActionHandler deepLinkActionHandler;

    @NotNull
    private final PropertyTypesOffersRepo repo;

    @NotNull
    private final InterfaceC5625s0<AbstractC76863d<PropertyTypesOffersQuery.Data>> state;

    @NotNull
    private String typeContext;

    /* compiled from: NextClickExperienceViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.nextclick.NextClickExperienceViewModel$requestPropertyTypesOffers$1", m123675f = "NextClickExperienceViewModel.kt", m123676l = {43, 44, 44}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.nextclick.NextClickExperienceViewModel$requestPropertyTypesOffers$1 */
    public static final class C120231 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $propertyType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C120231(String str, Continuation<? super C120231> continuation) {
            super(2, continuation);
            this.$propertyType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NextClickExperienceViewModel.this.new C120231(this.$propertyType, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r1, r6) != r0) goto L21;
         */
        /* JADX WARN: Multi-variable type inference failed */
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
                r2 = 3
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L25
                if (r1 == r3) goto L21
                if (r1 == r4) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.m122984b(r7)
                goto L60
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                kotlin.ResultKt.m122984b(r7)
                goto L4e
            L21:
                kotlin.ResultKt.m122984b(r7)
                goto L3d
            L25:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.bookings.nextclick.NextClickExperienceViewModel r7 = com.expedia.bookings.nextclick.NextClickExperienceViewModel.this
                aw3.e0 r7 = com.expedia.bookings.nextclick.NextClickExperienceViewModel.access$get_state$p(r7)
                uz2.d$b r1 = new uz2.d$b
                r5 = 0
                r1.<init>(r5, r5, r4, r5)
                r6.label = r3
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L3d
                goto L5f
            L3d:
                com.expedia.bookings.nextclick.NextClickExperienceViewModel r7 = com.expedia.bookings.nextclick.NextClickExperienceViewModel.this
                com.expedia.bookings.nextclick.PropertyTypesOffersRepo r7 = com.expedia.bookings.nextclick.NextClickExperienceViewModel.access$getRepo$p(r7)
                java.lang.String r1 = r6.$propertyType
                r6.label = r4
                java.lang.Object r7 = r7.getPropertyTypesOffers(r1, r6)
                if (r7 != r0) goto L4e
                goto L5f
            L4e:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                com.expedia.bookings.nextclick.NextClickExperienceViewModel$requestPropertyTypesOffers$1$1 r1 = new com.expedia.bookings.nextclick.NextClickExperienceViewModel$requestPropertyTypesOffers$1$1
                com.expedia.bookings.nextclick.NextClickExperienceViewModel r3 = com.expedia.bookings.nextclick.NextClickExperienceViewModel.this
                r1.<init>()
                r6.label = r2
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.nextclick.NextClickExperienceViewModel.C120231.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C120231) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ NextClickExperienceViewModel(PropertyTypesOffersRepo propertyTypesOffersRepo, DeepLinkEGActionHandler deepLinkEGActionHandler, AnalyticsLogger analyticsLogger, AbstractC84087k0 abstractC84087k0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(propertyTypesOffersRepo, deepLinkEGActionHandler, analyticsLogger, (i14 & 8) != 0 ? C84060e1.m264495b() : abstractC84087k0);
    }

    private final void handleDeepLink(Context context, String deepLink, ClientSideAnalytics analytics) {
        DeepLinkEGActionHandler deepLinkEGActionHandler = this.deepLinkActionHandler;
        String strM120731d = analytics != null ? analytics.getLinkName() : null;
        if (strM120731d == null) {
            strM120731d = "";
        }
        String strM120732e = analytics != null ? analytics.getReferrerId() : null;
        deepLinkEGActionHandler.handleAction(new DeepLinkAction(deepLink, new SDUIAnalytics(strM120731d, strM120732e != null ? strM120732e : "", SDUIAnalyticsKt.toSDUIEventType(analytics != null ? analytics.getEventType() : null), (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null)), context, null, null);
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<PropertyTypesOffersQuery.Data>> getState() {
        return this.state;
    }

    @NotNull
    public final String getTypeContext() {
        return this.typeContext;
    }

    public final void handleAction(@NotNull Context context, @NotNull AbstractC78922j action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof AbstractC78922j.Theme)) {
            if (action instanceof AbstractC78922j.MoreProperties) {
                AbstractC78922j.MoreProperties bVar = (AbstractC78922j.MoreProperties) action;
                handleDeepLink(context, bVar.getUrl(), bVar.getClickedAnalytics());
                return;
            } else if (action instanceof AbstractC78922j.PropertyDetails) {
                AbstractC78922j.PropertyDetails cVar = (AbstractC78922j.PropertyDetails) action;
                handleDeepLink(context, cVar.getUrl(), cVar.getClickedAnalytics());
                return;
            } else {
                if (!(action instanceof AbstractC78922j.Close)) {
                    throw new NoWhenBranchMatchedException();
                }
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
        }
        AbstractC78922j.Theme dVar = (AbstractC78922j.Theme) action;
        String strM247782b = dVar.getType();
        if (strM247782b == null) {
            handleDeepLink(context, dVar.getUrl(), dVar.getClickedAnalytics());
            return;
        }
        AnalyticsLogger analyticsLogger = this.analyticsLogger;
        ClientSideAnalytics c40191lM247781a = dVar.getClickedAnalytics();
        String strM120731d = c40191lM247781a != null ? c40191lM247781a.getLinkName() : null;
        if (strM120731d == null) {
            strM120731d = "";
        }
        ClientSideAnalytics c40191lM247781a2 = dVar.getClickedAnalytics();
        String strM120732e = c40191lM247781a2 != null ? c40191lM247781a2.getReferrerId() : null;
        String str = strM120732e != null ? strM120732e : "";
        ClientSideAnalytics c40191lM247781a3 = dVar.getClickedAnalytics();
        AnalyticsLogger.DefaultImpls.logEvent$default(analyticsLogger, new SDUIAnalytics(strM120731d, str, SDUIAnalyticsKt.toSDUIEventType(c40191lM247781a3 != null ? c40191lM247781a3.getEventType() : null), (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null), null, 2, null);
        requestPropertyTypesOffers(strM247782b);
    }

    public final void requestPropertyTypesOffers(@NotNull String propertyType) {
        Intrinsics.checkNotNullParameter(propertyType, "propertyType");
        this.typeContext = propertyType;
        C84086k.m264625d(C84107p0.m264714a(this.coroutineDispatcher), null, null, new C120231(propertyType, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NextClickExperienceViewModel(@NotNull PropertyTypesOffersRepo repo, @NotNull DeepLinkEGActionHandler deepLinkActionHandler, @NotNull AnalyticsLogger analyticsLogger, @NotNull AbstractC84087k0 coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(deepLinkActionHandler, "deepLinkActionHandler");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.repo = repo;
        this.deepLinkActionHandler = deepLinkActionHandler;
        this.analyticsLogger = analyticsLogger;
        this.coroutineDispatcher = coroutineDispatcher;
        InterfaceC5597e0<AbstractC76863d<PropertyTypesOffersQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0));
        this._state = interfaceC5597e0M25784a;
        this.state = C5608k.m25678b(interfaceC5597e0M25784a);
        this.typeContext = "";
    }
}
