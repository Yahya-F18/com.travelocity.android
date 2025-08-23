package ok0;

import aw3.InterfaceC5604i;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import be.ApplyCouponMutation;
import be.CouponRedemptionQuery;
import be.RemoveCouponMutation;
import bh.LegalDisclaimerMessageQuery;
import bh.LegalImportantInfoQuery;
import bh.RulesAndRestrictionsQuery;
import com.expedia.bookings.apollographql.Checkout.AbandonBookingMutation;
import com.expedia.bookings.apollographql.Checkout.CheckoutBookMutation;
import com.expedia.bookings.apollographql.Checkout.GetSessionInfoQuery;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import ni.CreatePaymentTokenizationMutation;
import ni.PaymentModuleQuery;
import ni.SelectPaymentMethodMutation;
import ni.UpdatePaymentMethodMutation;
import org.jetbrains.annotations.NotNull;
import p181di.CreditCardApplicationPlacementQuery;
import p207ed.ConfirmationSummaryQuery;
import p212ek.SmartFormMutation;
import p212ek.SmartFormQuery;
import p287hd.PaymentConflictingSheetQuery;
import p320ii.OneKeyCashBurnToggleMutation;
import p320ii.OneKeyCheckoutBurnQuery;
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;
import p352jk.SpecialRequestQuery;
import p518pu.InsuranceQuery;
import p518pu.UpdateInsurtechMutation;
import p539qh.LoyaltyEarnCalculationDetailsQuery;
import p539qh.LoyaltySaveYourWayBannerCardMutation;
import p671vh.MessageModuleQuery;
import p671vh.NewMessageModuleQuery;
import p735xc.CheckoutDetailsBookButtonQuery;
import p741xi.ProductSummaryQuery;
import p815zl.AndroidLodgingPrepareCheckoutMutation;
import si.PriceDetailsQuery;
import ve.ApplyPaymentMethodMutation;
import ve.GiftCardQuery;
import ve.RemovePaymentMethodMutation;

/* compiled from: CheckoutHeaderInterceptor.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0010\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lok0/a;", "Lbb/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "Lma/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/d;)Lma/d$a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ok0.a */
/* loaded from: classes17.dex */
public final class C57832a implements InterfaceC6282a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnLEvaluator;

    public C57832a(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    /* renamed from: a */
    public final <D extends InterfaceC46502u0.a> C46467d.a<D> m180923a(C46467d<D> request) {
        InterfaceC46502u0<D> interfaceC46502u0M146376g = request.m146376g();
        if (!(interfaceC46502u0M146376g instanceof AndroidPropertyCheckoutPrepareCheckoutMutation) && !(interfaceC46502u0M146376g instanceof AndroidLodgingPrepareCheckoutMutation) && !(interfaceC46502u0M146376g instanceof CheckoutBookMutation) && !(interfaceC46502u0M146376g instanceof AbandonBookingMutation) && !(interfaceC46502u0M146376g instanceof GetSessionInfoQuery) && !(interfaceC46502u0M146376g instanceof ConfirmationSummaryQuery) && !(interfaceC46502u0M146376g instanceof CheckoutDetailsBookButtonQuery) && !(interfaceC46502u0M146376g instanceof PaymentConflictingSheetQuery) && !(interfaceC46502u0M146376g instanceof ApplyCouponMutation) && !(interfaceC46502u0M146376g instanceof CouponRedemptionQuery) && !(interfaceC46502u0M146376g instanceof RemoveCouponMutation) && !(interfaceC46502u0M146376g instanceof ApplyPaymentMethodMutation) && !(interfaceC46502u0M146376g instanceof GiftCardQuery) && !(interfaceC46502u0M146376g instanceof RemovePaymentMethodMutation) && !(interfaceC46502u0M146376g instanceof LegalImportantInfoQuery) && !(interfaceC46502u0M146376g instanceof LegalDisclaimerMessageQuery) && !(interfaceC46502u0M146376g instanceof RulesAndRestrictionsQuery) && !(interfaceC46502u0M146376g instanceof LoyaltyEarnCalculationDetailsQuery) && !(interfaceC46502u0M146376g instanceof LoyaltySaveYourWayBannerCardMutation) && !(interfaceC46502u0M146376g instanceof MessageModuleQuery) && !(interfaceC46502u0M146376g instanceof NewMessageModuleQuery) && !(interfaceC46502u0M146376g instanceof CreditCardApplicationPlacementQuery) && !(interfaceC46502u0M146376g instanceof OneKeyCashBurnToggleMutation) && !(interfaceC46502u0M146376g instanceof OneKeyCheckoutBurnQuery) && !(interfaceC46502u0M146376g instanceof CreatePaymentTokenizationMutation) && !(interfaceC46502u0M146376g instanceof PaymentModuleQuery) && !(interfaceC46502u0M146376g instanceof SelectPaymentMethodMutation) && !(interfaceC46502u0M146376g instanceof UpdatePaymentMethodMutation) && !(interfaceC46502u0M146376g instanceof PriceDetailsQuery) && !(interfaceC46502u0M146376g instanceof ProductSummaryQuery) && !(interfaceC46502u0M146376g instanceof SmartFormQuery) && !(interfaceC46502u0M146376g instanceof SmartFormMutation) && !(interfaceC46502u0M146376g instanceof SpecialRequestQuery) && !(interfaceC46502u0M146376g instanceof InsuranceQuery) && !(interfaceC46502u0M146376g instanceof UpdateInsurtechMutation)) {
            return null;
        }
        C46467d.a<D> aVarM146381l = request.m146381l();
        aVarM146381l.m146384c("clientSource", "ecomm-mcko-clients");
        return aVarM146381l;
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        InterfaceC5604i<C46469e<D>> interfaceC5604iMo27580a;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (!TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.MODERN_CHECKOUT_SESSION_STICKINESS, false, 2, null)) {
            return chain.mo27580a(request);
        }
        C46467d.a<D> aVarM180923a = m180923a(request);
        return (aVarM180923a == null || (interfaceC5604iMo27580a = chain.mo27580a(aVarM180923a.m146385d())) == null) ? chain.mo27580a(request) : interfaceC5604iMo27580a;
    }
}
