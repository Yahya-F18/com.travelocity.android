package com.expedia.hotels.infosite.gallery.content.dots;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: CarouselPagedDotsView.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001cH\u0002R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/content/dots/CarouselPagedDotsView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "viewModel", "Lcom/expedia/hotels/infosite/gallery/content/dots/CarouselPagedDotsViewModel;", "getViewModel$annotations", "()V", "getViewModel", "()Lcom/expedia/hotels/infosite/gallery/content/dots/CarouselPagedDotsViewModel;", "dotWidth", "", "getDotWidth$annotations", "getDotWidth", "()F", "setItemCount", "", "itemCount", "", "setScrollPosition", "scrollPosition", "", "setChildLayouts", "childLayouts", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarouselPagedDotsView extends LinearLayout {
    public static final int $stable = 8;
    private final float dotWidth;

    @NotNull
    private final CarouselPagedDotsViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselPagedDotsView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        CarouselPagedDotsViewModel carouselPagedDotsViewModel = new CarouselPagedDotsViewModel();
        this.viewModel = carouselPagedDotsViewModel;
        this.dotWidth = getResources().getDimension(C18515R.dimen.carousel__paged__dots__touch_target__sizing_width);
        carouselPagedDotsViewModel.getTranslationPercentObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.gallery.content.dots.CarouselPagedDotsView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Float f14) {
                CarouselPagedDotsView carouselPagedDotsView = CarouselPagedDotsView.this;
                float dotWidth = carouselPagedDotsView.getDotWidth();
                Intrinsics.m123812g(f14);
                carouselPagedDotsView.setTranslationX(dotWidth * f14.floatValue());
            }
        });
        carouselPagedDotsViewModel.getChildLayoutsObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.gallery.content.dots.CarouselPagedDotsView.2
            @Override // zs3.InterfaceC88517g
            public final void accept(List<Integer> list) {
                CarouselPagedDotsView carouselPagedDotsView = CarouselPagedDotsView.this;
                Intrinsics.m123812g(list);
                carouselPagedDotsView.setChildLayouts(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setChildLayouts(List<Integer> childLayouts) {
        removeAllViewsInLayout();
        Iterator<T> it = childLayouts.iterator();
        while (it.hasNext()) {
            addView(LayoutInflater.from(getContext()).inflate(((Number) it.next()).intValue(), (ViewGroup) this, false));
        }
    }

    public final float getDotWidth() {
        return this.dotWidth;
    }

    @NotNull
    public final CarouselPagedDotsViewModel getViewModel() {
        return this.viewModel;
    }

    public final void setItemCount(int itemCount) {
        this.viewModel.setItemCount(itemCount);
    }

    public final void setScrollPosition(double scrollPosition) {
        this.viewModel.setScrollPosition(scrollPosition);
    }

    public static /* synthetic */ void getDotWidth$annotations() {
    }

    public static /* synthetic */ void getViewModel$annotations() {
    }
}
