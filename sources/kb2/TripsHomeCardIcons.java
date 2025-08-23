package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;

/* compiled from: TripsHomeCardVM.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lkb2/u0;", "", "", "Lqr1/d;", "iconList", "", "iconLabel", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.u0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsHomeCardIcons {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<C62959d> iconList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String iconLabel;

    public TripsHomeCardIcons(@NotNull List<C62959d> iconList, @NotNull String iconLabel) {
        Intrinsics.checkNotNullParameter(iconList, "iconList");
        Intrinsics.checkNotNullParameter(iconLabel, "iconLabel");
        this.iconList = iconList;
        this.iconLabel = iconLabel;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getIconLabel() {
        return this.iconLabel;
    }

    @NotNull
    /* renamed from: b */
    public final List<C62959d> m116871b() {
        return this.iconList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsHomeCardIcons)) {
            return false;
        }
        TripsHomeCardIcons tripsHomeCardIcons = (TripsHomeCardIcons) other;
        return Intrinsics.m123810e(this.iconList, tripsHomeCardIcons.iconList) && Intrinsics.m123810e(this.iconLabel, tripsHomeCardIcons.iconLabel);
    }

    public int hashCode() {
        return (this.iconList.hashCode() * 31) + this.iconLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsHomeCardIcons(iconList=" + this.iconList + ", iconLabel=" + this.iconLabel + ")";
    }
}
