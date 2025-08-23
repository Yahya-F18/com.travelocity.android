package com.p063eg.shareduicomponents.common.typeahead.typeaheadservice;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ¤\u0001\u0010,\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0004HÖ\u0001J\t\u00102\u001a\u00020\u000bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001f\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b!\u0010\u001e¨\u00063"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SearchDetail;", "", "adultTravelerCounts", "", "", "childTravelerCounts", "petCounts", "childrenAges", "totalTravelerCount", "roomCount", "lob", "", "startDate", "", "endDate", "eventTimestamp", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getAdultTravelerCounts", "()Ljava/util/List;", "getChildTravelerCounts", "getPetCounts", "getChildrenAges", "getTotalTravelerCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRoomCount", "getLob", "()Ljava/lang/String;", "getStartDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndDate", "getEventTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SearchDetail;", "equals", "", "other", "hashCode", "toString", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class SearchDetail {
    public static final int $stable = 8;
    private final List<Integer> adultTravelerCounts;
    private final List<Integer> childTravelerCounts;
    private final List<List<Integer>> childrenAges;
    private final Long endDate;
    private final Long eventTimestamp;
    private final String lob;
    private final List<Integer> petCounts;
    private final Integer roomCount;
    private final Long startDate;
    private final Integer totalTravelerCount;

    public SearchDetail() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ SearchDetail copy$default(SearchDetail searchDetail, List list, List list2, List list3, List list4, Integer num, Integer num2, String str, Long l14, Long l15, Long l16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = searchDetail.adultTravelerCounts;
        }
        if ((i14 & 2) != 0) {
            list2 = searchDetail.childTravelerCounts;
        }
        if ((i14 & 4) != 0) {
            list3 = searchDetail.petCounts;
        }
        if ((i14 & 8) != 0) {
            list4 = searchDetail.childrenAges;
        }
        if ((i14 & 16) != 0) {
            num = searchDetail.totalTravelerCount;
        }
        if ((i14 & 32) != 0) {
            num2 = searchDetail.roomCount;
        }
        if ((i14 & 64) != 0) {
            str = searchDetail.lob;
        }
        if ((i14 & 128) != 0) {
            l14 = searchDetail.startDate;
        }
        if ((i14 & 256) != 0) {
            l15 = searchDetail.endDate;
        }
        if ((i14 & 512) != 0) {
            l16 = searchDetail.eventTimestamp;
        }
        Long l17 = l15;
        Long l18 = l16;
        String str2 = str;
        Long l19 = l14;
        Integer num3 = num;
        Integer num4 = num2;
        return searchDetail.copy(list, list2, list3, list4, num3, num4, str2, l19, l17, l18);
    }

    public final List<Integer> component1() {
        return this.adultTravelerCounts;
    }

    /* renamed from: component10, reason: from getter */
    public final Long getEventTimestamp() {
        return this.eventTimestamp;
    }

    public final List<Integer> component2() {
        return this.childTravelerCounts;
    }

    public final List<Integer> component3() {
        return this.petCounts;
    }

    public final List<List<Integer>> component4() {
        return this.childrenAges;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getTotalTravelerCount() {
        return this.totalTravelerCount;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getRoomCount() {
        return this.roomCount;
    }

    /* renamed from: component7, reason: from getter */
    public final String getLob() {
        return this.lob;
    }

    /* renamed from: component8, reason: from getter */
    public final Long getStartDate() {
        return this.startDate;
    }

    /* renamed from: component9, reason: from getter */
    public final Long getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final SearchDetail copy(List<Integer> adultTravelerCounts, List<Integer> childTravelerCounts, List<Integer> petCounts, List<? extends List<Integer>> childrenAges, Integer totalTravelerCount, Integer roomCount, String lob, Long startDate, Long endDate, Long eventTimestamp) {
        return new SearchDetail(adultTravelerCounts, childTravelerCounts, petCounts, childrenAges, totalTravelerCount, roomCount, lob, startDate, endDate, eventTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchDetail)) {
            return false;
        }
        SearchDetail searchDetail = (SearchDetail) other;
        return Intrinsics.m123810e(this.adultTravelerCounts, searchDetail.adultTravelerCounts) && Intrinsics.m123810e(this.childTravelerCounts, searchDetail.childTravelerCounts) && Intrinsics.m123810e(this.petCounts, searchDetail.petCounts) && Intrinsics.m123810e(this.childrenAges, searchDetail.childrenAges) && Intrinsics.m123810e(this.totalTravelerCount, searchDetail.totalTravelerCount) && Intrinsics.m123810e(this.roomCount, searchDetail.roomCount) && Intrinsics.m123810e(this.lob, searchDetail.lob) && Intrinsics.m123810e(this.startDate, searchDetail.startDate) && Intrinsics.m123810e(this.endDate, searchDetail.endDate) && Intrinsics.m123810e(this.eventTimestamp, searchDetail.eventTimestamp);
    }

    public final List<Integer> getAdultTravelerCounts() {
        return this.adultTravelerCounts;
    }

    public final List<Integer> getChildTravelerCounts() {
        return this.childTravelerCounts;
    }

    public final List<List<Integer>> getChildrenAges() {
        return this.childrenAges;
    }

    public final Long getEndDate() {
        return this.endDate;
    }

    public final Long getEventTimestamp() {
        return this.eventTimestamp;
    }

    public final String getLob() {
        return this.lob;
    }

    public final List<Integer> getPetCounts() {
        return this.petCounts;
    }

    public final Integer getRoomCount() {
        return this.roomCount;
    }

    public final Long getStartDate() {
        return this.startDate;
    }

    public final Integer getTotalTravelerCount() {
        return this.totalTravelerCount;
    }

    public int hashCode() {
        List<Integer> list = this.adultTravelerCounts;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.childTravelerCounts;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.petCounts;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<List<Integer>> list4 = this.childrenAges;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num = this.totalTravelerCount;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.roomCount;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.lob;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Long l14 = this.startDate;
        int iHashCode8 = (iHashCode7 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.endDate;
        int iHashCode9 = (iHashCode8 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.eventTimestamp;
        return iHashCode9 + (l16 != null ? l16.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchDetail(adultTravelerCounts=" + this.adultTravelerCounts + ", childTravelerCounts=" + this.childTravelerCounts + ", petCounts=" + this.petCounts + ", childrenAges=" + this.childrenAges + ", totalTravelerCount=" + this.totalTravelerCount + ", roomCount=" + this.roomCount + ", lob=" + this.lob + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", eventTimestamp=" + this.eventTimestamp + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchDetail(List<Integer> list, List<Integer> list2, List<Integer> list3, List<? extends List<Integer>> list4, Integer num, Integer num2, String str, Long l14, Long l15, Long l16) {
        this.adultTravelerCounts = list;
        this.childTravelerCounts = list2;
        this.petCounts = list3;
        this.childrenAges = list4;
        this.totalTravelerCount = num;
        this.roomCount = num2;
        this.lob = str;
        this.startDate = l14;
        this.endDate = l15;
        this.eventTimestamp = l16;
    }

    public /* synthetic */ SearchDetail(List list, List list2, List list3, List list4, Integer num, Integer num2, String str, Long l14, Long l15, Long l16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : list, (i14 & 2) != 0 ? null : list2, (i14 & 4) != 0 ? null : list3, (i14 & 8) != 0 ? null : list4, (i14 & 16) != 0 ? null : num, (i14 & 32) != 0 ? null : num2, (i14 & 64) != 0 ? null : str, (i14 & 128) != 0 ? null : l14, (i14 & 256) != 0 ? null : l15, (i14 & 512) != 0 ? null : l16);
    }
}
