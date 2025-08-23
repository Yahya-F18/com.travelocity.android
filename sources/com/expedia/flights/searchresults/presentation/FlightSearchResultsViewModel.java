package com.expedia.flights.searchresults.presentation;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.searchresults.domain.FlightSearchResultInput;
import com.expedia.flights.searchresults.domain.FlightSearchResultState;
import com.expedia.flights.searchresults.domain.action.FlightSearchResultsAction;
import com.expedia.flights.searchresults.domain.template.FlightSearchResultsScreenTemplateState;
import com.expedia.flights.searchresults.navigation.FlightsNavigation;
import com.expedia.flights.searchresults.template.FlightSearchResultsTemplateProvider;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import du3.C23268a;
import fw3.C28469j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightSearchResultsViewModel.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00120\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\"0(8F¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020$0(8F¢\u0006\u0006\u001a\u0004\b.\u0010*R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020&0(8F¢\u0006\u0006\u001a\u0004\b0\u0010*¨\u00062"}, m122960d2 = {"Lcom/expedia/flights/searchresults/presentation/FlightSearchResultsViewModel;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/flights/searchresults/template/FlightSearchResultsTemplateProvider;", "templateProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "localeProvider", "<init>", "(Landroidx/lifecycle/s0;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/flights/searchresults/template/FlightSearchResultsTemplateProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;)V", "", "testCount", "", "updateInputState", "(I)V", "Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction;", "action", "Lkotlin/Function1;", "Lcom/expedia/flights/searchresults/navigation/FlightsNavigation;", "onNavAction", "onFlightSearchResultAction", "(Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "Law3/e0;", "", "_userLoginStateChanged", "Law3/e0;", "Lcom/expedia/flights/searchresults/domain/template/FlightSearchResultsScreenTemplateState;", "_screenTemplateState", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultInput;", "_inputState", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultState;", "_uiState", "Law3/s0;", "getUserLoginStateChanged", "()Law3/s0;", "userLoginStateChanged", "getScreenTemplateState", "screenTemplateState", "getInputState", "inputState", "getUiState", "uiState", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightSearchResultsViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<FlightSearchResultInput> _inputState;

    @NotNull
    private final InterfaceC5597e0<FlightSearchResultsScreenTemplateState> _screenTemplateState;

    @NotNull
    private final InterfaceC5597e0<FlightSearchResultState> _uiState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _userLoginStateChanged;

    @NotNull
    private final LocaleProvider localeProvider;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    /* compiled from: FlightSearchResultsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel$1", m123675f = "FlightSearchResultsViewModel.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel$1 */
    public static final class C151161 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserLoginStateChangeListener $userLoginStateChangeListener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C151161(UserLoginStateChangeListener userLoginStateChangeListener, Continuation<? super C151161> continuation) {
            super(2, continuation);
            this.$userLoginStateChangeListener = userLoginStateChangeListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C151161(this.$userLoginStateChangeListener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(this.$userLoginStateChangeListener.getUserLoginStateChanged()));
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Boolean) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C151161) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSearchResultsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel$onFlightSearchResultAction$1", m123675f = "FlightSearchResultsViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel$onFlightSearchResultAction$1 */
    public static final class C151171 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightSearchResultsAction $action;
        int label;
        final /* synthetic */ FlightSearchResultsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C151171(FlightSearchResultsAction flightSearchResultsAction, FlightSearchResultsViewModel flightSearchResultsViewModel, Continuation<? super C151171> continuation) {
            super(2, continuation);
            this.$action = flightSearchResultsAction;
            this.this$0 = flightSearchResultsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C151171(this.$action, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!(this.$action instanceof FlightSearchResultsAction.ToggleLoadingIndicator)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0._uiState.setValue(((FlightSearchResultsAction.ToggleLoadingIndicator) this.$action).isLoading() ? FlightSearchResultState.Loading.INSTANCE : FlightSearchResultState.Loaded.INSTANCE);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C151171) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSearchResultsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel$updateInputState$1", m123675f = "FlightSearchResultsViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel$updateInputState$1 */
    public static final class C151181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $testCount;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C151181(int i14, Continuation<? super C151181> continuation) {
            super(2, continuation);
            this.$testCount = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightSearchResultsViewModel.this.new C151181(this.$testCount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = FlightSearchResultsViewModel.this._inputState;
            int i14 = this.$testCount;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, FlightSearchResultInput.copy$default((FlightSearchResultInput) value, 0, i14, 1, null)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C151181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightSearchResultsViewModel(@NotNull C4135s0 savedStateHandle, @NotNull IBaseUserStateManager userStateManager, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull FlightSearchResultsTemplateProvider templateProvider, @NotNull TnLEvaluator tnlEvaluator, @NotNull LocaleProvider localeProvider) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(templateProvider, "templateProvider");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(localeProvider, "localeProvider");
        this.tnlEvaluator = tnlEvaluator;
        this.localeProvider = localeProvider;
        this._userLoginStateChanged = C5629u0.m25784a(Boolean.valueOf(userStateManager.isUserAuthenticated()));
        this._screenTemplateState = C5629u0.m25784a(templateProvider.getScreenTemplateState());
        int i14 = 0;
        this._inputState = C5629u0.m25784a(new FlightSearchResultInput(i14, i14, 3, null));
        this._uiState = C5629u0.m25784a(FlightSearchResultState.Loading.INSTANCE);
        String str = (String) savedStateHandle.m18773g("deeplink");
        C78546a.Companion aVar = C78546a.INSTANCE;
        String str2 = FlightSearchResultsViewModelKt.TAG;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
        aVar.m246645k(str2).mo246636a("Deeplink-> " + str, new Object[0]);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C151161(userLoginStateChangeListener, null), 3, null);
    }

    @NotNull
    public final InterfaceC5625s0<FlightSearchResultInput> getInputState() {
        return this._inputState;
    }

    @NotNull
    public final InterfaceC5625s0<FlightSearchResultsScreenTemplateState> getScreenTemplateState() {
        return this._screenTemplateState;
    }

    @NotNull
    public final InterfaceC5625s0<FlightSearchResultState> getUiState() {
        return this._uiState;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getUserLoginStateChanged() {
        return this._userLoginStateChanged;
    }

    public final void onFlightSearchResultAction(@NotNull FlightSearchResultsAction action, @NotNull Function1<? super FlightsNavigation, Unit> onNavAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onNavAction, "onNavAction");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C151171(action, this, null), 3, null);
    }

    public final void updateInputState(int testCount) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C151181(testCount, null), 3, null);
    }
}
