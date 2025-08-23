package com.expedia.flights.results.flexSearch.domain.datamodels.request;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsSearchPreferencesInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsFlexSearchV2Request.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JF\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0013R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010\u0015¨\u0006*"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/domain/datamodels/request/FlightsFlexSearchV2Request;", "", "Lmd0/u40;", "context", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/o91;", "flightsSearchContext", "Lma/w0;", "Lmd0/v91;", "searchPreferences", "<init>", "(Lmd0/u40;Ljava/util/List;Lmd0/o91;Lma/w0;)V", "component1", "()Lmd0/u40;", "component2", "()Ljava/util/List;", "component3", "()Lmd0/o91;", "component4", "()Lma/w0;", "copy", "(Lmd0/u40;Ljava/util/List;Lmd0/o91;Lma/w0;)Lcom/expedia/flights/results/flexSearch/domain/datamodels/request/FlightsFlexSearchV2Request;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/u40;", "getContext", "Ljava/util/List;", "getJourneyCriteria", "Lmd0/o91;", "getFlightsSearchContext", "Lma/w0;", "getSearchPreferences", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsFlexSearchV2Request {
    public static final int $stable = 8;

    @NotNull
    private final ContextInput context;

    @NotNull
    private final FlightsSearchContextInput flightsSearchContext;

    @NotNull
    private final List<FlightsJourneyCriteriaInput> journeyCriteria;

    @NotNull
    private final AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences;

    public FlightsFlexSearchV2Request(@NotNull ContextInput context, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull FlightsSearchContextInput flightsSearchContext, @NotNull AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        this.context = context;
        this.journeyCriteria = journeyCriteria;
        this.flightsSearchContext = flightsSearchContext;
        this.searchPreferences = searchPreferences;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightsFlexSearchV2Request copy$default(FlightsFlexSearchV2Request flightsFlexSearchV2Request, ContextInput contextInput, List list, FlightsSearchContextInput flightsSearchContextInput, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = flightsFlexSearchV2Request.context;
        }
        if ((i14 & 2) != 0) {
            list = flightsFlexSearchV2Request.journeyCriteria;
        }
        if ((i14 & 4) != 0) {
            flightsSearchContextInput = flightsFlexSearchV2Request.flightsSearchContext;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w0 = flightsFlexSearchV2Request.searchPreferences;
        }
        return flightsFlexSearchV2Request.copy(contextInput, list, flightsSearchContextInput, abstractC46506w0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final List<FlightsJourneyCriteriaInput> component2() {
        return this.journeyCriteria;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final FlightsSearchContextInput getFlightsSearchContext() {
        return this.flightsSearchContext;
    }

    @NotNull
    public final AbstractC46506w0<FlightsSearchPreferencesInput> component4() {
        return this.searchPreferences;
    }

    @NotNull
    public final FlightsFlexSearchV2Request copy(@NotNull ContextInput context, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull FlightsSearchContextInput flightsSearchContext, @NotNull AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        return new FlightsFlexSearchV2Request(context, journeyCriteria, flightsSearchContext, searchPreferences);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsFlexSearchV2Request)) {
            return false;
        }
        FlightsFlexSearchV2Request flightsFlexSearchV2Request = (FlightsFlexSearchV2Request) other;
        return Intrinsics.m123810e(this.context, flightsFlexSearchV2Request.context) && Intrinsics.m123810e(this.journeyCriteria, flightsFlexSearchV2Request.journeyCriteria) && Intrinsics.m123810e(this.flightsSearchContext, flightsFlexSearchV2Request.flightsSearchContext) && Intrinsics.m123810e(this.searchPreferences, flightsFlexSearchV2Request.searchPreferences);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final FlightsSearchContextInput getFlightsSearchContext() {
        return this.flightsSearchContext;
    }

    @NotNull
    public final List<FlightsJourneyCriteriaInput> getJourneyCriteria() {
        return this.journeyCriteria;
    }

    @NotNull
    public final AbstractC46506w0<FlightsSearchPreferencesInput> getSearchPreferences() {
        return this.searchPreferences;
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.journeyCriteria.hashCode()) * 31) + this.flightsSearchContext.hashCode()) * 31) + this.searchPreferences.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsFlexSearchV2Request(context=" + this.context + ", journeyCriteria=" + this.journeyCriteria + ", flightsSearchContext=" + this.flightsSearchContext + ", searchPreferences=" + this.searchPreferences + ")";
    }

    public /* synthetic */ FlightsFlexSearchV2Request(ContextInput contextInput, List list, FlightsSearchContextInput flightsSearchContextInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, list, flightsSearchContextInput, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
