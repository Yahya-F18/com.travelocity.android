package mo1;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fo1.PaymentTrackingData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm1.C37286x;
import jm1.ValidationError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import no1.C55739a;
import oo1.C58126a;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import p513pi.AffirmCheckoutDetails;
import p513pi.PaymentAffirmDetails;
import p513pi.PaymentAffirmDetailsMessageCard;
import p513pi.PaymentCommonField;
import p513pi.PaymentCreditCardDetails;
import p513pi.PaymentEvenColumnsField;
import p513pi.PaymentFopModuleDetail;
import p513pi.PaymentInstrumentMessagingCard;
import p513pi.PaymentInstrumentView;
import to1.C73802d;

/* compiled from: PaymentFieldFactory.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001Bù\u0001\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012 \u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e0\r\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e0\r\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u000bH\u0002¢\u0006\u0004\b#\u0010$J-\u0010'\u001a\u0004\u0018\u00010 2\u0006\u0010&\u001a\u00020%2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u000bH\u0002¢\u0006\u0004\b'\u0010(R&\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010)R(\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R.\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010+R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010,R&\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R&\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,R\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010,R\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00102R\u0014\u0010\u0017\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00102R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, m122960d2 = {"Lmo1/h;", "", "Lkotlin/Function2;", "", "", "onValueChange", "updateErrorMessage", "Lkotlin/Function3;", "Ljm1/b2;", "", "updateErrorFieldsState", "Lkotlin/Function1;", "setFormFieldEntry", "Law3/s0;", "", "inputValueFlow", "errorMessageFlow", "Lfo1/g;", "trackPaymentModuleEvents", "isStoredCardFlow", "getSecureFieldValidationState", "isPositiveValidationEnabled", "isVariantForMasterBatchTest", "isPaymentMultiColumnFieldsEnabled", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Law3/s0;Law3/s0;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;ZZZ)V", "Lpi/f2$a;", "data", "Lpi/b4$a;", "savedCardData", "Lpi/b3$a;", "fopModuleDetail", "Lmo1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpi/f2$a;Lpi/b4$a;Lpi/b3$a;)Lmo1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lmo1/i;", "Lpi/y1;", "commonField", "d", "(Lpi/y1;Lkotlin/jvm/functions/Function1;)Lmo1/i;", "Lkotlin/jvm/functions/Function2;", "b", "Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function1;", "e", "Law3/s0;", PhoneLaunchActivity.TAG, "g", "h", "Z", "i", "j", "k", "l", "Ljm1/x;", "m", "Ljm1/x;", "checkoutValidationEngine", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mo1.h */
/* loaded from: classes18.dex */
public final class C52654h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> onValueChange;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> updateErrorMessage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> setFormFieldEntry;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, String>> inputValueFlow;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, String>> errorMessageFlow;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function1<PaymentTrackingData, Unit> trackPaymentModuleEvents;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean isStoredCardFlow;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, String> getSecureFieldValidationState;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean isPositiveValidationEnabled;

    /* renamed from: k, reason: from kotlin metadata */
    public final boolean isVariantForMasterBatchTest;

    /* renamed from: l, reason: from kotlin metadata */
    public final boolean isPaymentMultiColumnFieldsEnabled;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C37286x checkoutValidationEngine;

    /* JADX WARN: Multi-variable type inference failed */
    public C52654h(@NotNull Function2<? super String, ? super String, Unit> onValueChange, @NotNull Function2<? super String, ? super String, Unit> updateErrorMessage, @NotNull Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState, @NotNull Function1<? super String, Unit> setFormFieldEntry, @NotNull InterfaceC5625s0<? extends Map<String, String>> inputValueFlow, @NotNull InterfaceC5625s0<? extends Map<String, String>> errorMessageFlow, @NotNull Function1<? super PaymentTrackingData, Unit> trackPaymentModuleEvents, boolean z14, @NotNull Function1<? super String, String> getSecureFieldValidationState, boolean z15, boolean z16, boolean z17) {
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(updateErrorMessage, "updateErrorMessage");
        Intrinsics.checkNotNullParameter(updateErrorFieldsState, "updateErrorFieldsState");
        Intrinsics.checkNotNullParameter(setFormFieldEntry, "setFormFieldEntry");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(errorMessageFlow, "errorMessageFlow");
        Intrinsics.checkNotNullParameter(trackPaymentModuleEvents, "trackPaymentModuleEvents");
        Intrinsics.checkNotNullParameter(getSecureFieldValidationState, "getSecureFieldValidationState");
        this.onValueChange = onValueChange;
        this.updateErrorMessage = updateErrorMessage;
        this.updateErrorFieldsState = updateErrorFieldsState;
        this.setFormFieldEntry = setFormFieldEntry;
        this.inputValueFlow = inputValueFlow;
        this.errorMessageFlow = errorMessageFlow;
        this.trackPaymentModuleEvents = trackPaymentModuleEvents;
        this.isStoredCardFlow = z14;
        this.getSecureFieldValidationState = getSecureFieldValidationState;
        this.isPositiveValidationEnabled = z15;
        this.isVariantForMasterBatchTest = z16;
        this.isPaymentMultiColumnFieldsEnabled = z17;
        this.checkoutValidationEngine = new C37286x();
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC52655i m165400b(C52654h c52654h, PaymentCreditCardDetails.Component component, PaymentInstrumentView.Component component2, PaymentFopModuleDetail.FopSpecificDetail fopSpecificDetail, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            component = null;
        }
        if ((i14 & 2) != 0) {
            component2 = null;
        }
        if ((i14 & 4) != 0) {
            fopSpecificDetail = null;
        }
        return c52654h.m165401a(component, component2, fopSpecificDetail);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final AbstractC52655i m165401a(PaymentCreditCardDetails.Component data, PaymentInstrumentView.Component savedCardData, PaymentFopModuleDetail.FopSpecificDetail fopModuleDetail) {
        PaymentInstrumentMessagingCard paymentInstrumentMessagingCard;
        PaymentAffirmDetails paymentAffirmDetails;
        PaymentAffirmDetails.CheckoutDetails checkoutDetails;
        AffirmCheckoutDetails affirmCheckoutDetails;
        PaymentAffirmDetailsMessageCard paymentAffirmDetailsMessageCard;
        List listM123527n;
        PaymentEvenColumnsField paymentEvenColumnsField;
        List<PaymentEvenColumnsField.Component> listM188071a;
        PaymentEvenColumnsField paymentEvenColumnsField2;
        PaymentInstrumentMessagingCard.Content content = null;
        if ((data != null ? data.getPaymentEvenColumnsField() : null) != null) {
            List<PaymentEvenColumnsField.Component> listM188071a2 = data.getPaymentEvenColumnsField().m188071a();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM188071a2.iterator();
            while (it.hasNext()) {
                AbstractC52655i abstractC52655iM165402c = m165402c((PaymentEvenColumnsField.Component) it.next(), this.trackPaymentModuleEvents);
                if (abstractC52655iM165402c != null) {
                    arrayList.add(abstractC52655iM165402c);
                }
            }
            return new C52656j(arrayList, this.isPaymentMultiColumnFieldsEnabled);
        }
        List<PaymentEvenColumnsField.Component> listM188071a3 = (savedCardData == 0 || (paymentEvenColumnsField2 = savedCardData.getPaymentEvenColumnsField()) == null) ? null : paymentEvenColumnsField2.m188071a();
        if (listM188071a3 != null && !listM188071a3.isEmpty()) {
            if (savedCardData == 0 || (paymentEvenColumnsField = savedCardData.getPaymentEvenColumnsField()) == null || (listM188071a = paymentEvenColumnsField.m188071a()) == null) {
                listM123527n = C41063f.m123527n();
            } else {
                listM123527n = new ArrayList();
                Iterator<T> it4 = listM188071a.iterator();
                while (it4.hasNext()) {
                    AbstractC52655i abstractC52655iM165402c2 = m165402c((PaymentEvenColumnsField.Component) it4.next(), this.trackPaymentModuleEvents);
                    if (abstractC52655iM165402c2 != null) {
                        listM123527n.add(abstractC52655iM165402c2);
                    }
                }
            }
            return new C52656j(listM123527n, this.isPaymentMultiColumnFieldsEnabled);
        }
        if (((savedCardData == 0 || (paymentAffirmDetailsMessageCard = savedCardData.getPaymentAffirmDetailsMessageCard()) == null) ? null : paymentAffirmDetailsMessageCard.getContent()) != null) {
            if (fopModuleDetail == null || (paymentAffirmDetails = fopModuleDetail.getPaymentAffirmDetails()) == null || (checkoutDetails = paymentAffirmDetails.getCheckoutDetails()) == null || (affirmCheckoutDetails = checkoutDetails.getAffirmCheckoutDetails()) == null) {
                return null;
            }
            return new C55739a(savedCardData.getPaymentAffirmDetailsMessageCard().getContent(), affirmCheckoutDetails);
        }
        if (savedCardData != 0 && (paymentInstrumentMessagingCard = savedCardData.getPaymentInstrumentMessagingCard()) != null) {
            content = paymentInstrumentMessagingCard.getContent();
        }
        if (content != null) {
            return new C58126a(savedCardData.getPaymentInstrumentMessagingCard().getContent());
        }
        if (data == null) {
            data = savedCardData;
        }
        return m165402c(data, this.trackPaymentModuleEvents);
    }

    /* renamed from: c */
    public final AbstractC52655i m165402c(Object data, Function1<? super PaymentTrackingData, Unit> trackPaymentModuleEvents) {
        if (data instanceof PaymentEvenColumnsField.Component) {
            return m165403d(((PaymentEvenColumnsField.Component) data).getPaymentCommonField(), trackPaymentModuleEvents);
        }
        if (data instanceof PaymentCreditCardDetails.Component) {
            return m165403d(((PaymentCreditCardDetails.Component) data).getPaymentCommonField(), trackPaymentModuleEvents);
        }
        if (data instanceof PaymentInstrumentView.Component) {
            return m165403d(((PaymentInstrumentView.Component) data).getPaymentCommonField(), trackPaymentModuleEvents);
        }
        return null;
    }

    /* renamed from: d */
    public final AbstractC52655i m165403d(PaymentCommonField commonField, Function1<? super PaymentTrackingData, Unit> trackPaymentModuleEvents) {
        if (commonField.getPaymentInputTextField() != null) {
            String egdsElementId = commonField.getPaymentInputTextField().getContent().getEgdsTextInputFieldFragment().getEgdsElementId();
            PaymentTextInputFieldData paymentTextInputFieldDataM165443d = C52667u.m165443d(commonField.getPaymentInputTextField().getContent().getEgdsTextInputFieldFragment());
            Function2<String, String, Unit> function2 = this.onValueChange;
            InterfaceC5625s0<Map<String, String>> interfaceC5625s0 = this.inputValueFlow;
            if (egdsElementId == null) {
                egdsElementId = "";
            }
            return new C52663q(paymentTextInputFieldDataM165443d, function2, interfaceC5625s0, egdsElementId, this.checkoutValidationEngine, this.updateErrorMessage, this.updateErrorFieldsState, this.setFormFieldEntry, this.errorMessageFlow, trackPaymentModuleEvents, 0, this.isPositiveValidationEnabled, 1024, null);
        }
        if (commonField.getPaymentCardDetailsCVVField() != null) {
            return new C52653g(C73802d.m232799p(commonField.getPaymentCardDetailsCVVField()), this.getSecureFieldValidationState, "payment_cvv_code", this.isPositiveValidationEnabled, trackPaymentModuleEvents, this.updateErrorFieldsState, this.setFormFieldEntry);
        }
        if (commonField.getPaymentCardDetailsBillingZipCodeField() != null) {
            return new C52663q(C52667u.m165443d(commonField.getPaymentCardDetailsBillingZipCodeField().getContent().getEgdsTextInputFieldFragment()), this.onValueChange, this.inputValueFlow, "customer_address_postal_code", this.checkoutValidationEngine, this.updateErrorMessage, this.updateErrorFieldsState, this.setFormFieldEntry, this.errorMessageFlow, trackPaymentModuleEvents, C21173r.INSTANCE.m62153b(), this.isPositiveValidationEnabled, null);
        }
        if (commonField.getPaymentCardDetailsNameField() != null) {
            return new C52663q(C52667u.m165443d(commonField.getPaymentCardDetailsNameField().getContent().getEgdsTextInputFieldFragment()), this.onValueChange, this.inputValueFlow, "customer_name", this.checkoutValidationEngine, this.updateErrorMessage, this.updateErrorFieldsState, this.setFormFieldEntry, this.errorMessageFlow, trackPaymentModuleEvents, 0, this.isPositiveValidationEnabled, 1024, null);
        }
        if (commonField.getPaymentCardDetailsNumberField() != null) {
            return new C52649c(C73802d.m232780B(commonField.getPaymentCardDetailsNumberField()), this.isStoredCardFlow, this.getSecureFieldValidationState, "payment_credit_card", this.isPositiveValidationEnabled, this.isVariantForMasterBatchTest, trackPaymentModuleEvents, this.updateErrorFieldsState, this.setFormFieldEntry);
        }
        if (commonField.getPaymentCheckboxField() == null || !this.isStoredCardFlow) {
            return null;
        }
        return new C52651e(commonField.getPaymentCheckboxField().getContent().getEgdsBasicCheckBox(), this.onValueChange, this.inputValueFlow, "payment_card_checkbox", this.updateErrorMessage, this.updateErrorFieldsState, this.setFormFieldEntry, this.errorMessageFlow, trackPaymentModuleEvents);
    }

    public /* synthetic */ C52654h(Function2 function2, Function2 function22, Function3 function3, Function1 function1, InterfaceC5625s0 interfaceC5625s0, InterfaceC5625s0 interfaceC5625s02, Function1 function12, boolean z14, Function1 function13, boolean z15, boolean z16, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, function22, function3, function1, interfaceC5625s0, interfaceC5625s02, function12, (i14 & 128) != 0 ? false : z14, function13, (i14 & 512) != 0 ? false : z15, (i14 & 1024) != 0 ? false : z16, (i14 & 2048) != 0 ? false : z17);
    }
}
