package p641uf;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.fx1;
import md0.nc1;
import md0.zc1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsUiComponentsMetadataSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Luf/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightsSupportedAncillaries", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__stepIndicator", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uf.c */
/* loaded from: classes13.dex */
public final class C75575c {

    /* renamed from: a */
    @NotNull
    public static final C75575c f306175a = new C75575c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSupportedAncillaries;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stepIndicator;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSupportedAncillaryInfo", C41062e.m123518e("FlightsSupportedAncillaryInfo")).m146496c(C75573a.f306171a.m236832a()).m146494a());
        __flightsSupportedAncillaries = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("journeyContinuationId", C46503v.m146498b(companion.m149368a())).m146484c());
        __stepIndicator = listM123518e;
        __root = C41063f.m123530q(new C46499t.a("flightsJourneyPlaybackExperience", fx1.INSTANCE.m150213a()).m146484c(), new C46499t.a("flightsSupportedAncillaries", zc1.INSTANCE.m163322a()).m146486e(listM123530q).m146484c(), new C46499t.a("stepIndicator", nc1.INSTANCE.m154333a()).m146486e(listM123518e).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m236834a() {
        return __root;
    }
}
