package ri1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivitySelectionClickActionFragment;

/* compiled from: LXReviewsDataModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lri1/g;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "selected", "Lwk/y7;", "clickAction", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lwk/y7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Boolean;", "Lwk/y7;", "()Lwk/y7;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ri1.g, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ReviewSortTabItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean selected;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivitySelectionClickActionFragment clickAction;

    public ReviewSortTabItem(@NotNull String label, Boolean bool, ActivitySelectionClickActionFragment activitySelectionClickActionFragment) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.selected = bool;
        this.clickAction = activitySelectionClickActionFragment;
    }

    /* renamed from: a, reason: from getter */
    public final ActivitySelectionClickActionFragment getClickAction() {
        return this.clickAction;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: c, reason: from getter */
    public final Boolean getSelected() {
        return this.selected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewSortTabItem)) {
            return false;
        }
        ReviewSortTabItem reviewSortTabItem = (ReviewSortTabItem) other;
        return Intrinsics.m123810e(this.label, reviewSortTabItem.label) && Intrinsics.m123810e(this.selected, reviewSortTabItem.selected) && Intrinsics.m123810e(this.clickAction, reviewSortTabItem.clickAction);
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        Boolean bool = this.selected;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        ActivitySelectionClickActionFragment activitySelectionClickActionFragment = this.clickAction;
        return iHashCode2 + (activitySelectionClickActionFragment != null ? activitySelectionClickActionFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReviewSortTabItem(label=" + this.label + ", selected=" + this.selected + ", clickAction=" + this.clickAction + ")";
    }
}
