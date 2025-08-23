package com.expedia.bookings.shared;

import androidx.recyclerview.widget.C4702h;
import com.expedia.bookings.shared.p088vm.CarouselItemViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarouselItemDiffUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/shared/CarouselItemDiffUtil;", "Landroidx/recyclerview/widget/h$f;", "Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "<init>", "()V", "oldItem", "newItem", "", "areItemsTheSame", "(Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;)Z", "areContentsTheSame", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarouselItemDiffUtil extends C4702h.f<CarouselItemViewModel> {
    public static final int $stable = 0;

    @NotNull
    public static final CarouselItemDiffUtil INSTANCE = new CarouselItemDiffUtil();

    private CarouselItemDiffUtil() {
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    public boolean areContentsTheSame(@NotNull CarouselItemViewModel oldItem, @NotNull CarouselItemViewModel newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        boolean zM123810e = Intrinsics.m123810e(oldItem.getCarouselDataItem(), newItem.getCarouselDataItem());
        if (zM123810e) {
            oldItem.setPosition(newItem.getPosition());
        }
        return zM123810e;
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    public boolean areItemsTheSame(@NotNull CarouselItemViewModel oldItem, @NotNull CarouselItemViewModel newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.m123810e(oldItem.getCarouselDataItem().getId(), newItem.getCarouselDataItem().getId());
    }
}
