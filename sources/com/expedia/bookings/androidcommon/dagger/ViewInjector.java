package com.expedia.bookings.androidcommon.dagger;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewInjector.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dagger/ViewInjector;", "", "Landroid/view/View;", "view", "", "injectView", "(Landroid/view/View;)V", "Landroidx/recyclerview/widget/RecyclerView$e0;", "holder", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ViewInjector {
    void injectView(@NotNull View view);

    void injectView(@NotNull RecyclerView.AbstractC4667e0 holder);
}
