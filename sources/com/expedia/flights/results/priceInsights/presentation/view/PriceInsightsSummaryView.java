package com.expedia.flights.results.priceInsights.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import com.expedia.flights.C14424R;
import com.expedia.flights.results.common.presentation.view.FragmentComponentView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightsSummaryView.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/flights/results/priceInsights/presentation/view/PriceInsightsSummaryView;", "Lcom/expedia/flights/results/common/presentation/view/FragmentComponentView;", "context", "Landroid/content/Context;", "fragmentManager", "Ljava/lang/ref/WeakReference;", "Landroidx/fragment/app/FragmentManager;", "attr", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Ljava/lang/ref/WeakReference;Landroid/util/AttributeSet;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceInsightsSummaryView extends FragmentComponentView {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceInsightsSummaryView(@NotNull Context context, @NotNull WeakReference<FragmentManager> fragmentManager, AttributeSet attributeSet) {
        super(context, attributeSet, fragmentManager);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        View viewFindViewById = View.inflate(context, C14424R.layout.price_insights_summary_view, this).findViewById(C14424R.id.price_insights_fragment);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setupFragment((FragmentContainerView) viewFindViewById, PriceInsightsSummaryFragment.TAG, new Function0() { // from class: com.expedia.flights.results.priceInsights.presentation.view.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PriceInsightsSummaryView._init_$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment _init_$lambda$0() {
        return new PriceInsightsSummaryFragment();
    }
}
