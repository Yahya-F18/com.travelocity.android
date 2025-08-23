package yq1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.EgdsBasicMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DynamicMap.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lyq1/g0;", "", "", "Lke/n0$g;", "markers", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yq1.g0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DynamicMapMarkers {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgdsBasicMap.Marker> markers;

    public DynamicMapMarkers(@NotNull List<EgdsBasicMap.Marker> markers) {
        Intrinsics.checkNotNullParameter(markers, "markers");
        this.markers = markers;
    }

    @NotNull
    /* renamed from: a */
    public final List<EgdsBasicMap.Marker> m269836a() {
        return this.markers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DynamicMapMarkers) && Intrinsics.m123810e(this.markers, ((DynamicMapMarkers) other).markers);
    }

    public int hashCode() {
        return this.markers.hashCode();
    }

    @NotNull
    public String toString() {
        return "DynamicMapMarkers(markers=" + this.markers + ")";
    }
}
