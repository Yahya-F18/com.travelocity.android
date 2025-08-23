package jr1;

import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p813zj.Coordinates;

/* compiled from: LatLongUtils.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u000b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001d\u0010\u001b\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010 \u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H\u0000¢\u0006\u0004\b \u0010\u001c\u001a\u001f\u0010$\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0000¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"", "origin", "", "positions", "", "fixDateLine", "h", "(DLjava/util/List;Z)D", "coord", "", "precision", "j", "(DIZ)D", "value", "i", "(DI)D", "Lzj/n;", "position", "Ljr1/c;", "d", "(Lzj/n;Lzj/n;)Ljr1/c;", "Ljr1/a;", "boundingBox", "Lcom/expedia/android/maps/api/Bounds;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljr1/a;)Lcom/expedia/android/maps/api/Bounds;", "longitudes", "b", "(Ljava/util/List;)Z", "g", "(D)D", "coordinates", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/android/maps/api/EGLatLng;", "first", "second", "e", "(Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/EGLatLng;)D", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jr1.d */
/* loaded from: classes18.dex */
public final class C37913d {
    /* renamed from: a */
    public static final boolean m113594a(@NotNull List<Coordinates> coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        List<Coordinates> list = coordinates;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Coordinates) it.next()).getLongitude()));
        }
        return m113595b(arrayList);
    }

    /* renamed from: b */
    public static final boolean m113595b(List<Double> list) {
        if (list.isEmpty()) {
            return false;
        }
        double dDoubleValue = list.get(0).doubleValue();
        double dDoubleValue2 = list.get(0).doubleValue();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            double dDoubleValue3 = ((Number) it.next()).doubleValue();
            if (dDoubleValue > dDoubleValue3) {
                dDoubleValue = dDoubleValue3;
            } else if (dDoubleValue2 < dDoubleValue3) {
                dDoubleValue2 = dDoubleValue3;
            }
        }
        return list.size() > 1 && dDoubleValue2 - dDoubleValue > (dDoubleValue + 360.0d) - dDoubleValue2;
    }

    @NotNull
    /* renamed from: c */
    public static final Bounds m113596c(@NotNull BoundingBox boundingBox) {
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        return new Bounds(new EGLatLng(boundingBox.getSouth(), boundingBox.getWest()), new EGLatLng(boundingBox.getNorth(), boundingBox.getEast()));
    }

    @NotNull
    /* renamed from: d */
    public static final EnumC37912c m113597d(@NotNull Coordinates origin, @NotNull Coordinates position) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(position, "position");
        boolean zM113594a = m113594a(C41063f.m123530q(origin, position));
        double latitude = origin.getLatitude();
        double longitude = origin.getLongitude();
        if (zM113594a) {
            longitude = m113600g(longitude);
        }
        double latitude2 = position.getLatitude();
        double longitude2 = position.getLongitude();
        if (zM113594a) {
            longitude2 = m113600g(longitude2);
        }
        return latitude2 > latitude ? longitude2 < longitude ? EnumC37912c.f145747d : EnumC37912c.f145748e : longitude2 > longitude ? EnumC37912c.f145749f : EnumC37912c.f145750g;
    }

    /* renamed from: e */
    public static final double m113598e(@NotNull EGLatLng first, @NotNull EGLatLng second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        double d14 = 2;
        double dM113599f = m113599f(second.getLatitude() - first.getLatitude()) / d14;
        double dM113599f2 = m113599f(second.getLongitude() - first.getLongitude()) / d14;
        double dSin = (Math.sin(dM113599f) * Math.sin(dM113599f)) + (Math.cos(m113599f(first.getLatitude())) * Math.cos(m113599f(second.getLatitude())) * Math.sin(dM113599f2) * Math.sin(dM113599f2));
        return d14 * Math.atan2(Math.sqrt(dSin), Math.sqrt(1 - dSin)) * 6371;
    }

    /* renamed from: f */
    public static final double m113599f(double d14) {
        return d14 * 0.017453292519943295d;
    }

    /* renamed from: g */
    public static final double m113600g(double d14) {
        return d14 < MapConstants.DEFAULT_COORDINATE ? d14 + 360 : d14;
    }

    /* renamed from: h */
    public static final double m113601h(double d14, @NotNull List<Double> positions, boolean z14) {
        Intrinsics.checkNotNullParameter(positions, "positions");
        boolean z15 = z14 && m113595b(positions);
        if (z15) {
            d14 = m113600g(d14);
        }
        if (z15) {
            List<Double> list = positions;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(m113600g(((Number) it.next()).doubleValue())));
            }
            positions = arrayList;
        }
        Iterator<T> it4 = positions.iterator();
        double d15 = d14;
        while (it4.hasNext()) {
            double dDoubleValue = ((Number) it4.next()).doubleValue();
            if (Math.abs(d14 - dDoubleValue) > Math.abs(d14 - d15)) {
                d15 = dDoubleValue;
            }
        }
        return m113604k(d15, 0, z14, 2, null);
    }

    /* renamed from: i */
    public static final double m113602i(double d14, int i14) {
        double dPow = Math.pow(10.0d, i14);
        return Math.rint(d14 * dPow) / dPow;
    }

    /* renamed from: j */
    public static final double m113603j(double d14, int i14, boolean z14) {
        double dM113602i = m113602i(d14, i14);
        return z14 ? dM113602i < -180.0d ? dM113602i + 360.0d : dM113602i > 180.0d ? dM113602i - 360.0d : dM113602i : dM113602i;
    }

    /* renamed from: k */
    public static /* synthetic */ double m113604k(double d14, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 5;
        }
        if ((i15 & 4) != 0) {
            z14 = true;
        }
        return m113603j(d14, i14, z14);
    }
}
