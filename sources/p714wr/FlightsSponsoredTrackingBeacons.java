package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSponsoredTrackingBeacons.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"Lwr/vd;", "Lma/m0;", "", "", "renderBeacons", "clickBeacons", "viewBeacons", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.vd, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSponsoredTrackingBeacons implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<String> renderBeacons;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> clickBeacons;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> viewBeacons;

    public FlightsSponsoredTrackingBeacons(List<String> list, List<String> list2, List<String> list3) {
        this.renderBeacons = list;
        this.clickBeacons = list2;
        this.viewBeacons = list3;
    }

    /* renamed from: a */
    public final List<String> m255352a() {
        return this.clickBeacons;
    }

    /* renamed from: b */
    public final List<String> m255353b() {
        return this.renderBeacons;
    }

    /* renamed from: c */
    public final List<String> m255354c() {
        return this.viewBeacons;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSponsoredTrackingBeacons)) {
            return false;
        }
        FlightsSponsoredTrackingBeacons flightsSponsoredTrackingBeacons = (FlightsSponsoredTrackingBeacons) other;
        return Intrinsics.m123810e(this.renderBeacons, flightsSponsoredTrackingBeacons.renderBeacons) && Intrinsics.m123810e(this.clickBeacons, flightsSponsoredTrackingBeacons.clickBeacons) && Intrinsics.m123810e(this.viewBeacons, flightsSponsoredTrackingBeacons.viewBeacons);
    }

    public int hashCode() {
        List<String> list = this.renderBeacons;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.clickBeacons;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.viewBeacons;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsSponsoredTrackingBeacons(renderBeacons=" + this.renderBeacons + ", clickBeacons=" + this.clickBeacons + ", viewBeacons=" + this.viewBeacons + ")";
    }
}
