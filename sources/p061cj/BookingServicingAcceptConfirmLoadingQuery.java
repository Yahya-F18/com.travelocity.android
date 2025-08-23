package p061cj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import dj.C22054k;
import dj.C22058l;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.BookingServicingAcceptFlightInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p211ej.AcceptConfirmationLoadingFragment;
import p267gj.C30171c;
import qa.InterfaceC62145g;

/* compiled from: BookingServicingAcceptConfirmLoadingQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,(%+B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006-"}, m122960d2 = {"Lcj/c;", "Lma/y0;", "Lcj/c$d;", "Lmd0/u40;", "context", "Lmd0/bo;", "criteriaInput", "<init>", "(Lmd0/u40;Lmd0/bo;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/bo;", "()Lmd0/bo;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cj.c, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingAcceptConfirmLoadingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f42312d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingAcceptFlightInput criteriaInput;

    /* compiled from: BookingServicingAcceptConfirmLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcj/c$a;", "", "", "__typename", "Lej/a;", "acceptConfirmationLoadingFragment", "<init>", "(Ljava/lang/String;Lej/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lej/a;", "()Lej/a;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.c$a, reason: from toString */
    public static final /* data */ class AcceptConfirmationLoading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AcceptConfirmationLoadingFragment acceptConfirmationLoadingFragment;

        public AcceptConfirmationLoading(@NotNull String __typename, @NotNull AcceptConfirmationLoadingFragment acceptConfirmationLoadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(acceptConfirmationLoadingFragment, "acceptConfirmationLoadingFragment");
            this.__typename = __typename;
            this.acceptConfirmationLoadingFragment = acceptConfirmationLoadingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AcceptConfirmationLoadingFragment getAcceptConfirmationLoadingFragment() {
            return this.acceptConfirmationLoadingFragment;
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
            if (!(other instanceof AcceptConfirmationLoading)) {
                return false;
            }
            AcceptConfirmationLoading acceptConfirmationLoading = (AcceptConfirmationLoading) other;
            return Intrinsics.m123810e(this.__typename, acceptConfirmationLoading.__typename) && Intrinsics.m123810e(this.acceptConfirmationLoadingFragment, acceptConfirmationLoading.acceptConfirmationLoadingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.acceptConfirmationLoadingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AcceptConfirmationLoading(__typename=" + this.__typename + ", acceptConfirmationLoadingFragment=" + this.acceptConfirmationLoadingFragment + ")";
        }
    }

    /* compiled from: BookingServicingAcceptConfirmLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcj/c$b;", "", "Lcj/c$a;", "acceptConfirmationLoading", "<init>", "(Lcj/c$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcj/c$a;", "()Lcj/c$a;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.c$b, reason: from toString */
    public static final /* data */ class BookingServicingAccept {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AcceptConfirmationLoading acceptConfirmationLoading;

        public BookingServicingAccept(@NotNull AcceptConfirmationLoading acceptConfirmationLoading) {
            Intrinsics.checkNotNullParameter(acceptConfirmationLoading, "acceptConfirmationLoading");
            this.acceptConfirmationLoading = acceptConfirmationLoading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AcceptConfirmationLoading getAcceptConfirmationLoading() {
            return this.acceptConfirmationLoading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BookingServicingAccept) && Intrinsics.m123810e(this.acceptConfirmationLoading, ((BookingServicingAccept) other).acceptConfirmationLoading);
        }

        public int hashCode() {
            return this.acceptConfirmationLoading.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingServicingAccept(acceptConfirmationLoading=" + this.acceptConfirmationLoading + ")";
        }
    }

    /* compiled from: BookingServicingAcceptConfirmLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcj/c$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.c$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m33792a() {
            return "query BookingServicingAcceptConfirmLoadingQuery($context: ContextInput!, $criteriaInput: BookingServicingAcceptFlightInput!) { bookingServicingAccept(context: $context, criteria: $criteriaInput) { acceptConfirmationLoading { __typename ...acceptConfirmationLoadingFragment } } }  fragment bookingServicingConfirmLoading on BookingServicingConfirmLoading { heading subHeading }  fragment acceptConfirmationLoadingFragment on BookingServicingAcceptConfirmation { response { __typename ...bookingServicingConfirmLoading } }";
        }

        public Companion() {
        }
    }

    /* compiled from: BookingServicingAcceptConfirmLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcj/c$d;", "Lma/y0$a;", "Lcj/c$b;", "bookingServicingAccept", "<init>", "(Lcj/c$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcj/c$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcj/c$b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.c$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingAccept bookingServicingAccept;

        public Data(@NotNull BookingServicingAccept bookingServicingAccept) {
            Intrinsics.checkNotNullParameter(bookingServicingAccept, "bookingServicingAccept");
            this.bookingServicingAccept = bookingServicingAccept;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingAccept getBookingServicingAccept() {
            return this.bookingServicingAccept;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.bookingServicingAccept, ((Data) other).bookingServicingAccept);
        }

        public int hashCode() {
            return this.bookingServicingAccept.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(bookingServicingAccept=" + this.bookingServicingAccept + ")";
        }
    }

    public BookingServicingAcceptConfirmLoadingQuery(@NotNull ContextInput context, @NotNull BookingServicingAcceptFlightInput criteriaInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(criteriaInput, "criteriaInput");
        this.context = context;
        this.criteriaInput = criteriaInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C22054k.f76228a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final BookingServicingAcceptFlightInput getCriteriaInput() {
        return this.criteriaInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m33792a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingAcceptConfirmLoadingQuery)) {
            return false;
        }
        BookingServicingAcceptConfirmLoadingQuery bookingServicingAcceptConfirmLoadingQuery = (BookingServicingAcceptConfirmLoadingQuery) other;
        return Intrinsics.m123810e(this.context, bookingServicingAcceptConfirmLoadingQuery.context) && Intrinsics.m123810e(this.criteriaInput, bookingServicingAcceptConfirmLoadingQuery.criteriaInput);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.criteriaInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b31258f2397ae105c42de2431485a1f9b80866e248a3c8cbf66ada79135e4672";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "BookingServicingAcceptConfirmLoadingQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C30171c.f112716a.m90060a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C22058l.f76236a.m64677a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "BookingServicingAcceptConfirmLoadingQuery(context=" + this.context + ", criteriaInput=" + this.criteriaInput + ")";
    }
}
