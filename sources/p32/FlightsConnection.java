package p32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsConnection.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lp32/m;", "", "", "Lp32/k;", "detailList", "Lp32/p;", "travelerAssistance", "Lp32/w;", "badge", "<init>", "(Ljava/util/List;Ljava/util/List;Lp32/w;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lp32/w;", "()Lp32/w;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.m, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsConnection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DetailList> detailList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsLinkAndLabel> travelerAssistance;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final JourneyDetailsBadge badge;

    public FlightsConnection(@NotNull List<DetailList> detailList, @NotNull List<FlightsLinkAndLabel> travelerAssistance, JourneyDetailsBadge c59449w) {
        Intrinsics.checkNotNullParameter(detailList, "detailList");
        Intrinsics.checkNotNullParameter(travelerAssistance, "travelerAssistance");
        this.detailList = detailList;
        this.travelerAssistance = travelerAssistance;
        this.badge = c59449w;
    }

    /* renamed from: a, reason: from getter */
    public final JourneyDetailsBadge getBadge() {
        return this.badge;
    }

    @NotNull
    /* renamed from: b */
    public final List<DetailList> m185914b() {
        return this.detailList;
    }

    @NotNull
    /* renamed from: c */
    public final List<FlightsLinkAndLabel> m185915c() {
        return this.travelerAssistance;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsConnection)) {
            return false;
        }
        FlightsConnection flightsConnection = (FlightsConnection) other;
        return Intrinsics.m123810e(this.detailList, flightsConnection.detailList) && Intrinsics.m123810e(this.travelerAssistance, flightsConnection.travelerAssistance) && Intrinsics.m123810e(this.badge, flightsConnection.badge);
    }

    public int hashCode() {
        int iHashCode = ((this.detailList.hashCode() * 31) + this.travelerAssistance.hashCode()) * 31;
        JourneyDetailsBadge c59449w = this.badge;
        return iHashCode + (c59449w == null ? 0 : c59449w.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightsConnection(detailList=" + this.detailList + ", travelerAssistance=" + this.travelerAssistance + ", badge=" + this.badge + ")";
    }
}
