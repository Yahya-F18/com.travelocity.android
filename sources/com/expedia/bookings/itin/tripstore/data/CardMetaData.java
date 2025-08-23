package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookings.data.p075lx.LxCategoryType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: CardMetaData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CardMetaData;", "", "uniqueId", "", "categoryType", "Lcom/expedia/bookings/data/lx/LxCategoryType;", "regionName", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/lx/LxCategoryType;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "getUniqueId", "()Ljava/lang/String;", "getCategoryType", "()Lcom/expedia/bookings/data/lx/LxCategoryType;", "getRegionName", "getStartDate", "()Lorg/joda/time/LocalDate;", "getEndDate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CardMetaData {
    private final LxCategoryType categoryType;
    private final LocalDate endDate;
    private final String regionName;
    private final LocalDate startDate;
    private final String uniqueId;

    public CardMetaData() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CardMetaData copy$default(CardMetaData cardMetaData, String str, LxCategoryType lxCategoryType, String str2, LocalDate localDate, LocalDate localDate2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = cardMetaData.uniqueId;
        }
        if ((i14 & 2) != 0) {
            lxCategoryType = cardMetaData.categoryType;
        }
        if ((i14 & 4) != 0) {
            str2 = cardMetaData.regionName;
        }
        if ((i14 & 8) != 0) {
            localDate = cardMetaData.startDate;
        }
        if ((i14 & 16) != 0) {
            localDate2 = cardMetaData.endDate;
        }
        LocalDate localDate3 = localDate2;
        String str3 = str2;
        return cardMetaData.copy(str, lxCategoryType, str3, localDate, localDate3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    /* renamed from: component2, reason: from getter */
    public final LxCategoryType getCategoryType() {
        return this.categoryType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRegionName() {
        return this.regionName;
    }

    /* renamed from: component4, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    /* renamed from: component5, reason: from getter */
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final CardMetaData copy(String uniqueId, LxCategoryType categoryType, String regionName, LocalDate startDate, LocalDate endDate) {
        return new CardMetaData(uniqueId, categoryType, regionName, startDate, endDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardMetaData)) {
            return false;
        }
        CardMetaData cardMetaData = (CardMetaData) other;
        return Intrinsics.m123810e(this.uniqueId, cardMetaData.uniqueId) && this.categoryType == cardMetaData.categoryType && Intrinsics.m123810e(this.regionName, cardMetaData.regionName) && Intrinsics.m123810e(this.startDate, cardMetaData.startDate) && Intrinsics.m123810e(this.endDate, cardMetaData.endDate);
    }

    public final LxCategoryType getCategoryType() {
        return this.categoryType;
    }

    public final LocalDate getEndDate() {
        return this.endDate;
    }

    public final String getRegionName() {
        return this.regionName;
    }

    public final LocalDate getStartDate() {
        return this.startDate;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        String str = this.uniqueId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LxCategoryType lxCategoryType = this.categoryType;
        int iHashCode2 = (iHashCode + (lxCategoryType == null ? 0 : lxCategoryType.hashCode())) * 31;
        String str2 = this.regionName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDate localDate = this.startDate;
        int iHashCode4 = (iHashCode3 + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalDate localDate2 = this.endDate;
        return iHashCode4 + (localDate2 != null ? localDate2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CardMetaData(uniqueId=" + this.uniqueId + ", categoryType=" + this.categoryType + ", regionName=" + this.regionName + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }

    public CardMetaData(String str, LxCategoryType lxCategoryType, String str2, LocalDate localDate, LocalDate localDate2) {
        this.uniqueId = str;
        this.categoryType = lxCategoryType;
        this.regionName = str2;
        this.startDate = localDate;
        this.endDate = localDate2;
    }

    public /* synthetic */ CardMetaData(String str, LxCategoryType lxCategoryType, String str2, LocalDate localDate, LocalDate localDate2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : lxCategoryType, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : localDate, (i14 & 16) != 0 ? null : localDate2);
    }
}
