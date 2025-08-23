package com.expedia.shopping.flights.fragments;

import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavHost.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/shopping/flights/fragments/NavHost;", "Lcom/expedia/shopping/flights/fragments/INavHostFragment;", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "Li7/p;", "findNavController", "(Landroidx/fragment/app/Fragment;)Li7/p;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NavHost implements INavHostFragment {
    public static final int $stable = 0;

    @Override // com.expedia.shopping.flights.fragments.INavHostFragment
    @NotNull
    public C33747p findNavController(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return NavHostFragment.INSTANCE.m22033c(fragment);
    }
}
