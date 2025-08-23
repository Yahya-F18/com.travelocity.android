package p287hd;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import id.C34053c;
import id.C34056f;
import java.io.IOException;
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
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p346jd.ConflictingPaymentsListItem;
import p404ld.C43621a;
import p737xe.PaymentHeading;
import p737xe.PaymentPrimaryButton;
import p737xe.PaymentTertiaryButton;
import p737xe.PaymentText;
import qa.InterfaceC62145g;

/* compiled from: PaymentConflictingSheetQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006*+'),$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\n¨\u0006-"}, m122960d2 = {"Lhd/a;", "Lma/y0;", "Lhd/a$d;", "Lmd0/u40;", "context", "", "sessionId", "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hd.a, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class PaymentConflictingSheetQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f119642d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* compiled from: PaymentConflictingSheetQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lhd/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hd.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m94478a() {
            return "query paymentConflictingSheet($context: ContextInput!, $sessionId: String!) { paymentConflictingSheet(context: $context, sessionId: $sessionId) { conflictingPaymentsList { __typename ...conflictingPaymentsListItem } content { __typename ...paymentHeading ...paymentText } footer { __typename ...paymentPrimaryButton ...paymentTertiaryButton } } }  fragment conflictingPaymentMethods on ConflictingPaymentMethods { paymentDescriptionText paymentHeadingText paymentMethodUrn paymentPrimaryButtonText showDescription text }  fragment conflictingPaymentsListItem on ConflictingPaymentsList { conflictingPaymentMethods { __typename ...conflictingPaymentMethods } paymentMethodUrn paymentTertiaryButtonText text }  fragment egdsHeading on EGDSHeading { text headingType }  fragment paymentHeading on PaymentHeading { heading { __typename ...egdsHeading } }  fragment egdsText on EGDSText { text }  fragment paymentText on PaymentText { egdsText { __typename ...egdsText } }  fragment egdsToast on EGDSToast { text }  fragment paymentParagraph on PaymentParagraph { egdsText { __typename ...egdsText } }  fragment icon on Icon { id description size token theme title spotLight }  fragment tertiaryButton on UITertiaryButton { primary accessibility disabled icon { __typename ...icon } analytics { linkName referrerId __typename } __typename }  fragment paymentTertiaryButton on PaymentTertiaryButton { button { __typename ...tertiaryButton } }  fragment paymentDialog on PaymentDialog { elements { __typename ...paymentParagraph ...paymentTertiaryButton } }  fragment messageLink on MessageLink { target text uri }  fragment illustration on Illustration { url id description egdsElementId }  fragment messageContent on MessageContent { theme heading message actions { __typename ...messageLink } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { description token } ... on Illustration { __typename ...illustration } } analyticsKeyword }  fragment signals on PaymentUiSignalWrapper { mappedUiSignal signal { domainInfoList { name refId } signalDetails { detailedDescription reasonUrn summary } type urn } }  fragment graphQLPair on GraphQLPair { key value }  fragment uISignalSummary on UISignalSummary { description reasonUrn summary }  fragment uISignalPayloadSharedType on UISignalPayloadSharedType { metadata { __typename ...graphQLPair } publisherModule signalDetails { __typename ...uISignalSummary } signalUrn }  fragment uISignalSharedType on UISignalSharedType { topic payload { __typename ...uISignalPayloadSharedType } }  fragment paymentAction on PaymentAction { __typename analytics { eventName eventVersion payload } ... on PaymentShowToastMessageAction { toast { __typename ...egdsToast } } ... on PaymentNavigateToExternalLink { navigationLink } ... on PaymentShowDialogAction { dialog { __typename ...paymentDialog } } ... on PaymentShowErrorMessageAction { error { __typename ...messageContent } } ... on PaymentPublishSignalAction { signals { __typename ...signals } serverSignals { __typename ...uISignalSharedType } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment paymentPrimaryButton on PaymentPrimaryButton { action { __typename ...paymentAction } button { __typename ...uiPrimaryButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PaymentConflictingSheetQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhd/a$b;", "", "", "__typename", "Ljd/c;", "conflictingPaymentsListItem", "<init>", "(Ljava/lang/String;Ljd/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljd/c;", "()Ljd/c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hd.a$b, reason: from toString */
    public static final /* data */ class ConflictingPaymentsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ConflictingPaymentsListItem conflictingPaymentsListItem;

        public ConflictingPaymentsList(@NotNull String __typename, @NotNull ConflictingPaymentsListItem conflictingPaymentsListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(conflictingPaymentsListItem, "conflictingPaymentsListItem");
            this.__typename = __typename;
            this.conflictingPaymentsListItem = conflictingPaymentsListItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ConflictingPaymentsListItem getConflictingPaymentsListItem() {
            return this.conflictingPaymentsListItem;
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
            if (!(other instanceof ConflictingPaymentsList)) {
                return false;
            }
            ConflictingPaymentsList conflictingPaymentsList = (ConflictingPaymentsList) other;
            return Intrinsics.m123810e(this.__typename, conflictingPaymentsList.__typename) && Intrinsics.m123810e(this.conflictingPaymentsListItem, conflictingPaymentsList.conflictingPaymentsListItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.conflictingPaymentsListItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConflictingPaymentsList(__typename=" + this.__typename + ", conflictingPaymentsListItem=" + this.conflictingPaymentsListItem + ")";
        }
    }

    /* compiled from: PaymentConflictingSheetQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lhd/a$c;", "", "", "__typename", "Lxe/l0;", "paymentHeading", "Lxe/w1;", "paymentText", "<init>", "(Ljava/lang/String;Lxe/l0;Lxe/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lxe/l0;", "()Lxe/l0;", "Lxe/w1;", "()Lxe/w1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hd.a$c, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PaymentHeading paymentHeading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PaymentText paymentText;

        public Content(@NotNull String __typename, PaymentHeading paymentHeading, PaymentText paymentText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.paymentHeading = paymentHeading;
            this.paymentText = paymentText;
        }

        /* renamed from: a, reason: from getter */
        public final PaymentHeading getPaymentHeading() {
            return this.paymentHeading;
        }

        /* renamed from: b, reason: from getter */
        public final PaymentText getPaymentText() {
            return this.paymentText;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.paymentHeading, content.paymentHeading) && Intrinsics.m123810e(this.paymentText, content.paymentText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PaymentHeading paymentHeading = this.paymentHeading;
            int iHashCode2 = (iHashCode + (paymentHeading == null ? 0 : paymentHeading.hashCode())) * 31;
            PaymentText paymentText = this.paymentText;
            return iHashCode2 + (paymentText != null ? paymentText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", paymentHeading=" + this.paymentHeading + ", paymentText=" + this.paymentText + ")";
        }
    }

    /* compiled from: PaymentConflictingSheetQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhd/a$d;", "Lma/y0$a;", "Lhd/a$f;", "paymentConflictingSheet", "<init>", "(Lhd/a$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhd/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhd/a$f;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hd.a$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentConflictingSheet paymentConflictingSheet;

        public Data(@NotNull PaymentConflictingSheet paymentConflictingSheet) {
            Intrinsics.checkNotNullParameter(paymentConflictingSheet, "paymentConflictingSheet");
            this.paymentConflictingSheet = paymentConflictingSheet;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentConflictingSheet getPaymentConflictingSheet() {
            return this.paymentConflictingSheet;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.paymentConflictingSheet, ((Data) other).paymentConflictingSheet);
        }

        public int hashCode() {
            return this.paymentConflictingSheet.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(paymentConflictingSheet=" + this.paymentConflictingSheet + ")";
        }
    }

    /* compiled from: PaymentConflictingSheetQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lhd/a$e;", "", "", "__typename", "Lxe/k1;", "paymentPrimaryButton", "Lxe/t1;", "paymentTertiaryButton", "<init>", "(Ljava/lang/String;Lxe/k1;Lxe/t1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lxe/k1;", "()Lxe/k1;", "Lxe/t1;", "()Lxe/t1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hd.a$e, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PaymentPrimaryButton paymentPrimaryButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PaymentTertiaryButton paymentTertiaryButton;

        public Footer(@NotNull String __typename, PaymentPrimaryButton paymentPrimaryButton, PaymentTertiaryButton paymentTertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.paymentPrimaryButton = paymentPrimaryButton;
            this.paymentTertiaryButton = paymentTertiaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final PaymentPrimaryButton getPaymentPrimaryButton() {
            return this.paymentPrimaryButton;
        }

        /* renamed from: b, reason: from getter */
        public final PaymentTertiaryButton getPaymentTertiaryButton() {
            return this.paymentTertiaryButton;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.paymentPrimaryButton, footer.paymentPrimaryButton) && Intrinsics.m123810e(this.paymentTertiaryButton, footer.paymentTertiaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PaymentPrimaryButton paymentPrimaryButton = this.paymentPrimaryButton;
            int iHashCode2 = (iHashCode + (paymentPrimaryButton == null ? 0 : paymentPrimaryButton.hashCode())) * 31;
            PaymentTertiaryButton paymentTertiaryButton = this.paymentTertiaryButton;
            return iHashCode2 + (paymentTertiaryButton != null ? paymentTertiaryButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", paymentPrimaryButton=" + this.paymentPrimaryButton + ", paymentTertiaryButton=" + this.paymentTertiaryButton + ")";
        }
    }

    /* compiled from: PaymentConflictingSheetQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lhd/a$f;", "", "", "Lhd/a$b;", "conflictingPaymentsList", "Lhd/a$c;", "content", "Lhd/a$e;", "footer", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hd.a$f, reason: from toString */
    public static final /* data */ class PaymentConflictingSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ConflictingPaymentsList> conflictingPaymentsList;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Content> content;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Footer> footer;

        public PaymentConflictingSheet(@NotNull List<ConflictingPaymentsList> conflictingPaymentsList, @NotNull List<Content> content, @NotNull List<Footer> footer) {
            Intrinsics.checkNotNullParameter(conflictingPaymentsList, "conflictingPaymentsList");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(footer, "footer");
            this.conflictingPaymentsList = conflictingPaymentsList;
            this.content = content;
            this.footer = footer;
        }

        @NotNull
        /* renamed from: a */
        public final List<ConflictingPaymentsList> m94488a() {
            return this.conflictingPaymentsList;
        }

        @NotNull
        /* renamed from: b */
        public final List<Content> m94489b() {
            return this.content;
        }

        @NotNull
        /* renamed from: c */
        public final List<Footer> m94490c() {
            return this.footer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentConflictingSheet)) {
                return false;
            }
            PaymentConflictingSheet paymentConflictingSheet = (PaymentConflictingSheet) other;
            return Intrinsics.m123810e(this.conflictingPaymentsList, paymentConflictingSheet.conflictingPaymentsList) && Intrinsics.m123810e(this.content, paymentConflictingSheet.content) && Intrinsics.m123810e(this.footer, paymentConflictingSheet.footer);
        }

        public int hashCode() {
            return (((this.conflictingPaymentsList.hashCode() * 31) + this.content.hashCode()) * 31) + this.footer.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentConflictingSheet(conflictingPaymentsList=" + this.conflictingPaymentsList + ", content=" + this.content + ", footer=" + this.footer + ")";
        }
    }

    public PaymentConflictingSheetQuery(@NotNull ContextInput context, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.context = context;
        this.sessionId = sessionId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C34053c.f129311a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m94478a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentConflictingSheetQuery)) {
            return false;
        }
        PaymentConflictingSheetQuery paymentConflictingSheetQuery = (PaymentConflictingSheetQuery) other;
        return Intrinsics.m123810e(this.context, paymentConflictingSheetQuery.context) && Intrinsics.m123810e(this.sessionId, paymentConflictingSheetQuery.sessionId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.sessionId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "ddd277fc20f4d7fd7285628ab91161b84539c0753324bd43532f5cd8c114ceda";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "paymentConflictingSheet";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C43621a.f174692a.m137048a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C34056f.f129320a.m101413a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PaymentConflictingSheetQuery(context=" + this.context + ", sessionId=" + this.sessionId + ")";
    }
}
