package it2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import s30.TripsCoachmark;

/* compiled from: CoachmarkSignals.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u0017\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, m122960d2 = {"Lit2/h;", "", "", "pageName", "Lit2/g;", "positionInWindowCoordinates", "Lit2/f;", "positionInRootCoordinates", "Ll2/r;", "itemSize", "Ls30/w4;", "tripsCoachMark", "<init>", "(Ljava/lang/String;Lit2/g;Lit2/f;JLs30/w4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lit2/g;", "d", "()Lit2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lit2/f;", "()Lit2/f;", "J", "()J", "e", "Ls30/w4;", "()Ls30/w4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: it2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ShowCoachMarkData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PositionInWindowCoordinates positionInWindowCoordinates;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final PositionInRootCoordinates positionInRootCoordinates;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long itemSize;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsCoachmark tripsCoachMark;

    public /* synthetic */ ShowCoachMarkData(String str, PositionInWindowCoordinates positionInWindowCoordinates, PositionInRootCoordinates positionInRootCoordinates, long j14, TripsCoachmark tripsCoachmark, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, positionInWindowCoordinates, positionInRootCoordinates, j14, tripsCoachmark);
    }

    /* renamed from: a, reason: from getter */
    public final long getItemSize() {
        return this.itemSize;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PositionInRootCoordinates getPositionInRootCoordinates() {
        return this.positionInRootCoordinates;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PositionInWindowCoordinates getPositionInWindowCoordinates() {
        return this.positionInWindowCoordinates;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TripsCoachmark getTripsCoachMark() {
        return this.tripsCoachMark;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowCoachMarkData)) {
            return false;
        }
        ShowCoachMarkData showCoachMarkData = (ShowCoachMarkData) other;
        return Intrinsics.m123810e(this.pageName, showCoachMarkData.pageName) && Intrinsics.m123810e(this.positionInWindowCoordinates, showCoachMarkData.positionInWindowCoordinates) && Intrinsics.m123810e(this.positionInRootCoordinates, showCoachMarkData.positionInRootCoordinates) && C42769r.m134844e(this.itemSize, showCoachMarkData.itemSize) && Intrinsics.m123810e(this.tripsCoachMark, showCoachMarkData.tripsCoachMark);
    }

    public int hashCode() {
        return (((((((this.pageName.hashCode() * 31) + this.positionInWindowCoordinates.hashCode()) * 31) + this.positionInRootCoordinates.hashCode()) * 31) + C42769r.m134847h(this.itemSize)) * 31) + this.tripsCoachMark.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShowCoachMarkData(pageName=" + this.pageName + ", positionInWindowCoordinates=" + this.positionInWindowCoordinates + ", positionInRootCoordinates=" + this.positionInRootCoordinates + ", itemSize=" + C42769r.m134848i(this.itemSize) + ", tripsCoachMark=" + this.tripsCoachMark + ")";
    }

    public ShowCoachMarkData(String pageName, PositionInWindowCoordinates positionInWindowCoordinates, PositionInRootCoordinates positionInRootCoordinates, long j14, TripsCoachmark tripsCoachMark) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(positionInWindowCoordinates, "positionInWindowCoordinates");
        Intrinsics.checkNotNullParameter(positionInRootCoordinates, "positionInRootCoordinates");
        Intrinsics.checkNotNullParameter(tripsCoachMark, "tripsCoachMark");
        this.pageName = pageName;
        this.positionInWindowCoordinates = positionInWindowCoordinates;
        this.positionInRootCoordinates = positionInRootCoordinates;
        this.itemSize = j14;
        this.tripsCoachMark = tripsCoachMark;
    }
}
