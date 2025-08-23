package ve;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.GiftCardRequestInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p702we.C79340f;
import p702we.C79344j;
import p737xe.PaymentAction;
import p737xe.PaymentCard;
import p737xe.PaymentSheet;
import p808ze.C87141b;
import qa.InterfaceC62145g;

/* compiled from: GiftCardQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006+,-%.'B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u0006/"}, m122960d2 = {"Lve/b;", "Lma/y0;", "Lve/b$c;", "Lmd0/xe1;", "giftCardRequest", "Lmd0/u40;", "context", "<init>", "(Lmd0/xe1;Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xe1;", "b", "()Lmd0/xe1;", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "e", "d", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ve.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class GiftCardQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f317077d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final GiftCardRequestInput giftCardRequest;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: GiftCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lve/b$a;", "", "", "__typename", "Lxe/l;", "paymentAction", "<init>", "(Ljava/lang/String;Lxe/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/l;", "()Lxe/l;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ve.b$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentAction paymentAction;

        public Action(@NotNull String __typename, @NotNull PaymentAction paymentAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentAction, "paymentAction");
            this.__typename = __typename;
            this.paymentAction = paymentAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentAction getPaymentAction() {
            return this.paymentAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.paymentAction, action.paymentAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", paymentAction=" + this.paymentAction + ")";
        }
    }

    /* compiled from: GiftCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lve/b$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ve.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m243784a() {
            return "query GiftCard($giftCardRequest: GiftCardRequestInput!, $context: ContextInput!) { payment(context: $context) { giftCard(giftCardRequest: $giftCardRequest) { actions { __typename ...paymentAction } elements { __typename ...paymentCard ...paymentSheet } } } }  fragment egdsToast on EGDSToast { text }  fragment egdsText on EGDSText { text }  fragment paymentParagraph on PaymentParagraph { egdsText { __typename ...egdsText } }  fragment icon on Icon { id description size token theme title spotLight }  fragment tertiaryButton on UITertiaryButton { primary accessibility disabled icon { __typename ...icon } analytics { linkName referrerId __typename } __typename }  fragment paymentTertiaryButton on PaymentTertiaryButton { button { __typename ...tertiaryButton } }  fragment paymentDialog on PaymentDialog { elements { __typename ...paymentParagraph ...paymentTertiaryButton } }  fragment messageLink on MessageLink { target text uri }  fragment illustration on Illustration { url id description egdsElementId }  fragment messageContent on MessageContent { theme heading message actions { __typename ...messageLink } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { description token } ... on Illustration { __typename ...illustration } } analyticsKeyword }  fragment signals on PaymentUiSignalWrapper { mappedUiSignal signal { domainInfoList { name refId } signalDetails { detailedDescription reasonUrn summary } type urn } }  fragment graphQLPair on GraphQLPair { key value }  fragment uISignalSummary on UISignalSummary { description reasonUrn summary }  fragment uISignalPayloadSharedType on UISignalPayloadSharedType { metadata { __typename ...graphQLPair } publisherModule signalDetails { __typename ...uISignalSummary } signalUrn }  fragment uISignalSharedType on UISignalSharedType { topic payload { __typename ...uISignalPayloadSharedType } }  fragment paymentAction on PaymentAction { __typename analytics { eventName eventVersion payload } ... on PaymentShowToastMessageAction { toast { __typename ...egdsToast } } ... on PaymentNavigateToExternalLink { navigationLink } ... on PaymentShowDialogAction { dialog { __typename ...paymentDialog } } ... on PaymentShowErrorMessageAction { error { __typename ...messageContent } } ... on PaymentPublishSignalAction { signals { __typename ...signals } serverSignals { __typename ...uISignalSharedType } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment httpURI on HttpURI { value relativePath }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment paymentText on PaymentText { egdsText { __typename ...egdsText } }  fragment paymentLink on PaymentLink { text action { __typename ...paymentAction } accessibility }  fragment paymentCard on PaymentCard { card { __typename ...egdsStandardMessagingCard } leftIcon { __typename ...icon } cardContent { __typename ...paymentText } cardActionLinks { __typename ...paymentLink } clickAction { __typename ...paymentAction } }  fragment paymentIcon on PaymentIcon { icon { __typename ...icon } action { __typename ...paymentAction } }  fragment paymentToolbar on PaymentToolbar { title { __typename ...paymentText } leftIcon { __typename ...paymentIcon } rightIcon { __typename ...paymentIcon } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment paymentHeading on PaymentHeading { heading { __typename ...egdsHeading } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment paymentList on PaymentList { list { __typename ...egdsBulletedList } }  fragment paymentHorizontalLine on PaymentHorizontalLine { visible }  fragment paymentEgdsRegexInputValidation on EGDSRegexInputValidation { errorMessage pattern }  fragment paymentEgdsRequiredInputValidation on EGDSRequiredInputValidation { errorMessage }  fragment paymentEgdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment paymentEgdsMinLengthInputValidation on EGDSMinLengthInputValidation { errorMessage minLength }  fragment paymentCardNumberLuhnValidation on PaymentCardNumberLuhnValidation { errorMessage }  fragment paymentAllowedBrandValidation on PaymentAllowedBrandValidation { allowedValues errorMessage }  fragment paymentsTextInputField on EGDSTextInputField { autofill egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder readOnly required rightIcon { __typename ...icon } validations { __typename ...paymentEgdsRegexInputValidation ...paymentEgdsRequiredInputValidation ...paymentEgdsMaxLengthInputValidation ...paymentEgdsMinLengthInputValidation ...paymentCardNumberLuhnValidation ...paymentAllowedBrandValidation } value }  fragment paymentInformativeInputField on PaymentInformativeInputField { name content { __typename ...paymentsTextInputField } interactiveIcon { __typename ...paymentIcon } }  fragment paymentInputTextFieldGC on PaymentInputTextFieldGC { name content { __typename ...paymentsTextInputField } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment paymentPrimaryButton on PaymentPrimaryButton { action { __typename ...paymentAction } button { __typename ...uiPrimaryButton } }  fragment paymentForm on PaymentForm { formId elements { __typename ...paymentInformativeInputField ...paymentInputTextFieldGC ...paymentPrimaryButton } }  fragment paymentSheet on PaymentSheet { sheetId header { __typename ...paymentToolbar } content { __typename ...paymentLink ...paymentHeading ...paymentText ...paymentList ...paymentHorizontalLine ...paymentForm } showOnAction footer { __typename ...paymentPrimaryButton ...paymentTertiaryButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: GiftCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lve/b$c;", "Lma/y0$a;", "Lve/b$f;", "payment", "<init>", "(Lve/b$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lve/b$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lve/b$f;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ve.b$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Payment payment;

        public Data(@NotNull Payment payment) {
            Intrinsics.checkNotNullParameter(payment, "payment");
            this.payment = payment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Payment getPayment() {
            return this.payment;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.payment, ((Data) other).payment);
        }

        public int hashCode() {
            return this.payment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(payment=" + this.payment + ")";
        }
    }

    /* compiled from: GiftCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lve/b$d;", "", "", "__typename", "Lxe/y;", "paymentCard", "Lxe/o1;", "paymentSheet", "<init>", "(Ljava/lang/String;Lxe/y;Lxe/o1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lxe/y;", "()Lxe/y;", "Lxe/o1;", "()Lxe/o1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ve.b$d, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PaymentCard paymentCard;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PaymentSheet paymentSheet;

        public Element(@NotNull String __typename, PaymentCard paymentCard, PaymentSheet paymentSheet) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.paymentCard = paymentCard;
            this.paymentSheet = paymentSheet;
        }

        /* renamed from: a, reason: from getter */
        public final PaymentCard getPaymentCard() {
            return this.paymentCard;
        }

        /* renamed from: b, reason: from getter */
        public final PaymentSheet getPaymentSheet() {
            return this.paymentSheet;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.paymentCard, element.paymentCard) && Intrinsics.m123810e(this.paymentSheet, element.paymentSheet);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PaymentCard paymentCard = this.paymentCard;
            int iHashCode2 = (iHashCode + (paymentCard == null ? 0 : paymentCard.hashCode())) * 31;
            PaymentSheet paymentSheet = this.paymentSheet;
            return iHashCode2 + (paymentSheet != null ? paymentSheet.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", paymentCard=" + this.paymentCard + ", paymentSheet=" + this.paymentSheet + ")";
        }
    }

    /* compiled from: GiftCardQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lve/b$e;", "", "", "Lve/b$a;", "actions", "Lve/b$d;", "elements", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ve.b$e, reason: from toString */
    public static final /* data */ class GiftCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Action> actions;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Element> elements;

        public GiftCard(List<Action> list, List<Element> list2) {
            this.actions = list;
            this.elements = list2;
        }

        /* renamed from: a */
        public final List<Action> m243789a() {
            return this.actions;
        }

        /* renamed from: b */
        public final List<Element> m243790b() {
            return this.elements;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GiftCard)) {
                return false;
            }
            GiftCard giftCard = (GiftCard) other;
            return Intrinsics.m123810e(this.actions, giftCard.actions) && Intrinsics.m123810e(this.elements, giftCard.elements);
        }

        public int hashCode() {
            List<Action> list = this.actions;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Element> list2 = this.elements;
            return iHashCode + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GiftCard(actions=" + this.actions + ", elements=" + this.elements + ")";
        }
    }

    /* compiled from: GiftCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lve/b$f;", "", "Lve/b$e;", "giftCard", "<init>", "(Lve/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lve/b$e;", "()Lve/b$e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ve.b$f, reason: from toString */
    public static final /* data */ class Payment {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final GiftCard giftCard;

        public Payment(@NotNull GiftCard giftCard) {
            Intrinsics.checkNotNullParameter(giftCard, "giftCard");
            this.giftCard = giftCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GiftCard getGiftCard() {
            return this.giftCard;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Payment) && Intrinsics.m123810e(this.giftCard, ((Payment) other).giftCard);
        }

        public int hashCode() {
            return this.giftCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Payment(giftCard=" + this.giftCard + ")";
        }
    }

    public GiftCardQuery(@NotNull GiftCardRequestInput giftCardRequest, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(giftCardRequest, "giftCardRequest");
        Intrinsics.checkNotNullParameter(context, "context");
        this.giftCardRequest = giftCardRequest;
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C79340f.f327105a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final GiftCardRequestInput getGiftCardRequest() {
        return this.giftCardRequest;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m243784a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardQuery)) {
            return false;
        }
        GiftCardQuery giftCardQuery = (GiftCardQuery) other;
        return Intrinsics.m123810e(this.giftCardRequest, giftCardQuery.giftCardRequest) && Intrinsics.m123810e(this.context, giftCardQuery.context);
    }

    public int hashCode() {
        return (this.giftCardRequest.hashCode() * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "2312a7302cfaa512cc88fc75d13223c6d4f7ee44532e895e86d4892688c82b75";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "GiftCard";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C87141b.f360217a.m273457a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C79344j.f327117a.m250096a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "GiftCardQuery(giftCardRequest=" + this.giftCardRequest + ", context=" + this.context + ")";
    }
}
