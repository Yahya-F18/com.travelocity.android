package com.expedia.flights.flightsInfoSite.presentation;

import com.expediagroup.egds.tokens.C18515R;
import h52.FareCardPaddingConfig;
import kotlin.Metadata;

/* compiled from: FlightsInfoSiteUIExtension.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "isPaddingOptimisationDnfEnabled", "Lh52/d;", "getFareCardPaddingConfig", "(Z)Lh52/d;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsInfoSiteUIExtensionKt {
    public static final FareCardPaddingConfig getFareCardPaddingConfig(boolean z14) {
        if (!z14) {
            return null;
        }
        int i14 = C18515R.dimen.spacing__2x;
        return new FareCardPaddingConfig(i14, C18515R.dimen.spacing__4x, i14);
    }
}
