package com.expedia.hotels.infosite.gallery.content.recycler;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: HotelDetailGalleryRecyclerView.kt */
@Metadata(m122959d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004*\u0001\u001c\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\b0\b0\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "velocityX", "", "snapTo", "(I)V", "velocityY", "", "fling", "(II)Z", "getPosition", "()I", "collapsed", "updateAccessibility", "(Z)V", "Lvt3/b;", "kotlin.jvm.PlatformType", "galleryScrolledSubject", "Lvt3/b;", "getGalleryScrolledSubject", "()Lvt3/b;", "com/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryRecyclerView$layoutManager$1", "layoutManager", "Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryRecyclerView$layoutManager$1;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelDetailGalleryRecyclerView extends RecyclerView {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Integer> galleryScrolledSubject;

    @NotNull
    private final HotelDetailGalleryRecyclerView$layoutManager$1 layoutManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailGalleryRecyclerView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C78332b<Integer> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.galleryScrolledSubject = c78332bM246056c;
        HotelDetailGalleryRecyclerView$layoutManager$1 hotelDetailGalleryRecyclerView$layoutManager$1 = new HotelDetailGalleryRecyclerView$layoutManager$1(context, this);
        this.layoutManager = hotelDetailGalleryRecyclerView$layoutManager$1;
        setLayoutManager(hotelDetailGalleryRecyclerView$layoutManager$1);
    }

    private final void snapTo(int velocityX) {
        int iFindLastVisibleItemPosition;
        View viewFindViewByPosition;
        int leftDecorationWidth;
        if (velocityX < 0) {
            iFindLastVisibleItemPosition = this.layoutManager.findFirstVisibleItemPosition();
            viewFindViewByPosition = this.layoutManager.findViewByPosition(iFindLastVisibleItemPosition);
            if (viewFindViewByPosition == null) {
                return;
            }
            viewFindViewByPosition.sendAccessibilityEvent(8);
            leftDecorationWidth = this.layoutManager.getRightDecorationWidth(viewFindViewByPosition);
        } else {
            iFindLastVisibleItemPosition = this.layoutManager.findLastVisibleItemPosition();
            viewFindViewByPosition = this.layoutManager.findViewByPosition(iFindLastVisibleItemPosition);
            if (viewFindViewByPosition == null) {
                return;
            }
            viewFindViewByPosition.sendAccessibilityEvent(8);
            leftDecorationWidth = this.layoutManager.getLeftDecorationWidth(viewFindViewByPosition);
        }
        this.galleryScrolledSubject.onNext(Integer.valueOf(iFindLastVisibleItemPosition));
        smoothScrollBy(viewFindViewByPosition.getLeft() - (leftDecorationWidth * 4), 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int velocityX, int velocityY) {
        super.fling(velocityX, velocityY);
        if (Math.abs(velocityX) < ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity()) {
            return false;
        }
        snapTo(velocityX);
        return true;
    }

    @NotNull
    public final C78332b<Integer> getGalleryScrolledSubject() {
        return this.galleryScrolledSubject;
    }

    public final int getPosition() {
        return this.layoutManager.findFirstVisibleItemPosition();
    }

    public final void updateAccessibility(boolean collapsed) {
        this.layoutManager.setCanA11yScroll(!collapsed);
        int iFindFirstVisibleItemPosition = this.layoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.layoutManager.findLastVisibleItemPosition();
        RecyclerView.AbstractC4667e0 abstractC4667e0FindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
        HotelDetailGalleryViewHolder hotelDetailGalleryViewHolder = abstractC4667e0FindViewHolderForAdapterPosition instanceof HotelDetailGalleryViewHolder ? (HotelDetailGalleryViewHolder) abstractC4667e0FindViewHolderForAdapterPosition : null;
        if (hotelDetailGalleryViewHolder != null) {
            hotelDetailGalleryViewHolder.updateContDesc(collapsed);
        }
        if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
            RecyclerView.AbstractC4667e0 abstractC4667e0FindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
            HotelDetailGalleryViewHolder hotelDetailGalleryViewHolder2 = abstractC4667e0FindViewHolderForAdapterPosition2 instanceof HotelDetailGalleryViewHolder ? (HotelDetailGalleryViewHolder) abstractC4667e0FindViewHolderForAdapterPosition2 : null;
            if (hotelDetailGalleryViewHolder2 != null) {
                hotelDetailGalleryViewHolder2.updateContDesc(collapsed);
            }
        }
    }
}
