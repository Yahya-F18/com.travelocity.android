package com.expedia.flights.results.trackPricesWidget;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrackPricesPointOfSale.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/results/trackPricesWidget/TrackPricesPointOfSale;", "", "tpid", "", "eapid", "siteid", CarSearchUrlQueryParams.PARAM_LANGID, "<init>", "(IIII)V", "getTpid", "()I", "getEapid", "getSiteid", "getLangid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TrackPricesPointOfSale {
    public static final int $stable = 0;
    private final int eapid;
    private final int langid;
    private final int siteid;
    private final int tpid;

    public TrackPricesPointOfSale(int i14, int i15, int i16, int i17) {
        this.tpid = i14;
        this.eapid = i15;
        this.siteid = i16;
        this.langid = i17;
    }

    public static /* synthetic */ TrackPricesPointOfSale copy$default(TrackPricesPointOfSale trackPricesPointOfSale, int i14, int i15, int i16, int i17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i14 = trackPricesPointOfSale.tpid;
        }
        if ((i18 & 2) != 0) {
            i15 = trackPricesPointOfSale.eapid;
        }
        if ((i18 & 4) != 0) {
            i16 = trackPricesPointOfSale.siteid;
        }
        if ((i18 & 8) != 0) {
            i17 = trackPricesPointOfSale.langid;
        }
        return trackPricesPointOfSale.copy(i14, i15, i16, i17);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTpid() {
        return this.tpid;
    }

    /* renamed from: component2, reason: from getter */
    public final int getEapid() {
        return this.eapid;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSiteid() {
        return this.siteid;
    }

    /* renamed from: component4, reason: from getter */
    public final int getLangid() {
        return this.langid;
    }

    @NotNull
    public final TrackPricesPointOfSale copy(int tpid, int eapid, int siteid, int langid) {
        return new TrackPricesPointOfSale(tpid, eapid, siteid, langid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackPricesPointOfSale)) {
            return false;
        }
        TrackPricesPointOfSale trackPricesPointOfSale = (TrackPricesPointOfSale) other;
        return this.tpid == trackPricesPointOfSale.tpid && this.eapid == trackPricesPointOfSale.eapid && this.siteid == trackPricesPointOfSale.siteid && this.langid == trackPricesPointOfSale.langid;
    }

    public final int getEapid() {
        return this.eapid;
    }

    public final int getLangid() {
        return this.langid;
    }

    public final int getSiteid() {
        return this.siteid;
    }

    public final int getTpid() {
        return this.tpid;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.tpid) * 31) + Integer.hashCode(this.eapid)) * 31) + Integer.hashCode(this.siteid)) * 31) + Integer.hashCode(this.langid);
    }

    @NotNull
    public String toString() {
        return "TrackPricesPointOfSale(tpid=" + this.tpid + ", eapid=" + this.eapid + ", siteid=" + this.siteid + ", langid=" + this.langid + ")";
    }
}
