package com.expedia.bookings.androidcommon.extensions;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecyclerViewExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0006"}, m122960d2 = {"onScrollPositionChanged", "", "Landroidx/recyclerview/widget/RecyclerView;", "continuation", "Lkotlin/Function1;", "", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RecyclerViewExtensionsKt {
    public static final void onScrollPositionChanged(@NotNull RecyclerView recyclerView, @NotNull final Function1<? super Double, Unit> continuation) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        recyclerView.addOnScrollListener(new RecyclerView.AbstractC4683u() { // from class: com.expedia.bookings.androidcommon.extensions.RecyclerViewExtensionsKt.onScrollPositionChanged.1
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
            public void onScrolled(RecyclerView recyclerView2, int dx4, int dy3) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                continuation.invoke(Double.valueOf(recyclerView2.computeHorizontalScrollOffset() / recyclerView2.getWidth()));
            }
        });
    }
}
