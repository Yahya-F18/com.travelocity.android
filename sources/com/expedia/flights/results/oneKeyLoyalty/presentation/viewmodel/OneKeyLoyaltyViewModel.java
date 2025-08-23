package com.expedia.flights.results.oneKeyLoyalty.presentation.viewmodel;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.flights.results.oneKeyLoyalty.domain.OneKeyLoyaltyCardState;
import com.expedia.flights.results.oneKeyLoyalty.domain.dataModels.OneKeyLoyaltyCardContentRequest;
import com.expedia.flights.results.oneKeyLoyalty.domain.useCases.DisplayOneKeyContentUseCase;
import com.expedia.flights.results.oneKeyLoyalty.utils.OneKeyLoyaltyUtils;
import com.expedia.flights.shared.FlightsConstants;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PageLocationContextInput;
import md0.ak2;
import md0.qy0;
import md0.xx1;
import md0.zl2;
import nu.InsurtechExperienceDialogTrigger;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p655uw.OneKeyStandardMessagingCard;
import s72.UISPrimePageIdentity;
import ut3.C76443a;
import vs3.C78305b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: OneKeyLoyaltyViewModel.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ=\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0014\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010*R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010+R$\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lcom/expedia/flights/results/oneKeyLoyalty/presentation/viewmodel/OneKeyLoyaltyViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/flights/results/oneKeyLoyalty/domain/useCases/DisplayOneKeyContentUseCase;", "displayOneKeyContentUseCase", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "<init>", "(Lcom/expedia/flights/results/oneKeyLoyalty/domain/useCases/DisplayOneKeyContentUseCase;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "", "handleSignInSignOut", "()V", "Ls72/s;", "getPageIdentity", "()Ls72/s;", "Lmd0/xx1;", "lineOfBussiness", "Lmd0/ak2;", "packageType", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "tripType", "fetchOneKeyLoyaltyCardContent", "(Lmd0/xx1;Lmd0/ak2;Ljava/lang/Integer;Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;)V", "onCleared", "Lcom/expedia/flights/results/oneKeyLoyalty/domain/useCases/DisplayOneKeyContentUseCase;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Law3/e0;", "Lcom/expedia/flights/results/oneKeyLoyalty/domain/OneKeyLoyaltyCardState;", "_uiState", "Law3/e0;", "Law3/s0;", "uiState", "Law3/s0;", "getUiState", "()Law3/s0;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lmd0/xx1;", "Lmd0/ak2;", "", "dialogId", "Ljava/lang/String;", "getDialogId", "()Ljava/lang/String;", "setDialogId", "(Ljava/lang/String;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class OneKeyLoyaltyViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<OneKeyLoyaltyCardState> _uiState;

    @NotNull
    private final C83961b compositeDisposable;
    private String dialogId;

    @NotNull
    private final DisplayOneKeyContentUseCase displayOneKeyContentUseCase;

    @NotNull
    private xx1 lineOfBussiness;
    private ak2 packageType;

    @NotNull
    private final InterfaceC5625s0<OneKeyLoyaltyCardState> uiState;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    /* compiled from: OneKeyLoyaltyViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.oneKeyLoyalty.presentation.viewmodel.OneKeyLoyaltyViewModel$fetchOneKeyLoyaltyCardContent$1", m123675f = "OneKeyLoyaltyViewModel.kt", m123676l = {90}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.oneKeyLoyalty.presentation.viewmodel.OneKeyLoyaltyViewModel$fetchOneKeyLoyaltyCardContent$1 */
    public static final class C149381 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OneKeyLoyaltyCardContentRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C149381(OneKeyLoyaltyCardContentRequest oneKeyLoyaltyCardContentRequest, Continuation<? super C149381> continuation) {
            super(2, continuation);
            this.$request = oneKeyLoyaltyCardContentRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneKeyLoyaltyViewModel.this.new C149381(this.$request, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OneKeyStandardMessagingCard oneKeyStandardMessagingCard;
            List<OneKeyStandardMessagingCard.Button> listM240325b;
            OneKeyStandardMessagingCard.Button button;
            InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                DisplayOneKeyContentUseCase displayOneKeyContentUseCase = OneKeyLoyaltyViewModel.this.displayOneKeyContentUseCase;
                OneKeyLoyaltyCardContentRequest oneKeyLoyaltyCardContentRequest = this.$request;
                this.label = 1;
                obj = displayOneKeyContentUseCase.execute2(oneKeyLoyaltyCardContentRequest, (Continuation<? super EGResult<AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner>>) this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            EGResult eGResult = (EGResult) obj;
            if (eGResult instanceof EGResult.Success) {
                EGResult.Success success = (EGResult.Success) eGResult;
                OneKeyLoyaltyViewModel.this._uiState.setValue(new OneKeyLoyaltyCardState.Loaded((AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner) success.getData()));
                OneKeyLoyaltyViewModel oneKeyLoyaltyViewModel = OneKeyLoyaltyViewModel.this;
                AndroidOneKeyLoyaltyBannerQuery.OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = ((AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner) success.getData()).getElement().getOnEGDSStandardMessagingCard();
                oneKeyLoyaltyViewModel.setDialogId((onEGDSStandardMessagingCard == null || (oneKeyStandardMessagingCard = onEGDSStandardMessagingCard.getOneKeyStandardMessagingCard()) == null || (listM240325b = oneKeyStandardMessagingCard.m240325b()) == null || (button = (OneKeyStandardMessagingCard.Button) CollectionsKt.firstOrNull(listM240325b)) == null || (insurtechExperienceDialogTrigger = button.getInsurtechExperienceDialogTrigger()) == null) ? null : insurtechExperienceDialogTrigger.getInsurtechDialogId());
            } else if (!(eGResult instanceof EGResult.Error) && (eGResult instanceof EGResult.Loading)) {
                OneKeyLoyaltyViewModel.this._uiState.setValue(OneKeyLoyaltyCardState.Loading.INSTANCE);
            } else {
                OneKeyLoyaltyViewModel.this._uiState.setValue(OneKeyLoyaltyCardState.Empty.INSTANCE);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C149381) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public OneKeyLoyaltyViewModel(@NotNull DisplayOneKeyContentUseCase displayOneKeyContentUseCase, @NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(displayOneKeyContentUseCase, "displayOneKeyContentUseCase");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        this.displayOneKeyContentUseCase = displayOneKeyContentUseCase;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        InterfaceC5597e0<OneKeyLoyaltyCardState> interfaceC5597e0M25784a = C5629u0.m25784a(OneKeyLoyaltyCardState.Empty.INSTANCE);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = interfaceC5597e0M25784a;
        this.compositeDisposable = new C83961b();
        this.lineOfBussiness = xx1.f206406j;
        handleSignInSignOut();
    }

    public static /* synthetic */ void fetchOneKeyLoyaltyCardContent$default(OneKeyLoyaltyViewModel oneKeyLoyaltyViewModel, xx1 xx1Var, ak2 ak2Var, Integer num, FlightSearchParams.TripType tripType, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            num = 0;
        }
        if ((i14 & 8) != 0) {
            tripType = null;
        }
        oneKeyLoyaltyViewModel.fetchOneKeyLoyaltyCardContent(xx1Var, ak2Var, num, tripType);
    }

    private final void handleSignInSignOut() {
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().subscribeOn(C76443a.m239500d()).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.viewmodel.OneKeyLoyaltyViewModel.handleSignInSignOut.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.booleanValue()) {
                    OneKeyLoyaltyViewModel oneKeyLoyaltyViewModel = OneKeyLoyaltyViewModel.this;
                    OneKeyLoyaltyViewModel.fetchOneKeyLoyaltyCardContent$default(oneKeyLoyaltyViewModel, oneKeyLoyaltyViewModel.lineOfBussiness, OneKeyLoyaltyViewModel.this.packageType, null, null, 12, null);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    public final void fetchOneKeyLoyaltyCardContent(@NotNull xx1 lineOfBussiness, ak2 packageType, Integer legNumber, FlightSearchParams.TripType tripType) {
        Intrinsics.checkNotNullParameter(lineOfBussiness, "lineOfBussiness");
        this.lineOfBussiness = lineOfBussiness;
        this.packageType = packageType;
        this._uiState.setValue(OneKeyLoyaltyCardState.Loading.INSTANCE);
        qy0 flightPage = tripType != null ? OneKeyLoyaltyUtils.INSTANCE.getFlightPage(tripType, legNumber) : null;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C149381(new OneKeyLoyaltyCardContentRequest(companion.m146519c(Boolean.FALSE), zl2.f207722r, lineOfBussiness, packageType, new PageLocationContextInput(companion.m146519c(flightPage))), null), 3, null);
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final String getDialogId() {
        return this.dialogId;
    }

    @NotNull
    public final UISPrimePageIdentity getPageIdentity() {
        return new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.SEARCH.getValue(), UISConstants.UISPrimeProductType.FLIGHTS.getValue(), FlightsConstants.FLIGHTS_SEARCH_RESULTS);
    }

    @NotNull
    public final InterfaceC5625s0<OneKeyLoyaltyCardState> getUiState() {
        return this.uiState;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        this.compositeDisposable.dispose();
        super.onCleared();
    }

    public final void setDialogId(String str) {
        this.dialogId = str;
    }
}
