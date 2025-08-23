package com.expedia.bookings.utils;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewMeasureProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/ViewMeasureProvider;", "Lcom/expedia/bookings/utils/ViewMeasureSource;", "<init>", "()V", "getMeasuredHeight", "", "view", "Landroid/view/View;", "widthMeasureSpec", "heightMeasureSpec", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ViewMeasureProvider implements ViewMeasureSource {
    @Override // com.expedia.bookings.utils.ViewMeasureSource
    public int getMeasuredHeight(@NotNull View view, int widthMeasureSpec, int heightMeasureSpec) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.measure(widthMeasureSpec, heightMeasureSpec);
        return view.getMeasuredHeight();
    }
}
