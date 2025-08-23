package com.expedia.bookings.hotel.dagger;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.dagger.HotelComponent;
import com.expedia.hotels.dagger.HotelViewInjector;
import com.expedia.hotels.error.HotelErrorPresenter;
import com.expedia.hotels.searchresults.HotelPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelViewInjectorImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/hotel/dagger/HotelViewInjectorImpl;", "Lcom/expedia/hotels/dagger/HotelViewInjector;", "Lcom/expedia/bookings/dagger/HotelComponent;", "hotelComponent", "<init>", "(Lcom/expedia/bookings/dagger/HotelComponent;)V", "Landroid/view/View;", "view", "", "injectView", "(Landroid/view/View;)V", "Landroidx/recyclerview/widget/RecyclerView$e0;", "holder", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "Lcom/expedia/bookings/dagger/HotelComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelViewInjectorImpl implements HotelViewInjector {
    public static final int $stable = 8;

    @NotNull
    private final HotelComponent hotelComponent;

    public HotelViewInjectorImpl(@NotNull HotelComponent hotelComponent) {
        Intrinsics.checkNotNullParameter(hotelComponent, "hotelComponent");
        this.hotelComponent = hotelComponent;
    }

    @Override // com.expedia.bookings.androidcommon.dagger.ViewInjector
    public void injectView(@NotNull RecyclerView.AbstractC4667e0 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.expedia.bookings.androidcommon.dagger.ViewInjector
    public void injectView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof HotelPresenter) {
            this.hotelComponent.inject((HotelPresenter) view);
        } else if (view instanceof HotelErrorPresenter) {
            this.hotelComponent.inject((HotelErrorPresenter) view);
        }
    }
}
