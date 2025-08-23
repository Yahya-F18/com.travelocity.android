package com.expedia.bookings.sdui;

import a53.InterfaceC0275d;
import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z43.InterfaceC86841c;

/* compiled from: TripsEnrichedTextViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsEnrichedTextViewModel;", "La53/d;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Lz43/c;", "tripsText", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "component1", "()Ljava/lang/CharSequence;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/CharSequence;Ljava/util/List;)Lcom/expedia/bookings/sdui/TripsEnrichedTextViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/CharSequence;", "getAccessibility", "Ljava/util/List;", "getTripsText", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsEnrichedTextViewModel implements InterfaceC0275d {
    public static final int $stable = 8;
    private final CharSequence accessibility;
    private final List<InterfaceC86841c> tripsText;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsEnrichedTextViewModel(CharSequence charSequence, List<? extends InterfaceC86841c> list) {
        this.accessibility = charSequence;
        this.tripsText = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsEnrichedTextViewModel copy$default(TripsEnrichedTextViewModel tripsEnrichedTextViewModel, CharSequence charSequence, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = tripsEnrichedTextViewModel.accessibility;
        }
        if ((i14 & 2) != 0) {
            list = tripsEnrichedTextViewModel.tripsText;
        }
        return tripsEnrichedTextViewModel.copy(charSequence, list);
    }

    /* renamed from: component1, reason: from getter */
    public final CharSequence getAccessibility() {
        return this.accessibility;
    }

    public final List<InterfaceC86841c> component2() {
        return this.tripsText;
    }

    @NotNull
    public final TripsEnrichedTextViewModel copy(CharSequence accessibility, List<? extends InterfaceC86841c> tripsText) {
        return new TripsEnrichedTextViewModel(accessibility, tripsText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsEnrichedTextViewModel)) {
            return false;
        }
        TripsEnrichedTextViewModel tripsEnrichedTextViewModel = (TripsEnrichedTextViewModel) other;
        return Intrinsics.m123810e(this.accessibility, tripsEnrichedTextViewModel.accessibility) && Intrinsics.m123810e(this.tripsText, tripsEnrichedTextViewModel.tripsText);
    }

    @Override // a53.InterfaceC0275d
    public CharSequence getAccessibility() {
        return this.accessibility;
    }

    @Override // a53.InterfaceC0275d
    public List<InterfaceC86841c> getTripsText() {
        return this.tripsText;
    }

    public int hashCode() {
        CharSequence charSequence = this.accessibility;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        List<InterfaceC86841c> list = this.tripsText;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.accessibility;
        return "TripsEnrichedTextViewModel(accessibility=" + ((Object) charSequence) + ", tripsText=" + this.tripsText + ")";
    }
}
