package com.expedia.flights.sortAndFilter;

import com.expedia.bookings.androidcommon.filters.viewmodel.OptionValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.C80474k8;

/* compiled from: FlightsOptionValue.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/sortAndFilter/FLightsCardFilterOptionValue;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionValue;", "Lwr/k8;", "value", "<init>", "(Lwr/k8;)V", "component1", "()Lwr/k8;", "copy", "(Lwr/k8;)Lcom/expedia/flights/sortAndFilter/FLightsCardFilterOptionValue;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwr/k8;", "getValue", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FLightsCardFilterOptionValue implements OptionValue {
    public static final int $stable = C80474k8.f332741a;

    @NotNull
    private final C80474k8 value;

    public FLightsCardFilterOptionValue(@NotNull C80474k8 value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    public static /* synthetic */ FLightsCardFilterOptionValue copy$default(FLightsCardFilterOptionValue fLightsCardFilterOptionValue, C80474k8 c80474k8, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            fLightsCardFilterOptionValue.getClass();
            c80474k8 = null;
        }
        return fLightsCardFilterOptionValue.copy(c80474k8);
    }

    @NotNull
    public final C80474k8 component1() {
        return null;
    }

    @NotNull
    public final FLightsCardFilterOptionValue copy(@NotNull C80474k8 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new FLightsCardFilterOptionValue(value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FLightsCardFilterOptionValue)) {
            return false;
        }
        ((FLightsCardFilterOptionValue) other).getClass();
        return Intrinsics.m123810e(null, null);
    }

    @NotNull
    public final C80474k8 getValue() {
        return null;
    }

    public int hashCode() {
        throw null;
    }

    @NotNull
    public String toString() {
        return "FLightsCardFilterOptionValue(value=" + ((Object) null) + ")";
    }
}
