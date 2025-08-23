package com.expedia.flights.results.priceInsights.presentation.viewmodel;

import kotlin.Metadata;
import ol2.C57925l;

/* compiled from: PriceInsightsToggleViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsToggleViewModelImpl;", "Lol2/l;", "<init>", "()V", "", "isUserLoggedIn", "", "setLoginState", "(Z)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceInsightsToggleViewModelImpl extends C57925l {
    public static final int $stable = 0;

    public final void setLoginState(boolean isUserLoggedIn) {
        getAutoSubscribeStateFlow().setValue(Boolean.valueOf(isUserLoggedIn));
    }
}
