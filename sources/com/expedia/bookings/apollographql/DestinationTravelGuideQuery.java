package com.expedia.bookings.apollographql;

import com.expedia.bookings.apollographql.adapter.DestinationTravelGuideQuery_ResponseAdapter;
import com.expedia.bookings.apollographql.adapter.DestinationTravelGuideQuery_VariablesAdapter;
import com.expedia.bookings.apollographql.selections.DestinationTravelGuideQuerySelections;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.Query;
import com.expedia.destination.utils.ConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: DestinationTravelGuideQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004./0-B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\nJ$\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\nJ\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\n¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery;", "Lma/y0;", "Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "", "regionId", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Ljava/lang/String;", "getRegionId", "Companion", "Data", "DestinationInsights", ConstantsKt.PAGE_ID, "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DestinationTravelGuideQuery implements InterfaceC46510y0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "64acda656b80c328cf2b0dd6fd3af6bb0155a2bc7564a44f04664ddd3b6b0ed6";

    @NotNull
    public static final String OPERATION_NAME = "destinationTravelGuide";

    @NotNull
    private final ContextInput context;

    @NotNull
    private final String regionId;

    /* compiled from: DestinationTravelGuideQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "query destinationTravelGuide($context: ContextInput!, $regionId: String!) { destinationInsights(context: $context, regionId: $regionId) { travelGuide { url } } }";
        }

        private Companion() {
        }
    }

    /* compiled from: DestinationTravelGuideQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$Data;", "Lma/y0$a;", "Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$DestinationInsights;", "destinationInsights", "<init>", "(Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$DestinationInsights;)V", "component1", "()Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$DestinationInsights;", "copy", "(Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$DestinationInsights;)Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$DestinationInsights;", "getDestinationInsights", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        @NotNull
        private final DestinationInsights destinationInsights;

        public Data(@NotNull DestinationInsights destinationInsights) {
            Intrinsics.checkNotNullParameter(destinationInsights, "destinationInsights");
            this.destinationInsights = destinationInsights;
        }

        public static /* synthetic */ Data copy$default(Data data, DestinationInsights destinationInsights, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                destinationInsights = data.destinationInsights;
            }
            return data.copy(destinationInsights);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final DestinationInsights getDestinationInsights() {
            return this.destinationInsights;
        }

        @NotNull
        public final Data copy(@NotNull DestinationInsights destinationInsights) {
            Intrinsics.checkNotNullParameter(destinationInsights, "destinationInsights");
            return new Data(destinationInsights);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.destinationInsights, ((Data) other).destinationInsights);
        }

        @NotNull
        public final DestinationInsights getDestinationInsights() {
            return this.destinationInsights;
        }

        public int hashCode() {
            return this.destinationInsights.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(destinationInsights=" + this.destinationInsights + ")";
        }
    }

    /* compiled from: DestinationTravelGuideQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$DestinationInsights;", "", "travelGuide", "Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$TravelGuide;", "<init>", "(Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$TravelGuide;)V", "getTravelGuide", "()Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$TravelGuide;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DestinationInsights {
        private final TravelGuide travelGuide;

        public DestinationInsights(TravelGuide travelGuide) {
            this.travelGuide = travelGuide;
        }

        public static /* synthetic */ DestinationInsights copy$default(DestinationInsights destinationInsights, TravelGuide travelGuide, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                travelGuide = destinationInsights.travelGuide;
            }
            return destinationInsights.copy(travelGuide);
        }

        /* renamed from: component1, reason: from getter */
        public final TravelGuide getTravelGuide() {
            return this.travelGuide;
        }

        @NotNull
        public final DestinationInsights copy(TravelGuide travelGuide) {
            return new DestinationInsights(travelGuide);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DestinationInsights) && Intrinsics.m123810e(this.travelGuide, ((DestinationInsights) other).travelGuide);
        }

        public final TravelGuide getTravelGuide() {
            return this.travelGuide;
        }

        public int hashCode() {
            TravelGuide travelGuide = this.travelGuide;
            if (travelGuide == null) {
                return 0;
            }
            return travelGuide.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationInsights(travelGuide=" + this.travelGuide + ")";
        }
    }

    /* compiled from: DestinationTravelGuideQuery.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$TravelGuide;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TravelGuide {
        private final String url;

        public TravelGuide(String str) {
            this.url = str;
        }

        public static /* synthetic */ TravelGuide copy$default(TravelGuide travelGuide, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = travelGuide.url;
            }
            return travelGuide.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final TravelGuide copy(String url) {
            return new TravelGuide(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TravelGuide) && Intrinsics.m123810e(this.url, ((TravelGuide) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.url;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelGuide(url=" + this.url + ")";
        }
    }

    public DestinationTravelGuideQuery(@NotNull ContextInput context, @NotNull String regionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        this.context = context;
        this.regionId = regionId;
    }

    public static /* synthetic */ DestinationTravelGuideQuery copy$default(DestinationTravelGuideQuery destinationTravelGuideQuery, ContextInput contextInput, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = destinationTravelGuideQuery.context;
        }
        if ((i14 & 2) != 0) {
            str = destinationTravelGuideQuery.regionId;
        }
        return destinationTravelGuideQuery.copy(contextInput, str);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(DestinationTravelGuideQuery_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final DestinationTravelGuideQuery copy(@NotNull ContextInput context, @NotNull String regionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        return new DestinationTravelGuideQuery(context, regionId);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.getOPERATION_DOCUMENT();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationTravelGuideQuery)) {
            return false;
        }
        DestinationTravelGuideQuery destinationTravelGuideQuery = (DestinationTravelGuideQuery) other;
        return Intrinsics.m123810e(this.context, destinationTravelGuideQuery.context) && Intrinsics.m123810e(this.regionId, destinationTravelGuideQuery.regionId);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.regionId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return OPERATION_ID;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return OPERATION_NAME;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", Query.INSTANCE.getType()).m146486e(DestinationTravelGuideQuerySelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DestinationTravelGuideQuery_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DestinationTravelGuideQuery(context=" + this.context + ", regionId=" + this.regionId + ")";
    }
}
