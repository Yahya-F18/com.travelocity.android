package p31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapObj.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001\u0015BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001a¨\u0006-"}, m122960d2 = {"Lp31/e;", "", "", "zoomLevel", "", "visibleBoundingBox", "", "qualifiers", "centerLatitude", "centerLongitude", "<init>", "(Ljava/lang/Number;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Number;", "getZoomLevel", "()Ljava/lang/Number;", "setZoomLevel", "(Ljava/lang/Number;)V", "b", "Ljava/lang/String;", "getVisibleBoundingBox", "setVisibleBoundingBox", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Ljava/lang/String;", "getQualifiers", "()[Ljava/lang/String;", "setQualifiers", "([Ljava/lang/String;)V", "d", "getCenterLatitude", "setCenterLatitude", "e", "getCenterLongitude", "setCenterLongitude", PhoneLaunchActivity.TAG, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p31.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class MapObj {

    /* renamed from: g */
    public static final int f236056g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("zoom_level")
    public Number zoomLevel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("visible_bounding_box")
    public String visibleBoundingBox;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("qualifiers")
    public String[] qualifiers;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("center_latitude")
    public Number centerLatitude;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("center_longitude")
    public Number centerLongitude;

    public MapObj() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapObj)) {
            return false;
        }
        MapObj mapObj = (MapObj) other;
        return Intrinsics.m123810e(this.zoomLevel, mapObj.zoomLevel) && Intrinsics.m123810e(this.visibleBoundingBox, mapObj.visibleBoundingBox) && Intrinsics.m123810e(this.qualifiers, mapObj.qualifiers) && Intrinsics.m123810e(this.centerLatitude, mapObj.centerLatitude) && Intrinsics.m123810e(this.centerLongitude, mapObj.centerLongitude);
    }

    public int hashCode() {
        Number number = this.zoomLevel;
        int iHashCode = (number == null ? 0 : number.hashCode()) * 31;
        String str = this.visibleBoundingBox;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String[] strArr = this.qualifiers;
        int iHashCode3 = (iHashCode2 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        Number number2 = this.centerLatitude;
        int iHashCode4 = (iHashCode3 + (number2 == null ? 0 : number2.hashCode())) * 31;
        Number number3 = this.centerLongitude;
        return iHashCode4 + (number3 != null ? number3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MapObj(zoomLevel=" + this.zoomLevel + ", visibleBoundingBox=" + this.visibleBoundingBox + ", qualifiers=" + Arrays.toString(this.qualifiers) + ", centerLatitude=" + this.centerLatitude + ", centerLongitude=" + this.centerLongitude + ")";
    }

    public MapObj(Number number, String str, String[] strArr, Number number2, Number number3) {
        this.zoomLevel = number;
        this.visibleBoundingBox = str;
        this.qualifiers = strArr;
        this.centerLatitude = number2;
        this.centerLongitude = number3;
    }

    public /* synthetic */ MapObj(Number number, String str, String[] strArr, Number number2, Number number3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : number, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : strArr, (i14 & 8) != 0 ? null : number2, (i14 & 16) != 0 ? null : number3);
    }
}
