package p181di;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import fi.CreditCardBookingBreakdown;
import fi.CreditCardIconText;
import ge.EgdsButton;
import ge.EgdsInlineLink;
import java.io.IOException;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p210ei.C24807h;
import p210ei.C24815p;
import p292hi.C32109a;
import qa.InterfaceC62145g;

/* compiled from: CreditCardApplicationPlacementQuery.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0010,-+./01(234567%8B!\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00069"}, m122960d2 = {"Ldi/a;", "Lma/y0;", "Ldi/a$i;", "Lma/w0;", "", "checkoutSessionId", "Lmd0/u40;", "context", "<init>", "(Lma/w0;Lmd0/u40;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", PhoneLaunchActivity.TAG, "l", "d", "o", "g", "k", "h", "n", "j", "m", "p", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: di.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardApplicationPlacementQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f75673d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> checkoutSessionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$a;", "", "", "__typename", "Lfi/a;", "creditCardBookingBreakdown", "<init>", "(Ljava/lang/String;Lfi/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfi/a;", "()Lfi/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$a, reason: from toString */
    public static final /* data */ class BookingBreakdown {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardBookingBreakdown creditCardBookingBreakdown;

        public BookingBreakdown(@NotNull String __typename, @NotNull CreditCardBookingBreakdown creditCardBookingBreakdown) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardBookingBreakdown, "creditCardBookingBreakdown");
            this.__typename = __typename;
            this.creditCardBookingBreakdown = creditCardBookingBreakdown;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardBookingBreakdown getCreditCardBookingBreakdown() {
            return this.creditCardBookingBreakdown;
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
            if (!(other instanceof BookingBreakdown)) {
                return false;
            }
            BookingBreakdown bookingBreakdown = (BookingBreakdown) other;
            return Intrinsics.m123810e(this.__typename, bookingBreakdown.__typename) && Intrinsics.m123810e(this.creditCardBookingBreakdown, bookingBreakdown.creditCardBookingBreakdown);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardBookingBreakdown.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingBreakdown(__typename=" + this.__typename + ", creditCardBookingBreakdown=" + this.creditCardBookingBreakdown + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$b;", "", "", "__typename", "Ldi/a$k;", "onCreditCardButton", "<init>", "(Ljava/lang/String;Ldi/a$k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldi/a$k;", "()Ldi/a$k;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$b, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnCreditCardButton onCreditCardButton;

        public Button(@NotNull String __typename, @NotNull OnCreditCardButton onCreditCardButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onCreditCardButton, "onCreditCardButton");
            this.__typename = __typename;
            this.onCreditCardButton = onCreditCardButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnCreditCardButton getOnCreditCardButton() {
            return this.onCreditCardButton;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.onCreditCardButton, button.onCreditCardButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onCreditCardButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", onCreditCardButton=" + this.onCreditCardButton + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$c;", "", "", "__typename", "Ldi/a$l;", "onEGDSInlineLink", "<init>", "(Ljava/lang/String;Ldi/a$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldi/a$l;", "()Ldi/a$l;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$c, reason: from toString */
    public static final /* data */ class CardFeeLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnEGDSInlineLink onEGDSInlineLink;

        public CardFeeLink(@NotNull String __typename, @NotNull OnEGDSInlineLink onEGDSInlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onEGDSInlineLink, "onEGDSInlineLink");
            this.__typename = __typename;
            this.onEGDSInlineLink = onEGDSInlineLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnEGDSInlineLink getOnEGDSInlineLink() {
            return this.onEGDSInlineLink;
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
            if (!(other instanceof CardFeeLink)) {
                return false;
            }
            CardFeeLink cardFeeLink = (CardFeeLink) other;
            return Intrinsics.m123810e(this.__typename, cardFeeLink.__typename) && Intrinsics.m123810e(this.onEGDSInlineLink, cardFeeLink.onEGDSInlineLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onEGDSInlineLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardFeeLink(__typename=" + this.__typename + ", onEGDSInlineLink=" + this.onEGDSInlineLink + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$d;", "", "", "__typename", "Ldi/a$o;", "onImage", "<init>", "(Ljava/lang/String;Ldi/a$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldi/a$o;", "()Ldi/a$o;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$d, reason: from toString */
    public static final /* data */ class CardImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnImage onImage;

        public CardImage(@NotNull String __typename, @NotNull OnImage onImage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onImage, "onImage");
            this.__typename = __typename;
            this.onImage = onImage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnImage getOnImage() {
            return this.onImage;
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
            if (!(other instanceof CardImage)) {
                return false;
            }
            CardImage cardImage = (CardImage) other;
            return Intrinsics.m123810e(this.__typename, cardImage.__typename) && Intrinsics.m123810e(this.onImage, cardImage.onImage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onImage.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardImage(__typename=" + this.__typename + ", onImage=" + this.onImage + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ldi/a$e;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$e, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m64236a() {
            return "query CreditCardApplicationPlacement($checkoutSessionId: String, $context: ContextInput!) { creditCardApplicationPlacement(checkoutSessionId: $checkoutSessionId, context: $context) { accessibilityHeading applicationPageUrl termsClaim cardFeeLink { __typename ... on EGDSInlineLink { __typename ...egdsInlineLink } } cardImage { __typename ... on Image { __typename ...image } } cta { button { __typename ... on CreditCardButton { __typename ...egdsButton } } } ctaIcon { __typename ... on Icon { __typename ...icon } } ctaAccessibility ctaMessage featuredHeading headingClaim { __typename ... on EGDSPlainText { text accessibility } } subHeadingClaim { __typename ...creditCardIconText } termsClaim bookingBreakdown { __typename ...creditCardBookingBreakdown } } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment creditCardIconText on CreditCardIconText { icon { __typename ... on Icon { __typename ...icon } } position text }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment creditCardBookingBreakdownLineItem on CreditCardBookingBreakdownLineItem { title { __typename ...egdsStylizedText } value { __typename ...egdsStylizedText } }  fragment creditCardBookingBreakdown on CreditCardBookingBreakdown { accessibility bookingBreakdownLineItems { __typename ...creditCardBookingBreakdownLineItem } total { __typename ...creditCardBookingBreakdownLineItem } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b$\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b0\u0010\u001aR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010#\u001a\u0004\b4\u0010\u001aR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010#\u001a\u0004\b5\u0010\u001aR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b&\u0010<\u001a\u0004\b%\u0010=¨\u0006>"}, m122960d2 = {"Ldi/a$f;", "", "", "accessibilityHeading", "applicationPageUrl", "termsClaim", "Ldi/a$c;", "cardFeeLink", "Ldi/a$d;", "cardImage", "Ldi/a$g;", "cta", "Ldi/a$h;", "ctaIcon", "ctaAccessibility", "ctaMessage", "featuredHeading", "Ldi/a$j;", "headingClaim", "Ldi/a$p;", "subHeadingClaim", "Ldi/a$a;", "bookingBreakdown", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldi/a$c;Ldi/a$d;Ldi/a$g;Ldi/a$h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldi/a$j;Ldi/a$p;Ldi/a$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "m", "d", "Ldi/a$c;", "()Ldi/a$c;", "e", "Ldi/a$d;", "()Ldi/a$d;", PhoneLaunchActivity.TAG, "Ldi/a$g;", "()Ldi/a$g;", "g", "Ldi/a$h;", "h", "()Ldi/a$h;", "i", "j", "k", "Ldi/a$j;", "()Ldi/a$j;", "l", "Ldi/a$p;", "()Ldi/a$p;", "Ldi/a$a;", "()Ldi/a$a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$f, reason: from toString */
    public static final /* data */ class CreditCardApplicationPlacement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibilityHeading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String applicationPageUrl;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String termsClaim;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CardFeeLink cardFeeLink;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final CardImage cardImage;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Cta cta;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final CtaIcon ctaIcon;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final String ctaAccessibility;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final String ctaMessage;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final String featuredHeading;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final HeadingClaim headingClaim;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final SubHeadingClaim subHeadingClaim;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final BookingBreakdown bookingBreakdown;

        public CreditCardApplicationPlacement(String str, @NotNull String applicationPageUrl, @NotNull String termsClaim, @NotNull CardFeeLink cardFeeLink, @NotNull CardImage cardImage, Cta cta, CtaIcon ctaIcon, @NotNull String ctaAccessibility, @NotNull String ctaMessage, String str2, @NotNull HeadingClaim headingClaim, @NotNull SubHeadingClaim subHeadingClaim, BookingBreakdown bookingBreakdown) {
            Intrinsics.checkNotNullParameter(applicationPageUrl, "applicationPageUrl");
            Intrinsics.checkNotNullParameter(termsClaim, "termsClaim");
            Intrinsics.checkNotNullParameter(cardFeeLink, "cardFeeLink");
            Intrinsics.checkNotNullParameter(cardImage, "cardImage");
            Intrinsics.checkNotNullParameter(ctaAccessibility, "ctaAccessibility");
            Intrinsics.checkNotNullParameter(ctaMessage, "ctaMessage");
            Intrinsics.checkNotNullParameter(headingClaim, "headingClaim");
            Intrinsics.checkNotNullParameter(subHeadingClaim, "subHeadingClaim");
            this.accessibilityHeading = str;
            this.applicationPageUrl = applicationPageUrl;
            this.termsClaim = termsClaim;
            this.cardFeeLink = cardFeeLink;
            this.cardImage = cardImage;
            this.cta = cta;
            this.ctaIcon = ctaIcon;
            this.ctaAccessibility = ctaAccessibility;
            this.ctaMessage = ctaMessage;
            this.featuredHeading = str2;
            this.headingClaim = headingClaim;
            this.subHeadingClaim = subHeadingClaim;
            this.bookingBreakdown = bookingBreakdown;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityHeading() {
            return this.accessibilityHeading;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getApplicationPageUrl() {
            return this.applicationPageUrl;
        }

        /* renamed from: c, reason: from getter */
        public final BookingBreakdown getBookingBreakdown() {
            return this.bookingBreakdown;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final CardFeeLink getCardFeeLink() {
            return this.cardFeeLink;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final CardImage getCardImage() {
            return this.cardImage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreditCardApplicationPlacement)) {
                return false;
            }
            CreditCardApplicationPlacement creditCardApplicationPlacement = (CreditCardApplicationPlacement) other;
            return Intrinsics.m123810e(this.accessibilityHeading, creditCardApplicationPlacement.accessibilityHeading) && Intrinsics.m123810e(this.applicationPageUrl, creditCardApplicationPlacement.applicationPageUrl) && Intrinsics.m123810e(this.termsClaim, creditCardApplicationPlacement.termsClaim) && Intrinsics.m123810e(this.cardFeeLink, creditCardApplicationPlacement.cardFeeLink) && Intrinsics.m123810e(this.cardImage, creditCardApplicationPlacement.cardImage) && Intrinsics.m123810e(this.cta, creditCardApplicationPlacement.cta) && Intrinsics.m123810e(this.ctaIcon, creditCardApplicationPlacement.ctaIcon) && Intrinsics.m123810e(this.ctaAccessibility, creditCardApplicationPlacement.ctaAccessibility) && Intrinsics.m123810e(this.ctaMessage, creditCardApplicationPlacement.ctaMessage) && Intrinsics.m123810e(this.featuredHeading, creditCardApplicationPlacement.featuredHeading) && Intrinsics.m123810e(this.headingClaim, creditCardApplicationPlacement.headingClaim) && Intrinsics.m123810e(this.subHeadingClaim, creditCardApplicationPlacement.subHeadingClaim) && Intrinsics.m123810e(this.bookingBreakdown, creditCardApplicationPlacement.bookingBreakdown);
        }

        /* renamed from: f, reason: from getter */
        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getCtaAccessibility() {
            return this.ctaAccessibility;
        }

        /* renamed from: h, reason: from getter */
        public final CtaIcon getCtaIcon() {
            return this.ctaIcon;
        }

        public int hashCode() {
            String str = this.accessibilityHeading;
            int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.applicationPageUrl.hashCode()) * 31) + this.termsClaim.hashCode()) * 31) + this.cardFeeLink.hashCode()) * 31) + this.cardImage.hashCode()) * 31;
            Cta cta = this.cta;
            int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
            CtaIcon ctaIcon = this.ctaIcon;
            int iHashCode3 = (((((iHashCode2 + (ctaIcon == null ? 0 : ctaIcon.hashCode())) * 31) + this.ctaAccessibility.hashCode()) * 31) + this.ctaMessage.hashCode()) * 31;
            String str2 = this.featuredHeading;
            int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.headingClaim.hashCode()) * 31) + this.subHeadingClaim.hashCode()) * 31;
            BookingBreakdown bookingBreakdown = this.bookingBreakdown;
            return iHashCode4 + (bookingBreakdown != null ? bookingBreakdown.hashCode() : 0);
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String getCtaMessage() {
            return this.ctaMessage;
        }

        /* renamed from: j, reason: from getter */
        public final String getFeaturedHeading() {
            return this.featuredHeading;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final HeadingClaim getHeadingClaim() {
            return this.headingClaim;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final SubHeadingClaim getSubHeadingClaim() {
            return this.subHeadingClaim;
        }

        @NotNull
        /* renamed from: m, reason: from getter */
        public final String getTermsClaim() {
            return this.termsClaim;
        }

        @NotNull
        public String toString() {
            return "CreditCardApplicationPlacement(accessibilityHeading=" + this.accessibilityHeading + ", applicationPageUrl=" + this.applicationPageUrl + ", termsClaim=" + this.termsClaim + ", cardFeeLink=" + this.cardFeeLink + ", cardImage=" + this.cardImage + ", cta=" + this.cta + ", ctaIcon=" + this.ctaIcon + ", ctaAccessibility=" + this.ctaAccessibility + ", ctaMessage=" + this.ctaMessage + ", featuredHeading=" + this.featuredHeading + ", headingClaim=" + this.headingClaim + ", subHeadingClaim=" + this.subHeadingClaim + ", bookingBreakdown=" + this.bookingBreakdown + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ldi/a$g;", "", "Ldi/a$b;", "button", "<init>", "(Ldi/a$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldi/a$b;", "()Ldi/a$b;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$g, reason: from toString */
    public static final /* data */ class Cta {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        public Cta(@NotNull Button button) {
            Intrinsics.checkNotNullParameter(button, "button");
            this.button = button;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cta) && Intrinsics.m123810e(this.button, ((Cta) other).button);
        }

        public int hashCode() {
            return this.button.hashCode();
        }

        @NotNull
        public String toString() {
            return "Cta(button=" + this.button + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$h;", "", "", "__typename", "Ldi/a$n;", "onIcon", "<init>", "(Ljava/lang/String;Ldi/a$n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldi/a$n;", "()Ldi/a$n;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$h, reason: from toString */
    public static final /* data */ class CtaIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnIcon onIcon;

        public CtaIcon(@NotNull String __typename, @NotNull OnIcon onIcon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onIcon, "onIcon");
            this.__typename = __typename;
            this.onIcon = onIcon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnIcon getOnIcon() {
            return this.onIcon;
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
            if (!(other instanceof CtaIcon)) {
                return false;
            }
            CtaIcon ctaIcon = (CtaIcon) other;
            return Intrinsics.m123810e(this.__typename, ctaIcon.__typename) && Intrinsics.m123810e(this.onIcon, ctaIcon.onIcon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "CtaIcon(__typename=" + this.__typename + ", onIcon=" + this.onIcon + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldi/a$i;", "Lma/y0$a;", "Ldi/a$f;", "creditCardApplicationPlacement", "<init>", "(Ldi/a$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldi/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldi/a$f;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$i, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final CreditCardApplicationPlacement creditCardApplicationPlacement;

        public Data(CreditCardApplicationPlacement creditCardApplicationPlacement) {
            this.creditCardApplicationPlacement = creditCardApplicationPlacement;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationPlacement getCreditCardApplicationPlacement() {
            return this.creditCardApplicationPlacement;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardApplicationPlacement, ((Data) other).creditCardApplicationPlacement);
        }

        public int hashCode() {
            CreditCardApplicationPlacement creditCardApplicationPlacement = this.creditCardApplicationPlacement;
            if (creditCardApplicationPlacement == null) {
                return 0;
            }
            return creditCardApplicationPlacement.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardApplicationPlacement=" + this.creditCardApplicationPlacement + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$j;", "", "", "__typename", "Ldi/a$m;", "onEGDSPlainText", "<init>", "(Ljava/lang/String;Ldi/a$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldi/a$m;", "()Ldi/a$m;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$j, reason: from toString */
    public static final /* data */ class HeadingClaim {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnEGDSPlainText onEGDSPlainText;

        public HeadingClaim(@NotNull String __typename, @NotNull OnEGDSPlainText onEGDSPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onEGDSPlainText, "onEGDSPlainText");
            this.__typename = __typename;
            this.onEGDSPlainText = onEGDSPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnEGDSPlainText getOnEGDSPlainText() {
            return this.onEGDSPlainText;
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
            if (!(other instanceof HeadingClaim)) {
                return false;
            }
            HeadingClaim headingClaim = (HeadingClaim) other;
            return Intrinsics.m123810e(this.__typename, headingClaim.__typename) && Intrinsics.m123810e(this.onEGDSPlainText, headingClaim.onEGDSPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onEGDSPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeadingClaim(__typename=" + this.__typename + ", onEGDSPlainText=" + this.onEGDSPlainText + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$k;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$k, reason: from toString */
    public static final /* data */ class OnCreditCardButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsButton egdsButton;

        public OnCreditCardButton(@NotNull String __typename, EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof OnCreditCardButton)) {
                return false;
            }
            OnCreditCardButton onCreditCardButton = (OnCreditCardButton) other;
            return Intrinsics.m123810e(this.__typename, onCreditCardButton.__typename) && Intrinsics.m123810e(this.egdsButton, onCreditCardButton.egdsButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsButton egdsButton = this.egdsButton;
            return iHashCode + (egdsButton == null ? 0 : egdsButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnCreditCardButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$l;", "", "", "__typename", "Lge/y4;", "egdsInlineLink", "<init>", "(Ljava/lang/String;Lge/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/y4;", "()Lge/y4;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$l, reason: from toString */
    public static final /* data */ class OnEGDSInlineLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsInlineLink egdsInlineLink;

        public OnEGDSInlineLink(@NotNull String __typename, @NotNull EgdsInlineLink egdsInlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsInlineLink, "egdsInlineLink");
            this.__typename = __typename;
            this.egdsInlineLink = egdsInlineLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsInlineLink getEgdsInlineLink() {
            return this.egdsInlineLink;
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
            if (!(other instanceof OnEGDSInlineLink)) {
                return false;
            }
            OnEGDSInlineLink onEGDSInlineLink = (OnEGDSInlineLink) other;
            return Intrinsics.m123810e(this.__typename, onEGDSInlineLink.__typename) && Intrinsics.m123810e(this.egdsInlineLink, onEGDSInlineLink.egdsInlineLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsInlineLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSInlineLink(__typename=" + this.__typename + ", egdsInlineLink=" + this.egdsInlineLink + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ldi/a$m;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$m, reason: from toString */
    public static final /* data */ class OnEGDSPlainText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public OnEGDSPlainText(@NotNull String text, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSPlainText)) {
                return false;
            }
            OnEGDSPlainText onEGDSPlainText = (OnEGDSPlainText) other;
            return Intrinsics.m123810e(this.text, onEGDSPlainText.text) && Intrinsics.m123810e(this.accessibility, onEGDSPlainText.accessibility);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnEGDSPlainText(text=" + this.text + ", accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$n;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$n, reason: from toString */
    public static final /* data */ class OnIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public OnIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof OnIcon)) {
                return false;
            }
            OnIcon onIcon = (OnIcon) other;
            return Intrinsics.m123810e(this.__typename, onIcon.__typename) && Intrinsics.m123810e(this.icon, onIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$o;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$o, reason: from toString */
    public static final /* data */ class OnImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public OnImage(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof OnImage)) {
                return false;
            }
            OnImage onImage = (OnImage) other;
            return Intrinsics.m123810e(this.__typename, onImage.__typename) && Intrinsics.m123810e(this.image, onImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: CreditCardApplicationPlacementQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldi/a$p;", "", "", "__typename", "Lfi/i;", "creditCardIconText", "<init>", "(Ljava/lang/String;Lfi/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfi/i;", "()Lfi/i;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di.a$p, reason: from toString */
    public static final /* data */ class SubHeadingClaim {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardIconText creditCardIconText;

        public SubHeadingClaim(@NotNull String __typename, @NotNull CreditCardIconText creditCardIconText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardIconText, "creditCardIconText");
            this.__typename = __typename;
            this.creditCardIconText = creditCardIconText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardIconText getCreditCardIconText() {
            return this.creditCardIconText;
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
            if (!(other instanceof SubHeadingClaim)) {
                return false;
            }
            SubHeadingClaim subHeadingClaim = (SubHeadingClaim) other;
            return Intrinsics.m123810e(this.__typename, subHeadingClaim.__typename) && Intrinsics.m123810e(this.creditCardIconText, subHeadingClaim.creditCardIconText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardIconText.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubHeadingClaim(__typename=" + this.__typename + ", creditCardIconText=" + this.creditCardIconText + ")";
        }
    }

    public CreditCardApplicationPlacementQuery(@NotNull AbstractC46506w0<String> checkoutSessionId, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.checkoutSessionId = checkoutSessionId;
        this.context = context;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m64226a() {
        return this.checkoutSessionId;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C24807h.f88941a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m64236a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationPlacementQuery)) {
            return false;
        }
        CreditCardApplicationPlacementQuery creditCardApplicationPlacementQuery = (CreditCardApplicationPlacementQuery) other;
        return Intrinsics.m123810e(this.checkoutSessionId, creditCardApplicationPlacementQuery.checkoutSessionId) && Intrinsics.m123810e(this.context, creditCardApplicationPlacementQuery.context);
    }

    public int hashCode() {
        return (this.checkoutSessionId.hashCode() * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "3dce415c3037908a46edab55af855de2f96b9ecaf2c715ff5872847abf396344";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreditCardApplicationPlacement";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C32109a.f120755a.m95068a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C24815p.f88965a.m73625a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationPlacementQuery(checkoutSessionId=" + this.checkoutSessionId + ", context=" + this.context + ")";
    }
}
