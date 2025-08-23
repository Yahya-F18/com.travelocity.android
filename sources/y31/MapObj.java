package y31;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapObj.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001\u0012B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u0016R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\u0016¨\u0006!"}, m122960d2 = {"Ly31/e;", "", "", "mapIdentifier", "visibleBoundingBox", "viewMode", "contentOrigin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getMapIdentifier", "setMapIdentifier", "(Ljava/lang/String;)V", "b", "getVisibleBoundingBox", "setVisibleBoundingBox", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getViewMode", "setViewMode", "d", "getContentOrigin", "setContentOrigin", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y31.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class MapObj {

    /* renamed from: f */
    public static final int f349101f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("map_identifier")
    @NotNull
    public String mapIdentifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("visible_bounding_box")
    @NotNull
    public String visibleBoundingBox;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("view_mode")
    public String viewMode;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("content_origin")
    public String contentOrigin;

    public MapObj(@NotNull String mapIdentifier, @NotNull String visibleBoundingBox, String str, String str2) {
        Intrinsics.checkNotNullParameter(mapIdentifier, "mapIdentifier");
        Intrinsics.checkNotNullParameter(visibleBoundingBox, "visibleBoundingBox");
        this.mapIdentifier = mapIdentifier;
        this.visibleBoundingBox = visibleBoundingBox;
        this.viewMode = str;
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
        return Intrinsics.m123810e(this.mapIdentifier, mapObj.mapIdentifier) && Intrinsics.m123810e(this.visibleBoundingBox, mapObj.visibleBoundingBox) && Intrinsics.m123810e(this.viewMode, mapObj.viewMode) && Intrinsics.m123810e(this.contentOrigin, mapObj.contentOrigin);
    }

    public int hashCode() {
        int iHashCode = ((this.mapIdentifier.hashCode() * 31) + this.visibleBoundingBox.hashCode()) * 31;
        String str = this.viewMode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentOrigin;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MapObj(mapIdentifier=" + this.mapIdentifier + ", visibleBoundingBox=" + this.visibleBoundingBox + ", viewMode=" + this.viewMode + ", contentOrigin=" + this.contentOrigin + ")";
    }

    public /* synthetic */ MapObj(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4);
    }
}
