package com.expedia.flights.results.flexSearch.presentation.view;

import android.content.Context;
import android.os.Bundle;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsFlexSearchComponentView.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/presentation/view/FlightsFlexSearchComponentView;", "Lcom/expedia/flights/results/common/presentation/view/FragmentComponentView;", "context", "Landroid/content/Context;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "fragmentArgs", "Landroid/os/Bundle;", "attr", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Landroid/os/Bundle;Landroid/util/AttributeSet;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsFlexSearchComponentView extends FragmentComponentView {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsFlexSearchComponentView(@NotNull Context context, @NotNull FragmentManager fragmentManager, final Bundle bundle, AttributeSet attributeSet) {
        super(context, attributeSet, new WeakReference(fragmentManager));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        View viewFindViewById = View.inflate(context, C14424R.layout.flights_component_holder_view, this).findViewById(C14424R.id.flights_component_fragment_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setupFragment((FragmentContainerView) viewFindViewById, FlightsFlexSearchFragment.TAG, new Function0() { // from class: com.expedia.flights.results.flexSearch.presentation.view.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsFlexSearchComponentView._init_$lambda$1(bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment _init_$lambda$1(Bundle bundle) {
        FlightsFlexSearchFragment flightsFlexSearchFragment = new FlightsFlexSearchFragment();
        flightsFlexSearchFragment.setArguments(bundle);
        return flightsFlexSearchFragment;
    }
}
