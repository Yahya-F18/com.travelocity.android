package com.expedia.bookings.tripplanning;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningDecoration.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningDecoration;", "Landroidx/recyclerview/widget/RecyclerView$o;", "Landroid/content/res/Resources;", "resources", "<init>", "(Landroid/content/res/Resources;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/RecyclerView$a0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V", "", "spacing3", "I", "spacing4", "spacing6", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningDecoration extends RecyclerView.AbstractC4677o {
    public static final int $stable = 0;
    private final int spacing3;
    private final int spacing4;
    private final int spacing6;

    /* compiled from: TripPlanningDecoration.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripPlanningFoldersDataKeys.values().length];
            try {
                iArr[TripPlanningFoldersDataKeys.SECTION_HEADER_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.SECTION_SUBHEADER_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.CAROUSEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.DIRECT_WORD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TripPlanningDecoration(@NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.spacing3 = resources.getDimensionPixelSize(C18515R.dimen.spacing__3x);
        this.spacing4 = resources.getDimensionPixelSize(C18515R.dimen.spacing__4x);
        this.spacing6 = resources.getDimensionPixelSize(C18515R.dimen.spacing__6x);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.C4659a0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.AbstractC4670h adapter = parent.getAdapter();
        int itemViewType = (childAdapterPosition < 0 || adapter == null) ? -1 : adapter.getItemViewType(childAdapterPosition);
        if (itemViewType <= 0) {
            outRect.set(0, 0, 0, 0);
            return;
        }
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeysFromKey = TripPlanningFoldersDataKeys.INSTANCE.fromKey(itemViewType);
        Intrinsics.m123812g(adapter);
        int itemCount = adapter.getItemCount();
        int i14 = WhenMappings.$EnumSwitchMapping$0[tripPlanningFoldersDataKeysFromKey.ordinal()];
        int i15 = (i14 == 1 || i14 == 2 || i14 == 3) ? this.spacing6 : i14 != 4 ? this.spacing3 : this.spacing4;
        int i16 = tripPlanningFoldersDataKeysFromKey == TripPlanningFoldersDataKeys.CAROUSEL ? 0 : this.spacing3;
        outRect.set(i16, i15, i16, childAdapterPosition == itemCount - 1 ? this.spacing3 : 0);
    }
}
