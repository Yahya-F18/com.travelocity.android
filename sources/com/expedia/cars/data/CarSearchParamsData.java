package com.expedia.cars.data;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.cars.utils.LocalDateSerializer;
import com.expedia.cars.utils.UriSerializer;
import com.google.android.gms.maps.model.LatLng;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import md0.SelectedValueInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.LocalTime;
import tp3.C73923a;

/* compiled from: CarSearchParamsData.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BÃ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b#\u0010$J\u001d\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020'¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010/J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010/J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010/J\u0010\u00103\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b5\u00104J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010/J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010/J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010/J\u0010\u00109\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b9\u0010/J\u0010\u0010:\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b:\u0010/J\u0010\u0010;\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b;\u0010/J\u0010\u0010<\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b<\u0010/J\u0010\u0010=\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b=\u0010/J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010/J\u0010\u0010?\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b?\u0010@J\u0012\u0010A\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0012\u0010C\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bC\u0010BJØ\u0001\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bF\u0010/J\u0010\u0010G\u001a\u00020'HÖ\u0001¢\u0006\u0004\bG\u0010-J\u001a\u0010J\u001a\u00020\u001e2\b\u0010I\u001a\u0004\u0018\u00010HHÖ\u0003¢\u0006\u0004\bJ\u0010KR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010L\u001a\u0004\bM\u0010/R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010L\u001a\u0004\bN\u0010/R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010L\u001a\u0004\bO\u0010/R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010L\u001a\u0004\bP\u0010/R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010Q\u001a\u0004\bR\u00104R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010Q\u001a\u0004\bS\u00104R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010L\u001a\u0004\bT\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bU\u0010/R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010L\u001a\u0004\bV\u0010/R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010L\u001a\u0004\bW\u0010/R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010L\u001a\u0004\bX\u0010/R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010L\u001a\u0004\bY\u0010/R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010L\u001a\u0004\bZ\u0010/R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010L\u001a\u0004\b[\u0010/R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010L\u001a\u0004\b\\\u0010/R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010]\u001a\u0004\b^\u0010@R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010_\u001a\u0004\b`\u0010BR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010_\u001a\u0004\ba\u0010B¨\u0006b"}, m122960d2 = {"Lcom/expedia/cars/data/CarSearchParamsData;", "Landroid/os/Parcelable;", "", "pickUpLocationId", "pickUpLocation", "dropOffLocationId", "dropOffLocation", "Lorg/joda/time/LocalDate;", "pickUpDate", "dropOffDate", "pickUpTime", "dropOffTime", "langId", CarSearchUrlQueryParams.PARAM_MICID, "host", "dateFormat", "timeFormat", "localIdentifier", "driverAge", "Landroid/net/Uri;", "fullUrl", "Lcom/google/android/gms/maps/model/LatLng;", "pickUpLatLng", "dropOffLatLng", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;)V", "Lorg/joda/time/LocalTime;", "localStartTime", "()Lorg/joda/time/LocalTime;", "localEndTime", "", "isDropOffLocationSame", "()Z", "", "Lmd0/t93;", "getDefaultSelectedValues", "()Ljava/util/List;", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lorg/joda/time/LocalDate;", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "()Landroid/net/Uri;", "component17", "()Lcom/google/android/gms/maps/model/LatLng;", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;)Lcom/expedia/cars/data/CarSearchParamsData;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPickUpLocationId", "getPickUpLocation", "getDropOffLocationId", "getDropOffLocation", "Lorg/joda/time/LocalDate;", "getPickUpDate", "getDropOffDate", "getPickUpTime", "getDropOffTime", "getLangId", "getMcicid", "getHost", "getDateFormat", "getTimeFormat", "getLocalIdentifier", "getDriverAge", "Landroid/net/Uri;", "getFullUrl", "Lcom/google/android/gms/maps/model/LatLng;", "getPickUpLatLng", "getDropOffLatLng", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final /* data */ class CarSearchParamsData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<CarSearchParamsData> CREATOR = new Creator();

    @NotNull
    private final String dateFormat;
    private final String driverAge;

    @NotNull
    private final LocalDate dropOffDate;
    private final LatLng dropOffLatLng;
    private final String dropOffLocation;
    private final String dropOffLocationId;
    private final String dropOffTime;

    @NotNull
    private final Uri fullUrl;

    @NotNull
    private final String host;
    private final String langId;

    @NotNull
    private final String localIdentifier;

    @NotNull
    private final String mcicid;

    @NotNull
    private final LocalDate pickUpDate;
    private final LatLng pickUpLatLng;
    private final String pickUpLocation;
    private final String pickUpLocationId;
    private final String pickUpTime;

    @NotNull
    private final String timeFormat;

    /* compiled from: CarSearchParamsData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<CarSearchParamsData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CarSearchParamsData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CarSearchParamsData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (LocalDate) parcel.readSerializable(), (LocalDate) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (Uri) parcel.readParcelable(CarSearchParamsData.class.getClassLoader()), (LatLng) parcel.readParcelable(CarSearchParamsData.class.getClassLoader()), (LatLng) parcel.readParcelable(CarSearchParamsData.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CarSearchParamsData[] newArray(int i14) {
            return new CarSearchParamsData[i14];
        }
    }

    public CarSearchParamsData(String str, String str2, String str3, String str4, @NotNull LocalDate pickUpDate, @NotNull LocalDate dropOffDate, String str5, String str6, String str7, @NotNull String mcicid, @NotNull String host, @NotNull String dateFormat, @NotNull String timeFormat, @NotNull String localIdentifier, String str8, @NotNull Uri fullUrl, LatLng latLng, LatLng latLng2) {
        Intrinsics.checkNotNullParameter(pickUpDate, "pickUpDate");
        Intrinsics.checkNotNullParameter(dropOffDate, "dropOffDate");
        Intrinsics.checkNotNullParameter(mcicid, "mcicid");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(timeFormat, "timeFormat");
        Intrinsics.checkNotNullParameter(localIdentifier, "localIdentifier");
        Intrinsics.checkNotNullParameter(fullUrl, "fullUrl");
        this.pickUpLocationId = str;
        this.pickUpLocation = str2;
        this.dropOffLocationId = str3;
        this.dropOffLocation = str4;
        this.pickUpDate = pickUpDate;
        this.dropOffDate = dropOffDate;
        this.pickUpTime = str5;
        this.dropOffTime = str6;
        this.langId = str7;
        this.mcicid = mcicid;
        this.host = host;
        this.dateFormat = dateFormat;
        this.timeFormat = timeFormat;
        this.localIdentifier = localIdentifier;
        this.driverAge = str8;
        this.fullUrl = fullUrl;
        this.pickUpLatLng = latLng;
        this.dropOffLatLng = latLng2;
    }

    public static /* synthetic */ CarSearchParamsData copy$default(CarSearchParamsData carSearchParamsData, String str, String str2, String str3, String str4, LocalDate localDate, LocalDate localDate2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Uri uri, LatLng latLng, LatLng latLng2, int i14, Object obj) {
        LatLng latLng3;
        LatLng latLng4;
        String str14 = (i14 & 1) != 0 ? carSearchParamsData.pickUpLocationId : str;
        String str15 = (i14 & 2) != 0 ? carSearchParamsData.pickUpLocation : str2;
        String str16 = (i14 & 4) != 0 ? carSearchParamsData.dropOffLocationId : str3;
        String str17 = (i14 & 8) != 0 ? carSearchParamsData.dropOffLocation : str4;
        LocalDate localDate3 = (i14 & 16) != 0 ? carSearchParamsData.pickUpDate : localDate;
        LocalDate localDate4 = (i14 & 32) != 0 ? carSearchParamsData.dropOffDate : localDate2;
        String str18 = (i14 & 64) != 0 ? carSearchParamsData.pickUpTime : str5;
        String str19 = (i14 & 128) != 0 ? carSearchParamsData.dropOffTime : str6;
        String str20 = (i14 & 256) != 0 ? carSearchParamsData.langId : str7;
        String str21 = (i14 & 512) != 0 ? carSearchParamsData.mcicid : str8;
        String str22 = (i14 & 1024) != 0 ? carSearchParamsData.host : str9;
        String str23 = (i14 & 2048) != 0 ? carSearchParamsData.dateFormat : str10;
        String str24 = (i14 & 4096) != 0 ? carSearchParamsData.timeFormat : str11;
        String str25 = (i14 & Segment.SIZE) != 0 ? carSearchParamsData.localIdentifier : str12;
        String str26 = str14;
        String str27 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? carSearchParamsData.driverAge : str13;
        Uri uri2 = (i14 & 32768) != 0 ? carSearchParamsData.fullUrl : uri;
        LatLng latLng5 = (i14 & 65536) != 0 ? carSearchParamsData.pickUpLatLng : latLng;
        if ((i14 & 131072) != 0) {
            latLng4 = latLng5;
            latLng3 = carSearchParamsData.dropOffLatLng;
        } else {
            latLng3 = latLng2;
            latLng4 = latLng5;
        }
        return carSearchParamsData.copy(str26, str15, str16, str17, localDate3, localDate4, str18, str19, str20, str21, str22, str23, str24, str25, str27, uri2, latLng4, latLng3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPickUpLocationId() {
        return this.pickUpLocationId;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getMcicid() {
        return this.mcicid;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getDateFormat() {
        return this.dateFormat;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getTimeFormat() {
        return this.timeFormat;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getLocalIdentifier() {
        return this.localIdentifier;
    }

    /* renamed from: component15, reason: from getter */
    public final String getDriverAge() {
        return this.driverAge;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final Uri getFullUrl() {
        return this.fullUrl;
    }

    /* renamed from: component17, reason: from getter */
    public final LatLng getPickUpLatLng() {
        return this.pickUpLatLng;
    }

    /* renamed from: component18, reason: from getter */
    public final LatLng getDropOffLatLng() {
        return this.dropOffLatLng;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPickUpLocation() {
        return this.pickUpLocation;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDropOffLocationId() {
        return this.dropOffLocationId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDropOffLocation() {
        return this.dropOffLocation;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final LocalDate getPickUpDate() {
        return this.pickUpDate;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final LocalDate getDropOffDate() {
        return this.dropOffDate;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPickUpTime() {
        return this.pickUpTime;
    }

    /* renamed from: component8, reason: from getter */
    public final String getDropOffTime() {
        return this.dropOffTime;
    }

    /* renamed from: component9, reason: from getter */
    public final String getLangId() {
        return this.langId;
    }

    @NotNull
    public final CarSearchParamsData copy(String pickUpLocationId, String pickUpLocation, String dropOffLocationId, String dropOffLocation, @NotNull LocalDate pickUpDate, @NotNull LocalDate dropOffDate, String pickUpTime, String dropOffTime, String langId, @NotNull String mcicid, @NotNull String host, @NotNull String dateFormat, @NotNull String timeFormat, @NotNull String localIdentifier, String driverAge, @NotNull Uri fullUrl, LatLng pickUpLatLng, LatLng dropOffLatLng) {
        Intrinsics.checkNotNullParameter(pickUpDate, "pickUpDate");
        Intrinsics.checkNotNullParameter(dropOffDate, "dropOffDate");
        Intrinsics.checkNotNullParameter(mcicid, "mcicid");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(timeFormat, "timeFormat");
        Intrinsics.checkNotNullParameter(localIdentifier, "localIdentifier");
        Intrinsics.checkNotNullParameter(fullUrl, "fullUrl");
        return new CarSearchParamsData(pickUpLocationId, pickUpLocation, dropOffLocationId, dropOffLocation, pickUpDate, dropOffDate, pickUpTime, dropOffTime, langId, mcicid, host, dateFormat, timeFormat, localIdentifier, driverAge, fullUrl, pickUpLatLng, dropOffLatLng);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarSearchParamsData)) {
            return false;
        }
        CarSearchParamsData carSearchParamsData = (CarSearchParamsData) other;
        return Intrinsics.m123810e(this.pickUpLocationId, carSearchParamsData.pickUpLocationId) && Intrinsics.m123810e(this.pickUpLocation, carSearchParamsData.pickUpLocation) && Intrinsics.m123810e(this.dropOffLocationId, carSearchParamsData.dropOffLocationId) && Intrinsics.m123810e(this.dropOffLocation, carSearchParamsData.dropOffLocation) && Intrinsics.m123810e(this.pickUpDate, carSearchParamsData.pickUpDate) && Intrinsics.m123810e(this.dropOffDate, carSearchParamsData.dropOffDate) && Intrinsics.m123810e(this.pickUpTime, carSearchParamsData.pickUpTime) && Intrinsics.m123810e(this.dropOffTime, carSearchParamsData.dropOffTime) && Intrinsics.m123810e(this.langId, carSearchParamsData.langId) && Intrinsics.m123810e(this.mcicid, carSearchParamsData.mcicid) && Intrinsics.m123810e(this.host, carSearchParamsData.host) && Intrinsics.m123810e(this.dateFormat, carSearchParamsData.dateFormat) && Intrinsics.m123810e(this.timeFormat, carSearchParamsData.timeFormat) && Intrinsics.m123810e(this.localIdentifier, carSearchParamsData.localIdentifier) && Intrinsics.m123810e(this.driverAge, carSearchParamsData.driverAge) && Intrinsics.m123810e(this.fullUrl, carSearchParamsData.fullUrl) && Intrinsics.m123810e(this.pickUpLatLng, carSearchParamsData.pickUpLatLng) && Intrinsics.m123810e(this.dropOffLatLng, carSearchParamsData.dropOffLatLng);
    }

    @NotNull
    public final String getDateFormat() {
        return this.dateFormat;
    }

    @NotNull
    public final List<SelectedValueInput> getDefaultSelectedValues() {
        Object objM122974b;
        try {
            Result.Companion companion = Result.INSTANCE;
            ArrayList arrayList = new ArrayList();
            Set<String> queryParameterNames = this.fullUrl.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj : queryParameterNames) {
                String str = (String) obj;
                Intrinsics.m123812g(str);
                if (C41405k.m130413P(str, "sel", false, 2, null)) {
                    arrayList2.add(obj);
                }
            }
            for (String str2 : arrayList2) {
                List<String> queryParameters = this.fullUrl.getQueryParameters(str2);
                Intrinsics.checkNotNullExpressionValue(queryParameters, "getQueryParameters(...)");
                for (String str3 : CollectionsKt.m123341l0(queryParameters)) {
                    Intrinsics.m123812g(str3);
                    String string = StringsKt.m130352t1(str3).toString();
                    if (string.length() > 0) {
                        if (string.charAt(0) == '[') {
                            C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
                            Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
                            C19427e c19427eM53935c = c19428fM53937e.m53935c();
                            Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
                            for (String str4 : (Iterable) c19427eM53935c.m53907m(string, new C73923a<List<? extends String>>() { // from class: com.expedia.cars.data.CarSearchParamsData$getDefaultSelectedValues$lambda$4$lambda$3$lambda$2$$inlined$toDataClass$1
                            }.getType())) {
                                Intrinsics.m123812g(str2);
                                arrayList.add(new SelectedValueInput(str2, str4));
                            }
                        } else {
                            Intrinsics.m123812g(str2);
                            arrayList.add(new SelectedValueInput(str2, string));
                        }
                    }
                }
            }
            objM122974b = Result.m122974b(arrayList);
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        ArrayList arrayList3 = new ArrayList();
        if (Result.m122979g(objM122974b)) {
            objM122974b = arrayList3;
        }
        List list = (List) objM122974b;
        String queryParameter = this.fullUrl.getQueryParameter("piid");
        if (queryParameter != null) {
            list.add(new SelectedValueInput(CarConstants.CAR_OFFER_TOKEN, queryParameter));
        }
        String queryParameter2 = this.fullUrl.getQueryParameter(CarSearchUrlQueryParams.PARAM_RADIUS);
        if (queryParameter2 != null) {
            list.add(new SelectedValueInput(CarSearchUrlQueryParams.PARAM_RADIUS, queryParameter2));
        }
        return CollectionsKt.m123352q1(list);
    }

    public final String getDriverAge() {
        return this.driverAge;
    }

    @NotNull
    public final LocalDate getDropOffDate() {
        return this.dropOffDate;
    }

    public final LatLng getDropOffLatLng() {
        return this.dropOffLatLng;
    }

    public final String getDropOffLocation() {
        return this.dropOffLocation;
    }

    public final String getDropOffLocationId() {
        return this.dropOffLocationId;
    }

    public final String getDropOffTime() {
        return this.dropOffTime;
    }

    @NotNull
    public final Uri getFullUrl() {
        return this.fullUrl;
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    public final String getLangId() {
        return this.langId;
    }

    @NotNull
    public final String getLocalIdentifier() {
        return this.localIdentifier;
    }

    @NotNull
    public final String getMcicid() {
        return this.mcicid;
    }

    @NotNull
    public final LocalDate getPickUpDate() {
        return this.pickUpDate;
    }

    public final LatLng getPickUpLatLng() {
        return this.pickUpLatLng;
    }

    public final String getPickUpLocation() {
        return this.pickUpLocation;
    }

    public final String getPickUpLocationId() {
        return this.pickUpLocationId;
    }

    public final String getPickUpTime() {
        return this.pickUpTime;
    }

    @NotNull
    public final String getTimeFormat() {
        return this.timeFormat;
    }

    public int hashCode() {
        String str = this.pickUpLocationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pickUpLocation;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dropOffLocationId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dropOffLocation;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.pickUpDate.hashCode()) * 31) + this.dropOffDate.hashCode()) * 31;
        String str5 = this.pickUpTime;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dropOffTime;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.langId;
        int iHashCode7 = (((((((((((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.mcicid.hashCode()) * 31) + this.host.hashCode()) * 31) + this.dateFormat.hashCode()) * 31) + this.timeFormat.hashCode()) * 31) + this.localIdentifier.hashCode()) * 31;
        String str8 = this.driverAge;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.fullUrl.hashCode()) * 31;
        LatLng latLng = this.pickUpLatLng;
        int iHashCode9 = (iHashCode8 + (latLng == null ? 0 : latLng.hashCode())) * 31;
        LatLng latLng2 = this.dropOffLatLng;
        return iHashCode9 + (latLng2 != null ? latLng2.hashCode() : 0);
    }

    public final boolean isDropOffLocationSame() {
        if ((!Intrinsics.m123810e(this.dropOffLocationId, this.pickUpLocationId) || this.pickUpLocationId == null) && !Intrinsics.m123810e(this.pickUpLocation, this.dropOffLocation)) {
            return this.dropOffLocationId == null && this.dropOffLocation == null;
        }
        return true;
    }

    @NotNull
    public final LocalTime localEndTime() {
        return CarSearchParamsDataKt.toLocalTime(this.dropOffTime, this.timeFormat, this.localIdentifier);
    }

    @NotNull
    public final LocalTime localStartTime() {
        return CarSearchParamsDataKt.toLocalTime(this.pickUpTime, this.timeFormat, this.localIdentifier);
    }

    @NotNull
    public String toString() {
        return "CarSearchParamsData(pickUpLocationId=" + this.pickUpLocationId + ", pickUpLocation=" + this.pickUpLocation + ", dropOffLocationId=" + this.dropOffLocationId + ", dropOffLocation=" + this.dropOffLocation + ", pickUpDate=" + this.pickUpDate + ", dropOffDate=" + this.dropOffDate + ", pickUpTime=" + this.pickUpTime + ", dropOffTime=" + this.dropOffTime + ", langId=" + this.langId + ", mcicid=" + this.mcicid + ", host=" + this.host + ", dateFormat=" + this.dateFormat + ", timeFormat=" + this.timeFormat + ", localIdentifier=" + this.localIdentifier + ", driverAge=" + this.driverAge + ", fullUrl=" + this.fullUrl + ", pickUpLatLng=" + this.pickUpLatLng + ", dropOffLatLng=" + this.dropOffLatLng + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.pickUpLocationId);
        dest.writeString(this.pickUpLocation);
        dest.writeString(this.dropOffLocationId);
        dest.writeString(this.dropOffLocation);
        dest.writeSerializable(this.pickUpDate);
        dest.writeSerializable(this.dropOffDate);
        dest.writeString(this.pickUpTime);
        dest.writeString(this.dropOffTime);
        dest.writeString(this.langId);
        dest.writeString(this.mcicid);
        dest.writeString(this.host);
        dest.writeString(this.dateFormat);
        dest.writeString(this.timeFormat);
        dest.writeString(this.localIdentifier);
        dest.writeString(this.driverAge);
        dest.writeParcelable(this.fullUrl, flags);
        dest.writeParcelable(this.pickUpLatLng, flags);
        dest.writeParcelable(this.dropOffLatLng, flags);
    }

    public /* synthetic */ CarSearchParamsData(String str, String str2, String str3, String str4, LocalDate localDate, LocalDate localDate2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Uri uri, LatLng latLng, LatLng latLng2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, localDate, localDate2, (i14 & 64) != 0 ? null : str5, (i14 & 128) != 0 ? null : str6, (i14 & 256) != 0 ? null : str7, str8, (i14 & 1024) != 0 ? "" : str9, str10, str11, (i14 & Segment.SIZE) != 0 ? "" : str12, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str13, uri, (65536 & i14) != 0 ? null : latLng, (i14 & 131072) != 0 ? null : latLng2);
    }
}
