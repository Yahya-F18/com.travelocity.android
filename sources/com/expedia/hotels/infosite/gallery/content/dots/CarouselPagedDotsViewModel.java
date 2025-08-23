package com.expedia.hotels.infosite.gallery.content.dots;

import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: CarouselPagedDotsViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\bR%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR1\u0010 \u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u001a*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001f0\u001f0\u00188\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010'\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/content/dots/CarouselPagedDotsViewModel;", "", "<init>", "()V", "", "selectedItem", "", "setSelectedItem", "(I)V", "updateMidpointUiForScroll", "updateStartOrEndUiForScroll", "resetLayout", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "getLayoutForIndex", "(I)I", "distanceFromActiveDot", "getLayoutForMidpoint", "getLayoutForStartOrEnd", "", "scrollAmount", "setScrollPosition", "(D)V", "itemCount", "setItemCount", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "translationPercentObservable", "Lvt3/b;", "getTranslationPercentObservable", "()Lvt3/b;", "", "childLayoutsObservable", "getChildLayoutsObservable", "startScrollPage", "I", "scrollPercent", "D", "middleOfPage", "endOfPageThreshold", "midPointTransitionLayout", "Ljava/util/List;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarouselPagedDotsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<List<Integer>> childLayoutsObservable;
    private final double endOfPageThreshold;
    private int itemCount;

    @NotNull
    private final List<Integer> midPointTransitionLayout;
    private final double middleOfPage;
    private double scrollPercent;
    private int selectedItem;
    private int startScrollPage;

    @NotNull
    private final C78332b<Float> translationPercentObservable;

    public CarouselPagedDotsViewModel() {
        C78332b<Float> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.translationPercentObservable = c78332bM246056c;
        C78332b<List<Integer>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.childLayoutsObservable = c78332bM246056c2;
        this.middleOfPage = 0.5d;
        this.endOfPageThreshold = 0.9d;
        this.midPointTransitionLayout = C41063f.m123530q(Integer.valueOf(C15181R.layout.carousel_paged_dots_more_indicator_dot), Integer.valueOf(C15181R.layout.carousel_paged_dots_default_dot), Integer.valueOf(C15181R.layout.carousel_paged_dots_default_dot), Integer.valueOf(C15181R.layout.carousel_paged_dots_active_dot), Integer.valueOf(C15181R.layout.carousel_paged_dots_more_indicator_dot));
    }

    private final int getLayoutForIndex(int index) {
        int iAbs = Math.abs(this.selectedItem - index);
        int i14 = this.selectedItem;
        return (i14 == 0 || i14 == this.itemCount + (-1)) ? getLayoutForStartOrEnd(iAbs) : getLayoutForMidpoint(iAbs);
    }

    private final int getLayoutForMidpoint(int distanceFromActiveDot) {
        if (distanceFromActiveDot == 0) {
            return C15181R.layout.carousel_paged_dots_active_dot;
        }
        if (distanceFromActiveDot == 1) {
            return C15181R.layout.carousel_paged_dots_default_dot;
        }
        if (distanceFromActiveDot != 2) {
            return -1;
        }
        return C15181R.layout.carousel_paged_dots_more_indicator_dot;
    }

    private final int getLayoutForStartOrEnd(int distanceFromActiveDot) {
        if (distanceFromActiveDot == 0) {
            return C15181R.layout.carousel_paged_dots_active_dot;
        }
        if (distanceFromActiveDot == 1 || distanceFromActiveDot == 2) {
            return C15181R.layout.carousel_paged_dots_default_dot;
        }
        if (distanceFromActiveDot != 3) {
            return -1;
        }
        return C15181R.layout.carousel_paged_dots_more_indicator_dot;
    }

    private final void resetLayout() {
        ArrayList arrayList = new ArrayList();
        int iMax = Math.max(0, this.selectedItem - 3);
        int iMin = Math.min(this.itemCount - 1, this.selectedItem + 3);
        if (iMax <= iMin) {
            while (true) {
                int layoutForIndex = getLayoutForIndex(iMax);
                if (layoutForIndex != -1) {
                    arrayList.add(Integer.valueOf(layoutForIndex));
                }
                if (iMax == iMin) {
                    break;
                } else {
                    iMax++;
                }
            }
        }
        this.childLayoutsObservable.onNext(arrayList);
    }

    private final void setSelectedItem(int selectedItem) {
        this.selectedItem = selectedItem;
        resetLayout();
    }

    private final void updateMidpointUiForScroll() {
        double d14 = this.scrollPercent;
        if (d14 > this.endOfPageThreshold) {
            setSelectedItem(this.startScrollPage);
            this.translationPercentObservable.onNext(Float.valueOf(0.0f));
        } else {
            if (d14 > this.middleOfPage) {
                this.childLayoutsObservable.onNext(this.midPointTransitionLayout);
            } else {
                setSelectedItem(this.startScrollPage);
            }
            this.translationPercentObservable.onNext(Float.valueOf((-1) * ((float) this.scrollPercent)));
        }
    }

    private final void updateStartOrEndUiForScroll() {
        if (this.scrollPercent > this.middleOfPage) {
            setSelectedItem(this.startScrollPage + 1);
        } else {
            setSelectedItem(this.startScrollPage);
        }
    }

    @NotNull
    public final C78332b<List<Integer>> getChildLayoutsObservable() {
        return this.childLayoutsObservable;
    }

    @NotNull
    public final C78332b<Float> getTranslationPercentObservable() {
        return this.translationPercentObservable;
    }

    public final void setItemCount(int itemCount) {
        this.itemCount = itemCount;
        resetLayout();
    }

    public final void setScrollPosition(double scrollAmount) {
        int iFloor = (int) Math.floor(scrollAmount);
        this.startScrollPage = iFloor;
        this.scrollPercent = scrollAmount - iFloor;
        if (iFloor <= 1 || iFloor >= this.itemCount - 3) {
            updateStartOrEndUiForScroll();
        } else {
            updateMidpointUiForScroll();
        }
    }
}
