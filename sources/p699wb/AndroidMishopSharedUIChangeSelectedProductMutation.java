package p699wb;

import cd.MultiItemSearchContextResult;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.CarNaturalKeyInput;
import md0.ContextInput;
import md0.FlightNaturalKeyInput;
import md0.PropertyNaturalKeyInput;
import md0.rd2;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79504c;
import p734xb.C82173n;
import p734xb.C82213p;
import qa.InterfaceC62145g;

/* compiled from: AndroidMishopSharedUIChangeSelectedProductMutation.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000417/3Bo\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\b\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t0\b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t0\b\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b'\u0010\u0015J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b1\u00104\u001a\u0004\b6\u0010\u0015R%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b6\u00108\u001a\u0004\b/\u0010:R%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b9\u00108\u001a\u0004\b7\u0010:R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b5\u0010;\u001a\u0004\b3\u0010<¨\u0006>"}, m122960d2 = {"Lwb/c;", "Lma/q0;", "Lwb/c$c;", "Lmd0/u40;", "context", "", "sessionId", "priceToken", "Lma/w0;", "", "Lmd0/t13;", "properties", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/py0;", "flights", "Lmd0/rd2;", "changeAction", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lmd0/rd2;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "b", "Ljava/lang/String;", "g", "e", "d", "Lma/w0;", PhoneLaunchActivity.TAG, "()Lma/w0;", "Lmd0/rd2;", "()Lmd0/rd2;", "h", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.c, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AndroidMishopSharedUIChangeSelectedProductMutation implements InterfaceC46494q0<Data> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f324564i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String priceToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> properties;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CarNaturalKeyInput>> cars;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> flights;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final rd2 changeAction;

    /* compiled from: AndroidMishopSharedUIChangeSelectedProductMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/c$a;", "", "", "__typename", "Lcd/j;", "multiItemSearchContextResult", "<init>", "(Ljava/lang/String;Lcd/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcd/j;", "()Lcd/j;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.c$a, reason: from toString */
    public static final /* data */ class ChangeSelectedProduct {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MultiItemSearchContextResult multiItemSearchContextResult;

        public ChangeSelectedProduct(@NotNull String __typename, @NotNull MultiItemSearchContextResult multiItemSearchContextResult) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(multiItemSearchContextResult, "multiItemSearchContextResult");
            this.__typename = __typename;
            this.multiItemSearchContextResult = multiItemSearchContextResult;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MultiItemSearchContextResult getMultiItemSearchContextResult() {
            return this.multiItemSearchContextResult;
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
            if (!(other instanceof ChangeSelectedProduct)) {
                return false;
            }
            ChangeSelectedProduct changeSelectedProduct = (ChangeSelectedProduct) other;
            return Intrinsics.m123810e(this.__typename, changeSelectedProduct.__typename) && Intrinsics.m123810e(this.multiItemSearchContextResult, changeSelectedProduct.multiItemSearchContextResult);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.multiItemSearchContextResult.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeSelectedProduct(__typename=" + this.__typename + ", multiItemSearchContextResult=" + this.multiItemSearchContextResult + ")";
        }
    }

    /* compiled from: AndroidMishopSharedUIChangeSelectedProductMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/c$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248244a() {
            return "mutation androidMishopSharedUIChangeSelectedProduct($context: ContextInput!, $sessionId: String!, $priceToken: String!, $properties: [PropertyNaturalKeyInput!], $cars: [CarNaturalKeyInput!], $flights: [FlightNaturalKeyInput!], $changeAction: MultiItemShoppingActionType!) { multiItemShopping(context: $context) { changeSelectedProduct(sessionId: $sessionId, priceToken: $priceToken, properties: $properties, cars: $cars, flights: $flights, changeAction: $changeAction) { __typename ...multiItemSearchContextResult } } }  fragment multiItemSearchContextCreatedResponse on MultiItemSearchContextCreatedResponse { redirectUrl message action { __typename shoppingContext { multiItem { id packageType priceToken __typename } __typename } ... on FlightSearchMultiItemShoppingAction { journeyContinuationId __typename } } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment homeMultiItemShoppingAction on HomeMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } }  fragment retryMultiItemShoppingAction on RetryMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment mishopUIButton on MishopUIButton { accessibility action { __typename ...homeMultiItemShoppingAction ...retryMultiItemShoppingAction } analytics { __typename ...clientSideAnalytics } }  fragment packageUISelectPackageButton on PackageUISelectPackageButton { __typename ...mishopUIButton label }  fragment mishopUIExternalLinkButton on MishopUIExternalLinkButton { __typename ...mishopUIButton label }  fragment icon on Icon { id description size token theme title spotLight }  fragment mishopUIEmptyStateError on MishopUIEmptyStateError { action { __typename ...packageUISelectPackageButton ...mishopUIExternalLinkButton } icon { __typename ...icon } primary { text } secondaries { text } }  fragment multiItemSearchContextErrorResponse on MultiItemSearchContextErrorResponse { content { __typename ...mishopUIEmptyStateError } message }  fragment multiItemSearchContextResult on MultiItemSearchContextResult { __typename ...multiItemSearchContextCreatedResponse ...multiItemSearchContextErrorResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidMishopSharedUIChangeSelectedProductMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/c$c;", "Lma/q0$a;", "Lwb/c$d;", "multiItemShopping", "<init>", "(Lwb/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/c$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/c$d;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.c$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final MultiItemShopping multiItemShopping;

        public Data(@NotNull MultiItemShopping multiItemShopping) {
            Intrinsics.checkNotNullParameter(multiItemShopping, "multiItemShopping");
            this.multiItemShopping = multiItemShopping;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MultiItemShopping getMultiItemShopping() {
            return this.multiItemShopping;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.multiItemShopping, ((Data) other).multiItemShopping);
        }

        public int hashCode() {
            return this.multiItemShopping.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(multiItemShopping=" + this.multiItemShopping + ")";
        }
    }

    /* compiled from: AndroidMishopSharedUIChangeSelectedProductMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/c$d;", "", "Lwb/c$a;", "changeSelectedProduct", "<init>", "(Lwb/c$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/c$a;", "()Lwb/c$a;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.c$d, reason: from toString */
    public static final /* data */ class MultiItemShopping {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChangeSelectedProduct changeSelectedProduct;

        public MultiItemShopping(@NotNull ChangeSelectedProduct changeSelectedProduct) {
            Intrinsics.checkNotNullParameter(changeSelectedProduct, "changeSelectedProduct");
            this.changeSelectedProduct = changeSelectedProduct;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ChangeSelectedProduct getChangeSelectedProduct() {
            return this.changeSelectedProduct;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MultiItemShopping) && Intrinsics.m123810e(this.changeSelectedProduct, ((MultiItemShopping) other).changeSelectedProduct);
        }

        public int hashCode() {
            return this.changeSelectedProduct.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItemShopping(changeSelectedProduct=" + this.changeSelectedProduct + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidMishopSharedUIChangeSelectedProductMutation(@NotNull ContextInput context, @NotNull String sessionId, @NotNull String priceToken, @NotNull AbstractC46506w0<? extends List<PropertyNaturalKeyInput>> properties, @NotNull AbstractC46506w0<? extends List<CarNaturalKeyInput>> cars, @NotNull AbstractC46506w0<? extends List<FlightNaturalKeyInput>> flights, @NotNull rd2 changeAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(cars, "cars");
        Intrinsics.checkNotNullParameter(flights, "flights");
        Intrinsics.checkNotNullParameter(changeAction, "changeAction");
        this.context = context;
        this.sessionId = sessionId;
        this.priceToken = priceToken;
        this.properties = properties;
        this.cars = cars;
        this.flights = flights;
        this.changeAction = changeAction;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<CarNaturalKeyInput>> m248235a() {
        return this.cars;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82173n.f339498a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final rd2 getChangeAction() {
        return this.changeAction;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> m248238d() {
        return this.flights;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248244a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPriceToken() {
        return this.priceToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidMishopSharedUIChangeSelectedProductMutation)) {
            return false;
        }
        AndroidMishopSharedUIChangeSelectedProductMutation androidMishopSharedUIChangeSelectedProductMutation = (AndroidMishopSharedUIChangeSelectedProductMutation) other;
        return Intrinsics.m123810e(this.context, androidMishopSharedUIChangeSelectedProductMutation.context) && Intrinsics.m123810e(this.sessionId, androidMishopSharedUIChangeSelectedProductMutation.sessionId) && Intrinsics.m123810e(this.priceToken, androidMishopSharedUIChangeSelectedProductMutation.priceToken) && Intrinsics.m123810e(this.properties, androidMishopSharedUIChangeSelectedProductMutation.properties) && Intrinsics.m123810e(this.cars, androidMishopSharedUIChangeSelectedProductMutation.cars) && Intrinsics.m123810e(this.flights, androidMishopSharedUIChangeSelectedProductMutation.flights) && this.changeAction == androidMishopSharedUIChangeSelectedProductMutation.changeAction;
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> m248240f() {
        return this.properties;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return (((((((((((this.context.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.priceToken.hashCode()) * 31) + this.properties.hashCode()) * 31) + this.cars.hashCode()) * 31) + this.flights.hashCode()) * 31) + this.changeAction.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "7400bb8166d8640b07048d82fb8724ad57b61de0aa488d0d42c33907cf061cef";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidMishopSharedUIChangeSelectedProduct";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79504c.f327836a.m250680a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82213p.f339612a.m259975a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidMishopSharedUIChangeSelectedProductMutation(context=" + this.context + ", sessionId=" + this.sessionId + ", priceToken=" + this.priceToken + ", properties=" + this.properties + ", cars=" + this.cars + ", flights=" + this.flights + ", changeAction=" + this.changeAction + ")";
    }
}
