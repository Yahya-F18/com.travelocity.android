package p815zl;

import am.C1345a;
import am.C1348d;
import bm.C6731a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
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
import md0.ActivityNaturalKeyInput;
import md0.CarNaturalKeyInput;
import md0.CheckoutOptionInput;
import md0.ContextInput;
import md0.FlightNaturalKeyInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.MoneyInput;
import md0.OfferTokenInput;
import md0.PropertyNaturalKeyInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: AndroidLodgingPrepareCheckoutMutation.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000497=5BÉ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0005\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ'\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b-\u0010\u001bJ\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u00020\"2\b\u00102\u001a\u0004\u0018\u000101HÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b>\u0010<R%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b7\u0010:\u001a\u0004\b5\u0010<R%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b9\u0010<R%\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b?\u0010<R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00058\u0006¢\u0006\f\n\u0004\b@\u0010:\u001a\u0004\bA\u0010<R%\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b;\u0010:\u001a\u0004\b=\u0010<R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\bA\u0010:\u001a\u0004\b@\u0010<¨\u0006C"}, m122960d2 = {"Lzl/a;", "Lma/q0;", "Lzl/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "Lmd0/t13;", "properties", "Lmd0/py0;", "flights", "Lmd0/t2;", "activities", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/kf1;", "groundTransfers", "Lmd0/uc2;", "totalPrice", "Lmd0/i00;", "checkoutOptions", "Lmd0/ng2;", "offerTokens", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "d", "()Lmd0/u40;", "b", "Lma/w0;", "h", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "i", "j", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zl.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class AndroidLodgingPrepareCheckoutMutation implements InterfaceC46494q0<Data> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> properties;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> flights;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<ActivityNaturalKeyInput>> activities;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CarNaturalKeyInput>> cars;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> groundTransfers;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<MoneyInput> totalPrice;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CheckoutOptionInput>> checkoutOptions;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<OfferTokenInput>> offerTokens;

    /* compiled from: AndroidLodgingPrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lzl/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zl.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m276722a() {
            return "mutation androidLodgingPrepareCheckout($context: ContextInput!, $properties: [PropertyNaturalKeyInput!], $flights: [FlightNaturalKeyInput!], $activities: [ActivityNaturalKeyInput!], $cars: [CarNaturalKeyInput!], $groundTransfers: [GroundTransfersNaturalKeyInput!], $totalPrice: MoneyInput, $checkoutOptions: [CheckoutOptionInput!], $offerTokens: [OfferTokenInput!]) { prepareCheckout(context: $context, properties: $properties, flights: $flights, activities: $activities, cars: $cars, groundTransfers: $groundTransfers, totalPrice: $totalPrice, checkoutOptions: $checkoutOptions, offerTokens: $offerTokens) { checkoutUrl checkoutSessionToken checkoutSessionId tripId checkoutErrorToken failureReason { description message } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidLodgingPrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lzl/a$b;", "Lma/q0$a;", "Lzl/a$d;", "prepareCheckout", "<init>", "(Lzl/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lzl/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzl/a$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zl.a$b, reason: from toString */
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

    /* compiled from: AndroidLodgingPrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lzl/a$c;", "", "", "description", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zl.a$c, reason: from toString */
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

    /* compiled from: AndroidLodgingPrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lzl/a$d;", "", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "checkoutSessionToken", "checkoutSessionId", "tripId", "checkoutErrorToken", "Lzl/a$c;", "failureReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lzl/a$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "e", "Lzl/a$c;", "()Lzl/a$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zl.a$d, reason: from toString */
    public static final /* data */ class PrepareCheckout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String checkoutUrl;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String checkoutSessionToken;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String checkoutSessionId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String tripId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String checkoutErrorToken;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final FailureReason failureReason;

        public PrepareCheckout(String str, String str2, String str3, String str4, String str5, FailureReason failureReason) {
            this.checkoutUrl = str;
            this.checkoutSessionToken = str2;
            this.checkoutSessionId = str3;
            this.tripId = str4;
            this.checkoutErrorToken = str5;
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
            return Intrinsics.m123810e(this.checkoutUrl, prepareCheckout.checkoutUrl) && Intrinsics.m123810e(this.checkoutSessionToken, prepareCheckout.checkoutSessionToken) && Intrinsics.m123810e(this.checkoutSessionId, prepareCheckout.checkoutSessionId) && Intrinsics.m123810e(this.tripId, prepareCheckout.tripId) && Intrinsics.m123810e(this.checkoutErrorToken, prepareCheckout.checkoutErrorToken) && Intrinsics.m123810e(this.failureReason, prepareCheckout.failureReason);
        }

        /* renamed from: f, reason: from getter */
        public final String getTripId() {
            return this.tripId;
        }

        public int hashCode() {
            String str = this.checkoutUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.checkoutSessionToken;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.checkoutSessionId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.tripId;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.checkoutErrorToken;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            FailureReason failureReason = this.failureReason;
            return iHashCode5 + (failureReason != null ? failureReason.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PrepareCheckout(checkoutUrl=" + this.checkoutUrl + ", checkoutSessionToken=" + this.checkoutSessionToken + ", checkoutSessionId=" + this.checkoutSessionId + ", tripId=" + this.tripId + ", checkoutErrorToken=" + this.checkoutErrorToken + ", failureReason=" + this.failureReason + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidLodgingPrepareCheckoutMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<PropertyNaturalKeyInput>> properties, @NotNull AbstractC46506w0<? extends List<FlightNaturalKeyInput>> flights, @NotNull AbstractC46506w0<? extends List<ActivityNaturalKeyInput>> activities, @NotNull AbstractC46506w0<? extends List<CarNaturalKeyInput>> cars, @NotNull AbstractC46506w0<? extends List<GroundTransfersNaturalKeyInput>> groundTransfers, @NotNull AbstractC46506w0<MoneyInput> totalPrice, @NotNull AbstractC46506w0<? extends List<CheckoutOptionInput>> checkoutOptions, @NotNull AbstractC46506w0<? extends List<OfferTokenInput>> offerTokens) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(flights, "flights");
        Intrinsics.checkNotNullParameter(activities, "activities");
        Intrinsics.checkNotNullParameter(cars, "cars");
        Intrinsics.checkNotNullParameter(groundTransfers, "groundTransfers");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        Intrinsics.checkNotNullParameter(offerTokens, "offerTokens");
        this.context = context;
        this.properties = properties;
        this.flights = flights;
        this.activities = activities;
        this.cars = cars;
        this.groundTransfers = groundTransfers;
        this.totalPrice = totalPrice;
        this.checkoutOptions = checkoutOptions;
        this.offerTokens = offerTokens;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<ActivityNaturalKeyInput>> m276713a() {
        return this.activities;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C1345a.f6756a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<CarNaturalKeyInput>> m276714b() {
        return this.cars;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<CheckoutOptionInput>> m276715c() {
        return this.checkoutOptions;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m276722a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> m276717e() {
        return this.flights;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidLodgingPrepareCheckoutMutation)) {
            return false;
        }
        AndroidLodgingPrepareCheckoutMutation androidLodgingPrepareCheckoutMutation = (AndroidLodgingPrepareCheckoutMutation) other;
        return Intrinsics.m123810e(this.context, androidLodgingPrepareCheckoutMutation.context) && Intrinsics.m123810e(this.properties, androidLodgingPrepareCheckoutMutation.properties) && Intrinsics.m123810e(this.flights, androidLodgingPrepareCheckoutMutation.flights) && Intrinsics.m123810e(this.activities, androidLodgingPrepareCheckoutMutation.activities) && Intrinsics.m123810e(this.cars, androidLodgingPrepareCheckoutMutation.cars) && Intrinsics.m123810e(this.groundTransfers, androidLodgingPrepareCheckoutMutation.groundTransfers) && Intrinsics.m123810e(this.totalPrice, androidLodgingPrepareCheckoutMutation.totalPrice) && Intrinsics.m123810e(this.checkoutOptions, androidLodgingPrepareCheckoutMutation.checkoutOptions) && Intrinsics.m123810e(this.offerTokens, androidLodgingPrepareCheckoutMutation.offerTokens);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> m276718f() {
        return this.groundTransfers;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<List<OfferTokenInput>> m276719g() {
        return this.offerTokens;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> m276720h() {
        return this.properties;
    }

    public int hashCode() {
        return (((((((((((((((this.context.hashCode() * 31) + this.properties.hashCode()) * 31) + this.flights.hashCode()) * 31) + this.activities.hashCode()) * 31) + this.cars.hashCode()) * 31) + this.groundTransfers.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + this.checkoutOptions.hashCode()) * 31) + this.offerTokens.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<MoneyInput> m276721i() {
        return this.totalPrice;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1ff51a50c22688f8d9a994a177fdbcf2b31183ed3b303962467c218d638950c6";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidLodgingPrepareCheckout";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C6731a.f35232a.m29127a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C1348d.f6762a.m4324a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidLodgingPrepareCheckoutMutation(context=" + this.context + ", properties=" + this.properties + ", flights=" + this.flights + ", activities=" + this.activities + ", cars=" + this.cars + ", groundTransfers=" + this.groundTransfers + ", totalPrice=" + this.totalPrice + ", checkoutOptions=" + this.checkoutOptions + ", offerTokens=" + this.offerTokens + ")";
    }

    public /* synthetic */ AndroidLodgingPrepareCheckoutMutation(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08);
    }
}
