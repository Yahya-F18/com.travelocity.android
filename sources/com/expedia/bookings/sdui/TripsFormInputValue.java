package com.expedia.bookings.sdui;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import i33.AbstractC33585g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: TripsFormInputValue.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JF\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0010R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0012R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010\u0014¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsFormInputValue;", "", "", "value", "", "hasError", "", "Li33/g0;", "validations", "Lvt3/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Ljava/lang/String;ZLjava/util/List;Lvt3/b;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()Ljava/util/List;", "component4", "()Lvt3/b;", "copy", "(Ljava/lang/String;ZLjava/util/List;Lvt3/b;)Lcom/expedia/bookings/sdui/TripsFormInputValue;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getValue", "Z", "getHasError", "Ljava/util/List;", "getValidations", "Lvt3/b;", "getListener", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsFormInputValue {
    public static final int $stable = 8;
    private final boolean hasError;
    private final C78332b<String> listener;

    @NotNull
    private final List<AbstractC33585g0> validations;

    @NotNull
    private final String value;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsFormInputValue(@NotNull String value, boolean z14, @NotNull List<? extends AbstractC33585g0> validations, C78332b<String> c78332b) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(validations, "validations");
        this.value = value;
        this.hasError = z14;
        this.validations = validations;
        this.listener = c78332b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsFormInputValue copy$default(TripsFormInputValue tripsFormInputValue, String str, boolean z14, List list, C78332b c78332b, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsFormInputValue.value;
        }
        if ((i14 & 2) != 0) {
            z14 = tripsFormInputValue.hasError;
        }
        if ((i14 & 4) != 0) {
            list = tripsFormInputValue.validations;
        }
        if ((i14 & 8) != 0) {
            c78332b = tripsFormInputValue.listener;
        }
        return tripsFormInputValue.copy(str, z14, list, c78332b);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getHasError() {
        return this.hasError;
    }

    @NotNull
    public final List<AbstractC33585g0> component3() {
        return this.validations;
    }

    public final C78332b<String> component4() {
        return this.listener;
    }

    @NotNull
    public final TripsFormInputValue copy(@NotNull String value, boolean hasError, @NotNull List<? extends AbstractC33585g0> validations, C78332b<String> listener) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(validations, "validations");
        return new TripsFormInputValue(value, hasError, validations, listener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsFormInputValue)) {
            return false;
        }
        TripsFormInputValue tripsFormInputValue = (TripsFormInputValue) other;
        return Intrinsics.m123810e(this.value, tripsFormInputValue.value) && this.hasError == tripsFormInputValue.hasError && Intrinsics.m123810e(this.validations, tripsFormInputValue.validations) && Intrinsics.m123810e(this.listener, tripsFormInputValue.listener);
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    public final C78332b<String> getListener() {
        return this.listener;
    }

    @NotNull
    public final List<AbstractC33585g0> getValidations() {
        return this.validations;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((((this.value.hashCode() * 31) + Boolean.hashCode(this.hasError)) * 31) + this.validations.hashCode()) * 31;
        C78332b<String> c78332b = this.listener;
        return iHashCode + (c78332b == null ? 0 : c78332b.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsFormInputValue(value=" + this.value + ", hasError=" + this.hasError + ", validations=" + this.validations + ", listener=" + this.listener + ")";
    }
}
