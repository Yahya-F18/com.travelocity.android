package e80;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import f80.C26514a;
import f80.C26520c;
import g80.PrepareCheckoutResponse;
import i80.C33814a;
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
import md0.MoneyInput;
import md0.OfferTokenInput;
import md0.PropertyNaturalKeyInput;
import md0.hs2;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: PropertyPrepareCheckoutMutation.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000315/B\u0081\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b'\u0010\u0015J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b/\u00104R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b6\u00104R%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00104R%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b5\u00104R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00058\u0006¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b8\u00104¨\u0006:"}, m122960d2 = {"Le80/a;", "Lma/q0;", "Le80/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "Lmd0/i00;", "checkoutOptions", "Lmd0/t13;", "properties", "Lmd0/hs2;", "responseOptions", "Lmd0/ng2;", "offerTokens", "Lmd0/uc2;", "totalPrice", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e80.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class PropertyPrepareCheckoutMutation implements InterfaceC46494q0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f86208h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CheckoutOptionInput>> checkoutOptions;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> properties;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<hs2>> responseOptions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<OfferTokenInput>> offerTokens;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<MoneyInput> totalPrice;

    /* compiled from: PropertyPrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Le80/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m71728a() {
            return "mutation PropertyPrepareCheckout($context: ContextInput!, $checkoutOptions: [CheckoutOptionInput!], $properties: [PropertyNaturalKeyInput!], $responseOptions: [PrepareCheckoutResponseOption!], $offerTokens: [OfferTokenInput!], $totalPrice: MoneyInput) { prepareCheckout(context: $context, checkoutOptions: $checkoutOptions, properties: $properties, responseOptions: $responseOptions, offerTokens: $offerTokens, totalPrice: $totalPrice) { __typename ...prepareCheckoutResponse } }  fragment prepareCheckoutResponse on PrepareCheckoutResponse { checkoutUrl failureReason { description message } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PropertyPrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Le80/a$b;", "Lma/q0$a;", "Le80/a$c;", "prepareCheckout", "<init>", "(Le80/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le80/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le80/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.a$b, reason: from toString */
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

    /* compiled from: PropertyPrepareCheckoutMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le80/a$c;", "", "", "__typename", "Lg80/a;", "prepareCheckoutResponse", "<init>", "(Ljava/lang/String;Lg80/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lg80/a;", "()Lg80/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.a$c, reason: from toString */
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
    public PropertyPrepareCheckoutMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<CheckoutOptionInput>> checkoutOptions, @NotNull AbstractC46506w0<? extends List<PropertyNaturalKeyInput>> properties, @NotNull AbstractC46506w0<? extends List<? extends hs2>> responseOptions, @NotNull AbstractC46506w0<? extends List<OfferTokenInput>> offerTokens, @NotNull AbstractC46506w0<MoneyInput> totalPrice) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(responseOptions, "responseOptions");
        Intrinsics.checkNotNullParameter(offerTokens, "offerTokens");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        this.context = context;
        this.checkoutOptions = checkoutOptions;
        this.properties = properties;
        this.responseOptions = responseOptions;
        this.offerTokens = offerTokens;
        this.totalPrice = totalPrice;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<CheckoutOptionInput>> m71722a() {
        return this.checkoutOptions;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C26514a.f96784a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<OfferTokenInput>> m71724c() {
        return this.offerTokens;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> m71725d() {
        return this.properties;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m71728a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<hs2>> m71726e() {
        return this.responseOptions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyPrepareCheckoutMutation)) {
            return false;
        }
        PropertyPrepareCheckoutMutation propertyPrepareCheckoutMutation = (PropertyPrepareCheckoutMutation) other;
        return Intrinsics.m123810e(this.context, propertyPrepareCheckoutMutation.context) && Intrinsics.m123810e(this.checkoutOptions, propertyPrepareCheckoutMutation.checkoutOptions) && Intrinsics.m123810e(this.properties, propertyPrepareCheckoutMutation.properties) && Intrinsics.m123810e(this.responseOptions, propertyPrepareCheckoutMutation.responseOptions) && Intrinsics.m123810e(this.offerTokens, propertyPrepareCheckoutMutation.offerTokens) && Intrinsics.m123810e(this.totalPrice, propertyPrepareCheckoutMutation.totalPrice);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<MoneyInput> m71727f() {
        return this.totalPrice;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.checkoutOptions.hashCode()) * 31) + this.properties.hashCode()) * 31) + this.responseOptions.hashCode()) * 31) + this.offerTokens.hashCode()) * 31) + this.totalPrice.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c0f8b790c6a1ac883e6821b1515384fe390133820befce2bea3d00827a86f52c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PropertyPrepareCheckout";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C33814a.f127814a.m100572a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C26520c.f96800a.m78791a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertyPrepareCheckoutMutation(context=" + this.context + ", checkoutOptions=" + this.checkoutOptions + ", properties=" + this.properties + ", responseOptions=" + this.responseOptions + ", offerTokens=" + this.offerTokens + ", totalPrice=" + this.totalPrice + ")";
    }

    public /* synthetic */ PropertyPrepareCheckoutMutation(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }
}
