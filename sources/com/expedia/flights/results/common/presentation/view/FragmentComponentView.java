package com.expedia.flights.results.common.presentation.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import io.ably.lib.transport.Defaults;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FragmentComponentView.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0001H\u0002J&\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0004J$\u0010\u001a\u001a\u00020\u000e*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/flights/results/common/presentation/view/FragmentComponentView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "fragmentManager", "Ljava/lang/ref/WeakReference;", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/ref/WeakReference;)V", "getFragmentManager", "()Ljava/lang/ref/WeakReference;", "addViewToContainer", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "container", "setupFragment", "containerView", "Landroidx/fragment/app/FragmentContainerView;", "tag", "", "fragmentProvider", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "addFragmentToContainer", "fragment", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FragmentComponentView extends FrameLayout {
    public static final int $stable = 8;

    @NotNull
    private final WeakReference<FragmentManager> fragmentManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentComponentView(@NotNull Context context, AttributeSet attributeSet, @NotNull WeakReference<FragmentManager> fragmentManager) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.fragmentManager = fragmentManager;
    }

    private final void addFragmentToContainer(FragmentManager fragmentManager, Fragment fragment, String str, final FragmentContainerView fragmentContainerView) {
        final Class<?> cls = fragment.getClass();
        fragmentManager.m18183q1(new FragmentManager.AbstractC3984l() { // from class: com.expedia.flights.results.common.presentation.view.FragmentComponentView.addFragmentToContainer.1
            @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
            public void onFragmentViewCreated(FragmentManager fm4, Fragment f14, View v14, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(fm4, "fm");
                Intrinsics.checkNotNullParameter(f14, "f");
                Intrinsics.checkNotNullParameter(v14, "v");
                super.onFragmentViewCreated(fm4, f14, v14, savedInstanceState);
                if (Intrinsics.m123810e(f14.getClass(), cls)) {
                    this.addViewToContainer(v14, fragmentContainerView);
                    FragmentManager fragmentManager2 = this.getFragmentManager().get();
                    if (fragmentManager2 != null) {
                        fragmentManager2.m18123O1(this);
                    }
                }
            }
        }, false);
        fragmentManager.m18184r().m18382e(fragment, str).mo18251j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addViewToContainer(View v14, FrameLayout container) {
        ViewParent parent = v14.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(v14);
        }
        container.addView(v14);
    }

    @NotNull
    public final WeakReference<FragmentManager> getFragmentManager() {
        return this.fragmentManager;
    }

    public final void setupFragment(@NotNull FragmentContainerView containerView, @NotNull String tag, @NotNull Function0<? extends Fragment> fragmentProvider) {
        View view;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(fragmentProvider, "fragmentProvider");
        FragmentManager fragmentManager = this.fragmentManager.get();
        if (fragmentManager != null) {
            if (fragmentManager.m18177o0(tag) == null) {
                addFragmentToContainer(fragmentManager, fragmentProvider.invoke(), tag, containerView);
                return;
            }
            Fragment fragmentM18177o0 = fragmentManager.m18177o0(tag);
            if (fragmentM18177o0 == null || (view = fragmentM18177o0.getView()) == null) {
                return;
            }
            addViewToContainer(view, containerView);
        }
    }
}
