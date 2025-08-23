package com.expedia.bookings.data.sdui.search;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUISearchInputs.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/PropertySearchFormFixedInputs;", "Lcom/expedia/bookings/data/sdui/search/SDUISearchInputs;", "shoppingSearchCriteria", "Lcom/expedia/bookings/data/sdui/search/SDUIShoppingSearchCriteria;", "<init>", "(Lcom/expedia/bookings/data/sdui/search/SDUIShoppingSearchCriteria;)V", "getShoppingSearchCriteria", "()Lcom/expedia/bookings/data/sdui/search/SDUIShoppingSearchCriteria;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertySearchFormFixedInputs extends SDUISearchInputs {
    private final SDUIShoppingSearchCriteria shoppingSearchCriteria;

    public PropertySearchFormFixedInputs(SDUIShoppingSearchCriteria sDUIShoppingSearchCriteria) {
        super(null);
        this.shoppingSearchCriteria = sDUIShoppingSearchCriteria;
    }

    public static /* synthetic */ PropertySearchFormFixedInputs copy$default(PropertySearchFormFixedInputs propertySearchFormFixedInputs, SDUIShoppingSearchCriteria sDUIShoppingSearchCriteria, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIShoppingSearchCriteria = propertySearchFormFixedInputs.shoppingSearchCriteria;
        }
        return propertySearchFormFixedInputs.copy(sDUIShoppingSearchCriteria);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUIShoppingSearchCriteria getShoppingSearchCriteria() {
        return this.shoppingSearchCriteria;
    }

    @NotNull
    public final PropertySearchFormFixedInputs copy(SDUIShoppingSearchCriteria shoppingSearchCriteria) {
        return new PropertySearchFormFixedInputs(shoppingSearchCriteria);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PropertySearchFormFixedInputs) && Intrinsics.m123810e(this.shoppingSearchCriteria, ((PropertySearchFormFixedInputs) other).shoppingSearchCriteria);
    }

    @Override // com.expedia.bookings.data.sdui.search.SDUISearchInputs
    public SDUIShoppingSearchCriteria getShoppingSearchCriteria() {
        return this.shoppingSearchCriteria;
    }

    public int hashCode() {
        SDUIShoppingSearchCriteria sDUIShoppingSearchCriteria = this.shoppingSearchCriteria;
        if (sDUIShoppingSearchCriteria == null) {
            return 0;
        }
        return sDUIShoppingSearchCriteria.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertySearchFormFixedInputs(shoppingSearchCriteria=" + this.shoppingSearchCriteria + ")";
    }
}
