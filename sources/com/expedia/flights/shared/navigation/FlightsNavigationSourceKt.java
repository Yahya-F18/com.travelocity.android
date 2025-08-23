package com.expedia.flights.shared.navigation;

import android.os.Bundle;
import kotlin.C33747p;
import kotlin.C33752u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsNavigationSource.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Li7/p;", "", "actionId", "Landroid/os/Bundle;", "args", "", "safeNavigate", "(Li7/p;ILandroid/os/Bundle;)V", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsNavigationSourceKt {
    public static final void safeNavigate(@NotNull C33747p c33747p, int i14, Bundle bundle) {
        Intrinsics.checkNotNullParameter(c33747p, "<this>");
        C33752u c33752uM100252C = c33747p.m100252C();
        if (c33752uM100252C == null || c33752uM100252C.m100392q(i14) == null) {
            return;
        }
        c33747p.m100268P(i14, bundle);
    }

    public static /* synthetic */ void safeNavigate$default(C33747p c33747p, int i14, Bundle bundle, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            bundle = null;
        }
        safeNavigate(c33747p, i14, bundle);
    }
}
