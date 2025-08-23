package gr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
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
import ma.CompiledCondition;
import md0.ef1;
import md0.f21;
import md0.q01;
import md0.s31;
import md0.sd2;
import md0.zq0;
import np.C55821w;
import np.C55823y;
import np.C55824z;
import org.jetbrains.annotations.NotNull;
import p288he.C31910k2;

/* compiled from: FlightsAncillaryBagUpdateMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lgr/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__egcsDisplayAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__errorMessage", "d", "__selectionToastMessage", "e", "__flightsAncillaryUpdate", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gr.c */
/* loaded from: classes14.dex */
public final class C30586c {

    /* renamed from: a */
    @NotNull
    public static final C30586c f114278a = new C30586c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsDisplayAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorMessage;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectionToastMessage;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillaryUpdate;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f114284g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClickStreamAnalytics", C41062e.m123518e("FlightsClickStreamAnalytics")).m146496c(C55824z.f221392a.m174096a()).m146494a());
        __egcsDisplayAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsCriticalErrorMessaging", C41062e.m123518e("FlightsCriticalErrorMessaging")).m146496c(C55821w.f221373a.m174093a()).m146494a(), new C46501u.a("FlightsInfoMessagingPresentation", C41062e.m123518e("FlightsInfoMessagingPresentation")).m146496c(C55823y.f221386a.m174095a()).m146494a());
        __errorMessage = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSToast", C41062e.m123518e("EGDSToast")).m146496c(C31910k2.f119938a.m94597a()).m146494a());
        __selectionToastMessage = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("error", companion.m149368a()).m146484c(), new C46499t.a("ancillaryId", companion.m149368a()).m146484c(), new C46499t.a("egcsDisplayAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(f21.INSTANCE.m149733a())))).m146485d(C41062e.m123518e(new CompiledCondition("isFISSteppedEnabled", false))).m146486e(listM123530q).m146484c(), new C46499t.a("errorMessage", s31.INSTANCE.m157109a()).m146485d(C41062e.m123518e(new CompiledCondition("isFISSteppedEnabled", false))).m146486e(listM123530q2).m146484c(), new C46499t.a("selectionToastMessage", zq0.INSTANCE.m163532a()).m146485d(C41062e.m123518e(new CompiledCondition("isFISSteppedEnabled", false))).m146486e(listM123530q3).m146484c());
        __flightsAncillaryUpdate = listM123530q4;
        C46499t.a aVar = new C46499t.a("flightsAncillaryUpdate", q01.INSTANCE.m155918a());
        sd2.Companion companion2 = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m157938z1()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m157597A1()).m146463b(new C46464b0("detailAncillaryUpdateCriteria")).m146462a(), new C46491p.a(companion2.m157604B1()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123530q4).m146484c());
        f114284g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m91301a() {
        return __root;
    }
}
