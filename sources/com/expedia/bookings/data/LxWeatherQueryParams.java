package com.expedia.bookings.data;

import com.expedia.bookings.apollographql.type.DateInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivitySelectedValueInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LxWeatherQueryParams.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/data/LxWeatherQueryParams;", "", "Lcom/expedia/bookings/apollographql/type/DateInput;", "date", "", "destination", "", "Lmd0/u4;", "selections", "<init>", "(Lcom/expedia/bookings/apollographql/type/DateInput;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Lcom/expedia/bookings/apollographql/type/DateInput;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "copy", "(Lcom/expedia/bookings/apollographql/type/DateInput;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/bookings/data/LxWeatherQueryParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/DateInput;", "getDate", "Ljava/lang/String;", "getDestination", "Ljava/util/List;", "getSelections", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LxWeatherQueryParams {

    @NotNull
    private final DateInput date;

    @NotNull
    private final String destination;

    @NotNull
    private final List<ActivitySelectedValueInput> selections;

    public LxWeatherQueryParams(@NotNull DateInput date, @NotNull String destination, @NotNull List<ActivitySelectedValueInput> selections) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(selections, "selections");
        this.date = date;
        this.destination = destination;
        this.selections = selections;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LxWeatherQueryParams copy$default(LxWeatherQueryParams lxWeatherQueryParams, DateInput dateInput, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateInput = lxWeatherQueryParams.date;
        }
        if ((i14 & 2) != 0) {
            str = lxWeatherQueryParams.destination;
        }
        if ((i14 & 4) != 0) {
            list = lxWeatherQueryParams.selections;
        }
        return lxWeatherQueryParams.copy(dateInput, str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DateInput getDate() {
        return this.date;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    public final List<ActivitySelectedValueInput> component3() {
        return this.selections;
    }

    @NotNull
    public final LxWeatherQueryParams copy(@NotNull DateInput date, @NotNull String destination, @NotNull List<ActivitySelectedValueInput> selections) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(selections, "selections");
        return new LxWeatherQueryParams(date, destination, selections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LxWeatherQueryParams)) {
            return false;
        }
        LxWeatherQueryParams lxWeatherQueryParams = (LxWeatherQueryParams) other;
        return Intrinsics.m123810e(this.date, lxWeatherQueryParams.date) && Intrinsics.m123810e(this.destination, lxWeatherQueryParams.destination) && Intrinsics.m123810e(this.selections, lxWeatherQueryParams.selections);
    }

    @NotNull
    public final DateInput getDate() {
        return this.date;
    }

    @NotNull
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    public final List<ActivitySelectedValueInput> getSelections() {
        return this.selections;
    }

    public int hashCode() {
        return (((this.date.hashCode() * 31) + this.destination.hashCode()) * 31) + this.selections.hashCode();
    }

    @NotNull
    public String toString() {
        return "LxWeatherQueryParams(date=" + this.date + ", destination=" + this.destination + ", selections=" + this.selections + ")";
    }
}
