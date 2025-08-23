package com.expedia.profile.personalinfo;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NativeAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/DisplayAnchoredViewsAction;", "Lcom/expedia/profile/personalinfo/NativeAction;", "views", "", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "<init>", "(Ljava/util/List;)V", "getViews", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DisplayAnchoredViewsAction implements NativeAction {
    public static final int $stable = 8;

    @NotNull
    private final List<SDUIElement> views;

    /* JADX WARN: Multi-variable type inference failed */
    public DisplayAnchoredViewsAction(@NotNull List<? extends SDUIElement> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        this.views = views;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisplayAnchoredViewsAction copy$default(DisplayAnchoredViewsAction displayAnchoredViewsAction, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = displayAnchoredViewsAction.views;
        }
        return displayAnchoredViewsAction.copy(list);
    }

    @NotNull
    public final List<SDUIElement> component1() {
        return this.views;
    }

    @NotNull
    public final DisplayAnchoredViewsAction copy(@NotNull List<? extends SDUIElement> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        return new DisplayAnchoredViewsAction(views);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DisplayAnchoredViewsAction) && Intrinsics.m123810e(this.views, ((DisplayAnchoredViewsAction) other).views);
    }

    @NotNull
    public final List<SDUIElement> getViews() {
        return this.views;
    }

    public int hashCode() {
        return this.views.hashCode();
    }

    @NotNull
    public String toString() {
        return "DisplayAnchoredViewsAction(views=" + this.views + ")";
    }
}
