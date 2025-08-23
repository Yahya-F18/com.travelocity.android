package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchComponentCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lmd0/m91;", "", "Lma/w0;", "", "isMetaTraffic", "", "journeyIdentifier", "", "Lmd0/df1;", "queryParams", "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.m91, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsSearchComponentCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isMetaTraffic;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> journeyIdentifier;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GraphQLPairInput>> queryParams;

    public FlightsSearchComponentCriteriaInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m153745a() {
        return this.journeyIdentifier;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<GraphQLPairInput>> m153746b() {
        return this.queryParams;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m153747c() {
        return this.isMetaTraffic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSearchComponentCriteriaInput)) {
            return false;
        }
        FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput = (FlightsSearchComponentCriteriaInput) other;
        return Intrinsics.m123810e(this.isMetaTraffic, flightsSearchComponentCriteriaInput.isMetaTraffic) && Intrinsics.m123810e(this.journeyIdentifier, flightsSearchComponentCriteriaInput.journeyIdentifier) && Intrinsics.m123810e(this.queryParams, flightsSearchComponentCriteriaInput.queryParams);
    }

    public int hashCode() {
        return (((this.isMetaTraffic.hashCode() * 31) + this.journeyIdentifier.hashCode()) * 31) + this.queryParams.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSearchComponentCriteriaInput(isMetaTraffic=" + this.isMetaTraffic + ", journeyIdentifier=" + this.journeyIdentifier + ", queryParams=" + this.queryParams + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsSearchComponentCriteriaInput(@NotNull AbstractC46506w0<Boolean> isMetaTraffic, @NotNull AbstractC46506w0<String> journeyIdentifier, @NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> queryParams) {
        Intrinsics.checkNotNullParameter(isMetaTraffic, "isMetaTraffic");
        Intrinsics.checkNotNullParameter(journeyIdentifier, "journeyIdentifier");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        this.isMetaTraffic = isMetaTraffic;
        this.journeyIdentifier = journeyIdentifier;
        this.queryParams = queryParams;
    }

    public /* synthetic */ FlightsSearchComponentCriteriaInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
