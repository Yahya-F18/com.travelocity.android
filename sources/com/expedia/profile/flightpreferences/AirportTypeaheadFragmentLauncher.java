package com.expedia.profile.flightpreferences;

import android.R;
import android.os.Bundle;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragment;
import com.expedia.bookings.androidcommon.utils.BundleProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AirportTypeaheadFragmentLauncher.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/flightpreferences/AirportTypeaheadFragmentLauncher;", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "bundleProvider", "Lcom/expedia/bookings/androidcommon/utils/BundleProvider;", "<init>", "(Landroidx/fragment/app/FragmentManager;Lcom/expedia/bookings/androidcommon/utils/BundleProvider;)V", "launch", "", "hint", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class AirportTypeaheadFragmentLauncher {
    public static final int $stable = 8;

    @NotNull
    private final BundleProvider bundleProvider;

    @NotNull
    private final FragmentManager fragmentManager;

    public AirportTypeaheadFragmentLauncher(@NotNull FragmentManager fragmentManager, @NotNull BundleProvider bundleProvider) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(bundleProvider, "bundleProvider");
        this.fragmentManager = fragmentManager;
        this.bundleProvider = bundleProvider;
    }

    public final void launch(String hint) {
        TypeAheadFragment typeAheadFragment = new TypeAheadFragment();
        if (this.fragmentManager.m18143Y0() || this.fragmentManager.m18128Q0()) {
            return;
        }
        Bundle bundleProvide = this.bundleProvider.provide();
        bundleProvide.putString(TypeAheadFragment.HINT, hint);
        typeAheadFragment.setArguments(bundleProvide);
        AbstractC4020m0 abstractC4020m0M18184r = this.fragmentManager.m18184r();
        Intrinsics.checkNotNullExpressionValue(abstractC4020m0M18184r, "beginTransaction()");
        abstractC4020m0M18184r.m18379b(R.id.content, typeAheadFragment);
        abstractC4020m0M18184r.mo18250i();
    }
}
