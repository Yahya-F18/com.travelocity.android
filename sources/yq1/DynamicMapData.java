package yq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import ke.EgdsBasicMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.on0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DynamicMap.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u001a\b\u0002\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b)\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b.\u00106\u001a\u0004\b7\u0010\u001aR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b\u0013\u0010:R)\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00150\u00148\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b3\u0010=¨\u0006>"}, m122960d2 = {"Lyq1/a;", "", "Lke/n0$a;", "bounds", "Lke/n0$b;", "center", "Lke/n0$c;", "centeredBoundsOptions", "Lmd0/on0;", "initialViewport", "", "zoom", "Lyq1/g0;", "markerList", "Lke/n0$e;", "config", "", PillElement.JSON_PROPERTY_LABEL, "", "isMapStatic", "", "Lkotlin/Pair;", "tnlFields", "<init>", "(Lke/n0$a;Lke/n0$b;Lke/n0$c;Lmd0/on0;Ljava/lang/Integer;Lyq1/g0;Lke/n0$e;Ljava/lang/String;ZLjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/n0$a;", "()Lke/n0$a;", "b", "Lke/n0$b;", "()Lke/n0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/n0$c;", "()Lke/n0$c;", "d", "Lmd0/on0;", "e", "()Lmd0/on0;", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "Lyq1/g0;", "()Lyq1/g0;", "g", "Lke/n0$e;", "()Lke/n0$e;", "Ljava/lang/String;", "getLabel", "i", "Z", "()Z", "j", "Ljava/util/List;", "()Ljava/util/List;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yq1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DynamicMapData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsBasicMap.Bounds bounds;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsBasicMap.Center center;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsBasicMap.CenteredBoundsOptions centeredBoundsOptions;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final on0 initialViewport;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer zoom;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final DynamicMapMarkers markerList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsBasicMap.Config config;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean isMapStatic;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Pair<String, String>> tnlFields;

    public DynamicMapData(EgdsBasicMap.Bounds bounds, EgdsBasicMap.Center center, EgdsBasicMap.CenteredBoundsOptions centeredBoundsOptions, on0 on0Var, Integer num, @NotNull DynamicMapMarkers markerList, @NotNull EgdsBasicMap.Config config, String str, boolean z14, @NotNull List<Pair<String, String>> tnlFields) {
        Intrinsics.checkNotNullParameter(markerList, "markerList");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(tnlFields, "tnlFields");
        this.bounds = bounds;
        this.center = center;
        this.centeredBoundsOptions = centeredBoundsOptions;
        this.initialViewport = on0Var;
        this.zoom = num;
        this.markerList = markerList;
        this.config = config;
        this.label = str;
        this.isMapStatic = z14;
        this.tnlFields = tnlFields;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsBasicMap.Bounds getBounds() {
        return this.bounds;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsBasicMap.Center getCenter() {
        return this.center;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsBasicMap.CenteredBoundsOptions getCenteredBoundsOptions() {
        return this.centeredBoundsOptions;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EgdsBasicMap.Config getConfig() {
        return this.config;
    }

    /* renamed from: e, reason: from getter */
    public final on0 getInitialViewport() {
        return this.initialViewport;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicMapData)) {
            return false;
        }
        DynamicMapData dynamicMapData = (DynamicMapData) other;
        return Intrinsics.m123810e(this.bounds, dynamicMapData.bounds) && Intrinsics.m123810e(this.center, dynamicMapData.center) && Intrinsics.m123810e(this.centeredBoundsOptions, dynamicMapData.centeredBoundsOptions) && this.initialViewport == dynamicMapData.initialViewport && Intrinsics.m123810e(this.zoom, dynamicMapData.zoom) && Intrinsics.m123810e(this.markerList, dynamicMapData.markerList) && Intrinsics.m123810e(this.config, dynamicMapData.config) && Intrinsics.m123810e(this.label, dynamicMapData.label) && this.isMapStatic == dynamicMapData.isMapStatic && Intrinsics.m123810e(this.tnlFields, dynamicMapData.tnlFields);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final DynamicMapMarkers getMarkerList() {
        return this.markerList;
    }

    @NotNull
    /* renamed from: g */
    public final List<Pair<String, String>> m269738g() {
        return this.tnlFields;
    }

    /* renamed from: h, reason: from getter */
    public final Integer getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        EgdsBasicMap.Bounds bounds = this.bounds;
        int iHashCode = (bounds == null ? 0 : bounds.hashCode()) * 31;
        EgdsBasicMap.Center center = this.center;
        int iHashCode2 = (iHashCode + (center == null ? 0 : center.hashCode())) * 31;
        EgdsBasicMap.CenteredBoundsOptions centeredBoundsOptions = this.centeredBoundsOptions;
        int iHashCode3 = (iHashCode2 + (centeredBoundsOptions == null ? 0 : centeredBoundsOptions.hashCode())) * 31;
        on0 on0Var = this.initialViewport;
        int iHashCode4 = (iHashCode3 + (on0Var == null ? 0 : on0Var.hashCode())) * 31;
        Integer num = this.zoom;
        int iHashCode5 = (((((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + this.markerList.hashCode()) * 31) + this.config.hashCode()) * 31;
        String str = this.label;
        return ((((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isMapStatic)) * 31) + this.tnlFields.hashCode();
    }

    @NotNull
    public String toString() {
        return "DynamicMapData(bounds=" + this.bounds + ", center=" + this.center + ", centeredBoundsOptions=" + this.centeredBoundsOptions + ", initialViewport=" + this.initialViewport + ", zoom=" + this.zoom + ", markerList=" + this.markerList + ", config=" + this.config + ", label=" + this.label + ", isMapStatic=" + this.isMapStatic + ", tnlFields=" + this.tnlFields + ")";
    }

    public /* synthetic */ DynamicMapData(EgdsBasicMap.Bounds bounds, EgdsBasicMap.Center center, EgdsBasicMap.CenteredBoundsOptions centeredBoundsOptions, on0 on0Var, Integer num, DynamicMapMarkers dynamicMapMarkers, EgdsBasicMap.Config config, String str, boolean z14, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bounds, (i14 & 2) != 0 ? null : center, (i14 & 4) != 0 ? null : centeredBoundsOptions, (i14 & 8) != 0 ? null : on0Var, (i14 & 16) != 0 ? null : num, dynamicMapMarkers, config, str, (i14 & 256) != 0 ? false : z14, (i14 & 512) != 0 ? C41063f.m123527n() : list);
    }
}
