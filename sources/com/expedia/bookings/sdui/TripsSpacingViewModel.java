package com.expedia.bookings.sdui;

import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m43.InterfaceC46178c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSpacingViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsSpacingViewModel;", "Lm43/c;", "", "heightResId", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lcom/expedia/bookings/sdui/TripsSpacingViewModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getHeightResId", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsSpacingViewModel implements InterfaceC46178c {
    public static final int $stable = 0;
    private final int heightResId;

    public TripsSpacingViewModel() {
        this(0, 1, null);
    }

    public static /* synthetic */ TripsSpacingViewModel copy$default(TripsSpacingViewModel tripsSpacingViewModel, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = tripsSpacingViewModel.heightResId;
        }
        return tripsSpacingViewModel.copy(i14);
    }

    /* renamed from: component1, reason: from getter */
    public final int getHeightResId() {
        return this.heightResId;
    }

    @NotNull
    public final TripsSpacingViewModel copy(int heightResId) {
        return new TripsSpacingViewModel(heightResId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsSpacingViewModel) && this.heightResId == ((TripsSpacingViewModel) other).heightResId;
    }

    @Override // m43.InterfaceC46178c
    public int getHeightResId() {
        return this.heightResId;
    }

    public int hashCode() {
        return Integer.hashCode(this.heightResId);
    }

    @NotNull
    public String toString() {
        return "TripsSpacingViewModel(heightResId=" + this.heightResId + ")";
    }

    public TripsSpacingViewModel(int i14) {
        this.heightResId = i14;
    }

    public /* synthetic */ TripsSpacingViewModel(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? C18515R.dimen.spacing__2x : i14);
    }
}
