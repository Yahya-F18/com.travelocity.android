package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nd3.EGDSToolBarNavigationItem;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsToolbarVM.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lkb2/g2;", "", "", "title", "Lnd3/u;", "navButton", "", "Lkb2/f2;", "actions", "primaryActions", "<init>", "(Ljava/lang/String;Lnd3/u;Ljava/util/List;Lkb2/f2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lnd3/u;", "()Lnd3/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Lkb2/f2;", "()Lkb2/f2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.g2, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsToolbarVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSToolBarNavigationItem navButton;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TripsToolbarActionItem> actions;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TripsToolbarActionItem primaryActions;

    public TripsToolbarVM(@NotNull String title, @NotNull EGDSToolBarNavigationItem navButton, @NotNull List<TripsToolbarActionItem> actions, TripsToolbarActionItem tripsToolbarActionItem) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(navButton, "navButton");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.title = title;
        this.navButton = navButton;
        this.actions = actions;
        this.primaryActions = tripsToolbarActionItem;
    }

    @NotNull
    /* renamed from: a */
    public final List<TripsToolbarActionItem> m116658a() {
        return this.actions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSToolBarNavigationItem getNavButton() {
        return this.navButton;
    }

    /* renamed from: c, reason: from getter */
    public final TripsToolbarActionItem getPrimaryActions() {
        return this.primaryActions;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsToolbarVM)) {
            return false;
        }
        TripsToolbarVM tripsToolbarVM = (TripsToolbarVM) other;
        return Intrinsics.m123810e(this.title, tripsToolbarVM.title) && Intrinsics.m123810e(this.navButton, tripsToolbarVM.navButton) && Intrinsics.m123810e(this.actions, tripsToolbarVM.actions) && Intrinsics.m123810e(this.primaryActions, tripsToolbarVM.primaryActions);
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.navButton.hashCode()) * 31) + this.actions.hashCode()) * 31;
        TripsToolbarActionItem tripsToolbarActionItem = this.primaryActions;
        return iHashCode + (tripsToolbarActionItem == null ? 0 : tripsToolbarActionItem.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsToolbarVM(title=" + this.title + ", navButton=" + this.navButton + ", actions=" + this.actions + ", primaryActions=" + this.primaryActions + ")";
    }

    public /* synthetic */ TripsToolbarVM(String str, EGDSToolBarNavigationItem eGDSToolBarNavigationItem, List list, TripsToolbarActionItem tripsToolbarActionItem, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, eGDSToolBarNavigationItem, list, (i14 & 8) != 0 ? null : tripsToolbarActionItem);
    }
}
