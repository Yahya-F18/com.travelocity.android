package p737xe;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import ge.EgdsToast;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentAction.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u000b!)\u001c#\u001e\u001f3'1/,BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001c\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001f\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lxe/l;", "Lma/m0;", "", "__typename", "Lxe/l$a;", "analytics", "Lxe/l$h;", "onPaymentShowToastMessageAction", "Lxe/l$d;", "onPaymentNavigateToExternalLink", "Lxe/l$f;", "onPaymentShowDialogAction", "Lxe/l$g;", "onPaymentShowErrorMessageAction", "Lxe/l$e;", "onPaymentPublishSignalAction", "<init>", "(Ljava/lang/String;Lxe/l$a;Lxe/l$h;Lxe/l$d;Lxe/l$f;Lxe/l$g;Lxe/l$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Lxe/l$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxe/l$a;", PhoneLaunchActivity.TAG, "Lxe/l$h;", "()Lxe/l$h;", "Lxe/l$d;", "b", "()Lxe/l$d;", "h", "Lxe/l$f;", "()Lxe/l$f;", "i", "Lxe/l$g;", "()Lxe/l$g;", "j", "Lxe/l$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxe/l$e;", "k", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe.l, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Analytics analytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnPaymentShowToastMessageAction onPaymentShowToastMessageAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnPaymentNavigateToExternalLink onPaymentNavigateToExternalLink;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnPaymentShowDialogAction onPaymentShowDialogAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final OnPaymentShowErrorMessageAction onPaymentShowErrorMessageAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final OnPaymentPublishSignalAction onPaymentPublishSignalAction;

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lxe/l$a;", "", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String eventVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String payload;

        public Analytics(String str, String str2, String str3) {
            this.eventName = str;
            this.eventVersion = str2;
            this.payload = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.eventName, analytics.eventName) && Intrinsics.m123810e(this.eventVersion, analytics.eventVersion) && Intrinsics.m123810e(this.payload, analytics.payload);
        }

        public int hashCode() {
            String str = this.eventName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.eventVersion;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.payload;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Analytics(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxe/l$b;", "", "", "__typename", "Lxe/f0;", "paymentDialog", "<init>", "(Ljava/lang/String;Lxe/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/f0;", "()Lxe/f0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$b, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentDialog paymentDialog;

        public Dialog(@NotNull String __typename, @NotNull PaymentDialog paymentDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentDialog, "paymentDialog");
            this.__typename = __typename;
            this.paymentDialog = paymentDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentDialog getPaymentDialog() {
            return this.paymentDialog;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.paymentDialog, dialog.paymentDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", paymentDialog=" + this.paymentDialog + ")";
        }
    }

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxe/l$c;", "", "", "__typename", "Lxe/c;", UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, "<init>", "(Ljava/lang/String;Lxe/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/c;", "()Lxe/c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$c, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MessageContent messageContent;

        public Error(@NotNull String __typename, @NotNull MessageContent messageContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(messageContent, "messageContent");
            this.__typename = __typename;
            this.messageContent = messageContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MessageContent getMessageContent() {
            return this.messageContent;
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
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.__typename, error.__typename) && Intrinsics.m123810e(this.messageContent, error.messageContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.messageContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(__typename=" + this.__typename + ", messageContent=" + this.messageContent + ")";
        }
    }

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lxe/l$d;", "", "", "navigationLink", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$d, reason: from toString */
    public static final /* data */ class OnPaymentNavigateToExternalLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String navigationLink;

        public OnPaymentNavigateToExternalLink(@NotNull String navigationLink) {
            Intrinsics.checkNotNullParameter(navigationLink, "navigationLink");
            this.navigationLink = navigationLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getNavigationLink() {
            return this.navigationLink;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnPaymentNavigateToExternalLink) && Intrinsics.m123810e(this.navigationLink, ((OnPaymentNavigateToExternalLink) other).navigationLink);
        }

        public int hashCode() {
            return this.navigationLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPaymentNavigateToExternalLink(navigationLink=" + this.navigationLink + ")";
        }
    }

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lxe/l$e;", "", "", "Lxe/l$j;", "signals", "Lxe/l$i;", "serverSignals", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "getSignals$annotations", "()V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$e, reason: from toString */
    public static final /* data */ class OnPaymentPublishSignalAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Signal> signals;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ServerSignal> serverSignals;

        public OnPaymentPublishSignalAction(@NotNull List<Signal> signals, @NotNull List<ServerSignal> serverSignals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            Intrinsics.checkNotNullParameter(serverSignals, "serverSignals");
            this.signals = signals;
            this.serverSignals = serverSignals;
        }

        @NotNull
        /* renamed from: a */
        public final List<ServerSignal> m260668a() {
            return this.serverSignals;
        }

        @NotNull
        /* renamed from: b */
        public final List<Signal> m260669b() {
            return this.signals;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPaymentPublishSignalAction)) {
                return false;
            }
            OnPaymentPublishSignalAction onPaymentPublishSignalAction = (OnPaymentPublishSignalAction) other;
            return Intrinsics.m123810e(this.signals, onPaymentPublishSignalAction.signals) && Intrinsics.m123810e(this.serverSignals, onPaymentPublishSignalAction.serverSignals);
        }

        public int hashCode() {
            return (this.signals.hashCode() * 31) + this.serverSignals.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPaymentPublishSignalAction(signals=" + this.signals + ", serverSignals=" + this.serverSignals + ")";
        }
    }

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxe/l$f;", "", "Lxe/l$b;", "dialog", "<init>", "(Lxe/l$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxe/l$b;", "()Lxe/l$b;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$f, reason: from toString */
    public static final /* data */ class OnPaymentShowDialogAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Dialog dialog;

        public OnPaymentShowDialogAction(@NotNull Dialog dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.dialog = dialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Dialog getDialog() {
            return this.dialog;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnPaymentShowDialogAction) && Intrinsics.m123810e(this.dialog, ((OnPaymentShowDialogAction) other).dialog);
        }

        public int hashCode() {
            return this.dialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPaymentShowDialogAction(dialog=" + this.dialog + ")";
        }
    }

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxe/l$g;", "", "Lxe/l$c;", "error", "<init>", "(Lxe/l$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxe/l$c;", "()Lxe/l$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$g, reason: from toString */
    public static final /* data */ class OnPaymentShowErrorMessageAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Error error;

        public OnPaymentShowErrorMessageAction(@NotNull Error error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnPaymentShowErrorMessageAction) && Intrinsics.m123810e(this.error, ((OnPaymentShowErrorMessageAction) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPaymentShowErrorMessageAction(error=" + this.error + ")";
        }
    }

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxe/l$h;", "", "Lxe/l$k;", "toast", "<init>", "(Lxe/l$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxe/l$k;", "()Lxe/l$k;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$h, reason: from toString */
    public static final /* data */ class OnPaymentShowToastMessageAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Toast toast;

        public OnPaymentShowToastMessageAction(@NotNull Toast toast) {
            Intrinsics.checkNotNullParameter(toast, "toast");
            this.toast = toast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Toast getToast() {
            return this.toast;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnPaymentShowToastMessageAction) && Intrinsics.m123810e(this.toast, ((OnPaymentShowToastMessageAction) other).toast);
        }

        public int hashCode() {
            return this.toast.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPaymentShowToastMessageAction(toast=" + this.toast + ")";
        }
    }

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxe/l$i;", "", "", "__typename", "Lxe/r2;", "uISignalSharedType", "<init>", "(Ljava/lang/String;Lxe/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/r2;", "()Lxe/r2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$i, reason: from toString */
    public static final /* data */ class ServerSignal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UISignalSharedType uISignalSharedType;

        public ServerSignal(@NotNull String __typename, @NotNull UISignalSharedType uISignalSharedType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalSharedType, "uISignalSharedType");
            this.__typename = __typename;
            this.uISignalSharedType = uISignalSharedType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UISignalSharedType getUISignalSharedType() {
            return this.uISignalSharedType;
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
            if (!(other instanceof ServerSignal)) {
                return false;
            }
            ServerSignal serverSignal = (ServerSignal) other;
            return Intrinsics.m123810e(this.__typename, serverSignal.__typename) && Intrinsics.m123810e(this.uISignalSharedType, serverSignal.uISignalSharedType);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uISignalSharedType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServerSignal(__typename=" + this.__typename + ", uISignalSharedType=" + this.uISignalSharedType + ")";
        }
    }

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxe/l$j;", "", "", "__typename", "Lxe/e2;", "signals", "<init>", "(Ljava/lang/String;Lxe/e2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/e2;", "()Lxe/e2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$j, reason: from toString */
    public static final /* data */ class Signal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Signals signals;

        public Signal(@NotNull String __typename, @NotNull Signals signals) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(signals, "signals");
            this.__typename = __typename;
            this.signals = signals;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Signals getSignals() {
            return this.signals;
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
            if (!(other instanceof Signal)) {
                return false;
            }
            Signal signal = (Signal) other;
            return Intrinsics.m123810e(this.__typename, signal.__typename) && Intrinsics.m123810e(this.signals, signal.signals);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.signals.hashCode();
        }

        @NotNull
        public String toString() {
            return "Signal(__typename=" + this.__typename + ", signals=" + this.signals + ")";
        }
    }

    /* compiled from: PaymentAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxe/l$k;", "", "", "__typename", "Lge/ua;", "egdsToast", "<init>", "(Ljava/lang/String;Lge/ua;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ua;", "()Lge/ua;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.l$k, reason: from toString */
    public static final /* data */ class Toast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsToast egdsToast;

        public Toast(@NotNull String __typename, @NotNull EgdsToast egdsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsToast, "egdsToast");
            this.__typename = __typename;
            this.egdsToast = egdsToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsToast getEgdsToast() {
            return this.egdsToast;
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
            if (!(other instanceof Toast)) {
                return false;
            }
            Toast toast = (Toast) other;
            return Intrinsics.m123810e(this.__typename, toast.__typename) && Intrinsics.m123810e(this.egdsToast, toast.egdsToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toast(__typename=" + this.__typename + ", egdsToast=" + this.egdsToast + ")";
        }
    }

    public PaymentAction(@NotNull String __typename, Analytics analytics, OnPaymentShowToastMessageAction onPaymentShowToastMessageAction, OnPaymentNavigateToExternalLink onPaymentNavigateToExternalLink, OnPaymentShowDialogAction onPaymentShowDialogAction, OnPaymentShowErrorMessageAction onPaymentShowErrorMessageAction, OnPaymentPublishSignalAction onPaymentPublishSignalAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.analytics = analytics;
        this.onPaymentShowToastMessageAction = onPaymentShowToastMessageAction;
        this.onPaymentNavigateToExternalLink = onPaymentNavigateToExternalLink;
        this.onPaymentShowDialogAction = onPaymentShowDialogAction;
        this.onPaymentShowErrorMessageAction = onPaymentShowErrorMessageAction;
        this.onPaymentPublishSignalAction = onPaymentPublishSignalAction;
    }

    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final OnPaymentNavigateToExternalLink getOnPaymentNavigateToExternalLink() {
        return this.onPaymentNavigateToExternalLink;
    }

    /* renamed from: c, reason: from getter */
    public final OnPaymentPublishSignalAction getOnPaymentPublishSignalAction() {
        return this.onPaymentPublishSignalAction;
    }

    /* renamed from: d, reason: from getter */
    public final OnPaymentShowDialogAction getOnPaymentShowDialogAction() {
        return this.onPaymentShowDialogAction;
    }

    /* renamed from: e, reason: from getter */
    public final OnPaymentShowErrorMessageAction getOnPaymentShowErrorMessageAction() {
        return this.onPaymentShowErrorMessageAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentAction)) {
            return false;
        }
        PaymentAction paymentAction = (PaymentAction) other;
        return Intrinsics.m123810e(this.__typename, paymentAction.__typename) && Intrinsics.m123810e(this.analytics, paymentAction.analytics) && Intrinsics.m123810e(this.onPaymentShowToastMessageAction, paymentAction.onPaymentShowToastMessageAction) && Intrinsics.m123810e(this.onPaymentNavigateToExternalLink, paymentAction.onPaymentNavigateToExternalLink) && Intrinsics.m123810e(this.onPaymentShowDialogAction, paymentAction.onPaymentShowDialogAction) && Intrinsics.m123810e(this.onPaymentShowErrorMessageAction, paymentAction.onPaymentShowErrorMessageAction) && Intrinsics.m123810e(this.onPaymentPublishSignalAction, paymentAction.onPaymentPublishSignalAction);
    }

    /* renamed from: f, reason: from getter */
    public final OnPaymentShowToastMessageAction getOnPaymentShowToastMessageAction() {
        return this.onPaymentShowToastMessageAction;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Analytics analytics = this.analytics;
        int iHashCode2 = (iHashCode + (analytics == null ? 0 : analytics.hashCode())) * 31;
        OnPaymentShowToastMessageAction onPaymentShowToastMessageAction = this.onPaymentShowToastMessageAction;
        int iHashCode3 = (iHashCode2 + (onPaymentShowToastMessageAction == null ? 0 : onPaymentShowToastMessageAction.hashCode())) * 31;
        OnPaymentNavigateToExternalLink onPaymentNavigateToExternalLink = this.onPaymentNavigateToExternalLink;
        int iHashCode4 = (iHashCode3 + (onPaymentNavigateToExternalLink == null ? 0 : onPaymentNavigateToExternalLink.hashCode())) * 31;
        OnPaymentShowDialogAction onPaymentShowDialogAction = this.onPaymentShowDialogAction;
        int iHashCode5 = (iHashCode4 + (onPaymentShowDialogAction == null ? 0 : onPaymentShowDialogAction.hashCode())) * 31;
        OnPaymentShowErrorMessageAction onPaymentShowErrorMessageAction = this.onPaymentShowErrorMessageAction;
        int iHashCode6 = (iHashCode5 + (onPaymentShowErrorMessageAction == null ? 0 : onPaymentShowErrorMessageAction.hashCode())) * 31;
        OnPaymentPublishSignalAction onPaymentPublishSignalAction = this.onPaymentPublishSignalAction;
        return iHashCode6 + (onPaymentPublishSignalAction != null ? onPaymentPublishSignalAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentAction(__typename=" + this.__typename + ", analytics=" + this.analytics + ", onPaymentShowToastMessageAction=" + this.onPaymentShowToastMessageAction + ", onPaymentNavigateToExternalLink=" + this.onPaymentNavigateToExternalLink + ", onPaymentShowDialogAction=" + this.onPaymentShowDialogAction + ", onPaymentShowErrorMessageAction=" + this.onPaymentShowErrorMessageAction + ", onPaymentPublishSignalAction=" + this.onPaymentPublishSignalAction + ")";
    }
}
