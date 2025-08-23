package fr;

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
import md0.f31;
import mq.C52976p0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsAncillaryDetailsDialogFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lfr/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightsDialogCompleteSelectionClose", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__flightsDialogIncompleteSelectionClose", "d", "__flightsContinueBookingDialog", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fr.d */
/* loaded from: classes14.dex */
public final class C27909d {

    /* renamed from: a */
    @NotNull
    public static final C27909d f103297a = new C27909d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsDialogCompleteSelectionClose;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsDialogIncompleteSelectionClose;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsContinueBookingDialog;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f103302f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog"));
        C52976p0 c52976p0 = C52976p0.f212316a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52976p0.m166461a()).m146494a());
        __flightsDialogCompleteSelectionClose = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog")).m146496c(c52976p0.m166461a()).m146494a());
        __flightsDialogIncompleteSelectionClose = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog")).m146496c(c52976p0.m166461a()).m146494a());
        __flightsContinueBookingDialog = listM123530q3;
        f31.Companion companion2 = f31.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("flightsDialogCompleteSelectionClose", C46503v.m146498b(companion2.m149753a())).m146486e(listM123530q).m146484c(), new C46499t.a("flightsDialogIncompleteSelectionClose", C46503v.m146498b(companion2.m149753a())).m146486e(listM123530q2).m146484c(), new C46499t.a("flightsContinueBookingDialog", C46503v.m146498b(companion2.m149753a())).m146486e(listM123530q3).m146484c());
        f103302f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m83100a() {
        return __root;
    }
}
