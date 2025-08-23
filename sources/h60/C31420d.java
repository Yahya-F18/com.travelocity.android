package h60;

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
import md0.kq0;
import md0.m64;
import md0.ol4;
import org.jetbrains.annotations.NotNull;
import p288he.C31882d2;
import u50.C74821h0;

/* compiled from: TripsUICreateTripFormSheetSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lh60/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__submitButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__toolbar", "d", "__tripNameInput", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h60.d */
/* loaded from: classes16.dex */
public final class C31420d {

    /* renamed from: a */
    @NotNull
    public static final C31420d f117777a = new C31420d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __submitButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toolbar;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripNameInput;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f117782f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUICreateTripFormSheetSaveButton", C41063f.m123530q("TripsUICreateTripAndSaveItemSaveButton", "TripsUICreateTripSaveButton")).m146496c(C31418c.f117769a.m93573a()).m146494a());
        __submitButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUISheetToolbar", C41062e.m123518e("TripsUISheetToolbar")).m146496c(C74821h0.f302495a.m235096a()).m146494a());
        __toolbar = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextInputField", C41062e.m123518e("EGDSTextInputField")).m146496c(C31882d2.f119850a.m94569a()).m146494a());
        __tripNameInput = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("secondaries", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("submitButton", C46503v.m146498b(m64.INSTANCE.m153706a())).m146486e(listM123530q).m146484c(), new C46499t.a("toolbar", C46503v.m146498b(ol4.INSTANCE.m155103a())).m146486e(listM123530q2).m146484c(), new C46499t.a("tripNameInput", C46503v.m146498b(kq0.INSTANCE.m152845a())).m146486e(listM123530q3).m146484c());
        f117782f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m93575a() {
        return __root;
    }
}
