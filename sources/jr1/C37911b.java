package jr1;

import com.expedia.android.maps.api.Bounds;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.EgdsBasicMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p813zj.Coordinates;

/* compiled from: ComputeBounds.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lzj/n;", "center", "", "Lke/n0$f;", "coordinates", "Lcom/expedia/android/maps/api/Bounds;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/n;Ljava/util/List;)Lcom/expedia/android/maps/api/Bounds;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jr1.b */
/* loaded from: classes18.dex */
public final class C37911b {

    /* compiled from: ComputeBounds.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr1.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f145746a;

        static {
            int[] iArr = new int[EnumC37912c.values().length];
            try {
                iArr[EnumC37912c.f145750g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC37912c.f145748e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC37912c.f145749f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC37912c.f145747d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f145746a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Bounds m113592a(@NotNull Coordinates center, @NotNull List<EgdsBasicMap.Coordinate> coordinates) {
        BoundingBox boundingBox;
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        double latitude = center.getLatitude();
        double longitude = center.getLongitude();
        List<EgdsBasicMap.Coordinate> list = coordinates;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((EgdsBasicMap.Coordinate) it.next()).getCoordinates().getLatitude()));
        }
        double dM113601h = C37913d.m113601h(latitude, arrayList, false);
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList2.add(Double.valueOf(((EgdsBasicMap.Coordinate) it4.next()).getCoordinates().getLongitude()));
        }
        double dM113601h2 = C37913d.m113601h(longitude, arrayList2, true);
        double dM113604k = C37913d.m113604k(latitude + (latitude - dM113601h), 0, false, 2, null);
        double dM113604k2 = C37913d.m113604k(longitude + (longitude - dM113601h2), 0, true, 2, null);
        int i14 = a.f145746a[C37913d.m113597d(new Coordinates(latitude, longitude), new Coordinates(dM113601h, dM113601h2)).ordinal()];
        if (i14 == 1) {
            boundingBox = new BoundingBox(dM113601h2, dM113601h, dM113604k2, dM113604k);
        } else if (i14 == 2) {
            boundingBox = new BoundingBox(dM113604k2, dM113604k, dM113601h2, dM113601h);
        } else if (i14 == 3) {
            boundingBox = new BoundingBox(dM113604k2, dM113601h, dM113601h2, dM113604k);
        } else {
            if (i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            boundingBox = new BoundingBox(dM113601h2, dM113604k, dM113604k2, dM113601h);
        }
        return C37913d.m113596c(boundingBox);
    }
}
