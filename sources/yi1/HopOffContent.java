package yi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityItineraryCardHopOnHopOffContentFragment;

/* compiled from: LXStaticDetailsDataModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\u001f\u0010'¨\u0006("}, m122960d2 = {"Lyi1/h;", "", "Lwk/q2$a;", "expando", "Lwk/q2$b;", "features", "Lwk/q2$d;", "schedule", "", "Lyi1/r;", "stops", "Lwk/q2$c;", "pointsOfInterest", "<init>", "(Lwk/q2$a;Lwk/q2$b;Lwk/q2$d;Ljava/util/List;Lwk/q2$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwk/q2$a;", "()Lwk/q2$a;", "b", "Lwk/q2$b;", "()Lwk/q2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/q2$d;", "d", "()Lwk/q2$d;", "Ljava/util/List;", "e", "()Ljava/util/List;", "Lwk/q2$c;", "()Lwk/q2$c;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi1.h, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class HopOffContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ActivityItineraryCardHopOnHopOffContentFragment.Expando expando;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityItineraryCardHopOnHopOffContentFragment.Features features;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityItineraryCardHopOnHopOffContentFragment.Schedule schedule;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<StopLocation> stops;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ActivityItineraryCardHopOnHopOffContentFragment.PointsOfInterest pointsOfInterest;

    public HopOffContent(ActivityItineraryCardHopOnHopOffContentFragment.Expando aVar, ActivityItineraryCardHopOnHopOffContentFragment.Features bVar, ActivityItineraryCardHopOnHopOffContentFragment.Schedule dVar, List<StopLocation> list, ActivityItineraryCardHopOnHopOffContentFragment.PointsOfInterest cVar) {
        this.expando = aVar;
        this.features = bVar;
        this.schedule = dVar;
        this.stops = list;
        this.pointsOfInterest = cVar;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityItineraryCardHopOnHopOffContentFragment.Expando getExpando() {
        return this.expando;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityItineraryCardHopOnHopOffContentFragment.Features getFeatures() {
        return this.features;
    }

    /* renamed from: c, reason: from getter */
    public final ActivityItineraryCardHopOnHopOffContentFragment.PointsOfInterest getPointsOfInterest() {
        return this.pointsOfInterest;
    }

    /* renamed from: d, reason: from getter */
    public final ActivityItineraryCardHopOnHopOffContentFragment.Schedule getSchedule() {
        return this.schedule;
    }

    /* renamed from: e */
    public final List<StopLocation> m268670e() {
        return this.stops;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HopOffContent)) {
            return false;
        }
        HopOffContent hopOffContent = (HopOffContent) other;
        return Intrinsics.m123810e(this.expando, hopOffContent.expando) && Intrinsics.m123810e(this.features, hopOffContent.features) && Intrinsics.m123810e(this.schedule, hopOffContent.schedule) && Intrinsics.m123810e(this.stops, hopOffContent.stops) && Intrinsics.m123810e(this.pointsOfInterest, hopOffContent.pointsOfInterest);
    }

    public int hashCode() {
        ActivityItineraryCardHopOnHopOffContentFragment.Expando aVar = this.expando;
        int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        ActivityItineraryCardHopOnHopOffContentFragment.Features bVar = this.features;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        ActivityItineraryCardHopOnHopOffContentFragment.Schedule dVar = this.schedule;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        List<StopLocation> list = this.stops;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        ActivityItineraryCardHopOnHopOffContentFragment.PointsOfInterest cVar = this.pointsOfInterest;
        return iHashCode4 + (cVar != null ? cVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HopOffContent(expando=" + this.expando + ", features=" + this.features + ", schedule=" + this.schedule + ", stops=" + this.stops + ", pointsOfInterest=" + this.pointsOfInterest + ")";
    }
}
