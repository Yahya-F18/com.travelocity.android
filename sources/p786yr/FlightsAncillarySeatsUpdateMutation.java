package p786yr;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import md0.ShoppingContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p161cs.C20586c;
import p820zr.C88417b0;
import p820zr.C88421d0;
import qa.InterfaceC62145g;

/* compiled from: FlightsAncillarySeatsUpdateMutation.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-+ B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ6\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\"\u0010\u000eJ\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00152\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b \u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b+\u00101\u001a\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lyr/c;", "Lma/q0;", "Lyr/c$b;", "Lmd0/u40;", "context", "Lmd0/u21;", "detailAncillaryUpdateCriteria", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lmd0/u40;Lmd0/u21;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Lmd0/u21;Lma/w0;)Lyr/c;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "b", "Lmd0/u21;", "d", "()Lmd0/u21;", "Lma/w0;", "e", "()Lma/w0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yr.c, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsAncillarySeatsUpdateMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f354710e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsDetailAncillaryUpdateCriteriaInput detailAncillaryUpdateCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* compiled from: FlightsAncillarySeatsUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lyr/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m270043a() {
            return "mutation FlightsAncillarySeatsUpdate($context: ContextInput!, $detailAncillaryUpdateCriteria: FlightsDetailAncillaryUpdateCriteriaInput!, $shoppingContext: ShoppingContextInput) { flightsAncillaryUpdate(context: $context, detailAncillaryUpdateCriteria: $detailAncillaryUpdateCriteria, shoppingContext: $shoppingContext) { error ancillaryId __typename } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsAncillarySeatsUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lyr/c$b;", "Lma/q0$a;", "Lyr/c$c;", "flightsAncillaryUpdate", "<init>", "(Lyr/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lyr/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lyr/c$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.c$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsAncillaryUpdate flightsAncillaryUpdate;

        public Data(FlightsAncillaryUpdate flightsAncillaryUpdate) {
            this.flightsAncillaryUpdate = flightsAncillaryUpdate;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsAncillaryUpdate getFlightsAncillaryUpdate() {
            return this.flightsAncillaryUpdate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsAncillaryUpdate, ((Data) other).flightsAncillaryUpdate);
        }

        public int hashCode() {
            FlightsAncillaryUpdate flightsAncillaryUpdate = this.flightsAncillaryUpdate;
            if (flightsAncillaryUpdate == null) {
                return 0;
            }
            return flightsAncillaryUpdate.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsAncillaryUpdate=" + this.flightsAncillaryUpdate + ")";
        }
    }

    /* compiled from: FlightsAncillarySeatsUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lyr/c$c;", "", "", "error", "ancillaryId", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.c$c, reason: from toString */
    public static final /* data */ class FlightsAncillaryUpdate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String error;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String ancillaryId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public FlightsAncillaryUpdate(String str, String str2, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.error = str;
            this.ancillaryId = str2;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final String getAncillaryId() {
            return this.ancillaryId;
        }

        /* renamed from: b, reason: from getter */
        public final String getError() {
            return this.error;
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
            if (!(other instanceof FlightsAncillaryUpdate)) {
                return false;
            }
            FlightsAncillaryUpdate flightsAncillaryUpdate = (FlightsAncillaryUpdate) other;
            return Intrinsics.m123810e(this.error, flightsAncillaryUpdate.error) && Intrinsics.m123810e(this.ancillaryId, flightsAncillaryUpdate.ancillaryId) && Intrinsics.m123810e(this.__typename, flightsAncillaryUpdate.__typename);
        }

        public int hashCode() {
            String str = this.error;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.ancillaryId;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsAncillaryUpdate(error=" + this.error + ", ancillaryId=" + this.ancillaryId + ", __typename=" + this.__typename + ")";
        }
    }

    public FlightsAncillarySeatsUpdateMutation(@NotNull ContextInput context, @NotNull FlightsDetailAncillaryUpdateCriteriaInput detailAncillaryUpdateCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detailAncillaryUpdateCriteria, "detailAncillaryUpdateCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        this.context = context;
        this.detailAncillaryUpdateCriteria = detailAncillaryUpdateCriteria;
        this.shoppingContext = shoppingContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ FlightsAncillarySeatsUpdateMutation m270038b(FlightsAncillarySeatsUpdateMutation flightsAncillarySeatsUpdateMutation, ContextInput contextInput, FlightsDetailAncillaryUpdateCriteriaInput flightsDetailAncillaryUpdateCriteriaInput, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = flightsAncillarySeatsUpdateMutation.context;
        }
        if ((i14 & 2) != 0) {
            flightsDetailAncillaryUpdateCriteriaInput = flightsAncillarySeatsUpdateMutation.detailAncillaryUpdateCriteria;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w0 = flightsAncillarySeatsUpdateMutation.shoppingContext;
        }
        return flightsAncillarySeatsUpdateMutation.m270039a(contextInput, flightsDetailAncillaryUpdateCriteriaInput, abstractC46506w0);
    }

    @NotNull
    /* renamed from: a */
    public final FlightsAncillarySeatsUpdateMutation m270039a(@NotNull ContextInput context, @NotNull FlightsDetailAncillaryUpdateCriteriaInput detailAncillaryUpdateCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detailAncillaryUpdateCriteria, "detailAncillaryUpdateCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        return new FlightsAncillarySeatsUpdateMutation(context, detailAncillaryUpdateCriteria, shoppingContext);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C88417b0.f366020a, false, 1, null);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final FlightsDetailAncillaryUpdateCriteriaInput getDetailAncillaryUpdateCriteria() {
        return this.detailAncillaryUpdateCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m270043a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<ShoppingContextInput> m270042e() {
        return this.shoppingContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsAncillarySeatsUpdateMutation)) {
            return false;
        }
        FlightsAncillarySeatsUpdateMutation flightsAncillarySeatsUpdateMutation = (FlightsAncillarySeatsUpdateMutation) other;
        return Intrinsics.m123810e(this.context, flightsAncillarySeatsUpdateMutation.context) && Intrinsics.m123810e(this.detailAncillaryUpdateCriteria, flightsAncillarySeatsUpdateMutation.detailAncillaryUpdateCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsAncillarySeatsUpdateMutation.shoppingContext);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.detailAncillaryUpdateCriteria.hashCode()) * 31) + this.shoppingContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "322323ce707a703d7d76a79c769606fba3ffc24eb33a01400998242c6cb1c6d1";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightsAncillarySeatsUpdate";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C20586c.f70945a.m60363a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C88421d0.f366030a.m278178a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsAncillarySeatsUpdateMutation(context=" + this.context + ", detailAncillaryUpdateCriteria=" + this.detailAncillaryUpdateCriteria + ", shoppingContext=" + this.shoppingContext + ")";
    }

    public /* synthetic */ FlightsAncillarySeatsUpdateMutation(ContextInput contextInput, FlightsDetailAncillaryUpdateCriteriaInput flightsDetailAncillaryUpdateCriteriaInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, flightsDetailAncillaryUpdateCriteriaInput, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
