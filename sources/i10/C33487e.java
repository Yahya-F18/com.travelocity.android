package i10;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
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
import md0.mk0;
import md0.qk0;
import org.jetbrains.annotations.NotNull;
import p288he.C31891g;
import se.C68395j6;

/* compiled from: EGDSDatePickerFlexibleNightsFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Li10/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__includeWeekend", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__options", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i10.e */
/* loaded from: classes15.dex */
public final class C33487e {

    /* renamed from: a */
    @NotNull
    public static final C33487e f126488a = new C33487e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __includeWeekend;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicCheckBox", C41062e.m123518e("EGDSBasicCheckBox")).m146496c(C31891g.f119878a.m94578a()).m146494a());
        __includeWeekend = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicPill", C41062e.m123518e("EGDSBasicPill")).m146496c(C68395j6.f273912a.m214303a()).m146494a());
        __options = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("includeWeekend", C46503v.m146498b(mk0.INSTANCE.m153888a())).m146486e(listM123530q).m146484c(), new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(qk0.INSTANCE.m156239a())))).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m99371a() {
        return __root;
    }
}
