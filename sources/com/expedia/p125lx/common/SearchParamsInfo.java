package com.expedia.p125lx.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.data.p075lx.SearchType;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: SearchParamsInfo.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010%J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003J\u0080\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00107J\u0006\u00108\u001a\u000209J\u0013\u0010:\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u000209HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\u0016\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u000209R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010#R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b'\u0010%R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006D"}, m122960d2 = {"Lcom/expedia/lx/common/SearchParamsInfo;", "Landroid/os/Parcelable;", "gaiaId", "", "location", "activityStartDate", "Lorg/joda/time/LocalDate;", "activityEndDate", "hasDefaultData", "", "searchType", "Lcom/expedia/bookings/data/lx/SearchType;", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, C20311h.a.f69492b, "", C20311h.a.f69493c, "filtersSelections", "", "Lcom/expedia/lx/common/LXFilterSelection;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;ZLcom/expedia/bookings/data/lx/SearchType;ZLjava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "getGaiaId", "()Ljava/lang/String;", "getLocation", "getActivityStartDate", "()Lorg/joda/time/LocalDate;", "getActivityEndDate", "getHasDefaultData", "()Z", "getSearchType", "()Lcom/expedia/bookings/data/lx/SearchType;", "setSearchType", "(Lcom/expedia/bookings/data/lx/SearchType;)V", "getShopWithPoints", "setShopWithPoints", "(Z)V", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getFiltersSelections", "()Ljava/util/List;", "setFiltersSelections", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;ZLcom/expedia/bookings/data/lx/SearchType;ZLjava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/expedia/lx/common/SearchParamsInfo;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class SearchParamsInfo implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<SearchParamsInfo> CREATOR = new Creator();

    @NotNull
    private final LocalDate activityEndDate;

    @NotNull
    private final LocalDate activityStartDate;
    private List<LXFilterSelection> filtersSelections;
    private final String gaiaId;
    private final boolean hasDefaultData;
    private final Double latitude;

    @NotNull
    private final String location;
    private final Double longitude;

    @NotNull
    private SearchType searchType;
    private boolean shopWithPoints;

    /* compiled from: SearchParamsInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<SearchParamsInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SearchParamsInfo createFromParcel(Parcel parcel) {
            boolean z14;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            LocalDate localDate = (LocalDate) parcel.readSerializable();
            LocalDate localDate2 = (LocalDate) parcel.readSerializable();
            boolean z15 = true;
            if (parcel.readInt() != 0) {
                z14 = true;
            } else {
                z14 = true;
                z15 = false;
            }
            SearchType searchTypeValueOf = SearchType.valueOf(parcel.readString());
            boolean z16 = parcel.readInt() != 0 ? z14 : false;
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i14 = parcel.readInt();
                arrayList = new ArrayList(i14);
                for (int i15 = 0; i15 != i14; i15++) {
                    arrayList.add(LXFilterSelection.CREATOR.createFromParcel(parcel));
                }
            }
            return new SearchParamsInfo(string, string2, localDate, localDate2, z15, searchTypeValueOf, z16, dValueOf, dValueOf2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SearchParamsInfo[] newArray(int i14) {
            return new SearchParamsInfo[i14];
        }
    }

    public SearchParamsInfo(String str, @NotNull String location, @NotNull LocalDate activityStartDate, @NotNull LocalDate activityEndDate, boolean z14, @NotNull SearchType searchType, boolean z15, Double d14, Double d15, List<LXFilterSelection> list) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(activityStartDate, "activityStartDate");
        Intrinsics.checkNotNullParameter(activityEndDate, "activityEndDate");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        this.gaiaId = str;
        this.location = location;
        this.activityStartDate = activityStartDate;
        this.activityEndDate = activityEndDate;
        this.hasDefaultData = z14;
        this.searchType = searchType;
        this.shopWithPoints = z15;
        this.latitude = d14;
        this.longitude = d15;
        this.filtersSelections = list;
    }

    public static /* synthetic */ SearchParamsInfo copy$default(SearchParamsInfo searchParamsInfo, String str, String str2, LocalDate localDate, LocalDate localDate2, boolean z14, SearchType searchType, boolean z15, Double d14, Double d15, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchParamsInfo.gaiaId;
        }
        if ((i14 & 2) != 0) {
            str2 = searchParamsInfo.location;
        }
        if ((i14 & 4) != 0) {
            localDate = searchParamsInfo.activityStartDate;
        }
        if ((i14 & 8) != 0) {
            localDate2 = searchParamsInfo.activityEndDate;
        }
        if ((i14 & 16) != 0) {
            z14 = searchParamsInfo.hasDefaultData;
        }
        if ((i14 & 32) != 0) {
            searchType = searchParamsInfo.searchType;
        }
        if ((i14 & 64) != 0) {
            z15 = searchParamsInfo.shopWithPoints;
        }
        if ((i14 & 128) != 0) {
            d14 = searchParamsInfo.latitude;
        }
        if ((i14 & 256) != 0) {
            d15 = searchParamsInfo.longitude;
        }
        if ((i14 & 512) != 0) {
            list = searchParamsInfo.filtersSelections;
        }
        Double d16 = d15;
        List list2 = list;
        boolean z16 = z15;
        Double d17 = d14;
        boolean z17 = z14;
        SearchType searchType2 = searchType;
        return searchParamsInfo.copy(str, str2, localDate, localDate2, z17, searchType2, z16, d17, d16, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    public final List<LXFilterSelection> component10() {
        return this.filtersSelections;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final LocalDate getActivityStartDate() {
        return this.activityStartDate;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final LocalDate getActivityEndDate() {
        return this.activityEndDate;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getHasDefaultData() {
        return this.hasDefaultData;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final SearchType getSearchType() {
        return this.searchType;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    /* renamed from: component8, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component9, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final SearchParamsInfo copy(String gaiaId, @NotNull String location, @NotNull LocalDate activityStartDate, @NotNull LocalDate activityEndDate, boolean hasDefaultData, @NotNull SearchType searchType, boolean shopWithPoints, Double latitude, Double longitude, List<LXFilterSelection> filtersSelections) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(activityStartDate, "activityStartDate");
        Intrinsics.checkNotNullParameter(activityEndDate, "activityEndDate");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        return new SearchParamsInfo(gaiaId, location, activityStartDate, activityEndDate, hasDefaultData, searchType, shopWithPoints, latitude, longitude, filtersSelections);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchParamsInfo)) {
            return false;
        }
        SearchParamsInfo searchParamsInfo = (SearchParamsInfo) other;
        return Intrinsics.m123810e(this.gaiaId, searchParamsInfo.gaiaId) && Intrinsics.m123810e(this.location, searchParamsInfo.location) && Intrinsics.m123810e(this.activityStartDate, searchParamsInfo.activityStartDate) && Intrinsics.m123810e(this.activityEndDate, searchParamsInfo.activityEndDate) && this.hasDefaultData == searchParamsInfo.hasDefaultData && this.searchType == searchParamsInfo.searchType && this.shopWithPoints == searchParamsInfo.shopWithPoints && Intrinsics.m123810e(this.latitude, searchParamsInfo.latitude) && Intrinsics.m123810e(this.longitude, searchParamsInfo.longitude) && Intrinsics.m123810e(this.filtersSelections, searchParamsInfo.filtersSelections);
    }

    @NotNull
    public final LocalDate getActivityEndDate() {
        return this.activityEndDate;
    }

    @NotNull
    public final LocalDate getActivityStartDate() {
        return this.activityStartDate;
    }

    public final List<LXFilterSelection> getFiltersSelections() {
        return this.filtersSelections;
    }

    public final String getGaiaId() {
        return this.gaiaId;
    }

    public final boolean getHasDefaultData() {
        return this.hasDefaultData;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final SearchType getSearchType() {
        return this.searchType;
    }

    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    public int hashCode() {
        String str = this.gaiaId;
        int iHashCode = (((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.location.hashCode()) * 31) + this.activityStartDate.hashCode()) * 31) + this.activityEndDate.hashCode()) * 31) + Boolean.hashCode(this.hasDefaultData)) * 31) + this.searchType.hashCode()) * 31) + Boolean.hashCode(this.shopWithPoints)) * 31;
        Double d14 = this.latitude;
        int iHashCode2 = (iHashCode + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.longitude;
        int iHashCode3 = (iHashCode2 + (d15 == null ? 0 : d15.hashCode())) * 31;
        List<LXFilterSelection> list = this.filtersSelections;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final void setFiltersSelections(List<LXFilterSelection> list) {
        this.filtersSelections = list;
    }

    public final void setSearchType(@NotNull SearchType searchType) {
        Intrinsics.checkNotNullParameter(searchType, "<set-?>");
        this.searchType = searchType;
    }

    public final void setShopWithPoints(boolean z14) {
        this.shopWithPoints = z14;
    }

    @NotNull
    public String toString() {
        return "SearchParamsInfo(gaiaId=" + this.gaiaId + ", location=" + this.location + ", activityStartDate=" + this.activityStartDate + ", activityEndDate=" + this.activityEndDate + ", hasDefaultData=" + this.hasDefaultData + ", searchType=" + this.searchType + ", shopWithPoints=" + this.shopWithPoints + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", filtersSelections=" + this.filtersSelections + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.gaiaId);
        dest.writeString(this.location);
        dest.writeSerializable(this.activityStartDate);
        dest.writeSerializable(this.activityEndDate);
        dest.writeInt(this.hasDefaultData ? 1 : 0);
        dest.writeString(this.searchType.name());
        dest.writeInt(this.shopWithPoints ? 1 : 0);
        Double d14 = this.latitude;
        if (d14 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d14.doubleValue());
        }
        Double d15 = this.longitude;
        if (d15 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d15.doubleValue());
        }
        List<LXFilterSelection> list = this.filtersSelections;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<LXFilterSelection> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ SearchParamsInfo(String str, String str2, LocalDate localDate, LocalDate localDate2, boolean z14, SearchType searchType, boolean z15, Double d14, Double d15, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, localDate, localDate2, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? SearchType.EXPLICIT_SEARCH : searchType, (i14 & 64) != 0 ? false : z15, (i14 & 128) != 0 ? null : d14, (i14 & 256) != 0 ? null : d15, (i14 & 512) != 0 ? C41063f.m123527n() : list);
    }
}
