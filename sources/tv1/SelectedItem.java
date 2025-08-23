package tv1;

import com.expedia.android.maps.api.MapFeature;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CuratedTripsMap.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ltv1/w;", "", "", "isContentShow", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "<init>", "(ZLcom/expedia/android/maps/api/MapFeature;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "setContentShow", "(Z)V", "Lcom/expedia/android/maps/api/MapFeature;", "()Lcom/expedia/android/maps/api/MapFeature;", "setMapFeature", "(Lcom/expedia/android/maps/api/MapFeature;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv1.w, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SelectedItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean isContentShow;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public MapFeature mapFeature;

    /* JADX WARN: Multi-variable type inference failed */
    public SelectedItem() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final MapFeature getMapFeature() {
        return this.mapFeature;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsContentShow() {
        return this.isContentShow;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedItem)) {
            return false;
        }
        SelectedItem selectedItem = (SelectedItem) other;
        return this.isContentShow == selectedItem.isContentShow && Intrinsics.m123810e(this.mapFeature, selectedItem.mapFeature);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isContentShow) * 31;
        MapFeature mapFeature = this.mapFeature;
        return iHashCode + (mapFeature == null ? 0 : mapFeature.hashCode());
    }

    @NotNull
    public String toString() {
        return "SelectedItem(isContentShow=" + this.isContentShow + ", mapFeature=" + this.mapFeature + ")";
    }

    public SelectedItem(boolean z14, MapFeature mapFeature) {
        this.isContentShow = z14;
        this.mapFeature = mapFeature;
    }

    public /* synthetic */ SelectedItem(boolean z14, MapFeature mapFeature, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : mapFeature);
    }
}
