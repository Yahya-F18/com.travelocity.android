package to1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import fo1.EnumC27677e;
import fo1.PaymentDataAttributes;
import fo1.PaymentFailedAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import ke.Mark;
import ko1.PaymentCompressedCtaState;
import ko1.PaymentCtaData;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import kotlin.text.C41407m;
import kotlin.text.Regex;
import md0.lq2;
import md0.mp2;
import md0.vq2;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentAffirmDetails;
import p513pi.PaymentBraintreeDetails;
import p513pi.PaymentCheckoutElement;
import p513pi.PaymentCreditCardDetails;
import p513pi.PaymentFOPSelector;
import p513pi.PaymentFopModuleDetail;
import p513pi.PaymentInstrumentContainer;
import p513pi.PaymentInstrumentElement;
import p513pi.PaymentInstrumentView;
import p513pi.PaymentPaypalDetails;
import p513pi.PaymentTypeLogo;
import sb3.EnumC68191p;

/* compiled from: Utility.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0011\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0016\u001a\u0004\u0018\u00010\u00152\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0019\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010!\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0013H\u0000¢\u0006\u0004\b!\u0010\"\u001aN\u0010.\u001a\u00020\u00132\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020$0#2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0013H\u0080@¢\u0006\u0004\b.\u0010/\u001a\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020\u0013H\u0000¢\u0006\u0004\b2\u00103\u001a\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u00020\u0013H\u0000¢\u0006\u0004\b6\u00107\u001a\u0019\u0010;\u001a\u00020:2\b\u00109\u001a\u0004\u0018\u000108H\u0000¢\u0006\u0004\b;\u0010<\u001a\u001d\u0010?\u001a\u00020\u00132\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u0013¢\u0006\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"", "Lpi/t1$a;", "data", "Lpi/t3;", "g", "(Ljava/util/List;)Lpi/t3;", "Lfo1/a;", "b", "(Ljava/util/List;)Lfo1/a;", "d", "(Ljava/util/List;)Ljava/util/List;", "paymentInstrumentElement", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpi/t3;)Lfo1/a;", "currentPaymentInstrumentElement", "previousPaymentInstrumentElement", "Lfo1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpi/t3;Lpi/t3;)Lfo1/b;", "", CarsTestingTags.CHECKBOX_COMPONENT, "Lpi/b3$a;", "h", "(Ljava/util/List;Ljava/lang/String;)Lpi/b3$a;", "fopSpecificDetail", "selectedViewType", "Lpi/b4;", "j", "(Lpi/b3$a;Ljava/lang/String;)Lpi/b4;", "i", "(Ljava/util/List;Ljava/lang/String;)Lpi/b4;", "item", "fopListItemA11yTextPattern", "e", "(Lpi/t3;Ljava/lang/String;)Ljava/lang/String;", "", "", "nonPCIData", "Log1/a;", "securePaymentFields", "Ltz2/u;", "telemetryProvider", "checkoutSessionID", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "moduleName", "m", "(Ljava/util/Map;Log1/a;Ltz2/u;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fieldName", "Lsb3/p;", "k", "(Ljava/lang/String;)Lsb3/p;", "token", "Lpi/g5;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Lpi/g5;", "Lko1/b;", "compressedCtaData", "", "l", "(Lko1/b;)Z", "originalURL", "urlReplacementStringForTheme", "n", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: to1.f */
/* loaded from: classes18.dex */
public final class C73804f {

    /* compiled from: Utility.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.utils.UtilityKt", m123675f = "Utility.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m123677m = "tokenize")
    /* renamed from: to1.f$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f298190d;

        /* renamed from: e */
        public Object f298191e;

        /* renamed from: f */
        public Object f298192f;

        /* renamed from: g */
        public Object f298193g;

        /* renamed from: h */
        public /* synthetic */ Object f298194h;

        /* renamed from: i */
        public int f298195i;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f298194h = obj;
            this.f298195i |= Integer.MIN_VALUE;
            return C73804f.m232823m(null, null, null, null, null, null, this);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final PaymentFailedAttributes m232811a(PaymentInstrumentElement paymentInstrumentElement, PaymentInstrumentElement paymentInstrumentElement2) {
        mp2 paymentMethod;
        mp2 paymentMethod2;
        String rawValue = null;
        String rawValue2 = (paymentInstrumentElement2 == null || (paymentMethod2 = paymentInstrumentElement2.getPaymentMethod()) == null) ? null : paymentMethod2.getRawValue();
        if (paymentInstrumentElement != null && (paymentMethod = paymentInstrumentElement.getPaymentMethod()) != null) {
            rawValue = paymentMethod.getRawValue();
        }
        String str = String.format("Update from %1s to %2s failed", Arrays.copyOf(new Object[]{rawValue2, rawValue}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new PaymentFailedAttributes("RECOVERABLE", "PAYMENT_METHOD_UPDATE_FAILED", str);
    }

    @NotNull
    /* renamed from: b */
    public static final PaymentDataAttributes m232812b(@NotNull List<PaymentCheckoutElement.FopModule> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return m232813c(m232817g(data));
    }

    @NotNull
    /* renamed from: c */
    public static final PaymentDataAttributes m232813c(PaymentInstrumentElement paymentInstrumentElement) {
        Boolean isStoredCard;
        mp2 paymentMethod = paymentInstrumentElement != null ? paymentInstrumentElement.getPaymentMethod() : null;
        mp2 mp2Var = mp2.f195867h;
        if (paymentMethod == mp2Var) {
            return new PaymentDataAttributes(mp2Var.getRawValue(), mp2Var.getRawValue(), mp2Var.getRawValue(), EnumC27677e.f102249f, null, null, null, null, 240, null);
        }
        mp2 paymentMethod2 = paymentInstrumentElement != null ? paymentInstrumentElement.getPaymentMethod() : null;
        mp2 mp2Var2 = mp2.f195874o;
        if (paymentMethod2 == mp2Var2) {
            return new PaymentDataAttributes(mp2Var2.getRawValue(), mp2Var2.getRawValue(), mp2Var2.getRawValue(), null, null, null, null, null, 248, null);
        }
        return new PaymentDataAttributes(null, null, Intrinsics.m123810e(paymentInstrumentElement != null ? paymentInstrumentElement.getViewType() : null, "newCardView") ? "CREDIT_CARD_NEW" : (paymentInstrumentElement == null || !paymentInstrumentElement.getIsDefault()) ? "CREDIT_CARD_NON_DEFAULT" : "CREDIT_CARD_DEFAULT", null, null, Boolean.valueOf((paymentInstrumentElement == null || (isStoredCard = paymentInstrumentElement.getIsStoredCard()) == null) ? false : isStoredCard.booleanValue()), null, null, PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE, null);
    }

    @NotNull
    /* renamed from: d */
    public static final List<PaymentDataAttributes> m232814d(@NotNull List<PaymentCheckoutElement.FopModule> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        for (PaymentCheckoutElement.FopModule fopModule : data) {
            if (fopModule.getPaymentFOPSelector() != null) {
                List<PaymentFOPSelector.SelectOption> listM188130c = fopModule.getPaymentFOPSelector().m188130c();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listM188130c.iterator();
                while (it.hasNext()) {
                    List<PaymentInstrumentContainer.Instrument> listM187979a = ((PaymentFOPSelector.SelectOption) it.next()).getPaymentInstrumentContainer().m187979a();
                    if (listM187979a == null) {
                        listM187979a = C41063f.m123527n();
                    }
                    C41068k.m123544E(arrayList, listM187979a);
                }
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(m232813c(((PaymentInstrumentContainer.Instrument) it4.next()).getPaymentInstrumentElement()));
                }
                return arrayList2;
            }
        }
        return C41063f.m123527n();
    }

    @NotNull
    /* renamed from: e */
    public static final String m232815e(@NotNull PaymentInstrumentElement item, @NotNull String fopListItemA11yTextPattern) {
        String description;
        Mark mark;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fopListItemA11yTextPattern, "fopListItemA11yTextPattern");
        Regex regex = new Regex("\\*\\*\\*\\* \\d{4}");
        String text = item.getFopText().getText();
        PaymentTypeLogo.Mark mark2 = item.getLogo().getPaymentTypeLogo().getMark();
        if (mark2 == null || (mark = mark2.getMark()) == null || (description = mark.getDescription()) == null) {
            description = "";
        }
        if (!regex.m130253h(text)) {
            return text;
        }
        String strM130430I1 = C41407m.m130430I1(text, 4);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(fopListItemA11yTextPattern, Arrays.copyOf(new Object[]{description, strM130430I1}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    /* renamed from: f */
    public static final PaymentTypeLogo m232816f(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return new PaymentTypeLogo(null, new PaymentTypeLogo.Mark("", new Mark("", "", token, null, null)), mp2.f195875p.getRawValue(), vq2.f204981h);
    }

    /* renamed from: g */
    public static final PaymentInstrumentElement m232817g(@NotNull List<PaymentCheckoutElement.FopModule> data) {
        List<PaymentFOPSelector.SelectOption> listM188130c;
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            PaymentFOPSelector paymentFOPSelector = ((PaymentCheckoutElement.FopModule) it.next()).getPaymentFOPSelector();
            if (paymentFOPSelector != null && (listM188130c = paymentFOPSelector.m188130c()) != null) {
                Iterator<T> it4 = listM188130c.iterator();
                while (it4.hasNext()) {
                    List<PaymentInstrumentContainer.Instrument> listM187979a = ((PaymentFOPSelector.SelectOption) it4.next()).getPaymentInstrumentContainer().m187979a();
                    if (listM187979a != null) {
                        for (PaymentInstrumentContainer.Instrument instrument : listM187979a) {
                            if (instrument.getPaymentInstrumentElement().getState() == lq2.f195178k) {
                                return instrument.getPaymentInstrumentElement();
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: h */
    public static final PaymentFopModuleDetail.FopSpecificDetail m232818h(@NotNull List<PaymentCheckoutElement.FopModule> data, @NotNull String component) {
        List<PaymentFopModuleDetail.FopSpecificDetail> listM187661a;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(component, "component");
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            PaymentFopModuleDetail paymentFopModuleDetail = ((PaymentCheckoutElement.FopModule) it.next()).getPaymentFopModuleDetail();
            if (paymentFopModuleDetail != null && (listM187661a = paymentFopModuleDetail.m187661a()) != null) {
                for (PaymentFopModuleDetail.FopSpecificDetail fopSpecificDetail : listM187661a) {
                    if (Intrinsics.m123810e(fopSpecificDetail.get__typename(), component)) {
                        return fopSpecificDetail;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: i */
    public static final PaymentInstrumentView m232819i(@NotNull List<PaymentCheckoutElement.FopModule> data, @NotNull String selectedViewType) {
        List<PaymentFopModuleDetail.FopSpecificDetail> listM187661a;
        List<PaymentBraintreeDetails.View> listM187890c;
        List<PaymentPaypalDetails.View> listM188050c;
        List<PaymentAffirmDetails.View> listM188113c;
        List<PaymentCreditCardDetails.View> listM187750c;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(selectedViewType, "selectedViewType");
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            PaymentFopModuleDetail paymentFopModuleDetail = ((PaymentCheckoutElement.FopModule) it.next()).getPaymentFopModuleDetail();
            if (paymentFopModuleDetail != null && (listM187661a = paymentFopModuleDetail.m187661a()) != null) {
                for (PaymentFopModuleDetail.FopSpecificDetail fopSpecificDetail : listM187661a) {
                    PaymentCreditCardDetails paymentCreditCardDetails = fopSpecificDetail.getPaymentCreditCardDetails();
                    if (paymentCreditCardDetails != null && (listM187750c = paymentCreditCardDetails.m187750c()) != null) {
                        for (PaymentCreditCardDetails.View view : listM187750c) {
                            if (Intrinsics.m123810e(view.getPaymentInstrumentView().getViewType(), selectedViewType)) {
                                return view.getPaymentInstrumentView();
                            }
                        }
                    }
                    PaymentAffirmDetails paymentAffirmDetails = fopSpecificDetail.getPaymentAffirmDetails();
                    if (paymentAffirmDetails != null && (listM188113c = paymentAffirmDetails.m188113c()) != null) {
                        for (PaymentAffirmDetails.View view2 : listM188113c) {
                            if (Intrinsics.m123810e(view2.getPaymentInstrumentView().getViewType(), selectedViewType)) {
                                return view2.getPaymentInstrumentView();
                            }
                        }
                    }
                    PaymentPaypalDetails paymentPaypalDetails = fopSpecificDetail.getPaymentPaypalDetails();
                    if (paymentPaypalDetails != null && (listM188050c = paymentPaypalDetails.m188050c()) != null) {
                        for (PaymentPaypalDetails.View view3 : listM188050c) {
                            if (Intrinsics.m123810e(view3.getPaymentInstrumentView().getViewType(), selectedViewType)) {
                                return view3.getPaymentInstrumentView();
                            }
                        }
                    }
                    PaymentBraintreeDetails paymentBraintreeDetails = fopSpecificDetail.getPaymentBraintreeDetails();
                    if (paymentBraintreeDetails != null && (listM187890c = paymentBraintreeDetails.m187890c()) != null) {
                        for (PaymentBraintreeDetails.View view4 : listM187890c) {
                            if (Intrinsics.m123810e(view4.getPaymentInstrumentView().getViewType(), selectedViewType)) {
                                return view4.getPaymentInstrumentView();
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: j */
    public static final PaymentInstrumentView m232820j(PaymentFopModuleDetail.FopSpecificDetail fopSpecificDetail, @NotNull String selectedViewType) {
        PaymentBraintreeDetails paymentBraintreeDetails;
        List<PaymentBraintreeDetails.View> listM187890c;
        PaymentPaypalDetails paymentPaypalDetails;
        List<PaymentPaypalDetails.View> listM188050c;
        PaymentAffirmDetails paymentAffirmDetails;
        List<PaymentAffirmDetails.View> listM188113c;
        PaymentCreditCardDetails paymentCreditCardDetails;
        List<PaymentCreditCardDetails.View> listM187750c;
        Intrinsics.checkNotNullParameter(selectedViewType, "selectedViewType");
        if (fopSpecificDetail != null && (paymentCreditCardDetails = fopSpecificDetail.getPaymentCreditCardDetails()) != null && (listM187750c = paymentCreditCardDetails.m187750c()) != null) {
            for (PaymentCreditCardDetails.View view : listM187750c) {
                if (Intrinsics.m123810e(view.getPaymentInstrumentView().getViewType(), selectedViewType)) {
                    return view.getPaymentInstrumentView();
                }
            }
        }
        if (fopSpecificDetail != null && (paymentAffirmDetails = fopSpecificDetail.getPaymentAffirmDetails()) != null && (listM188113c = paymentAffirmDetails.m188113c()) != null) {
            for (PaymentAffirmDetails.View view2 : listM188113c) {
                if (Intrinsics.m123810e(view2.getPaymentInstrumentView().getViewType(), selectedViewType)) {
                    return view2.getPaymentInstrumentView();
                }
            }
        }
        if (fopSpecificDetail != null && (paymentPaypalDetails = fopSpecificDetail.getPaymentPaypalDetails()) != null && (listM188050c = paymentPaypalDetails.m188050c()) != null) {
            for (PaymentPaypalDetails.View view3 : listM188050c) {
                if (Intrinsics.m123810e(view3.getPaymentInstrumentView().getViewType(), selectedViewType)) {
                    return view3.getPaymentInstrumentView();
                }
            }
        }
        if (fopSpecificDetail == null || (paymentBraintreeDetails = fopSpecificDetail.getPaymentBraintreeDetails()) == null || (listM187890c = paymentBraintreeDetails.m187890c()) == null) {
            return null;
        }
        for (PaymentBraintreeDetails.View view4 : listM187890c) {
            if (Intrinsics.m123810e(view4.getPaymentInstrumentView().getViewType(), selectedViewType)) {
                return view4.getPaymentInstrumentView();
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: k */
    public static final EnumC68191p m232821k(@NotNull String fieldName) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        return Intrinsics.m123810e(fieldName, "payment_expiration_date") ? EnumC68191p.f272821i : Intrinsics.m123810e(fieldName, "customer_address_postal_code") ? EnumC68191p.f272823k : EnumC68191p.f272817e;
    }

    /* renamed from: l */
    public static final boolean m232822l(PaymentCompressedCtaState paymentCompressedCtaState) {
        PaymentCtaData paymentData;
        PaymentInstrumentElement paymentInstrumentElement;
        return Intrinsics.m123810e((paymentCompressedCtaState == null || (paymentData = paymentCompressedCtaState.getPaymentData()) == null || (paymentInstrumentElement = paymentData.getPaymentInstrumentElement()) == null) ? null : paymentInstrumentElement.getViewType(), "newCardView");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m232823m(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.lang.Object> r19, og1.C57482a r20, @org.jetbrains.annotations.NotNull tz2.InterfaceC74589u r21, @org.jetbrains.annotations.NotNull java.lang.String r22, @org.jetbrains.annotations.NotNull md0.xx1 r23, @org.jetbrains.annotations.NotNull java.lang.String r24, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r25) throws com.p063eg.shareduicomponents.checkout.common.ApiFailedException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: to1.C73804f.m232823m(java.util.Map, og1.a, tz2.u, java.lang.String, md0.xx1, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: n */
    public static final String m232824n(@NotNull String originalURL, @NotNull String urlReplacementStringForTheme) {
        Intrinsics.checkNotNullParameter(originalURL, "originalURL");
        Intrinsics.checkNotNullParameter(urlReplacementStringForTheme, "urlReplacementStringForTheme");
        return C41405k.m130407J(originalURL, "$", urlReplacementStringForTheme, false, 4, null);
    }
}
