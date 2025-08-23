package lr1;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lr1.AbstractC45098a;
import ma.AbstractC46506w0;
import md0.CheckoutOptionInput;
import md0.ContextInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.MoneyInput;
import md0.OfferTokenInput;
import md0.PropertyNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import p815zl.AndroidLodgingPrepareCheckoutMutation;
import rz2.C66892f0;
import sy.LodgingPrepareCheckoutAction;
import sy.Offer;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: PrepareCheckoutViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001-B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JX\u0010\u0017\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0010H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J^\u0010\u001d\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\r2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0088\u0001\u0010%\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\r2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\r2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0010H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, m122960d2 = {"Llr1/d;", "Landroidx/lifecycle/d1;", "Llr1/b;", "La03/j;", "sharedUIMutationsViewModel", "<init>", "(La03/j;)V", "Lmd0/u40;", "contextInput", "Lsy/ca;", "offer", "", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "", "", "groundTransportationToken", "Lkotlin/Function1;", "Llr1/a;", "Lkotlin/ParameterName;", "name", "state", "", "emission", "W0", "(Lmd0/u40;Lsy/ca;ZLjava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lmd0/t13;", "propertyNaturalKeysInput", "Lsy/b8;", "lodgingPrepareCheckoutAction", "S0", "(Lmd0/u40;Ljava/util/List;Lsy/b8;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lmd0/uc2;", "totalPriceMoneyInput", "Lmd0/i00;", UrlParamsAndKeys.optionsParam, "Lmd0/ng2;", "offersInputs", "q3", "(Lmd0/u40;Ljava/util/List;Lsy/b8;Ljava/util/List;Lmd0/uc2;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "d", "La03/j;", "e", "Z", "isLoading", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lr1.d */
/* loaded from: classes18.dex */
public final class C45101d extends AbstractC4086d1 implements InterfaceC45099b {

    /* renamed from: g */
    public static final int f181220g = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isLoading;

    /* compiled from: PrepareCheckoutViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.preparecheckout.PrepareCheckoutViewModelImpl$internalPrepareCheckout$clearLoadingDebounced$1", m123675f = "PrepareCheckoutViewModelImpl.kt", m123676l = {48}, m123677m = "invokeSuspend")
    /* renamed from: lr1.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f181223d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC45098a, Unit> f181224e;

        /* renamed from: f */
        public final /* synthetic */ C45101d f181225f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC45098a, Unit> function1, C45101d c45101d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f181224e = function1;
            this.f181225f = c45101d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f181224e, this.f181225f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f181223d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f181223d = 1;
                if (C84143y0.m264760b(500L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f181224e.invoke(new AbstractC45098a.Loading(false));
            this.f181225f.isLoading = false;
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C45101d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: r3 */
    public static final void m142366r3(C45101d c45101d, Function1<? super AbstractC45098a, Unit> function1) {
        C84086k.m264625d(C4089e1.m18680a(c45101d), null, null, new b(function1, c45101d, null), 3, null);
    }

    /* renamed from: s3 */
    public static final Unit m142367s3(Function1 function1, C45101d c45101d, LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction, AbstractC76863d result) {
        AbstractC45098a success;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Loading) {
            function1.invoke(new AbstractC45098a.Loading(c45101d.isLoading));
        } else if (result instanceof AbstractC76863d.Error) {
            function1.invoke(new AbstractC45098a.Error((AbstractC76863d.Error) result));
            m142366r3(c45101d, function1);
        } else {
            if (!(result instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC76863d.Success success2 = (AbstractC76863d.Success) result;
            AndroidLodgingPrepareCheckoutMutation.FailureReason failureReason = ((AndroidLodgingPrepareCheckoutMutation.Data) success2.mo240752a()).getPrepareCheckout().getFailureReason();
            if (failureReason != null) {
                success = new AbstractC45098a.Failure(failureReason.getDescription(), failureReason.getMessage());
            } else {
                AndroidLodgingPrepareCheckoutMutation.PrepareCheckout prepareCheckout = ((AndroidLodgingPrepareCheckoutMutation.Data) success2.mo240752a()).getPrepareCheckout();
                List<LodgingPrepareCheckoutAction.CheckoutOption> listM219287d = lodgingPrepareCheckoutAction != null ? lodgingPrepareCheckoutAction.m219287d() : null;
                if (listM219287d == null) {
                    listM219287d = C41063f.m123527n();
                }
                success = new AbstractC45098a.Success(C45102e.m142388t(prepareCheckout, listM219287d));
            }
            function1.invoke(success);
            m142366r3(c45101d, function1);
        }
        return Unit.f159932a;
    }

    @Override // lr1.InterfaceC45099b
    /* renamed from: S0 */
    public void mo142361S0(@NotNull ContextInput contextInput, @NotNull List<PropertyNaturalKeyInput> propertyNaturalKeysInput, @NotNull LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction, @NotNull List<String> groundTransportationToken, @NotNull Function1<? super AbstractC45098a, Unit> emission) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(propertyNaturalKeysInput, "propertyNaturalKeysInput");
        Intrinsics.checkNotNullParameter(lodgingPrepareCheckoutAction, "lodgingPrepareCheckoutAction");
        Intrinsics.checkNotNullParameter(groundTransportationToken, "groundTransportationToken");
        Intrinsics.checkNotNullParameter(emission, "emission");
        m142368q3(contextInput, propertyNaturalKeysInput, lodgingPrepareCheckoutAction, groundTransportationToken, C45102e.m142385q(lodgingPrepareCheckoutAction), C45102e.m142377i(lodgingPrepareCheckoutAction), C45102e.m142383o(lodgingPrepareCheckoutAction), emission);
    }

    @Override // lr1.InterfaceC45099b
    @Deprecated
    /* renamed from: W0 */
    public void mo142362W0(@NotNull ContextInput contextInput, @NotNull Offer offer, boolean shopWithPoints, @NotNull List<String> groundTransportationToken, @NotNull Function1<? super AbstractC45098a, Unit> emission) {
        Offer.Action1 action;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(groundTransportationToken, "groundTransportationToken");
        Intrinsics.checkNotNullParameter(emission, "emission");
        List<PropertyNaturalKeyInput> listM142392x = C45102e.m142392x(offer.m219436v());
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout = offer.getLodgingPrepareCheckout();
        m142368q3(contextInput, listM142392x, (lodgingPrepareCheckout == null || (action = lodgingPrepareCheckout.getAction()) == null) ? null : action.getLodgingPrepareCheckoutAction(), groundTransportationToken, C45102e.m142386r(offer, shopWithPoints), C45102e.m142378j(offer, shopWithPoints), C45102e.m142384p(offer), emission);
    }

    /* renamed from: q3 */
    public final void m142368q3(ContextInput contextInput, List<PropertyNaturalKeyInput> propertyNaturalKeysInput, final LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction, List<String> groundTransportationToken, MoneyInput totalPriceMoneyInput, List<CheckoutOptionInput> options, List<OfferTokenInput> offersInputs, final Function1<? super AbstractC45098a, Unit> emission) {
        AbstractC46506w0 abstractC46506w0M146519c;
        if (this.isLoading) {
            return;
        }
        this.isLoading = true;
        C0083j c0083j = this.sharedUIMutationsViewModel;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(propertyNaturalKeysInput);
        if (groundTransportationToken.isEmpty()) {
            abstractC46506w0M146519c = companion.m146517a();
        } else {
            List<String> list = groundTransportationToken;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new GroundTransfersNaturalKeyInput((String) it.next()));
            }
            abstractC46506w0M146519c = companion.m146519c(arrayList);
        }
        AbstractC46506w0 abstractC46506w0 = abstractC46506w0M146519c;
        AbstractC46506w0 abstractC46506w0M146517a = !groundTransportationToken.isEmpty() ? AbstractC46506w0.INSTANCE.m146517a() : AbstractC46506w0.INSTANCE.m146519c(totalPriceMoneyInput);
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        C0083j.m233s3(c0083j, new AndroidLodgingPrepareCheckoutMutation(contextInput, abstractC46506w0M146519c2, null, null, null, abstractC46506w0, abstractC46506w0M146517a, companion2.m146519c(options), companion2.m146519c(offersInputs), 28, null), null, new Function1() { // from class: lr1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C45101d.m142367s3(emission, this, lodgingPrepareCheckoutAction, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    public /* synthetic */ C45101d(C0083j c0083j, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C66892f0.m209686k() : c0083j);
    }

    public C45101d(@NotNull C0083j sharedUIMutationsViewModel) {
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
    }
}
