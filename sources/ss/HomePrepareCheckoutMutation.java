package ss;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.CheckoutOptionInput;
import md0.ContextInput;
import md0.OfferTokenInput;
import md0.PropertyNaturalKeyInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p622ts.C74098l;
import p622ts.C74101o;
import qa.InterfaceC62145g;
import ws.C80817c;

/* compiled from: HomePrepareCheckoutMutation.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-21+BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b#\u0010\u0011J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b+\u00100R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b1\u00100R%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b2\u00100¨\u00064"}, m122960d2 = {"Lss/c;", "Lma/q0;", "Lss/c$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "Lmd0/i00;", "checkoutOptions", "Lmd0/ng2;", "offerTokens", "Lmd0/t13;", "properties", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ss.c, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class HomePrepareCheckoutMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CheckoutOptionInput>> checkoutOptions;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<OfferTokenInput>> offerTokens;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> properties;

    /* compiled from: HomePrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lss/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ss.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m217491a() {
            return "mutation homePrepareCheckout($context: ContextInput!, $checkoutOptions: [CheckoutOptionInput!], $offerTokens: [OfferTokenInput!], $properties: [PropertyNaturalKeyInput!]) { prepareCheckout(context: $context, checkoutOptions: $checkoutOptions, offerTokens: $offerTokens, properties: $properties) { checkoutUrl checkoutSessionId checkoutSessionToken checkoutErrorToken tripId failureReason { description message } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: HomePrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lss/c$b;", "Lma/q0$a;", "Lss/c$d;", "prepareCheckout", "<init>", "(Lss/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lss/c$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lss/c$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ss.c$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrepareCheckout prepareCheckout;

        public Data(@NotNull PrepareCheckout prepareCheckout) {
            Intrinsics.checkNotNullParameter(prepareCheckout, "prepareCheckout");
            this.prepareCheckout = prepareCheckout;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PrepareCheckout getPrepareCheckout() {
            return this.prepareCheckout;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.prepareCheckout, ((Data) other).prepareCheckout);
        }

        public int hashCode() {
            return this.prepareCheckout.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(prepareCheckout=" + this.prepareCheckout + ")";
        }
    }

    /* compiled from: HomePrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lss/c$c;", "", "", "description", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ss.c$c, reason: from toString */
    public static final /* data */ class FailureReason {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String message;

        public FailureReason(@NotNull String description, @NotNull String message) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(message, "message");
            this.description = description;
            this.message = message;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailureReason)) {
                return false;
            }
            FailureReason failureReason = (FailureReason) other;
            return Intrinsics.m123810e(this.description, failureReason.description) && Intrinsics.m123810e(this.message, failureReason.message);
        }

        public int hashCode() {
            return (this.description.hashCode() * 31) + this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "FailureReason(description=" + this.description + ", message=" + this.message + ")";
        }
    }

    /* compiled from: HomePrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lss/c$d;", "", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "checkoutSessionId", "checkoutSessionToken", "checkoutErrorToken", "tripId", "Lss/c$c;", "failureReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lss/c$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "Lss/c$c;", "()Lss/c$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ss.c$d, reason: from toString */
    public static final /* data */ class PrepareCheckout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String checkoutUrl;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String checkoutSessionId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String checkoutSessionToken;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String checkoutErrorToken;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String tripId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final FailureReason failureReason;

        public PrepareCheckout(String str, String str2, String str3, String str4, String str5, FailureReason failureReason) {
            this.checkoutUrl = str;
            this.checkoutSessionId = str2;
            this.checkoutSessionToken = str3;
            this.checkoutErrorToken = str4;
            this.tripId = str5;
            this.failureReason = failureReason;
        }

        /* renamed from: a, reason: from getter */
        public final String getCheckoutErrorToken() {
            return this.checkoutErrorToken;
        }

        /* renamed from: b, reason: from getter */
        public final String getCheckoutSessionId() {
            return this.checkoutSessionId;
        }

        /* renamed from: c, reason: from getter */
        public final String getCheckoutSessionToken() {
            return this.checkoutSessionToken;
        }

        /* renamed from: d, reason: from getter */
        public final String getCheckoutUrl() {
            return this.checkoutUrl;
        }

        /* renamed from: e, reason: from getter */
        public final FailureReason getFailureReason() {
            return this.failureReason;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrepareCheckout)) {
                return false;
            }
            PrepareCheckout prepareCheckout = (PrepareCheckout) other;
            return Intrinsics.m123810e(this.checkoutUrl, prepareCheckout.checkoutUrl) && Intrinsics.m123810e(this.checkoutSessionId, prepareCheckout.checkoutSessionId) && Intrinsics.m123810e(this.checkoutSessionToken, prepareCheckout.checkoutSessionToken) && Intrinsics.m123810e(this.checkoutErrorToken, prepareCheckout.checkoutErrorToken) && Intrinsics.m123810e(this.tripId, prepareCheckout.tripId) && Intrinsics.m123810e(this.failureReason, prepareCheckout.failureReason);
        }

        /* renamed from: f, reason: from getter */
        public final String getTripId() {
            return this.tripId;
        }

        public int hashCode() {
            String str = this.checkoutUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.checkoutSessionId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.checkoutSessionToken;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.checkoutErrorToken;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.tripId;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            FailureReason failureReason = this.failureReason;
            return iHashCode5 + (failureReason != null ? failureReason.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PrepareCheckout(checkoutUrl=" + this.checkoutUrl + ", checkoutSessionId=" + this.checkoutSessionId + ", checkoutSessionToken=" + this.checkoutSessionToken + ", checkoutErrorToken=" + this.checkoutErrorToken + ", tripId=" + this.tripId + ", failureReason=" + this.failureReason + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HomePrepareCheckoutMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<CheckoutOptionInput>> checkoutOptions, @NotNull AbstractC46506w0<? extends List<OfferTokenInput>> offerTokens, @NotNull AbstractC46506w0<? extends List<PropertyNaturalKeyInput>> properties) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        Intrinsics.checkNotNullParameter(offerTokens, "offerTokens");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.context = context;
        this.checkoutOptions = checkoutOptions;
        this.offerTokens = offerTokens;
        this.properties = properties;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<CheckoutOptionInput>> m217487a() {
        return this.checkoutOptions;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C74098l.f299396a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<OfferTokenInput>> m217489c() {
        return this.offerTokens;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> m217490d() {
        return this.properties;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m217491a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomePrepareCheckoutMutation)) {
            return false;
        }
        HomePrepareCheckoutMutation homePrepareCheckoutMutation = (HomePrepareCheckoutMutation) other;
        return Intrinsics.m123810e(this.context, homePrepareCheckoutMutation.context) && Intrinsics.m123810e(this.checkoutOptions, homePrepareCheckoutMutation.checkoutOptions) && Intrinsics.m123810e(this.offerTokens, homePrepareCheckoutMutation.offerTokens) && Intrinsics.m123810e(this.properties, homePrepareCheckoutMutation.properties);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.checkoutOptions.hashCode()) * 31) + this.offerTokens.hashCode()) * 31) + this.properties.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "f0b4649cd690dacac717cfa6495cbad3ac0371ef960a7db5961639ccd8671884";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "homePrepareCheckout";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C80817c.f333966a.m255723a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C74101o.f299402a.m233626a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "HomePrepareCheckoutMutation(context=" + this.context + ", checkoutOptions=" + this.checkoutOptions + ", offerTokens=" + this.offerTokens + ", properties=" + this.properties + ")";
    }

    public /* synthetic */ HomePrepareCheckoutMutation(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
