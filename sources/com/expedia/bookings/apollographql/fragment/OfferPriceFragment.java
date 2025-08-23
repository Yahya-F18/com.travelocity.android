package com.expedia.bookings.apollographql.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfferPriceFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/OfferPriceFragment;", "Lma/m0;", "", "value", "qualifierText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/OfferPriceFragment;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getValue", "getQualifierText", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class OfferPriceFragment implements InterfaceC46486m0 {

    @NotNull
    private final String qualifierText;

    @NotNull
    private final String value;

    public OfferPriceFragment(@NotNull String value, @NotNull String qualifierText) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(qualifierText, "qualifierText");
        this.value = value;
        this.qualifierText = qualifierText;
    }

    public static /* synthetic */ OfferPriceFragment copy$default(OfferPriceFragment offerPriceFragment, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = offerPriceFragment.value;
        }
        if ((i14 & 2) != 0) {
            str2 = offerPriceFragment.qualifierText;
        }
        return offerPriceFragment.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getQualifierText() {
        return this.qualifierText;
    }

    @NotNull
    public final OfferPriceFragment copy(@NotNull String value, @NotNull String qualifierText) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(qualifierText, "qualifierText");
        return new OfferPriceFragment(value, qualifierText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferPriceFragment)) {
            return false;
        }
        OfferPriceFragment offerPriceFragment = (OfferPriceFragment) other;
        return Intrinsics.m123810e(this.value, offerPriceFragment.value) && Intrinsics.m123810e(this.qualifierText, offerPriceFragment.qualifierText);
    }

    @NotNull
    public final String getQualifierText() {
        return this.qualifierText;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.value.hashCode() * 31) + this.qualifierText.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfferPriceFragment(value=" + this.value + ", qualifierText=" + this.qualifierText + ")";
    }
}
