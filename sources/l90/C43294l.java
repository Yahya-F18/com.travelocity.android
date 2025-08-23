package l90;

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
import md0.l44;
import md0.t74;
import md0.um4;
import org.jetbrains.annotations.NotNull;
import u50.C74829l0;
import u50.C74832n;

/* compiled from: TripsUIConfirmDeleteButtonSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ll90/l;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__button", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__errorToast", "d", "__primer", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l90.l */
/* loaded from: classes16.dex */
public final class C43294l {

    /* renamed from: a */
    @NotNull
    public static final C43294l f173093a = new C43294l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorToast;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f173098f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIButton", C41063f.m123530q("TripsUIPrimaryButton", "TripsUISecondaryButton", "TripsUITertiaryButton")).m146496c(C74832n.f302553a.m235107a()).m146494a());
        __button = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIToast", C41062e.m123518e("TripsUIToast")).m146496c(C74829l0.f302538a.m235104a()).m146494a());
        __errorToast = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIDeleteTripItemCommentPrimer", C41062e.m123518e("TripsUIDeleteTripItemCommentPrimer")).m146496c(C43298p.f173114a.m136586a()).m146494a());
        __primer = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(l44.INSTANCE.m153097a())).m146486e(listM123530q).m146484c(), new C46499t.a("errorToast", C46503v.m146498b(um4.INSTANCE.m159237a())).m146486e(listM123530q2).m146484c(), new C46499t.a("primer", C46503v.m146498b(t74.INSTANCE.m158456a())).m146486e(listM123530q3).m146484c());
        f173098f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136582a() {
        return __root;
    }
}
