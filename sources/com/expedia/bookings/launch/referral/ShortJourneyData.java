package com.expedia.bookings.launch.referral;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShortJourneyViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/ShortJourneyData;", "", "type", "Lcom/expedia/bookings/launch/referral/ShortJourneyContentType;", "amount", "", "<init>", "(Lcom/expedia/bookings/launch/referral/ShortJourneyContentType;Ljava/lang/String;)V", "getType", "()Lcom/expedia/bookings/launch/referral/ShortJourneyContentType;", "getAmount", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ShortJourneyData {
    public static final int $stable = 0;
    private final String amount;

    @NotNull
    private final ShortJourneyContentType type;

    public ShortJourneyData(@NotNull ShortJourneyContentType type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.amount = str;
    }

    public static /* synthetic */ ShortJourneyData copy$default(ShortJourneyData shortJourneyData, ShortJourneyContentType shortJourneyContentType, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            shortJourneyContentType = shortJourneyData.type;
        }
        if ((i14 & 2) != 0) {
            str = shortJourneyData.amount;
        }
        return shortJourneyData.copy(shortJourneyContentType, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ShortJourneyContentType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final ShortJourneyData copy(@NotNull ShortJourneyContentType type, String amount) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ShortJourneyData(type, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShortJourneyData)) {
            return false;
        }
        ShortJourneyData shortJourneyData = (ShortJourneyData) other;
        return this.type == shortJourneyData.type && Intrinsics.m123810e(this.amount, shortJourneyData.amount);
    }

    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final ShortJourneyContentType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.amount;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ShortJourneyData(type=" + this.type + ", amount=" + this.amount + ")";
    }

    public /* synthetic */ ShortJourneyData(ShortJourneyContentType shortJourneyContentType, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(shortJourneyContentType, (i14 & 2) != 0 ? null : str);
    }
}
