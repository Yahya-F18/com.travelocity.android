package q31;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapObj.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001\u0013B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lq31/e;", "", "", "zoomLevel", "centerLatitude", "centerLongitude", "", "visibleBoundingBox", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Number;", "getZoomLevel", "()Ljava/lang/Number;", "setZoomLevel", "(Ljava/lang/Number;)V", "b", "getCenterLatitude", "setCenterLatitude", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getCenterLongitude", "setCenterLongitude", "d", "Ljava/lang/String;", "getVisibleBoundingBox", "setVisibleBoundingBox", "(Ljava/lang/String;)V", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q31.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class MapObj {

    /* renamed from: f */
    public static final int f246179f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("zoom_level")
    public Number zoomLevel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("center_latitude")
    public Number centerLatitude;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("center_longitude")
    public Number centerLongitude;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("visible_bounding_box")
    public String visibleBoundingBox;

    public MapObj() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapObj)) {
            return false;
        }
        MapObj mapObj = (MapObj) other;
        return Intrinsics.m123810e(this.zoomLevel, mapObj.zoomLevel) && Intrinsics.m123810e(this.centerLatitude, mapObj.centerLatitude) && Intrinsics.m123810e(this.centerLongitude, mapObj.centerLongitude) && Intrinsics.m123810e(this.visibleBoundingBox, mapObj.visibleBoundingBox);
    }

    public int hashCode() {
        Number number = this.zoomLevel;
        int iHashCode = (number == null ? 0 : number.hashCode()) * 31;
        Number number2 = this.centerLatitude;
        int iHashCode2 = (iHashCode + (number2 == null ? 0 : number2.hashCode())) * 31;
        Number number3 = this.centerLongitude;
        int iHashCode3 = (iHashCode2 + (number3 == null ? 0 : number3.hashCode())) * 31;
        String str = this.visibleBoundingBox;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MapObj(zoomLevel=" + this.zoomLevel + ", centerLatitude=" + this.centerLatitude + ", centerLongitude=" + this.centerLongitude + ", visibleBoundingBox=" + this.visibleBoundingBox + ")";
    }

    public MapObj(Number number, Number number2, Number number3, String str) {
        this.zoomLevel = number;
        this.centerLatitude = number2;
        this.centerLongitude = number3;
        this.visibleBoundingBox = str;
    }

    public /* synthetic */ MapObj(Number number, Number number2, Number number3, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : number, (i14 & 2) != 0 ? null : number2, (i14 & 4) != 0 ? null : number3, (i14 & 8) != 0 ? null : str);
    }
}
