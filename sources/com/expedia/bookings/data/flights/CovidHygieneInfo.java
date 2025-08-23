package com.expedia.bookings.data.flights;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CovidHygiene.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/CovidHygieneInfo;", "", "covidHygiene", "", "Lcom/expedia/bookings/data/flights/CovidHygiene;", "disclaimerMessage", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getCovidHygiene", "()Ljava/util/List;", "getDisclaimerMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CovidHygieneInfo {

    @NotNull
    private final List<CovidHygiene> covidHygiene;

    @NotNull
    private final String disclaimerMessage;

    public CovidHygieneInfo(@NotNull List<CovidHygiene> covidHygiene, @NotNull String disclaimerMessage) {
        Intrinsics.checkNotNullParameter(covidHygiene, "covidHygiene");
        Intrinsics.checkNotNullParameter(disclaimerMessage, "disclaimerMessage");
        this.covidHygiene = covidHygiene;
        this.disclaimerMessage = disclaimerMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CovidHygieneInfo copy$default(CovidHygieneInfo covidHygieneInfo, List list, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = covidHygieneInfo.covidHygiene;
        }
        if ((i14 & 2) != 0) {
            str = covidHygieneInfo.disclaimerMessage;
        }
        return covidHygieneInfo.copy(list, str);
    }

    @NotNull
    public final List<CovidHygiene> component1() {
        return this.covidHygiene;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDisclaimerMessage() {
        return this.disclaimerMessage;
    }

    @NotNull
    public final CovidHygieneInfo copy(@NotNull List<CovidHygiene> covidHygiene, @NotNull String disclaimerMessage) {
        Intrinsics.checkNotNullParameter(covidHygiene, "covidHygiene");
        Intrinsics.checkNotNullParameter(disclaimerMessage, "disclaimerMessage");
        return new CovidHygieneInfo(covidHygiene, disclaimerMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CovidHygieneInfo)) {
            return false;
        }
        CovidHygieneInfo covidHygieneInfo = (CovidHygieneInfo) other;
        return Intrinsics.m123810e(this.covidHygiene, covidHygieneInfo.covidHygiene) && Intrinsics.m123810e(this.disclaimerMessage, covidHygieneInfo.disclaimerMessage);
    }

    @NotNull
    public final List<CovidHygiene> getCovidHygiene() {
        return this.covidHygiene;
    }

    @NotNull
    public final String getDisclaimerMessage() {
        return this.disclaimerMessage;
    }

    public int hashCode() {
        return (this.covidHygiene.hashCode() * 31) + this.disclaimerMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "CovidHygieneInfo(covidHygiene=" + this.covidHygiene + ", disclaimerMessage=" + this.disclaimerMessage + ")";
    }
}
