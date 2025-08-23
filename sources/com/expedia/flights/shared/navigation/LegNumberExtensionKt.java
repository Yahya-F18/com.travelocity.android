package com.expedia.flights.shared.navigation;

import android.os.Bundle;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegNumberExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003¨\u0006\u0004"}, m122960d2 = {FlightsConstants.LEG_NUMBER, "", "Lcom/expedia/flights/results/LegNumber;", "Landroid/os/Bundle;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LegNumberExtensionKt {
    public static final int legNumber(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        int i14 = bundle.getInt(FlightsConstants.LEG_NUMBER, -1);
        if (i14 != -1) {
            return i14;
        }
        String string = bundle.getString(FlightsConstants.LEG_NUMBER, "-1");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return Integer.parseInt(string);
    }
}
