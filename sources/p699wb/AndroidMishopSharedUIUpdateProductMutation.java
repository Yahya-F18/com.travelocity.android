package p699wb;

import cd.MultiItemSearchContextResult;
import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.ActivityUpdateInput;
import md0.ContextInput;
import md0.FlightNaturalKeyInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79507d;
import p734xb.C82233q;
import p734xb.C82292t;
import qa.InterfaceC62145g;

/* compiled from: AndroidMishopSharedUIUpdateProductMutation.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-10+BS\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u0007\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u0011J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u0010\u0011R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u00078\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b1\u00104R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b+\u00104¨\u00066"}, m122960d2 = {"Lwb/d;", "Lma/q0;", "Lwb/d$b;", "Lmd0/u40;", "context", "", "multiItemSessionId", "Lma/w0;", "priceToken", "", "Lmd0/py0;", "flights", "Lmd0/k5;", "activity", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "e", "()Lma/w0;", PhoneLaunchActivity.TAG, "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.d, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AndroidMishopSharedUIUpdateProductMutation implements InterfaceC46494q0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f324604g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String multiItemSessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> priceToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> flights;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ActivityUpdateInput> activity;

    /* compiled from: AndroidMishopSharedUIUpdateProductMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248277a() {
            return "mutation androidMishopSharedUIUpdateProduct($context: ContextInput!, $multiItemSessionId: String!, $priceToken: String, $flights: [FlightNaturalKeyInput!], $activity: ActivityUpdateInput) { multiItemShopping(context: $context) { updateProduct(sessionId: $multiItemSessionId, priceToken: $priceToken, flights: $flights, activity: $activity) { __typename ...multiItemSearchContextResult } } }  fragment multiItemSearchContextCreatedResponse on MultiItemSearchContextCreatedResponse { redirectUrl message action { __typename shoppingContext { multiItem { id packageType priceToken __typename } __typename } ... on FlightSearchMultiItemShoppingAction { journeyContinuationId __typename } } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment homeMultiItemShoppingAction on HomeMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } }  fragment retryMultiItemShoppingAction on RetryMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment mishopUIButton on MishopUIButton { accessibility action { __typename ...homeMultiItemShoppingAction ...retryMultiItemShoppingAction } analytics { __typename ...clientSideAnalytics } }  fragment packageUISelectPackageButton on PackageUISelectPackageButton { __typename ...mishopUIButton label }  fragment mishopUIExternalLinkButton on MishopUIExternalLinkButton { __typename ...mishopUIButton label }  fragment icon on Icon { id description size token theme title spotLight }  fragment mishopUIEmptyStateError on MishopUIEmptyStateError { action { __typename ...packageUISelectPackageButton ...mishopUIExternalLinkButton } icon { __typename ...icon } primary { text } secondaries { text } }  fragment multiItemSearchContextErrorResponse on MultiItemSearchContextErrorResponse { content { __typename ...mishopUIEmptyStateError } message }  fragment multiItemSearchContextResult on MultiItemSearchContextResult { __typename ...multiItemSearchContextCreatedResponse ...multiItemSearchContextErrorResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidMishopSharedUIUpdateProductMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/d$b;", "Lma/q0$a;", "Lwb/d$c;", "multiItemShopping", "<init>", "(Lwb/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/d$c;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.d$b, reason: from toString */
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

    /* compiled from: AndroidMishopSharedUIUpdateProductMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/d$c;", "", "Lwb/d$d;", "updateProduct", "<init>", "(Lwb/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/d$d;", "()Lwb/d$d;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.d$c, reason: from toString */
    public static final /* data */ class MultiItemShopping {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final UpdateProduct updateProduct;

        public MultiItemShopping(@NotNull UpdateProduct updateProduct) {
            Intrinsics.checkNotNullParameter(updateProduct, "updateProduct");
            this.updateProduct = updateProduct;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UpdateProduct getUpdateProduct() {
            return this.updateProduct;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MultiItemShopping) && Intrinsics.m123810e(this.updateProduct, ((MultiItemShopping) other).updateProduct);
        }

        public int hashCode() {
            return this.updateProduct.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItemShopping(updateProduct=" + this.updateProduct + ")";
        }
    }

    /* compiled from: AndroidMishopSharedUIUpdateProductMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/d$d;", "", "", "__typename", "Lcd/j;", "multiItemSearchContextResult", "<init>", "(Ljava/lang/String;Lcd/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcd/j;", "()Lcd/j;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.d$d, reason: from toString */
    public static final /* data */ class UpdateProduct {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MultiItemSearchContextResult multiItemSearchContextResult;

        public UpdateProduct(@NotNull String __typename, @NotNull MultiItemSearchContextResult multiItemSearchContextResult) {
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
            if (!(other instanceof UpdateProduct)) {
                return false;
            }
            UpdateProduct updateProduct = (UpdateProduct) other;
            return Intrinsics.m123810e(this.__typename, updateProduct.__typename) && Intrinsics.m123810e(this.multiItemSearchContextResult, updateProduct.multiItemSearchContextResult);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.multiItemSearchContextResult.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateProduct(__typename=" + this.__typename + ", multiItemSearchContextResult=" + this.multiItemSearchContextResult + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidMishopSharedUIUpdateProductMutation(@NotNull ContextInput context, @NotNull String multiItemSessionId, @NotNull AbstractC46506w0<String> priceToken, @NotNull AbstractC46506w0<? extends List<FlightNaturalKeyInput>> flights, @NotNull AbstractC46506w0<ActivityUpdateInput> activity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        Intrinsics.checkNotNullParameter(flights, "flights");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.context = context;
        this.multiItemSessionId = multiItemSessionId;
        this.priceToken = priceToken;
        this.flights = flights;
        this.activity = activity;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<ActivityUpdateInput> m248272a() {
        return this.activity;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82233q.f339658a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> m248274c() {
        return this.flights;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMultiItemSessionId() {
        return this.multiItemSessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248277a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m248276e() {
        return this.priceToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidMishopSharedUIUpdateProductMutation)) {
            return false;
        }
        AndroidMishopSharedUIUpdateProductMutation androidMishopSharedUIUpdateProductMutation = (AndroidMishopSharedUIUpdateProductMutation) other;
        return Intrinsics.m123810e(this.context, androidMishopSharedUIUpdateProductMutation.context) && Intrinsics.m123810e(this.multiItemSessionId, androidMishopSharedUIUpdateProductMutation.multiItemSessionId) && Intrinsics.m123810e(this.priceToken, androidMishopSharedUIUpdateProductMutation.priceToken) && Intrinsics.m123810e(this.flights, androidMishopSharedUIUpdateProductMutation.flights) && Intrinsics.m123810e(this.activity, androidMishopSharedUIUpdateProductMutation.activity);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.multiItemSessionId.hashCode()) * 31) + this.priceToken.hashCode()) * 31) + this.flights.hashCode()) * 31) + this.activity.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "d10cb0a7650e3a18ff026f646e69f047f4e33c8f65b6a2fb4ce03f964287754f";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidMishopSharedUIUpdateProduct";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79507d.f327853a.m250683a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82292t.f339817a.m260117a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidMishopSharedUIUpdateProductMutation(context=" + this.context + ", multiItemSessionId=" + this.multiItemSessionId + ", priceToken=" + this.priceToken + ", flights=" + this.flights + ", activity=" + this.activity + ")";
    }
}
