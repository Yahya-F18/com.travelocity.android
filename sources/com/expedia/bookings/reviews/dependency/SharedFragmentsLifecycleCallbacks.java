package com.expedia.bookings.reviews.dependency;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment;
import com.expedia.hotels.reviews.dagger.HotelReviewsComponent;
import com.expedia.p125lx.infosite.reviews.dagger.LXReviewsComponent;
import com.expedia.packages.hotels.reviews.dagger.PackagesReviewsComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedFragmentsLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/reviews/dependency/SharedFragmentsLifecycleCallbacks;", "Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/hotels/reviews/dagger/HotelReviewsComponent;", "hotelReviewsComponent", "Lcom/expedia/packages/hotels/reviews/dagger/PackagesReviewsComponent;", "packagesReviewsComponent", "Lcom/expedia/lx/infosite/reviews/dagger/LXReviewsComponent;", "lxReviewsComponent", "<init>", "(Lcom/expedia/hotels/reviews/dagger/HotelReviewsComponent;Lcom/expedia/packages/hotels/reviews/dagger/PackagesReviewsComponent;Lcom/expedia/lx/infosite/reviews/dagger/LXReviewsComponent;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "fragment", "Landroid/content/Context;", "context", "", "onFragmentPreAttached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V", "Lcom/expedia/hotels/reviews/dagger/HotelReviewsComponent;", "Lcom/expedia/packages/hotels/reviews/dagger/PackagesReviewsComponent;", "Lcom/expedia/lx/infosite/reviews/dagger/LXReviewsComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class SharedFragmentsLifecycleCallbacks extends FragmentManager.AbstractC3984l {
    public static final int $stable = 8;
    private final HotelReviewsComponent hotelReviewsComponent;
    private final LXReviewsComponent lxReviewsComponent;
    private final PackagesReviewsComponent packagesReviewsComponent;

    public SharedFragmentsLifecycleCallbacks() {
        this(null, null, null, 7, null);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPreAttached(@NotNull FragmentManager fm4, @NotNull Fragment fragment, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        super.onFragmentPreAttached(fm4, fragment, context);
        if (fragment instanceof SortAndFilterFragment) {
            HotelReviewsComponent hotelReviewsComponent = this.hotelReviewsComponent;
            if (hotelReviewsComponent != null) {
                hotelReviewsComponent.inject((SortAndFilterFragment) fragment);
                return;
            }
            PackagesReviewsComponent packagesReviewsComponent = this.packagesReviewsComponent;
            if (packagesReviewsComponent != null) {
                packagesReviewsComponent.inject((SortAndFilterFragment) fragment);
                return;
            }
            LXReviewsComponent lXReviewsComponent = this.lxReviewsComponent;
            if (lXReviewsComponent != null) {
                lXReviewsComponent.inject((SortAndFilterFragment) fragment);
            }
        }
    }

    public /* synthetic */ SharedFragmentsLifecycleCallbacks(HotelReviewsComponent hotelReviewsComponent, PackagesReviewsComponent packagesReviewsComponent, LXReviewsComponent lXReviewsComponent, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : hotelReviewsComponent, (i14 & 2) != 0 ? null : packagesReviewsComponent, (i14 & 4) != 0 ? null : lXReviewsComponent);
    }

    public SharedFragmentsLifecycleCallbacks(HotelReviewsComponent hotelReviewsComponent, PackagesReviewsComponent packagesReviewsComponent, LXReviewsComponent lXReviewsComponent) {
        this.hotelReviewsComponent = hotelReviewsComponent;
        this.packagesReviewsComponent = packagesReviewsComponent;
        this.lxReviewsComponent = lXReviewsComponent;
    }
}
