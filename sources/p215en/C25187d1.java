package p215en;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.bf1;
import md0.ef1;
import md0.hq4;
import md0.qr0;
import md0.th1;
import md0.uh1;
import md0.wh1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCostEstimatorTypeAheadSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Len/d1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__typeaheadInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__leftIcon", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en.d1 */
/* loaded from: classes14.dex */
public final class C25187d1 {

    /* renamed from: a */
    @NotNull
    public static final C25187d1 f90629a = new C25187d1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __typeaheadInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leftIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("client", companion.m149368a()).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("isDestination", C46503v.m146498b(companion2.m162790a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("personalize", C46503v.m146498b(companion2.m162790a())).m146484c();
        bf1.Companion companion3 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, new C46499t.a("maxNumberOfResults", companion3.m147782a()).m146484c(), new C46499t.a("domain", companion.m149368a()).m146484c(), new C46499t.a("trending", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("typeaheadFeatures", companion.m149368a()).m146484c(), new C46499t.a(CarConstants.KEY_LINE_OF_BUSINESS, companion.m149368a()).m146484c(), new C46499t.a("regionId", companion.m149368a()).m146484c(), new C46499t.a("regionType", companion3.m147782a()).m146484c());
        __typeaheadInfo = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("size", uh1.INSTANCE.m159157a()).m146484c(), new C46499t.a("theme", wh1.INSTANCE.m161736a()).m146484c());
        __leftIcon = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("typeaheadInfo", C46503v.m146498b(hq4.INSTANCE.m151202a())).m146486e(listM123530q).m146484c(), new C46499t.a("renderType", qr0.INSTANCE.m156354a()).m146484c(), new C46499t.a("readOnly", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("placeholder", companion.m149368a()).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("leftIcon", th1.INSTANCE.m158586a()).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m74856a() {
        return __root;
    }
}
