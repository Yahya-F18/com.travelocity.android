package com.expedia.bookings.mia;

import androidx.recyclerview.widget.C4702h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingDataItemDiffCallback.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/mia/MerchandisingDataItemDiffCallback;", "Landroidx/recyclerview/widget/h$f;", "Lcom/expedia/bookings/mia/MerchandisingDataItem;", "<init>", "()V", "oldItem", "newItem", "", "areItemsTheSame", "(Lcom/expedia/bookings/mia/MerchandisingDataItem;Lcom/expedia/bookings/mia/MerchandisingDataItem;)Z", "areContentsTheSame", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingDataItemDiffCallback extends C4702h.f<MerchandisingDataItem> {
    public static final int $stable = 0;

    @NotNull
    public static final MerchandisingDataItemDiffCallback INSTANCE = new MerchandisingDataItemDiffCallback();

    private MerchandisingDataItemDiffCallback() {
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    public boolean areContentsTheSame(@NotNull MerchandisingDataItem oldItem, @NotNull MerchandisingDataItem newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.getKey() == newItem.getKey();
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    public boolean areItemsTheSame(@NotNull MerchandisingDataItem oldItem, @NotNull MerchandisingDataItem newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.getKey() == newItem.getKey();
    }
}
