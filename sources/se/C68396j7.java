package se;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import ma.CompiledCondition;
import md0.ef1;
import md0.f31;
import md0.l51;
import md0.nd1;
import md0.sw0;
import md0.w31;
import md0.y21;
import mq.C52933e1;
import org.jetbrains.annotations.NotNull;
import p750xr.C83655k2;
import p750xr.C83676q;
import p750xr.C83692u;
import p750xr.C83701w0;

/* compiled from: FlightsJourneyDetailsFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lse/j7;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__fareDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__details", "d", "__trigger", "e", "__dialog", PhoneLaunchActivity.TAG, "__flightJourneyDetails", "g", "__flightsJourneyInformation", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.j7 */
/* loaded from: classes13.dex */
public final class C68396j7 {

    /* renamed from: a */
    @NotNull
    public static final C68396j7 f273919a = new C68396j7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fareDetails;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __details;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightJourneyDetails;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneyInformation;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f273927i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FareDetails", C41062e.m123518e("FareDetails")).m146496c(C83676q.f345097a.m263614a()).m146494a());
        __fareDetails = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsToggle", C41062e.m123518e("FlightsToggle")).m146496c(C83655k2.f344992a.m263593a()).m146494a());
        __details = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsExperienceDialogTrigger", C41062e.m123518e("FlightsExperienceDialogTrigger")).m146496c(C83701w0.f345238a.m263639a()).m146494a());
        __trigger = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog")).m146496c(C83692u.f345203a.m263630a()).m146494a());
        __dialog = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyDetails", C41062e.m123518e("FlightsJourneyDetails")).m146495b(C41062e.m123518e(new CompiledCondition("showDetailsLink", true))).m146496c(C52933e1.f212111a.m166418a()).m146494a(), new C46499t.a("trigger", w31.INSTANCE.m161547a()).m146485d(C41062e.m123518e(new CompiledCondition("showDetailsLink", false))).m146486e(listM123530q3).m146484c(), new C46499t.a("dialog", f31.INSTANCE.m149753a()).m146485d(C41062e.m123518e(new CompiledCondition("showDetailsLink", false))).m146486e(listM123530q4).m146484c());
        __flightJourneyDetails = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("details", C46503v.m146498b(nd1.INSTANCE.m154349a())).m146485d(C41062e.m123518e(new CompiledCondition("showDetailsLink", true))).m146486e(listM123530q2).m146484c(), new C46499t.a("flightJourneyDetails", C46503v.m146498b(l51.INSTANCE.m153107a())).m146486e(listM123530q5).m146484c());
        __flightsJourneyInformation = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a("fareDetails", C46503v.m146498b(sw0.INSTANCE.m158235a())).m146486e(listM123530q).m146484c(), new C46499t.a("flightsJourneyInformation", y21.INSTANCE.m162622a()).m146486e(listM123530q6).m146484c());
        f273927i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214304a() {
        return __root;
    }
}
