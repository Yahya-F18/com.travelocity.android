package hr;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ir.C35424t;
import ir.C35426v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lr.C45094e;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.ShoppingContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsMerchandisingBookFailureFragment;
import p356jr.FlightsMerchandisingBookSuccessFragment;
import qa.InterfaceC62145g;

/* compiled from: FlightsMerchandisingBookMutation.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-'B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010\r¨\u00060"}, m122960d2 = {"Lhr/e;", "Lma/q0;", "Lhr/e$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "", "tripId", "<init>", "(Lmd0/u40;Lma/w0;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr.e, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsMerchandisingBookMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f123295e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* compiled from: FlightsMerchandisingBookMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lhr/e$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m97216a() {
            return "mutation FlightsMerchandisingBook($context: ContextInput!, $shoppingContext: ShoppingContextInput, $tripId: String!) { flightsMerchandisingBook(context: $context, shoppingContext: $shoppingContext, tripId: $tripId) { __typename ...flightsMerchandisingBookSuccessFragment ...flightsMerchandisingBookFailureFragment } }  fragment flightsMerchandisingBookSuccessFragment on FlightsMerchandisingBookSuccessResponse { action { __typename ... on FlightsResourceLinkAction { accessibility analyticsList { linkName referrerId } resource { __typename ... on HttpURI { relativePath value } } } } }  fragment flightsMerchandisingBookFailureFragment on FlightsMerchandisingBookFailureResponse { action { __typename ... on FlightsRefreshAction { accessibility analyticsList { linkName referrerId } } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsMerchandisingBookMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhr/e$b;", "Lma/q0$a;", "Lhr/e$c;", "flightsMerchandisingBook", "<init>", "(Lhr/e$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhr/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhr/e$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr.e$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsMerchandisingBook flightsMerchandisingBook;

        public Data(@NotNull FlightsMerchandisingBook flightsMerchandisingBook) {
            Intrinsics.checkNotNullParameter(flightsMerchandisingBook, "flightsMerchandisingBook");
            this.flightsMerchandisingBook = flightsMerchandisingBook;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsMerchandisingBook getFlightsMerchandisingBook() {
            return this.flightsMerchandisingBook;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsMerchandisingBook, ((Data) other).flightsMerchandisingBook);
        }

        public int hashCode() {
            return this.flightsMerchandisingBook.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsMerchandisingBook=" + this.flightsMerchandisingBook + ")";
        }
    }

    /* compiled from: FlightsMerchandisingBookMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lhr/e$c;", "", "", "__typename", "Ljr/a1;", "flightsMerchandisingBookSuccessFragment", "Ljr/v0;", "flightsMerchandisingBookFailureFragment", "<init>", "(Ljava/lang/String;Ljr/a1;Ljr/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljr/a1;", "()Ljr/a1;", "Ljr/v0;", "()Ljr/v0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr.e$c, reason: from toString */
    public static final /* data */ class FlightsMerchandisingBook {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsMerchandisingBookSuccessFragment flightsMerchandisingBookSuccessFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsMerchandisingBookFailureFragment flightsMerchandisingBookFailureFragment;

        public FlightsMerchandisingBook(@NotNull String __typename, FlightsMerchandisingBookSuccessFragment flightsMerchandisingBookSuccessFragment, FlightsMerchandisingBookFailureFragment flightsMerchandisingBookFailureFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsMerchandisingBookSuccessFragment = flightsMerchandisingBookSuccessFragment;
            this.flightsMerchandisingBookFailureFragment = flightsMerchandisingBookFailureFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsMerchandisingBookFailureFragment getFlightsMerchandisingBookFailureFragment() {
            return this.flightsMerchandisingBookFailureFragment;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsMerchandisingBookSuccessFragment getFlightsMerchandisingBookSuccessFragment() {
            return this.flightsMerchandisingBookSuccessFragment;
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
            if (!(other instanceof FlightsMerchandisingBook)) {
                return false;
            }
            FlightsMerchandisingBook flightsMerchandisingBook = (FlightsMerchandisingBook) other;
            return Intrinsics.m123810e(this.__typename, flightsMerchandisingBook.__typename) && Intrinsics.m123810e(this.flightsMerchandisingBookSuccessFragment, flightsMerchandisingBook.flightsMerchandisingBookSuccessFragment) && Intrinsics.m123810e(this.flightsMerchandisingBookFailureFragment, flightsMerchandisingBook.flightsMerchandisingBookFailureFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsMerchandisingBookSuccessFragment flightsMerchandisingBookSuccessFragment = this.flightsMerchandisingBookSuccessFragment;
            int iHashCode2 = (iHashCode + (flightsMerchandisingBookSuccessFragment == null ? 0 : flightsMerchandisingBookSuccessFragment.hashCode())) * 31;
            FlightsMerchandisingBookFailureFragment flightsMerchandisingBookFailureFragment = this.flightsMerchandisingBookFailureFragment;
            return iHashCode2 + (flightsMerchandisingBookFailureFragment != null ? flightsMerchandisingBookFailureFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsMerchandisingBook(__typename=" + this.__typename + ", flightsMerchandisingBookSuccessFragment=" + this.flightsMerchandisingBookSuccessFragment + ", flightsMerchandisingBookFailureFragment=" + this.flightsMerchandisingBookFailureFragment + ")";
        }
    }

    public FlightsMerchandisingBookMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.context = context;
        this.shoppingContext = shoppingContext;
        this.tripId = tripId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C35424t.f135308a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<ShoppingContextInput> m97214b() {
        return this.shoppingContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m97216a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsMerchandisingBookMutation)) {
            return false;
        }
        FlightsMerchandisingBookMutation flightsMerchandisingBookMutation = (FlightsMerchandisingBookMutation) other;
        return Intrinsics.m123810e(this.context, flightsMerchandisingBookMutation.context) && Intrinsics.m123810e(this.shoppingContext, flightsMerchandisingBookMutation.shoppingContext) && Intrinsics.m123810e(this.tripId, flightsMerchandisingBookMutation.tripId);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.shoppingContext.hashCode()) * 31) + this.tripId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "aaed8c914a7326a914be31acbc54639ff1e70cf93a380510cd97c6d0d74552ea";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightsMerchandisingBook";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C45094e.f181187a.m142349a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C35426v.f135314a.m105817a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsMerchandisingBookMutation(context=" + this.context + ", shoppingContext=" + this.shoppingContext + ", tripId=" + this.tripId + ")";
    }

    public /* synthetic */ FlightsMerchandisingBookMutation(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, str);
    }
}
