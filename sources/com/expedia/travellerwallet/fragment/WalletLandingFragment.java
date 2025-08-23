package com.expedia.travellerwallet.fragment;

import androidx.compose.material.C2711a4;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WalletLandingFragment.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/travellerwallet/fragment/WalletLandingFragment;", "Lcom/expedia/travellerwallet/fragment/SharedUIFragment;", "<init>", "()V", "", "View", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "traveller-wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class WalletLandingFragment extends Hilt_WalletLandingFragment {
    public static final int $stable = 8;
    public BexApiContextInputProvider contextInputProvider;

    @Override // com.expedia.travellerwallet.fragment.SharedUIFragment
    public void View(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(280001478);
        if (C3049b.m12463J()) {
            C3049b.m12472S(280001478, i14, -1, "com.expedia.travellerwallet.fragment.WalletLandingFragment.View (WalletLandingFragment.kt:15)");
        }
        C2711a4.m10603b("Wallet Landing Fragment", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a, 6, 0, 131070);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final BexApiContextInputProvider getContextInputProvider() {
        BexApiContextInputProvider bexApiContextInputProvider = this.contextInputProvider;
        if (bexApiContextInputProvider != null) {
            return bexApiContextInputProvider;
        }
        Intrinsics.m123828w("contextInputProvider");
        return null;
    }

    public final void setContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.contextInputProvider = bexApiContextInputProvider;
    }
}
