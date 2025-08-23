package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import ge.EgdsSpannableList;
import ge.EgdsSpannableText;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import ke.ClientSideAnalytics;
import ke.UiBanner;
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
import md0.cy0;
import md0.hy0;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79520h0;
import p734xb.C82301t8;
import p734xb.C82414z7;
import qa.InterfaceC62145g;
import re.FlightDelayBenefitPass;
import re.LoyaltyButton;

/* compiled from: FlightDelayBenefitPageQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b#\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u001b6789:.1;<=>?@ABC3DEFG+4H2I5Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010\u0011J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b1\u00100R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00058\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00100R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00058\u0006¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b2\u00100R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00100¨\u0006J"}, m122960d2 = {"Lwb/h0;", "Lma/y0;", "Lwb/h0$h;", "Lmd0/u40;", "context", "Lma/w0;", "", "flightRegistrationId", "orderId", "Lmd0/cy0;", "source", "Lmd0/hy0;", "pageOrigin", "redirectUrl", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "e", "g", "h", "l", "r", "m", "y", "q", "p", "s", "n", "a0", "w", "o", Defaults.ABLY_VERSION_PARAM, "x", "i", "j", "k", "z", "t", "u", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.h0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class FlightDelayBenefitPageQuery implements InterfaceC46510y0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f324825h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> flightRegistrationId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> orderId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<cy0> source;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<hy0> pageOrigin;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> redirectUrl;

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$a0;", "", "", "__typename", "Lre/a00;", "loyaltyButton", "<init>", "(Ljava/lang/String;Lre/a00;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/a00;", "()Lre/a00;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$a0, reason: from toString */
    public static final /* data */ class ViewLoungesButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyButton loyaltyButton;

        public ViewLoungesButton(@NotNull String __typename, @NotNull LoyaltyButton loyaltyButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyButton, "loyaltyButton");
            this.__typename = __typename;
            this.loyaltyButton = loyaltyButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyButton getLoyaltyButton() {
            return this.loyaltyButton;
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
            if (!(other instanceof ViewLoungesButton)) {
                return false;
            }
            ViewLoungesButton viewLoungesButton = (ViewLoungesButton) other;
            return Intrinsics.m123810e(this.__typename, viewLoungesButton.__typename) && Intrinsics.m123810e(this.loyaltyButton, viewLoungesButton.loyaltyButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewLoungesButton(__typename=" + this.__typename + ", loyaltyButton=" + this.loyaltyButton + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$b;", "", "", "__typename", "Lre/iv;", "flightDelayBenefitPass", "<init>", "(Ljava/lang/String;Lre/iv;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/iv;", "()Lre/iv;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$b, reason: from toString */
    public static final /* data */ class BenefitPass {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightDelayBenefitPass flightDelayBenefitPass;

        public BenefitPass(@NotNull String __typename, @NotNull FlightDelayBenefitPass flightDelayBenefitPass) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightDelayBenefitPass, "flightDelayBenefitPass");
            this.__typename = __typename;
            this.flightDelayBenefitPass = flightDelayBenefitPass;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightDelayBenefitPass getFlightDelayBenefitPass() {
            return this.flightDelayBenefitPass;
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
            if (!(other instanceof BenefitPass)) {
                return false;
            }
            BenefitPass benefitPass = (BenefitPass) other;
            return Intrinsics.m123810e(this.__typename, benefitPass.__typename) && Intrinsics.m123810e(this.flightDelayBenefitPass, benefitPass.flightDelayBenefitPass);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightDelayBenefitPass.hashCode();
        }

        @NotNull
        public String toString() {
            return "BenefitPass(__typename=" + this.__typename + ", flightDelayBenefitPass=" + this.flightDelayBenefitPass + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/h0$c;", "", "", "__typename", "Lwb/h0$q;", "onExploreLoungesFallback", "Lwb/h0$s;", "onFlightDelayBenefitsNearYouResult", "<init>", "(Ljava/lang/String;Lwb/h0$q;Lwb/h0$s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwb/h0$q;", "()Lwb/h0$q;", "Lwb/h0$s;", "()Lwb/h0$s;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$c, reason: from toString */
    public static final /* data */ class BenefitsNearYou {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnExploreLoungesFallback onExploreLoungesFallback;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnFlightDelayBenefitsNearYouResult onFlightDelayBenefitsNearYouResult;

        public BenefitsNearYou(@NotNull String __typename, OnExploreLoungesFallback onExploreLoungesFallback, OnFlightDelayBenefitsNearYouResult onFlightDelayBenefitsNearYouResult) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onExploreLoungesFallback = onExploreLoungesFallback;
            this.onFlightDelayBenefitsNearYouResult = onFlightDelayBenefitsNearYouResult;
        }

        /* renamed from: a, reason: from getter */
        public final OnExploreLoungesFallback getOnExploreLoungesFallback() {
            return this.onExploreLoungesFallback;
        }

        /* renamed from: b, reason: from getter */
        public final OnFlightDelayBenefitsNearYouResult getOnFlightDelayBenefitsNearYouResult() {
            return this.onFlightDelayBenefitsNearYouResult;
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
            if (!(other instanceof BenefitsNearYou)) {
                return false;
            }
            BenefitsNearYou benefitsNearYou = (BenefitsNearYou) other;
            return Intrinsics.m123810e(this.__typename, benefitsNearYou.__typename) && Intrinsics.m123810e(this.onExploreLoungesFallback, benefitsNearYou.onExploreLoungesFallback) && Intrinsics.m123810e(this.onFlightDelayBenefitsNearYouResult, benefitsNearYou.onFlightDelayBenefitsNearYouResult);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnExploreLoungesFallback onExploreLoungesFallback = this.onExploreLoungesFallback;
            int iHashCode2 = (iHashCode + (onExploreLoungesFallback == null ? 0 : onExploreLoungesFallback.hashCode())) * 31;
            OnFlightDelayBenefitsNearYouResult onFlightDelayBenefitsNearYouResult = this.onFlightDelayBenefitsNearYouResult;
            return iHashCode2 + (onFlightDelayBenefitsNearYouResult != null ? onFlightDelayBenefitsNearYouResult.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BenefitsNearYou(__typename=" + this.__typename + ", onExploreLoungesFallback=" + this.onExploreLoungesFallback + ", onFlightDelayBenefitsNearYouResult=" + this.onFlightDelayBenefitsNearYouResult + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$d;", "", "", "__typename", "Lre/a00;", "loyaltyButton", "<init>", "(Ljava/lang/String;Lre/a00;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/a00;", "()Lre/a00;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$d, reason: from toString */
    public static final /* data */ class Button1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyButton loyaltyButton;

        public Button1(@NotNull String __typename, @NotNull LoyaltyButton loyaltyButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyButton, "loyaltyButton");
            this.__typename = __typename;
            this.loyaltyButton = loyaltyButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyButton getLoyaltyButton() {
            return this.loyaltyButton;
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
            if (!(other instanceof Button1)) {
                return false;
            }
            Button1 button1 = (Button1) other;
            return Intrinsics.m123810e(this.__typename, button1.__typename) && Intrinsics.m123810e(this.loyaltyButton, button1.loyaltyButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button1(__typename=" + this.__typename + ", loyaltyButton=" + this.loyaltyButton + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$e;", "", "", "__typename", "Lre/a00;", "loyaltyButton", "<init>", "(Ljava/lang/String;Lre/a00;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/a00;", "()Lre/a00;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$e, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyButton loyaltyButton;

        public Button(@NotNull String __typename, @NotNull LoyaltyButton loyaltyButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyButton, "loyaltyButton");
            this.__typename = __typename;
            this.loyaltyButton = loyaltyButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyButton getLoyaltyButton() {
            return this.loyaltyButton;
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
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.loyaltyButton, button.loyaltyButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", loyaltyButton=" + this.loyaltyButton + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$f;", "", "", "__typename", "Lre/a00;", "loyaltyButton", "<init>", "(Ljava/lang/String;Lre/a00;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/a00;", "()Lre/a00;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$f, reason: from toString */
    public static final /* data */ class ClaimButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyButton loyaltyButton;

        public ClaimButton(@NotNull String __typename, @NotNull LoyaltyButton loyaltyButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyButton, "loyaltyButton");
            this.__typename = __typename;
            this.loyaltyButton = loyaltyButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyButton getLoyaltyButton() {
            return this.loyaltyButton;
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
            if (!(other instanceof ClaimButton)) {
                return false;
            }
            ClaimButton claimButton = (ClaimButton) other;
            return Intrinsics.m123810e(this.__typename, claimButton.__typename) && Intrinsics.m123810e(this.loyaltyButton, claimButton.loyaltyButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClaimButton(__typename=" + this.__typename + ", loyaltyButton=" + this.loyaltyButton + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/h0$g;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$g, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248501a() {
            return "query flightDelayBenefitPage($context: ContextInput!, $flightRegistrationId: String, $orderId: String, $source: FlightDelayBenefitSource, $pageOrigin: FlightDelayPageOrigin, $redirectUrl: String) { flightDelayBenefitPage(context: $context, flightRegistrationId: $flightRegistrationId, orderId: $orderId, source: $source, pageOrigin: $pageOrigin, redirectUrl: $redirectUrl) { __typename ... on FlightDelayBenefitPageSuccessResponse { flightDelayBenefits { title tierInfo description spannableDisclaimer: disclaimer { __typename ...egdsSpannableText } nextCarouselLabel previousCarouselLabel benefitPasses { __typename ...flightDelayBenefitPass } title } benefitsNearYou { __typename ... on ExploreLoungesFallback { title loungesDescription: description { __typename ...egdsSpannableText } } ... on FlightDelayBenefitsNearYouResult { disclaimer image { __typename ...image } subtitle title viewLoungesButton { __typename ...loyaltyButton } } } redeemOneKeyCash { list { __typename ...egdsSpannableList } redeemButton { __typename ...loyaltyButton } title sheet { claimButton { __typename ...loyaltyButton } dismissButton { __typename ...loyaltyButton } errorAnalytics { __typename ...clientSideAnalytics } errorBanner { __typename ...uiBanner } successSheet { analytics { __typename ...clientSideAnalytics } button { __typename ...loyaltyButton } textContents } textContents } } } ... on FlightDelayPageError { button { __typename ...loyaltyButton } description reasons { __typename ...egdsSpannableList } title } } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment base64Image on Base64Image { imageDescription: description encodedBase64Data }  fragment flightDelayBenefitPass on FlightDelayBenefitPass { brandLogo { __typename ...image } expiresOn expiresOnAccessibilityLabel expiresOnLabel name paginationText passAccessibilityLabel qrCode { __typename ...image ...base64Image } qrId qrIdAccessibilityLabel }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment loyaltyButton on LoyaltyButton { accessibilityLabel button { __typename ...uiPrimaryButton ...uiSecondaryButton ...uITertiaryButton } action { __typename ...uiLinkAction } }  fragment egdsSpannableListItem on EGDSSpannableListItem { __typename text { __typename ...egdsSpannableText } }  fragment egdsSpannableList on EGDSSpannableList { __typename items { __typename ...egdsSpannableListItem } listType }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/h0$h;", "Lma/y0$a;", "Lwb/h0$l;", "flightDelayBenefitPage", "<init>", "(Lwb/h0$l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/h0$l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/h0$l;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$h, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightDelayBenefitPage flightDelayBenefitPage;

        public Data(@NotNull FlightDelayBenefitPage flightDelayBenefitPage) {
            Intrinsics.checkNotNullParameter(flightDelayBenefitPage, "flightDelayBenefitPage");
            this.flightDelayBenefitPage = flightDelayBenefitPage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightDelayBenefitPage getFlightDelayBenefitPage() {
            return this.flightDelayBenefitPage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightDelayBenefitPage, ((Data) other).flightDelayBenefitPage);
        }

        public int hashCode() {
            return this.flightDelayBenefitPage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightDelayBenefitPage=" + this.flightDelayBenefitPage + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$i;", "", "", "__typename", "Lre/a00;", "loyaltyButton", "<init>", "(Ljava/lang/String;Lre/a00;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/a00;", "()Lre/a00;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$i, reason: from toString */
    public static final /* data */ class DismissButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyButton loyaltyButton;

        public DismissButton(@NotNull String __typename, @NotNull LoyaltyButton loyaltyButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyButton, "loyaltyButton");
            this.__typename = __typename;
            this.loyaltyButton = loyaltyButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyButton getLoyaltyButton() {
            return this.loyaltyButton;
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
            if (!(other instanceof DismissButton)) {
                return false;
            }
            DismissButton dismissButton = (DismissButton) other;
            return Intrinsics.m123810e(this.__typename, dismissButton.__typename) && Intrinsics.m123810e(this.loyaltyButton, dismissButton.loyaltyButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissButton(__typename=" + this.__typename + ", loyaltyButton=" + this.loyaltyButton + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$j;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$j, reason: from toString */
    public static final /* data */ class ErrorAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ErrorAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ErrorAnalytics)) {
                return false;
            }
            ErrorAnalytics errorAnalytics = (ErrorAnalytics) other;
            return Intrinsics.m123810e(this.__typename, errorAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, errorAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$k;", "", "", "__typename", "Lke/h3;", "uiBanner", "<init>", "(Ljava/lang/String;Lke/h3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/h3;", "()Lke/h3;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$k, reason: from toString */
    public static final /* data */ class ErrorBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiBanner uiBanner;

        public ErrorBanner(@NotNull String __typename, @NotNull UiBanner uiBanner) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiBanner, "uiBanner");
            this.__typename = __typename;
            this.uiBanner = uiBanner;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiBanner getUiBanner() {
            return this.uiBanner;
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
            if (!(other instanceof ErrorBanner)) {
                return false;
            }
            ErrorBanner errorBanner = (ErrorBanner) other;
            return Intrinsics.m123810e(this.__typename, errorBanner.__typename) && Intrinsics.m123810e(this.uiBanner, errorBanner.uiBanner);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorBanner(__typename=" + this.__typename + ", uiBanner=" + this.uiBanner + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/h0$l;", "", "", "__typename", "Lwb/h0$r;", "onFlightDelayBenefitPageSuccessResponse", "Lwb/h0$t;", "onFlightDelayPageError", "<init>", "(Ljava/lang/String;Lwb/h0$r;Lwb/h0$t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwb/h0$r;", "()Lwb/h0$r;", "Lwb/h0$t;", "()Lwb/h0$t;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$l, reason: from toString */
    public static final /* data */ class FlightDelayBenefitPage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnFlightDelayBenefitPageSuccessResponse onFlightDelayBenefitPageSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnFlightDelayPageError onFlightDelayPageError;

        public FlightDelayBenefitPage(@NotNull String __typename, OnFlightDelayBenefitPageSuccessResponse onFlightDelayBenefitPageSuccessResponse, OnFlightDelayPageError onFlightDelayPageError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onFlightDelayBenefitPageSuccessResponse = onFlightDelayBenefitPageSuccessResponse;
            this.onFlightDelayPageError = onFlightDelayPageError;
        }

        /* renamed from: a, reason: from getter */
        public final OnFlightDelayBenefitPageSuccessResponse getOnFlightDelayBenefitPageSuccessResponse() {
            return this.onFlightDelayBenefitPageSuccessResponse;
        }

        /* renamed from: b, reason: from getter */
        public final OnFlightDelayPageError getOnFlightDelayPageError() {
            return this.onFlightDelayPageError;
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
            if (!(other instanceof FlightDelayBenefitPage)) {
                return false;
            }
            FlightDelayBenefitPage flightDelayBenefitPage = (FlightDelayBenefitPage) other;
            return Intrinsics.m123810e(this.__typename, flightDelayBenefitPage.__typename) && Intrinsics.m123810e(this.onFlightDelayBenefitPageSuccessResponse, flightDelayBenefitPage.onFlightDelayBenefitPageSuccessResponse) && Intrinsics.m123810e(this.onFlightDelayPageError, flightDelayBenefitPage.onFlightDelayPageError);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnFlightDelayBenefitPageSuccessResponse onFlightDelayBenefitPageSuccessResponse = this.onFlightDelayBenefitPageSuccessResponse;
            int iHashCode2 = (iHashCode + (onFlightDelayBenefitPageSuccessResponse == null ? 0 : onFlightDelayBenefitPageSuccessResponse.hashCode())) * 31;
            OnFlightDelayPageError onFlightDelayPageError = this.onFlightDelayPageError;
            return iHashCode2 + (onFlightDelayPageError != null ? onFlightDelayPageError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightDelayBenefitPage(__typename=" + this.__typename + ", onFlightDelayBenefitPageSuccessResponse=" + this.onFlightDelayBenefitPageSuccessResponse + ", onFlightDelayPageError=" + this.onFlightDelayPageError + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b\u0018\u0010#¨\u0006$"}, m122960d2 = {"Lwb/h0$m;", "", "", "title", "tierInfo", "description", "Lwb/h0$y;", "spannableDisclaimer", "nextCarouselLabel", "previousCarouselLabel", "", "Lwb/h0$b;", "benefitPasses", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwb/h0$y;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lwb/h0$y;", "e", "()Lwb/h0$y;", "Ljava/util/List;", "()Ljava/util/List;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$m, reason: from toString */
    public static final /* data */ class FlightDelayBenefits {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String tierInfo;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SpannableDisclaimer spannableDisclaimer;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String nextCarouselLabel;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String previousCarouselLabel;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final java.util.List<BenefitPass> benefitPasses;

        public FlightDelayBenefits(@NotNull String title, String str, @NotNull String description, @NotNull SpannableDisclaimer spannableDisclaimer, String str2, String str3, @NotNull java.util.List<BenefitPass> benefitPasses) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(spannableDisclaimer, "spannableDisclaimer");
            Intrinsics.checkNotNullParameter(benefitPasses, "benefitPasses");
            this.title = title;
            this.tierInfo = str;
            this.description = description;
            this.spannableDisclaimer = spannableDisclaimer;
            this.nextCarouselLabel = str2;
            this.previousCarouselLabel = str3;
            this.benefitPasses = benefitPasses;
        }

        @NotNull
        /* renamed from: a */
        public final java.util.List<BenefitPass> m248512a() {
            return this.benefitPasses;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: c, reason: from getter */
        public final String getNextCarouselLabel() {
            return this.nextCarouselLabel;
        }

        /* renamed from: d, reason: from getter */
        public final String getPreviousCarouselLabel() {
            return this.previousCarouselLabel;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final SpannableDisclaimer getSpannableDisclaimer() {
            return this.spannableDisclaimer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightDelayBenefits)) {
                return false;
            }
            FlightDelayBenefits flightDelayBenefits = (FlightDelayBenefits) other;
            return Intrinsics.m123810e(this.title, flightDelayBenefits.title) && Intrinsics.m123810e(this.tierInfo, flightDelayBenefits.tierInfo) && Intrinsics.m123810e(this.description, flightDelayBenefits.description) && Intrinsics.m123810e(this.spannableDisclaimer, flightDelayBenefits.spannableDisclaimer) && Intrinsics.m123810e(this.nextCarouselLabel, flightDelayBenefits.nextCarouselLabel) && Intrinsics.m123810e(this.previousCarouselLabel, flightDelayBenefits.previousCarouselLabel) && Intrinsics.m123810e(this.benefitPasses, flightDelayBenefits.benefitPasses);
        }

        /* renamed from: f, reason: from getter */
        public final String getTierInfo() {
            return this.tierInfo;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.tierInfo;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.description.hashCode()) * 31) + this.spannableDisclaimer.hashCode()) * 31;
            String str2 = this.nextCarouselLabel;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.previousCarouselLabel;
            return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.benefitPasses.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightDelayBenefits(title=" + this.title + ", tierInfo=" + this.tierInfo + ", description=" + this.description + ", spannableDisclaimer=" + this.spannableDisclaimer + ", nextCarouselLabel=" + this.nextCarouselLabel + ", previousCarouselLabel=" + this.previousCarouselLabel + ", benefitPasses=" + this.benefitPasses + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$n;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$n, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.image, image.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$o;", "", "", "__typename", "Lge/h7;", "egdsSpannableList", "<init>", "(Ljava/lang/String;Lge/h7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/h7;", "()Lge/h7;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$o, reason: from toString */
    public static final /* data */ class List {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableList egdsSpannableList;

        public List(@NotNull String __typename, @NotNull EgdsSpannableList egdsSpannableList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableList, "egdsSpannableList");
            this.__typename = __typename;
            this.egdsSpannableList = egdsSpannableList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableList getEgdsSpannableList() {
            return this.egdsSpannableList;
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
            if (!(other instanceof List)) {
                return false;
            }
            List list = (List) other;
            return Intrinsics.m123810e(this.__typename, list.__typename) && Intrinsics.m123810e(this.egdsSpannableList, list.egdsSpannableList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableList.hashCode();
        }

        @NotNull
        public String toString() {
            return "List(__typename=" + this.__typename + ", egdsSpannableList=" + this.egdsSpannableList + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$p;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$p, reason: from toString */
    public static final /* data */ class LoungesDescription {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public LoungesDescription(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            if (!(other instanceof LoungesDescription)) {
                return false;
            }
            LoungesDescription loungesDescription = (LoungesDescription) other;
            return Intrinsics.m123810e(this.__typename, loungesDescription.__typename) && Intrinsics.m123810e(this.egdsSpannableText, loungesDescription.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoungesDescription(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$q;", "", "", "title", "Lwb/h0$p;", "loungesDescription", "<init>", "(Ljava/lang/String;Lwb/h0$p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/h0$p;", "()Lwb/h0$p;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$q, reason: from toString */
    public static final /* data */ class OnExploreLoungesFallback {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoungesDescription loungesDescription;

        public OnExploreLoungesFallback(@NotNull String title, @NotNull LoungesDescription loungesDescription) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(loungesDescription, "loungesDescription");
            this.title = title;
            this.loungesDescription = loungesDescription;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoungesDescription getLoungesDescription() {
            return this.loungesDescription;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnExploreLoungesFallback)) {
                return false;
            }
            OnExploreLoungesFallback onExploreLoungesFallback = (OnExploreLoungesFallback) other;
            return Intrinsics.m123810e(this.title, onExploreLoungesFallback.title) && Intrinsics.m123810e(this.loungesDescription, onExploreLoungesFallback.loungesDescription);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.loungesDescription.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnExploreLoungesFallback(title=" + this.title + ", loungesDescription=" + this.loungesDescription + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lwb/h0$r;", "", "Lwb/h0$m;", "flightDelayBenefits", "Lwb/h0$c;", "benefitsNearYou", "Lwb/h0$w;", "redeemOneKeyCash", "<init>", "(Lwb/h0$m;Lwb/h0$c;Lwb/h0$w;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/h0$m;", "b", "()Lwb/h0$m;", "Lwb/h0$c;", "()Lwb/h0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/h0$w;", "()Lwb/h0$w;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$r, reason: from toString */
    public static final /* data */ class OnFlightDelayBenefitPageSuccessResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightDelayBenefits flightDelayBenefits;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BenefitsNearYou benefitsNearYou;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final RedeemOneKeyCash redeemOneKeyCash;

        public OnFlightDelayBenefitPageSuccessResponse(@NotNull FlightDelayBenefits flightDelayBenefits, @NotNull BenefitsNearYou benefitsNearYou, @NotNull RedeemOneKeyCash redeemOneKeyCash) {
            Intrinsics.checkNotNullParameter(flightDelayBenefits, "flightDelayBenefits");
            Intrinsics.checkNotNullParameter(benefitsNearYou, "benefitsNearYou");
            Intrinsics.checkNotNullParameter(redeemOneKeyCash, "redeemOneKeyCash");
            this.flightDelayBenefits = flightDelayBenefits;
            this.benefitsNearYou = benefitsNearYou;
            this.redeemOneKeyCash = redeemOneKeyCash;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BenefitsNearYou getBenefitsNearYou() {
            return this.benefitsNearYou;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final FlightDelayBenefits getFlightDelayBenefits() {
            return this.flightDelayBenefits;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final RedeemOneKeyCash getRedeemOneKeyCash() {
            return this.redeemOneKeyCash;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightDelayBenefitPageSuccessResponse)) {
                return false;
            }
            OnFlightDelayBenefitPageSuccessResponse onFlightDelayBenefitPageSuccessResponse = (OnFlightDelayBenefitPageSuccessResponse) other;
            return Intrinsics.m123810e(this.flightDelayBenefits, onFlightDelayBenefitPageSuccessResponse.flightDelayBenefits) && Intrinsics.m123810e(this.benefitsNearYou, onFlightDelayBenefitPageSuccessResponse.benefitsNearYou) && Intrinsics.m123810e(this.redeemOneKeyCash, onFlightDelayBenefitPageSuccessResponse.redeemOneKeyCash);
        }

        public int hashCode() {
            return (((this.flightDelayBenefits.hashCode() * 31) + this.benefitsNearYou.hashCode()) * 31) + this.redeemOneKeyCash.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightDelayBenefitPageSuccessResponse(flightDelayBenefits=" + this.flightDelayBenefits + ", benefitsNearYou=" + this.benefitsNearYou + ", redeemOneKeyCash=" + this.redeemOneKeyCash + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lwb/h0$s;", "", "", "disclaimer", "Lwb/h0$n;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, NotificationMessage.NOTIF_KEY_SUB_TITLE, "title", "Lwb/h0$a0;", "viewLoungesButton", "<init>", "(Ljava/lang/String;Lwb/h0$n;Ljava/lang/String;Ljava/lang/String;Lwb/h0$a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/h0$n;", "()Lwb/h0$n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Lwb/h0$a0;", "()Lwb/h0$a0;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$s, reason: from toString */
    public static final /* data */ class OnFlightDelayBenefitsNearYouResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String disclaimer;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Image image;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subtitle;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final ViewLoungesButton viewLoungesButton;

        public OnFlightDelayBenefitsNearYouResult(String str, Image image, @NotNull String subtitle, @NotNull String title, @NotNull ViewLoungesButton viewLoungesButton) {
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(viewLoungesButton, "viewLoungesButton");
            this.disclaimer = str;
            this.image = image;
            this.subtitle = subtitle;
            this.title = title;
            this.viewLoungesButton = viewLoungesButton;
        }

        /* renamed from: a, reason: from getter */
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        /* renamed from: b, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final ViewLoungesButton getViewLoungesButton() {
            return this.viewLoungesButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightDelayBenefitsNearYouResult)) {
                return false;
            }
            OnFlightDelayBenefitsNearYouResult onFlightDelayBenefitsNearYouResult = (OnFlightDelayBenefitsNearYouResult) other;
            return Intrinsics.m123810e(this.disclaimer, onFlightDelayBenefitsNearYouResult.disclaimer) && Intrinsics.m123810e(this.image, onFlightDelayBenefitsNearYouResult.image) && Intrinsics.m123810e(this.subtitle, onFlightDelayBenefitsNearYouResult.subtitle) && Intrinsics.m123810e(this.title, onFlightDelayBenefitsNearYouResult.title) && Intrinsics.m123810e(this.viewLoungesButton, onFlightDelayBenefitsNearYouResult.viewLoungesButton);
        }

        public int hashCode() {
            String str = this.disclaimer;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Image image = this.image;
            return ((((((iHashCode + (image != null ? image.hashCode() : 0)) * 31) + this.subtitle.hashCode()) * 31) + this.title.hashCode()) * 31) + this.viewLoungesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightDelayBenefitsNearYouResult(disclaimer=" + this.disclaimer + ", image=" + this.image + ", subtitle=" + this.subtitle + ", title=" + this.title + ", viewLoungesButton=" + this.viewLoungesButton + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lwb/h0$t;", "", "Lwb/h0$d;", "button", "", "description", "Lwb/h0$u;", "reasons", "title", "<init>", "(Lwb/h0$d;Ljava/lang/String;Lwb/h0$u;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/h0$d;", "()Lwb/h0$d;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/h0$u;", "()Lwb/h0$u;", "d", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$t, reason: from toString */
    public static final /* data */ class OnFlightDelayPageError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button1 button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Reasons reasons;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        public OnFlightDelayPageError(@NotNull Button1 button, String str, Reasons reasons, @NotNull String title) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(title, "title");
            this.button = button;
            this.description = str;
            this.reasons = reasons;
            this.title = title;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Button1 getButton() {
            return this.button;
        }

        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: c, reason: from getter */
        public final Reasons getReasons() {
            return this.reasons;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightDelayPageError)) {
                return false;
            }
            OnFlightDelayPageError onFlightDelayPageError = (OnFlightDelayPageError) other;
            return Intrinsics.m123810e(this.button, onFlightDelayPageError.button) && Intrinsics.m123810e(this.description, onFlightDelayPageError.description) && Intrinsics.m123810e(this.reasons, onFlightDelayPageError.reasons) && Intrinsics.m123810e(this.title, onFlightDelayPageError.title);
        }

        public int hashCode() {
            int iHashCode = this.button.hashCode() * 31;
            String str = this.description;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Reasons reasons = this.reasons;
            return ((iHashCode2 + (reasons != null ? reasons.hashCode() : 0)) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightDelayPageError(button=" + this.button + ", description=" + this.description + ", reasons=" + this.reasons + ", title=" + this.title + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$u;", "", "", "__typename", "Lge/h7;", "egdsSpannableList", "<init>", "(Ljava/lang/String;Lge/h7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/h7;", "()Lge/h7;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$u, reason: from toString */
    public static final /* data */ class Reasons {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableList egdsSpannableList;

        public Reasons(@NotNull String __typename, @NotNull EgdsSpannableList egdsSpannableList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableList, "egdsSpannableList");
            this.__typename = __typename;
            this.egdsSpannableList = egdsSpannableList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableList getEgdsSpannableList() {
            return this.egdsSpannableList;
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
            if (!(other instanceof Reasons)) {
                return false;
            }
            Reasons reasons = (Reasons) other;
            return Intrinsics.m123810e(this.__typename, reasons.__typename) && Intrinsics.m123810e(this.egdsSpannableList, reasons.egdsSpannableList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableList.hashCode();
        }

        @NotNull
        public String toString() {
            return "Reasons(__typename=" + this.__typename + ", egdsSpannableList=" + this.egdsSpannableList + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$v;", "", "", "__typename", "Lre/a00;", "loyaltyButton", "<init>", "(Ljava/lang/String;Lre/a00;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/a00;", "()Lre/a00;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$v, reason: from toString */
    public static final /* data */ class RedeemButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyButton loyaltyButton;

        public RedeemButton(@NotNull String __typename, @NotNull LoyaltyButton loyaltyButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyButton, "loyaltyButton");
            this.__typename = __typename;
            this.loyaltyButton = loyaltyButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyButton getLoyaltyButton() {
            return this.loyaltyButton;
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
            if (!(other instanceof RedeemButton)) {
                return false;
            }
            RedeemButton redeemButton = (RedeemButton) other;
            return Intrinsics.m123810e(this.__typename, redeemButton.__typename) && Intrinsics.m123810e(this.loyaltyButton, redeemButton.loyaltyButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "RedeemButton(__typename=" + this.__typename + ", loyaltyButton=" + this.loyaltyButton + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lwb/h0$w;", "", "Lwb/h0$o;", "list", "Lwb/h0$v;", "redeemButton", "", "title", "Lwb/h0$x;", "sheet", "<init>", "(Lwb/h0$o;Lwb/h0$v;Ljava/lang/String;Lwb/h0$x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/h0$o;", "()Lwb/h0$o;", "b", "Lwb/h0$v;", "()Lwb/h0$v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lwb/h0$x;", "()Lwb/h0$x;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$w, reason: from toString */
    public static final /* data */ class RedeemOneKeyCash {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List list;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RedeemButton redeemButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Sheet sheet;

        public RedeemOneKeyCash(List list, @NotNull RedeemButton redeemButton, @NotNull String title, Sheet sheet) {
            Intrinsics.checkNotNullParameter(redeemButton, "redeemButton");
            Intrinsics.checkNotNullParameter(title, "title");
            this.list = list;
            this.redeemButton = redeemButton;
            this.title = title;
            this.sheet = sheet;
        }

        /* renamed from: a, reason: from getter */
        public final List getList() {
            return this.list;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final RedeemButton getRedeemButton() {
            return this.redeemButton;
        }

        /* renamed from: c, reason: from getter */
        public final Sheet getSheet() {
            return this.sheet;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RedeemOneKeyCash)) {
                return false;
            }
            RedeemOneKeyCash redeemOneKeyCash = (RedeemOneKeyCash) other;
            return Intrinsics.m123810e(this.list, redeemOneKeyCash.list) && Intrinsics.m123810e(this.redeemButton, redeemOneKeyCash.redeemButton) && Intrinsics.m123810e(this.title, redeemOneKeyCash.title) && Intrinsics.m123810e(this.sheet, redeemOneKeyCash.sheet);
        }

        public int hashCode() {
            List list = this.list;
            int iHashCode = (((((list == null ? 0 : list.hashCode()) * 31) + this.redeemButton.hashCode()) * 31) + this.title.hashCode()) * 31;
            Sheet sheet = this.sheet;
            return iHashCode + (sheet != null ? sheet.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RedeemOneKeyCash(list=" + this.list + ", redeemButton=" + this.redeemButton + ", title=" + this.title + ", sheet=" + this.sheet + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006,"}, m122960d2 = {"Lwb/h0$x;", "", "Lwb/h0$f;", "claimButton", "Lwb/h0$i;", "dismissButton", "Lwb/h0$j;", "errorAnalytics", "Lwb/h0$k;", "errorBanner", "Lwb/h0$z;", "successSheet", "", "", "textContents", "<init>", "(Lwb/h0$f;Lwb/h0$i;Lwb/h0$j;Lwb/h0$k;Lwb/h0$z;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/h0$f;", "()Lwb/h0$f;", "b", "Lwb/h0$i;", "()Lwb/h0$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/h0$j;", "()Lwb/h0$j;", "d", "Lwb/h0$k;", "()Lwb/h0$k;", "e", "Lwb/h0$z;", "()Lwb/h0$z;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$x, reason: from toString */
    public static final /* data */ class Sheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClaimButton claimButton;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DismissButton dismissButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ErrorAnalytics errorAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorBanner errorBanner;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final SuccessSheet successSheet;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final java.util.List<String> textContents;

        public Sheet(@NotNull ClaimButton claimButton, @NotNull DismissButton dismissButton, ErrorAnalytics errorAnalytics, @NotNull ErrorBanner errorBanner, @NotNull SuccessSheet successSheet, @NotNull java.util.List<String> textContents) {
            Intrinsics.checkNotNullParameter(claimButton, "claimButton");
            Intrinsics.checkNotNullParameter(dismissButton, "dismissButton");
            Intrinsics.checkNotNullParameter(errorBanner, "errorBanner");
            Intrinsics.checkNotNullParameter(successSheet, "successSheet");
            Intrinsics.checkNotNullParameter(textContents, "textContents");
            this.claimButton = claimButton;
            this.dismissButton = dismissButton;
            this.errorAnalytics = errorAnalytics;
            this.errorBanner = errorBanner;
            this.successSheet = successSheet;
            this.textContents = textContents;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClaimButton getClaimButton() {
            return this.claimButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DismissButton getDismissButton() {
            return this.dismissButton;
        }

        /* renamed from: c, reason: from getter */
        public final ErrorAnalytics getErrorAnalytics() {
            return this.errorAnalytics;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ErrorBanner getErrorBanner() {
            return this.errorBanner;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final SuccessSheet getSuccessSheet() {
            return this.successSheet;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sheet)) {
                return false;
            }
            Sheet sheet = (Sheet) other;
            return Intrinsics.m123810e(this.claimButton, sheet.claimButton) && Intrinsics.m123810e(this.dismissButton, sheet.dismissButton) && Intrinsics.m123810e(this.errorAnalytics, sheet.errorAnalytics) && Intrinsics.m123810e(this.errorBanner, sheet.errorBanner) && Intrinsics.m123810e(this.successSheet, sheet.successSheet) && Intrinsics.m123810e(this.textContents, sheet.textContents);
        }

        @NotNull
        /* renamed from: f */
        public final java.util.List<String> m248552f() {
            return this.textContents;
        }

        public int hashCode() {
            int iHashCode = ((this.claimButton.hashCode() * 31) + this.dismissButton.hashCode()) * 31;
            ErrorAnalytics errorAnalytics = this.errorAnalytics;
            return ((((((iHashCode + (errorAnalytics == null ? 0 : errorAnalytics.hashCode())) * 31) + this.errorBanner.hashCode()) * 31) + this.successSheet.hashCode()) * 31) + this.textContents.hashCode();
        }

        @NotNull
        public String toString() {
            return "Sheet(claimButton=" + this.claimButton + ", dismissButton=" + this.dismissButton + ", errorAnalytics=" + this.errorAnalytics + ", errorBanner=" + this.errorBanner + ", successSheet=" + this.successSheet + ", textContents=" + this.textContents + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h0$y;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$y, reason: from toString */
    public static final /* data */ class SpannableDisclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public SpannableDisclaimer(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            if (!(other instanceof SpannableDisclaimer)) {
                return false;
            }
            SpannableDisclaimer spannableDisclaimer = (SpannableDisclaimer) other;
            return Intrinsics.m123810e(this.__typename, spannableDisclaimer.__typename) && Intrinsics.m123810e(this.egdsSpannableText, spannableDisclaimer.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "SpannableDisclaimer(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    /* compiled from: FlightDelayBenefitPageQuery.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lwb/h0$z;", "", "Lwb/h0$a;", "analytics", "Lwb/h0$e;", "button", "", "", "textContents", "<init>", "(Lwb/h0$a;Lwb/h0$e;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/h0$a;", "()Lwb/h0$a;", "b", "Lwb/h0$e;", "()Lwb/h0$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h0$z, reason: from toString */
    public static final /* data */ class SuccessSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final java.util.List<String> textContents;

        public SuccessSheet(Analytics analytics, @NotNull Button button, @NotNull java.util.List<String> textContents) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(textContents, "textContents");
            this.analytics = analytics;
            this.button = button;
            this.textContents = textContents;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        @NotNull
        /* renamed from: c */
        public final java.util.List<String> m248557c() {
            return this.textContents;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SuccessSheet)) {
                return false;
            }
            SuccessSheet successSheet = (SuccessSheet) other;
            return Intrinsics.m123810e(this.analytics, successSheet.analytics) && Intrinsics.m123810e(this.button, successSheet.button) && Intrinsics.m123810e(this.textContents, successSheet.textContents);
        }

        public int hashCode() {
            Analytics analytics = this.analytics;
            return ((((analytics == null ? 0 : analytics.hashCode()) * 31) + this.button.hashCode()) * 31) + this.textContents.hashCode();
        }

        @NotNull
        public String toString() {
            return "SuccessSheet(analytics=" + this.analytics + ", button=" + this.button + ", textContents=" + this.textContents + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightDelayBenefitPageQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> flightRegistrationId, @NotNull AbstractC46506w0<String> orderId, @NotNull AbstractC46506w0<? extends cy0> source, @NotNull AbstractC46506w0<? extends hy0> pageOrigin, @NotNull AbstractC46506w0<String> redirectUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightRegistrationId, "flightRegistrationId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(pageOrigin, "pageOrigin");
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        this.context = context;
        this.flightRegistrationId = flightRegistrationId;
        this.orderId = orderId;
        this.source = source;
        this.pageOrigin = pageOrigin;
        this.redirectUrl = redirectUrl;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82414z7.f340151a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m248481b() {
        return this.flightRegistrationId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m248482c() {
        return this.orderId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<hy0> m248483d() {
        return this.pageOrigin;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248501a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m248484e() {
        return this.redirectUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDelayBenefitPageQuery)) {
            return false;
        }
        FlightDelayBenefitPageQuery flightDelayBenefitPageQuery = (FlightDelayBenefitPageQuery) other;
        return Intrinsics.m123810e(this.context, flightDelayBenefitPageQuery.context) && Intrinsics.m123810e(this.flightRegistrationId, flightDelayBenefitPageQuery.flightRegistrationId) && Intrinsics.m123810e(this.orderId, flightDelayBenefitPageQuery.orderId) && Intrinsics.m123810e(this.source, flightDelayBenefitPageQuery.source) && Intrinsics.m123810e(this.pageOrigin, flightDelayBenefitPageQuery.pageOrigin) && Intrinsics.m123810e(this.redirectUrl, flightDelayBenefitPageQuery.redirectUrl);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<cy0> m248485f() {
        return this.source;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.flightRegistrationId.hashCode()) * 31) + this.orderId.hashCode()) * 31) + this.source.hashCode()) * 31) + this.pageOrigin.hashCode()) * 31) + this.redirectUrl.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "dd89213d52e6fb4f940d795a425be27f61b8be292adf8dc06a25a99b02fb9a7a";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "flightDelayBenefitPage";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79520h0.f327954a.m250696a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82301t8.f339836a.m260131a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightDelayBenefitPageQuery(context=" + this.context + ", flightRegistrationId=" + this.flightRegistrationId + ", orderId=" + this.orderId + ", source=" + this.source + ", pageOrigin=" + this.pageOrigin + ", redirectUrl=" + this.redirectUrl + ")";
    }
}
