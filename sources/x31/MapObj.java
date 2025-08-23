package x31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapObj.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001\u0015BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u001fR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\u001f¨\u0006-"}, m122960d2 = {"Lx31/e;", "", "Lx31/c;", "geometryTypeName", "", "mapSelectionId", "mapSelectionType", "", "qualifiers", "contentOrigin", "<init>", "(Lx31/c;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx31/c;", "getGeometryTypeName", "()Lx31/c;", "setGeometryTypeName", "(Lx31/c;)V", "b", "Ljava/lang/String;", "getMapSelectionId", "setMapSelectionId", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getMapSelectionType", "setMapSelectionType", "d", "[Ljava/lang/String;", "getQualifiers", "()[Ljava/lang/String;", "setQualifiers", "([Ljava/lang/String;)V", "e", "getContentOrigin", "setContentOrigin", PhoneLaunchActivity.TAG, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x31.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class MapObj {

    /* renamed from: g */
    public static final int f337081g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("geometry_type_name")
    @NotNull
    public EnumC81537c geometryTypeName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("map_selection_id")
    @NotNull
    public String mapSelectionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("map_selection_type")
    public String mapSelectionType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("qualifiers")
    public String[] qualifiers;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("content_origin")
    public String contentOrigin;

    public MapObj(@NotNull EnumC81537c geometryTypeName, @NotNull String mapSelectionId, String str, String[] strArr, String str2) {
        Intrinsics.checkNotNullParameter(geometryTypeName, "geometryTypeName");
        Intrinsics.checkNotNullParameter(mapSelectionId, "mapSelectionId");
        this.geometryTypeName = geometryTypeName;
        this.mapSelectionId = mapSelectionId;
        this.mapSelectionType = str;
        this.qualifiers = strArr;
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
        return this.geometryTypeName == mapObj.geometryTypeName && Intrinsics.m123810e(this.mapSelectionId, mapObj.mapSelectionId) && Intrinsics.m123810e(this.mapSelectionType, mapObj.mapSelectionType) && Intrinsics.m123810e(this.qualifiers, mapObj.qualifiers) && Intrinsics.m123810e(this.contentOrigin, mapObj.contentOrigin);
    }

    public int hashCode() {
        int iHashCode = ((this.geometryTypeName.hashCode() * 31) + this.mapSelectionId.hashCode()) * 31;
        String str = this.mapSelectionType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String[] strArr = this.qualifiers;
        int iHashCode3 = (iHashCode2 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String str2 = this.contentOrigin;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MapObj(geometryTypeName=" + this.geometryTypeName + ", mapSelectionId=" + this.mapSelectionId + ", mapSelectionType=" + this.mapSelectionType + ", qualifiers=" + Arrays.toString(this.qualifiers) + ", contentOrigin=" + this.contentOrigin + ")";
    }

    public /* synthetic */ MapObj(EnumC81537c enumC81537c, String str, String str2, String[] strArr, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC81537c, str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : strArr, (i14 & 16) != 0 ? null : str3);
    }
}
