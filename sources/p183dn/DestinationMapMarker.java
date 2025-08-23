package p183dn;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationMapMarker.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldn/d2;", "Lma/m0;", "Ldn/d2$a;", "markerPosition", "", "", "qualifiers", "<init>", "(Ldn/d2$a;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldn/d2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldn/d2$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.d2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DestinationMapMarker implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final MarkerPosition markerPosition;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> qualifiers;

    /* compiled from: DestinationMapMarker.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldn/d2$a;", "", "", C20311h.a.f69493c, C20311h.a.f69492b, "<init>", "(DD)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "b", "()D", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.d2$a, reason: from toString */
    public static final /* data */ class MarkerPosition {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final double longitude;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final double latitude;

        public MarkerPosition(double d14, double d15) {
            this.longitude = d14;
            this.latitude = d15;
        }

        /* renamed from: a, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* renamed from: b, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MarkerPosition)) {
                return false;
            }
            MarkerPosition markerPosition = (MarkerPosition) other;
            return Double.compare(this.longitude, markerPosition.longitude) == 0 && Double.compare(this.latitude, markerPosition.latitude) == 0;
        }

        public int hashCode() {
            return (Double.hashCode(this.longitude) * 31) + Double.hashCode(this.latitude);
        }

        @NotNull
        public String toString() {
            return "MarkerPosition(longitude=" + this.longitude + ", latitude=" + this.latitude + ")";
        }
    }

    public DestinationMapMarker(@NotNull MarkerPosition markerPosition, @NotNull List<String> qualifiers) {
        Intrinsics.checkNotNullParameter(markerPosition, "markerPosition");
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        this.markerPosition = markerPosition;
        this.qualifiers = qualifiers;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final MarkerPosition getMarkerPosition() {
        return this.markerPosition;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m65826b() {
        return this.qualifiers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationMapMarker)) {
            return false;
        }
        DestinationMapMarker destinationMapMarker = (DestinationMapMarker) other;
        return Intrinsics.m123810e(this.markerPosition, destinationMapMarker.markerPosition) && Intrinsics.m123810e(this.qualifiers, destinationMapMarker.qualifiers);
    }

    public int hashCode() {
        return (this.markerPosition.hashCode() * 31) + this.qualifiers.hashCode();
    }

    @NotNull
    public String toString() {
        return "DestinationMapMarker(markerPosition=" + this.markerPosition + ", qualifiers=" + this.qualifiers + ")";
    }
}
