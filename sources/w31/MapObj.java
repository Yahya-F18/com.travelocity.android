package w31;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapObj.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0011B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, m122960d2 = {"Lw31/d;", "", "", "mapFeatureId", "mapSearchType", "mapSearchDetail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getMapFeatureId", "setMapFeatureId", "(Ljava/lang/String;)V", "b", "getMapSearchType", "setMapSearchType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getMapSearchDetail", "setMapSearchDetail", "d", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w31.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class MapObj {

    /* renamed from: e */
    public static final int f323368e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("map_feature_id")
    public String mapFeatureId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("map_search_type")
    @NotNull
    public String mapSearchType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("map_search_detail")
    @NotNull
    public String mapSearchDetail;

    public MapObj(String str, @NotNull String mapSearchType, @NotNull String mapSearchDetail) {
        Intrinsics.checkNotNullParameter(mapSearchType, "mapSearchType");
        Intrinsics.checkNotNullParameter(mapSearchDetail, "mapSearchDetail");
        this.mapFeatureId = str;
        this.mapSearchType = mapSearchType;
        this.mapSearchDetail = mapSearchDetail;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapObj)) {
            return false;
        }
        MapObj mapObj = (MapObj) other;
        return Intrinsics.m123810e(this.mapFeatureId, mapObj.mapFeatureId) && Intrinsics.m123810e(this.mapSearchType, mapObj.mapSearchType) && Intrinsics.m123810e(this.mapSearchDetail, mapObj.mapSearchDetail);
    }

    public int hashCode() {
        String str = this.mapFeatureId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.mapSearchType.hashCode()) * 31) + this.mapSearchDetail.hashCode();
    }

    @NotNull
    public String toString() {
        return "MapObj(mapFeatureId=" + this.mapFeatureId + ", mapSearchType=" + this.mapSearchType + ", mapSearchDetail=" + this.mapSearchDetail + ")";
    }
}
