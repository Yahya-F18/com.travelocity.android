package com.expedia.flights.shared.accessibility;

import kotlin.Metadata;

/* compiled from: AccessibilityProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "", "lastItemFocused", "Lcom/expedia/flights/shared/accessibility/ViewType;", "getLastItemFocused", "()Lcom/expedia/flights/shared/accessibility/ViewType;", "setLastItemFocused", "(Lcom/expedia/flights/shared/accessibility/ViewType;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface AccessibilityProvider {
    ViewType getLastItemFocused();

    void setLastItemFocused(ViewType viewType);
}
