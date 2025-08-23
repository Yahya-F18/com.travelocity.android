package eg;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import gg.PrepareCheckoutResponse;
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
import md0.CheckoutOptionInput;
import md0.ContextInput;
import md0.FlightNaturalKeyInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.MoneyInput;
import md0.PackageNaturalKeyInput;
import md0.PropertyNaturalKeyInput;
import md0.hs2;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p241fg.C27186r3;
import p241fg.C27196t3;
import p318ig.C34212g;
import qa.InterfaceC62145g;

/* compiled from: PrepareCheckoutMutation.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003975BÉ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0005\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ'\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b-\u0010\u001bJ\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u00020\"2\b\u00102\u001a\u0004\u0018\u000101HÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b7\u0010:\u001a\u0004\b=\u0010<R%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b;\u0010:\u001a\u0004\b>\u0010<R%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b5\u0010<R%\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b?\u0010<R%\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b@\u0010<R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00058\u0006¢\u0006\f\n\u0004\b@\u0010:\u001a\u0004\bA\u0010<R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\bA\u0010:\u001a\u0004\b9\u0010<¨\u0006C"}, m122960d2 = {"Leg/g;", "Lma/q0;", "Leg/g$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "Lmd0/py0;", "flights", "Lmd0/t13;", "properties", "Lmd0/kf1;", "groundTransfers", "Lmd0/t2;", "activities", "Lmd0/sj2;", Constants.SERVICE_PACKAGES, "Lmd0/hs2;", "responseOptions", "Lmd0/uc2;", "totalPrice", "Lmd0/i00;", "checkoutOptions", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "b", "Lma/w0;", "d", "()Lma/w0;", "g", "e", PhoneLaunchActivity.TAG, "h", "i", "j", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eg.g, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PrepareCheckoutMutation implements InterfaceC46494q0<Data> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> flights;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> properties;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> groundTransfers;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<ActivityNaturalKeyInput>> activities;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PackageNaturalKeyInput>> packages;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<hs2>> responseOptions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<MoneyInput> totalPrice;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CheckoutOptionInput>> checkoutOptions;

    /* compiled from: PrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Leg/g$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m73360a() {
            return "mutation prepareCheckout($context: ContextInput!, $flights: [FlightNaturalKeyInput!], $properties: [PropertyNaturalKeyInput!], $groundTransfers: [GroundTransfersNaturalKeyInput!], $activities: [ActivityNaturalKeyInput!], $packages: [PackageNaturalKeyInput!], $responseOptions: [PrepareCheckoutResponseOption!], $totalPrice: MoneyInput, $checkoutOptions: [CheckoutOptionInput!]) { prepareCheckout(context: $context, flights: $flights, properties: $properties, groundTransfers: $groundTransfers, activities: $activities, packages: $packages, responseOptions: $responseOptions, totalPrice: $totalPrice, checkoutOptions: $checkoutOptions) { __typename ...prepareCheckoutResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment mishopUIDialogFooterButton on MishopUIDialogFooterButton { analytics { __typename ...clientSideAnalytics } text }  fragment prepareCheckoutResponse on PrepareCheckoutResponse { checkoutUrl failureReason { __typename ... on CheckoutFailureReason { failureDialog { content { elements { __typename ... on MishopUIDialogErrorElement { primary { text } secondaries { text } } } } footer { buttons { __typename ... on MishopUIDialogHomeButton { __typename ...mishopUIDialogFooterButton } ... on MishopUIDialogRetryButton { __typename ...mishopUIDialogFooterButton } } } } } } tripId }";
        }

        public Companion() {
        }
    }

    /* compiled from: PrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Leg/g$b;", "Lma/q0$a;", "Leg/g$c;", "prepareCheckout", "<init>", "(Leg/g$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Leg/g$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Leg/g$c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.g$b, reason: from toString */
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

    /* compiled from: PrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/g$c;", "", "", "__typename", "Lgg/p0;", "prepareCheckoutResponse", "<init>", "(Ljava/lang/String;Lgg/p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgg/p0;", "()Lgg/p0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.g$c, reason: from toString */
    public static final /* data */ class PrepareCheckout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrepareCheckoutResponse prepareCheckoutResponse;

        public PrepareCheckout(@NotNull String __typename, @NotNull PrepareCheckoutResponse prepareCheckoutResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(prepareCheckoutResponse, "prepareCheckoutResponse");
            this.__typename = __typename;
            this.prepareCheckoutResponse = prepareCheckoutResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PrepareCheckoutResponse getPrepareCheckoutResponse() {
            return this.prepareCheckoutResponse;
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
            if (!(other instanceof PrepareCheckout)) {
                return false;
            }
            PrepareCheckout prepareCheckout = (PrepareCheckout) other;
            return Intrinsics.m123810e(this.__typename, prepareCheckout.__typename) && Intrinsics.m123810e(this.prepareCheckoutResponse, prepareCheckout.prepareCheckoutResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.prepareCheckoutResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrepareCheckout(__typename=" + this.__typename + ", prepareCheckoutResponse=" + this.prepareCheckoutResponse + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrepareCheckoutMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<FlightNaturalKeyInput>> flights, @NotNull AbstractC46506w0<? extends List<PropertyNaturalKeyInput>> properties, @NotNull AbstractC46506w0<? extends List<GroundTransfersNaturalKeyInput>> groundTransfers, @NotNull AbstractC46506w0<? extends List<ActivityNaturalKeyInput>> activities, @NotNull AbstractC46506w0<? extends List<PackageNaturalKeyInput>> packages, @NotNull AbstractC46506w0<? extends List<? extends hs2>> responseOptions, @NotNull AbstractC46506w0<MoneyInput> totalPrice, @NotNull AbstractC46506w0<? extends List<CheckoutOptionInput>> checkoutOptions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flights, "flights");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(groundTransfers, "groundTransfers");
        Intrinsics.checkNotNullParameter(activities, "activities");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(responseOptions, "responseOptions");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        this.context = context;
        this.flights = flights;
        this.properties = properties;
        this.groundTransfers = groundTransfers;
        this.activities = activities;
        this.packages = packages;
        this.responseOptions = responseOptions;
        this.totalPrice = totalPrice;
        this.checkoutOptions = checkoutOptions;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<ActivityNaturalKeyInput>> m73351a() {
        return this.activities;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C27186r3.f99553a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<CheckoutOptionInput>> m73352b() {
        return this.checkoutOptions;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> m73354d() {
        return this.flights;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m73360a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> m73355e() {
        return this.groundTransfers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareCheckoutMutation)) {
            return false;
        }
        PrepareCheckoutMutation prepareCheckoutMutation = (PrepareCheckoutMutation) other;
        return Intrinsics.m123810e(this.context, prepareCheckoutMutation.context) && Intrinsics.m123810e(this.flights, prepareCheckoutMutation.flights) && Intrinsics.m123810e(this.properties, prepareCheckoutMutation.properties) && Intrinsics.m123810e(this.groundTransfers, prepareCheckoutMutation.groundTransfers) && Intrinsics.m123810e(this.activities, prepareCheckoutMutation.activities) && Intrinsics.m123810e(this.packages, prepareCheckoutMutation.packages) && Intrinsics.m123810e(this.responseOptions, prepareCheckoutMutation.responseOptions) && Intrinsics.m123810e(this.totalPrice, prepareCheckoutMutation.totalPrice) && Intrinsics.m123810e(this.checkoutOptions, prepareCheckoutMutation.checkoutOptions);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<PackageNaturalKeyInput>> m73356f() {
        return this.packages;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> m73357g() {
        return this.properties;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<List<hs2>> m73358h() {
        return this.responseOptions;
    }

    public int hashCode() {
        return (((((((((((((((this.context.hashCode() * 31) + this.flights.hashCode()) * 31) + this.properties.hashCode()) * 31) + this.groundTransfers.hashCode()) * 31) + this.activities.hashCode()) * 31) + this.packages.hashCode()) * 31) + this.responseOptions.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + this.checkoutOptions.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<MoneyInput> m73359i() {
        return this.totalPrice;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e544aab6bfd107425c4328989f9f36a9f2bb893a198eda4b51ae5254b850dd3b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "prepareCheckout";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C34212g.f130024a.m101930a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C27196t3.f99573a.m80642a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PrepareCheckoutMutation(context=" + this.context + ", flights=" + this.flights + ", properties=" + this.properties + ", groundTransfers=" + this.groundTransfers + ", activities=" + this.activities + ", packages=" + this.packages + ", responseOptions=" + this.responseOptions + ", totalPrice=" + this.totalPrice + ", checkoutOptions=" + this.checkoutOptions + ")";
    }
}
