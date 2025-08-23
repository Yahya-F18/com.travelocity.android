package u30;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.nr3;
import md0.sd2;
import md0.up4;
import org.jetbrains.annotations.NotNull;
import t30.C71516m5;

/* compiled from: SaveItemToTripMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lu30/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__saveItemToTrip", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__trip", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u30.c */
/* loaded from: classes16.dex */
public final class C74732c {

    /* renamed from: a */
    @NotNull
    public static final C74732c f302178a = new C74732c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveItemToTrip;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trip;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("TripsView", C41062e.m123518e("TripsView")).m146496c(C71516m5.f286616a.m223401a()).m146494a());
        __saveItemToTrip = listM123530q;
        C46499t.a aVar = new C46499t.a("saveItemToTrip", C46503v.m146498b(up4.INSTANCE.m159309a()));
        nr3.Companion companion = nr3.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m154634u()).m146463b(new C46464b0("itemInput")).m146462a(), new C46491p.a(companion.m154635v()).m146463b(new C46464b0("newTripInputs")).m146462a(), new C46491p.a(companion.m154636w()).m146463b(new C46464b0("tripId")).m146462a())).m146486e(listM123530q).m146484c());
        __trip = listM123518e;
        __root = C41062e.m123518e(new C46499t.a(UrlParamsAndKeys.tripParam, C46503v.m146498b(companion.m154614a())).m146483b(C41062e.m123518e(new C46491p.a(sd2.INSTANCE.m157600A4()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m235014a() {
        return __root;
    }
}
