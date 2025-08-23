package com.expedia.p125lx.searchresults;

import androidx.recyclerview.widget.C4702h;
import com.expedia.p125lx.searchresults.LXAdapterItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LxAdapterItemDiffCallback.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/lx/searchresults/LxAdapterItemDiffCallback;", "Landroidx/recyclerview/widget/h$f;", "Lcom/expedia/lx/searchresults/LXAdapterItem;", "<init>", "()V", "oldItem", "newItem", "", "areItemsTheSame", "(Lcom/expedia/lx/searchresults/LXAdapterItem;Lcom/expedia/lx/searchresults/LXAdapterItem;)Z", "areContentsTheSame", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LxAdapterItemDiffCallback extends C4702h.f<LXAdapterItem> {
    public static final int $stable = 0;

    @NotNull
    public static final LxAdapterItemDiffCallback INSTANCE = new LxAdapterItemDiffCallback();

    private LxAdapterItemDiffCallback() {
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    public boolean areContentsTheSame(@NotNull LXAdapterItem oldItem, @NotNull LXAdapterItem newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.m123810e(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    public boolean areItemsTheSame(@NotNull LXAdapterItem oldItem, @NotNull LXAdapterItem newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return ((oldItem instanceof LXAdapterItem.Header) && (newItem instanceof LXAdapterItem.Header)) || Intrinsics.m123810e(oldItem, newItem);
    }
}
