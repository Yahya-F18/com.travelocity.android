package p574rg;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.bf1;
import md0.bj2;
import md0.ef1;
import md0.ix0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SortAndFilterViewModelSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lrg/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__options", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__sortAndFilter", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rg.c */
/* loaded from: classes13.dex */
public final class C65397c {

    /* renamed from: a */
    @NotNull
    public static final C65397c f262076a = new C65397c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sortAndFilter;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("optionValue", companion.m149368a()).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("isSelected", C46503v.m146498b(companion2.m162790a())).m146484c());
        __options = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("selected", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(bj2.INSTANCE.m147834a())))).m146486e(listM123530q).m146484c());
        __sortAndFilter = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("appliedFilterCount", C46503v.m146498b(bf1.INSTANCE.m147782a())).m146484c(), new C46499t.a("sortAndFilter", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ix0.INSTANCE.m151836a())))).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m204597a() {
        return __root;
    }
}
