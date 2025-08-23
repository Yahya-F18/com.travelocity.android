package com.expedia.flights.sortAndFilter;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneySearchCriteria;

/* compiled from: BYOTCallParams.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ:\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/flights/sortAndFilter/BYOTCallParams;", "", "", "searchJCID", "stepIndicatorJCID", "", "Llq/aa$d;", "previousFlightSelection", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/flights/sortAndFilter/BYOTCallParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSearchJCID", "getStepIndicatorJCID", "Ljava/util/List;", "getPreviousFlightSelection", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BYOTCallParams {
    public static final int $stable = 8;
    private final List<FlightsJourneySearchCriteria.PreviousFlightSelection> previousFlightSelection;
    private final String searchJCID;
    private final String stepIndicatorJCID;

    public BYOTCallParams(String str, String str2, List<FlightsJourneySearchCriteria.PreviousFlightSelection> list) {
        this.searchJCID = str;
        this.stepIndicatorJCID = str2;
        this.previousFlightSelection = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BYOTCallParams copy$default(BYOTCallParams bYOTCallParams, String str, String str2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = bYOTCallParams.searchJCID;
        }
        if ((i14 & 2) != 0) {
            str2 = bYOTCallParams.stepIndicatorJCID;
        }
        if ((i14 & 4) != 0) {
            list = bYOTCallParams.previousFlightSelection;
        }
        return bYOTCallParams.copy(str, str2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSearchJCID() {
        return this.searchJCID;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStepIndicatorJCID() {
        return this.stepIndicatorJCID;
    }

    public final List<FlightsJourneySearchCriteria.PreviousFlightSelection> component3() {
        return this.previousFlightSelection;
    }

    @NotNull
    public final BYOTCallParams copy(String searchJCID, String stepIndicatorJCID, List<FlightsJourneySearchCriteria.PreviousFlightSelection> previousFlightSelection) {
        return new BYOTCallParams(searchJCID, stepIndicatorJCID, previousFlightSelection);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BYOTCallParams)) {
            return false;
        }
        BYOTCallParams bYOTCallParams = (BYOTCallParams) other;
        return Intrinsics.m123810e(this.searchJCID, bYOTCallParams.searchJCID) && Intrinsics.m123810e(this.stepIndicatorJCID, bYOTCallParams.stepIndicatorJCID) && Intrinsics.m123810e(this.previousFlightSelection, bYOTCallParams.previousFlightSelection);
    }

    public final List<FlightsJourneySearchCriteria.PreviousFlightSelection> getPreviousFlightSelection() {
        return this.previousFlightSelection;
    }

    public final String getSearchJCID() {
        return this.searchJCID;
    }

    public final String getStepIndicatorJCID() {
        return this.stepIndicatorJCID;
    }

    public int hashCode() {
        String str = this.searchJCID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stepIndicatorJCID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<FlightsJourneySearchCriteria.PreviousFlightSelection> list = this.previousFlightSelection;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BYOTCallParams(searchJCID=" + this.searchJCID + ", stepIndicatorJCID=" + this.stepIndicatorJCID + ", previousFlightSelection=" + this.previousFlightSelection + ")";
    }
}
