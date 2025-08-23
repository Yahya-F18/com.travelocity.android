package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentInstrumentView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B3\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u0015\u0010\r¨\u0006!"}, m122960d2 = {"Lpi/b4;", "Lma/m0;", "", "Lpi/b4$a;", "components", "", PillElement.JSON_PROPERTY_LABEL, "", "required", "viewType", "<init>", "(Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "g", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.b4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentInstrumentView implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Component> components;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String viewType;

    /* compiled from: PaymentInstrumentView.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u001c\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0019\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b%\u0010)¨\u0006*"}, m122960d2 = {"Lpi/b4$a;", "", "", "__typename", "Lpi/y1;", "paymentCommonField", "Lpi/v2;", "paymentEvenColumnsField", "Lpi/h1;", "paymentCardDetailsTokenizationField", "Lpi/c0;", "paymentAffirmDetailsMessageCard", "Lpi/y3;", "paymentInstrumentMessagingCard", "<init>", "(Ljava/lang/String;Lpi/y1;Lpi/v2;Lpi/h1;Lpi/c0;Lpi/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lpi/y1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lpi/y1;", "Lpi/v2;", "d", "()Lpi/v2;", "Lpi/h1;", "()Lpi/h1;", "e", "Lpi/c0;", "()Lpi/c0;", "Lpi/y3;", "()Lpi/y3;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.b4$a, reason: from toString */
    public static final /* data */ class Component {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentCommonField paymentCommonField;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PaymentEvenColumnsField paymentEvenColumnsField;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PaymentCardDetailsTokenizationField paymentCardDetailsTokenizationField;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final PaymentAffirmDetailsMessageCard paymentAffirmDetailsMessageCard;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final PaymentInstrumentMessagingCard paymentInstrumentMessagingCard;

        public Component(@NotNull String __typename, @NotNull PaymentCommonField paymentCommonField, PaymentEvenColumnsField paymentEvenColumnsField, PaymentCardDetailsTokenizationField paymentCardDetailsTokenizationField, PaymentAffirmDetailsMessageCard paymentAffirmDetailsMessageCard, PaymentInstrumentMessagingCard paymentInstrumentMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentCommonField, "paymentCommonField");
            this.__typename = __typename;
            this.paymentCommonField = paymentCommonField;
            this.paymentEvenColumnsField = paymentEvenColumnsField;
            this.paymentCardDetailsTokenizationField = paymentCardDetailsTokenizationField;
            this.paymentAffirmDetailsMessageCard = paymentAffirmDetailsMessageCard;
            this.paymentInstrumentMessagingCard = paymentInstrumentMessagingCard;
        }

        /* renamed from: a, reason: from getter */
        public final PaymentAffirmDetailsMessageCard getPaymentAffirmDetailsMessageCard() {
            return this.paymentAffirmDetailsMessageCard;
        }

        /* renamed from: b, reason: from getter */
        public final PaymentCardDetailsTokenizationField getPaymentCardDetailsTokenizationField() {
            return this.paymentCardDetailsTokenizationField;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final PaymentCommonField getPaymentCommonField() {
            return this.paymentCommonField;
        }

        /* renamed from: d, reason: from getter */
        public final PaymentEvenColumnsField getPaymentEvenColumnsField() {
            return this.paymentEvenColumnsField;
        }

        /* renamed from: e, reason: from getter */
        public final PaymentInstrumentMessagingCard getPaymentInstrumentMessagingCard() {
            return this.paymentInstrumentMessagingCard;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Component)) {
                return false;
            }
            Component component = (Component) other;
            return Intrinsics.m123810e(this.__typename, component.__typename) && Intrinsics.m123810e(this.paymentCommonField, component.paymentCommonField) && Intrinsics.m123810e(this.paymentEvenColumnsField, component.paymentEvenColumnsField) && Intrinsics.m123810e(this.paymentCardDetailsTokenizationField, component.paymentCardDetailsTokenizationField) && Intrinsics.m123810e(this.paymentAffirmDetailsMessageCard, component.paymentAffirmDetailsMessageCard) && Intrinsics.m123810e(this.paymentInstrumentMessagingCard, component.paymentInstrumentMessagingCard);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.paymentCommonField.hashCode()) * 31;
            PaymentEvenColumnsField paymentEvenColumnsField = this.paymentEvenColumnsField;
            int iHashCode2 = (iHashCode + (paymentEvenColumnsField == null ? 0 : paymentEvenColumnsField.hashCode())) * 31;
            PaymentCardDetailsTokenizationField paymentCardDetailsTokenizationField = this.paymentCardDetailsTokenizationField;
            int iHashCode3 = (iHashCode2 + (paymentCardDetailsTokenizationField == null ? 0 : paymentCardDetailsTokenizationField.hashCode())) * 31;
            PaymentAffirmDetailsMessageCard paymentAffirmDetailsMessageCard = this.paymentAffirmDetailsMessageCard;
            int iHashCode4 = (iHashCode3 + (paymentAffirmDetailsMessageCard == null ? 0 : paymentAffirmDetailsMessageCard.hashCode())) * 31;
            PaymentInstrumentMessagingCard paymentInstrumentMessagingCard = this.paymentInstrumentMessagingCard;
            return iHashCode4 + (paymentInstrumentMessagingCard != null ? paymentInstrumentMessagingCard.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Component(__typename=" + this.__typename + ", paymentCommonField=" + this.paymentCommonField + ", paymentEvenColumnsField=" + this.paymentEvenColumnsField + ", paymentCardDetailsTokenizationField=" + this.paymentCardDetailsTokenizationField + ", paymentAffirmDetailsMessageCard=" + this.paymentAffirmDetailsMessageCard + ", paymentInstrumentMessagingCard=" + this.paymentInstrumentMessagingCard + ")";
        }
    }

    public PaymentInstrumentView(List<Component> list, String str, boolean z14, String str2) {
        this.components = list;
        this.label = str;
        this.required = z14;
        this.viewType = str2;
    }

    /* renamed from: a */
    public final List<Component> m187667a() {
        return this.components;
    }

    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    /* renamed from: d, reason: from getter */
    public final String getViewType() {
        return this.viewType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentInstrumentView)) {
            return false;
        }
        PaymentInstrumentView paymentInstrumentView = (PaymentInstrumentView) other;
        return Intrinsics.m123810e(this.components, paymentInstrumentView.components) && Intrinsics.m123810e(this.label, paymentInstrumentView.label) && this.required == paymentInstrumentView.required && Intrinsics.m123810e(this.viewType, paymentInstrumentView.viewType);
    }

    public int hashCode() {
        List<Component> list = this.components;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.label;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.required)) * 31;
        String str2 = this.viewType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentInstrumentView(components=" + this.components + ", label=" + this.label + ", required=" + this.required + ", viewType=" + this.viewType + ")";
    }
}
