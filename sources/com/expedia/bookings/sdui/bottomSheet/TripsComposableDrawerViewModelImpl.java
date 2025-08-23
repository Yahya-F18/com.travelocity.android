package com.expedia.bookings.sdui.bottomSheet;

import androidx.view.AbstractC4088e0;
import androidx.view.C4089e1;
import androidx.view.C4103j0;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.MiscExtensionsKt;
import com.expedia.bookings.platformfeatures.result.DisplayError;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.sdui.TripsTopViewNavigationViewModel;
import com.expedia.bookings.sdui.factory.TripsDrawerFactory;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.cars.utils.ReqResponseLog;
import du3.C23268a;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;
import x43.InterfaceViewOnClickListenerC81572k;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: TripsComposableDrawerViewModel.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0019\u001a\u00020\u00182\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u00182\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u001b\u0010\u001d\u001a\u00020\u00182\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u00182\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0019\u0010 \u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00182\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010*\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00182\u0006\u0010,\u001a\u00020(H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00182\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0018H\u0016¢\u0006\u0004\b5\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010;R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010<R\u001c\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER$\u0010H\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030G0F0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010@R*\u0010I\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030G0F0A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010ER\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020(0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010@R \u0010L\u001a\b\u0012\u0004\u0012\u00020(0A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bM\u0010ER\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020N0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010@R \u0010P\u001a\b\u0012\u0004\u0012\u00020N0A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010C\u001a\u0004\bQ\u0010ER\u001c\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010R0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010@R\"\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010R0A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010C\u001a\u0004\bU\u0010ER \u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0V0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010@R&\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0V0A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010C\u001a\u0004\bY\u0010ER\u001e\u0010Z\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010@¨\u0006["}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsComposableDrawerViewModelImpl;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsComposableDrawerViewModel;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionObserver;", "tripsDrawerActionObserver", "Lcom/expedia/bookings/sdui/factory/TripsDrawerFactory;", "tripsDrawerFactory", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "networkStatusProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionHandler;", "actionHandler", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lxs3/b;", "compositeDisposable", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "tripsSnackbarViewModelFactory", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "<init>", "(Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionObserver;Lcom/expedia/bookings/sdui/factory/TripsDrawerFactory;Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionHandler;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lxs3/b;Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", ReqResponseLog.KEY_RESPONSE, "", "handleInitialResponse", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", "result", "handleActionResponse", "handleLoadingAndSuccess", "handleView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "handleDrawerResponse", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;)V", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "sduiToast", "handleToast", "(Lcom/expedia/bookings/data/sdui/SDUIToast;)V", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "snackbar", "", "isSuccess", "showToastMessage", "(Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;Z)V", "toggle", "showLoading", "(Z)V", "", "serializedRequestObject", "setupTripsDrawer", "(Ljava/lang/String;)V", "clear", "()V", "handleError", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionObserver;", "Lcom/expedia/bookings/sdui/factory/TripsDrawerFactory;", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionHandler;", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Landroidx/lifecycle/j0;", "Lx43/k;", "_header", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/e0;", "header", "Landroidx/lifecycle/e0;", "getHeader", "()Landroidx/lifecycle/e0;", "", "Lj23/d;", "_listItems", "listItems", "getListItems", "_displayLoading", "displayLoading", "getDisplayLoading", "Lcom/expedia/bookings/platformfeatures/result/DisplayError;", "_displayError", "displayError", "getDisplayError", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissValue;", "_showToastAndCloseSheet", "showToastAndCloseSheet", "getShowToastAndCloseSheet", "Lcom/expedia/bookings/androidcommon/utils/Event;", "_loginStateChanged", "loginStateChanged", "getLoginStateChanged", "cacheView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsComposableDrawerViewModelImpl extends TripsComposableDrawerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C4103j0<DisplayError> _displayError;

    @NotNull
    private final C4103j0<Boolean> _displayLoading;

    @NotNull
    private final C4103j0<InterfaceViewOnClickListenerC81572k> _header;

    @NotNull
    private final C4103j0<List<AbstractC36062d<?>>> _listItems;

    @NotNull
    private final C4103j0<Event<Boolean>> _loginStateChanged;

    @NotNull
    private final C4103j0<TripsDrawerDismissValue> _showToastAndCloseSheet;

    @NotNull
    private final TripsDrawerActionHandler actionHandler;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final C4103j0<EGResult<?>> cacheView;

    @NotNull
    private final AbstractC4088e0<DisplayError> displayError;

    @NotNull
    private final AbstractC4088e0<Boolean> displayLoading;

    @NotNull
    private final AbstractC4088e0<InterfaceViewOnClickListenerC81572k> header;

    @NotNull
    private final AbstractC4088e0<List<AbstractC36062d<?>>> listItems;

    @NotNull
    private final AbstractC4088e0<Event<Boolean>> loginStateChanged;

    @NotNull
    private final EGNetworkStatusProvider networkStatusProvider;

    @NotNull
    private final AbstractC4088e0<TripsDrawerDismissValue> showToastAndCloseSheet;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripsDrawerActionObserver tripsDrawerActionObserver;

    @NotNull
    private final TripsDrawerFactory tripsDrawerFactory;

    @NotNull
    private final TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory;

    /* compiled from: TripsComposableDrawerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl$1", m123675f = "TripsComposableDrawerViewModel.kt", m123676l = {68}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl$1 */
    public static final class C122161 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: TripsComposableDrawerViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl$1$1", m123675f = "TripsComposableDrawerViewModel.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<TripsAction, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TripsComposableDrawerViewModelImpl this$0;

            /* compiled from: TripsComposableDrawerViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            public /* synthetic */ class C894191 implements InterfaceC5606j, FunctionAdapter {
                final /* synthetic */ TripsComposableDrawerViewModelImpl $tmp0;

                public C894191(TripsComposableDrawerViewModelImpl tripsComposableDrawerViewModelImpl) {
                    this.$tmp0 = tripsComposableDrawerViewModelImpl;
                }

                public final Object emit(EGResult<?> eGResult, Continuation<? super Unit> continuation) {
                    Object objInvokeSuspend$handleActionResponse = AnonymousClass1.invokeSuspend$handleActionResponse(this.$tmp0, eGResult, continuation);
                    return objInvokeSuspend$handleActionResponse == C23268a.m68194g() ? objInvokeSuspend$handleActionResponse : Unit.f159932a;
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                        return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                    }
                    return false;
                }

                @Override // kotlin.jvm.internal.FunctionAdapter
                public final Function<?> getFunctionDelegate() {
                    return new AdaptedFunctionReference(2, this.$tmp0, TripsComposableDrawerViewModelImpl.class, "handleActionResponse", "handleActionResponse(Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", 4);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit((EGResult<?>) obj, (Continuation<? super Unit>) continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TripsComposableDrawerViewModelImpl tripsComposableDrawerViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = tripsComposableDrawerViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ Object invokeSuspend$handleActionResponse(TripsComposableDrawerViewModelImpl tripsComposableDrawerViewModelImpl, EGResult eGResult, Continuation continuation) {
                tripsComposableDrawerViewModelImpl.handleActionResponse(eGResult);
                return Unit.f159932a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(TripsAction tripsAction, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(tripsAction, continuation)).invokeSuspend(Unit.f159932a);
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r5.label
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r0 = r5.L$0
                    com.expedia.bookings.androidcommon.navigation.TripsAction r0 = (com.expedia.bookings.androidcommon.navigation.TripsAction) r0
                    kotlin.ResultKt.m122984b(r6)
                    goto L41
                L13:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L1b:
                    kotlin.ResultKt.m122984b(r6)
                    java.lang.Object r6 = r5.L$0
                    com.expedia.bookings.androidcommon.navigation.TripsAction r6 = (com.expedia.bookings.androidcommon.navigation.TripsAction) r6
                    com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl r1 = r5.this$0
                    com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionHandler r1 = com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl.access$getActionHandler$p(r1)
                    aw3.i r1 = r1.handle(r6)
                    if (r1 == 0) goto L42
                    com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl r3 = r5.this$0
                    com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl$1$1$1 r4 = new com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl$1$1$1
                    r4.<init>(r3)
                    r5.L$0 = r6
                    r5.label = r2
                    java.lang.Object r1 = r1.collect(r4, r5)
                    if (r1 != r0) goto L40
                    return r0
                L40:
                    r0 = r6
                L41:
                    r6 = r0
                L42:
                    com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl r0 = r5.this$0
                    com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionHandler r0 = com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl.access$getActionHandler$p(r0)
                    boolean r6 = r0.handleDismiss(r6)
                    if (r6 == 0) goto L58
                    com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl r5 = r5.this$0
                    androidx.lifecycle.j0 r5 = com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl.access$get_showToastAndCloseSheet$p(r5)
                    r6 = 0
                    r5.mo18675p(r6)
                L58:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl.C122161.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public C122161(Continuation<? super C122161> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsComposableDrawerViewModelImpl.this.new C122161(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<TripsAction> action = TripsComposableDrawerViewModelImpl.this.tripsDrawerActionObserver.getAction();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(TripsComposableDrawerViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(action, anonymousClass1, this) == objM68194g) {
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
            return ((C122161) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsComposableDrawerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl$setupTripsDrawer$1", m123675f = "TripsComposableDrawerViewModel.kt", m123676l = {89}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl$setupTripsDrawer$1 */
    public static final class C122181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TripsAction $action;
        int label;

        /* compiled from: TripsComposableDrawerViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl$setupTripsDrawer$1$1, reason: invalid class name */
        public /* synthetic */ class AnonymousClass1 implements InterfaceC5606j, FunctionAdapter {
            final /* synthetic */ TripsComposableDrawerViewModelImpl $tmp0;

            public AnonymousClass1(TripsComposableDrawerViewModelImpl tripsComposableDrawerViewModelImpl) {
                this.$tmp0 = tripsComposableDrawerViewModelImpl;
            }

            public final Object emit(EGResult<?> eGResult, Continuation<? super Unit> continuation) {
                Object objInvokeSuspend$handleInitialResponse = C122181.invokeSuspend$handleInitialResponse(this.$tmp0, eGResult, continuation);
                return objInvokeSuspend$handleInitialResponse == C23268a.m68194g() ? objInvokeSuspend$handleInitialResponse : Unit.f159932a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.$tmp0, TripsComposableDrawerViewModelImpl.class, "handleInitialResponse", "handleInitialResponse(Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((EGResult<?>) obj, (Continuation<? super Unit>) continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122181(TripsAction tripsAction, Continuation<? super C122181> continuation) {
            super(2, continuation);
            this.$action = tripsAction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$handleInitialResponse(TripsComposableDrawerViewModelImpl tripsComposableDrawerViewModelImpl, EGResult eGResult, Continuation continuation) {
            tripsComposableDrawerViewModelImpl.handleInitialResponse(eGResult);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsComposableDrawerViewModelImpl.this.new C122181(this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<EGResult<?>> interfaceC5604iHandle = TripsComposableDrawerViewModelImpl.this.actionHandler.handle(this.$action);
                if (interfaceC5604iHandle != null) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(TripsComposableDrawerViewModelImpl.this);
                    this.label = 1;
                    if (interfaceC5604iHandle.collect(anonymousClass1, this) == objM68194g) {
                        return objM68194g;
                    }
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
            return ((C122181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsComposableDrawerViewModelImpl(@NotNull TripsDrawerActionObserver tripsDrawerActionObserver, @NotNull TripsDrawerFactory tripsDrawerFactory, @NotNull EGNetworkStatusProvider networkStatusProvider, @NotNull StringSource stringSource, @NotNull TripsDrawerActionHandler actionHandler, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull C83961b compositeDisposable, @NotNull TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory, @NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(tripsDrawerActionObserver, "tripsDrawerActionObserver");
        Intrinsics.checkNotNullParameter(tripsDrawerFactory, "tripsDrawerFactory");
        Intrinsics.checkNotNullParameter(networkStatusProvider, "networkStatusProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(tripsSnackbarViewModelFactory, "tripsSnackbarViewModelFactory");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.tripsDrawerActionObserver = tripsDrawerActionObserver;
        this.tripsDrawerFactory = tripsDrawerFactory;
        this.networkStatusProvider = networkStatusProvider;
        this.stringSource = stringSource;
        this.actionHandler = actionHandler;
        this.tripsSnackbarViewModelFactory = tripsSnackbarViewModelFactory;
        this.analyticsLogger = analyticsLogger;
        C4103j0<InterfaceViewOnClickListenerC81572k> c4103j0 = new C4103j0<>();
        this._header = c4103j0;
        this.header = c4103j0;
        C4103j0<List<AbstractC36062d<?>>> c4103j02 = new C4103j0<>();
        this._listItems = c4103j02;
        this.listItems = c4103j02;
        C4103j0<Boolean> c4103j03 = new C4103j0<>();
        this._displayLoading = c4103j03;
        this.displayLoading = c4103j03;
        C4103j0<DisplayError> c4103j04 = new C4103j0<>();
        this._displayError = c4103j04;
        this.displayError = c4103j04;
        C4103j0<TripsDrawerDismissValue> c4103j05 = new C4103j0<>();
        this._showToastAndCloseSheet = c4103j05;
        this.showToastAndCloseSheet = c4103j05;
        C4103j0<Event<Boolean>> c4103j06 = new C4103j0<>();
        this._loginStateChanged = c4103j06;
        this.loginStateChanged = c4103j06;
        this.cacheView = new C4103j0<>();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C122161(null), 3, null);
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().distinctUntilChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TripsComposableDrawerViewModelImpl.this._loginStateChanged.mo18675p(new Event(it));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleActionResponse(EGResult<?> result) {
        if ((result instanceof EGResult.Loading) || (result instanceof EGResult.Success)) {
            handleLoadingAndSuccess(result);
        } else {
            if (!(result instanceof EGResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            handleError();
        }
        MiscExtensionsKt.getExhaustive(Unit.f159932a);
    }

    private final void handleDrawerResponse(SDUITripsDrawer response) {
        SDUIAnalytics impressionTracking;
        if (response != null && (impressionTracking = response.getImpressionTracking()) != null) {
            AnalyticsLogger.DefaultImpls.logEvent$default(this.analyticsLogger, impressionTracking, null, 2, null);
        }
        TripsDrawer tripsDrawerCreate = this.tripsDrawerFactory.create(response);
        if (tripsDrawerCreate != null) {
            this._header.mo18675p(tripsDrawerCreate.getHeader());
            this._listItems.mo18675p(tripsDrawerCreate.getListItems());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleInitialResponse(EGResult<?> response) {
        if ((response instanceof EGResult.Loading) || (response instanceof EGResult.Success)) {
            handleLoadingAndSuccess(response);
        } else {
            if (!(response instanceof EGResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            showLoading(false);
            this._displayError.mo18675p(new DisplayError.Visible(this.stringSource.fetch(C9867R.string.sdui_snackbar_error_default)));
        }
    }

    private final void handleLoadingAndSuccess(EGResult<?> result) {
        if (result instanceof EGResult.Loading) {
            if (((EGResult.Loading) result).getData() == null) {
                showLoading(true);
                return;
            }
            this.cacheView.mo18675p(result);
            handleView(result);
            showLoading(false);
            return;
        }
        if (result instanceof EGResult.Success) {
            EGResult<?> eGResultM18665f = this.cacheView.m18665f();
            if (!Intrinsics.m123810e(eGResultM18665f != null ? eGResultM18665f.getData() : null, ((EGResult.Success) result).getData())) {
                handleView(result);
            }
            showLoading(false);
        }
    }

    private final void handleToast(SDUIToast sduiToast) {
        if (sduiToast != null) {
            showToastMessage(this.tripsSnackbarViewModelFactory.create(sduiToast, null, null), true);
            SDUIAnalytics impressionTracking = sduiToast.getImpressionTracking();
            if (impressionTracking != null) {
                AnalyticsLogger.DefaultImpls.logEvent$default(this.analyticsLogger, impressionTracking, null, 2, null);
            }
        }
    }

    private final void handleView(EGResult<?> result) {
        if (result.getData() instanceof SDUITripsDrawer) {
            handleDrawerResponse((SDUITripsDrawer) result.getData());
        }
        if (result.getData() instanceof SDUIToast) {
            handleToast((SDUIToast) result.getData());
        }
    }

    private final void showLoading(boolean toggle) {
        this._displayLoading.mo18675p(Boolean.valueOf(toggle));
    }

    private final void showToastMessage(SnackbarViewModel snackbar, boolean isSuccess) {
        this._showToastAndCloseSheet.mo18675p(new TripsDrawerDismissValue(snackbar, isSuccess));
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerViewModel
    public void clear() {
        this._listItems.mo18675p(C41063f.m123527n());
        this._header.mo18675p(new TripsTopViewNavigationViewModel("", "", null, null, this.analyticsLogger));
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerViewModel
    @NotNull
    public AbstractC4088e0<DisplayError> getDisplayError() {
        return this.displayError;
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerViewModel
    @NotNull
    public AbstractC4088e0<Boolean> getDisplayLoading() {
        return this.displayLoading;
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerViewModel
    @NotNull
    public AbstractC4088e0<InterfaceViewOnClickListenerC81572k> getHeader() {
        return this.header;
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerViewModel
    @NotNull
    public AbstractC4088e0<List<AbstractC36062d<?>>> getListItems() {
        return this.listItems;
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerViewModel
    @NotNull
    public AbstractC4088e0<Event<Boolean>> getLoginStateChanged() {
        return this.loginStateChanged;
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerViewModel
    @NotNull
    public AbstractC4088e0<TripsDrawerDismissValue> getShowToastAndCloseSheet() {
        return this.showToastAndCloseSheet;
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerViewModel
    public void handleError() {
        showLoading(false);
        showToastMessage(new SnackbarViewModel(!this.networkStatusProvider.isOnline().getValue().booleanValue() ? this.stringSource.fetch(C9867R.string.sdui_snackbar_error_offline) : this.stringSource.fetch(C9867R.string.error_title_default_sdui), null, 0, null, null, null, 62, null), false);
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerViewModel
    public void setupTripsDrawer(@NotNull String serializedRequestObject) {
        Intrinsics.checkNotNullParameter(serializedRequestObject, "serializedRequestObject");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C122181((TripsAction) companion.mo175548b(TripsAction.INSTANCE.serializer(), serializedRequestObject), null), 3, null);
    }
}
