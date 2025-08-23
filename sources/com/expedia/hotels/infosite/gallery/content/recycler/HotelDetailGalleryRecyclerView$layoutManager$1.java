package com.expedia.hotels.infosite.gallery.content.recycler;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HotelDetailGalleryRecyclerView.kt */
@Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0015¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"com/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryRecyclerView$layoutManager$1", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "state", "", "getExtraLayoutSpace", "(Landroidx/recyclerview/widget/RecyclerView$a0;)I", "", "canScrollHorizontally", "()Z", "canA11yScroll", "Z", "getCanA11yScroll", "setCanA11yScroll", "(Z)V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelDetailGalleryRecyclerView$layoutManager$1 extends LinearLayoutManager {
    private boolean canA11yScroll;
    final /* synthetic */ HotelDetailGalleryRecyclerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailGalleryRecyclerView$layoutManager$1(Context context, HotelDetailGalleryRecyclerView hotelDetailGalleryRecyclerView) {
        super(context, 0, false);
        this.this$0 = hotelDetailGalleryRecyclerView;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean canScrollHorizontally() {
        Context context = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return AccessibilityUtil.isTalkBackEnabled(context) ? this.canA11yScroll : super.canScrollHorizontally();
    }

    public final boolean getCanA11yScroll() {
        return this.canA11yScroll;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    @Deprecated
    public int getExtraLayoutSpace(RecyclerView.C4659a0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.m22201d()) {
            return DeviceUtils.getScreenSize(this.this$0.getContext()).x;
        }
        return 0;
    }

    public final void setCanA11yScroll(boolean z14) {
        this.canA11yScroll = z14;
    }
}
