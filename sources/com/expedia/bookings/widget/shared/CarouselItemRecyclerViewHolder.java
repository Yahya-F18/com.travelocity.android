package com.expedia.bookings.widget.shared;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.shared.p088vm.CarouselItemViewModel;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarouselItemRecyclerViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/widget/shared/CarouselItemRecyclerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "<init>", "(Landroid/view/View;)V", "Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "viewModel", "", "bind", "(Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CarouselItemRecyclerViewHolder extends RecyclerView.AbstractC4667e0 {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselItemRecyclerViewHolder(@NotNull View v14) {
        super(v14);
        Intrinsics.checkNotNullParameter(v14, "v");
    }

    public abstract void bind(@NotNull CarouselItemViewModel viewModel);
}
