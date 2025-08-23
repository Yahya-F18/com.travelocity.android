package e41;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapObj.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001\u0013B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\u0017¨\u0006%"}, m122960d2 = {"Le41/d;", "", "", "visibleBoundingBox", "movementType", "", "zoomLevel", "contentOrigin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getVisibleBoundingBox", "setVisibleBoundingBox", "(Ljava/lang/String;)V", "b", "getMovementType", "setMovementType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Number;", "getZoomLevel", "()Ljava/lang/Number;", "setZoomLevel", "(Ljava/lang/Number;)V", "d", "getContentOrigin", "setContentOrigin", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e41.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class MapObj {

    /* renamed from: f */
    public static final int f84109f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("visible_bounding_box")
    @NotNull
    public String visibleBoundingBox;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("movement_type")
    public String movementType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("zoom_level")
    public Number zoomLevel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("content_origin")
    public String contentOrigin;

    public MapObj(@NotNull String visibleBoundingBox, String str, Number number, String str2) {
        Intrinsics.checkNotNullParameter(visibleBoundingBox, "visibleBoundingBox");
        this.visibleBoundingBox = visibleBoundingBox;
        this.movementType = str;
        this.zoomLevel = number;
        this.contentOrigin = str2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapObj)) {
            return false;
        }
        MapObj mapObj = (MapObj) other;
        return Intrinsics.m123810e(this.visibleBoundingBox, mapObj.visibleBoundingBox) && Intrinsics.m123810e(this.movementType, mapObj.movementType) && Intrinsics.m123810e(this.zoomLevel, mapObj.zoomLevel) && Intrinsics.m123810e(this.contentOrigin, mapObj.contentOrigin);
    }

    public int hashCode() {
        int iHashCode = this.visibleBoundingBox.hashCode() * 31;
        String str = this.movementType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Number number = this.zoomLevel;
        int iHashCode3 = (iHashCode2 + (number == null ? 0 : number.hashCode())) * 31;
        String str2 = this.contentOrigin;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MapObj(visibleBoundingBox=" + this.visibleBoundingBox + ", movementType=" + this.movementType + ", zoomLevel=" + this.zoomLevel + ", contentOrigin=" + this.contentOrigin + ")";
    }

    public /* synthetic */ MapObj(String str, String str2, Number number, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : number, (i14 & 8) != 0 ? null : str3);
    }
}
