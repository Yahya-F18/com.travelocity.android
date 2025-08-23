package py;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C50424s5;
import md0.C51324wk;
import md0.da3;
import md0.ef1;
import md0.ef3;
import md0.th1;
import md0.xa3;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;
import p625ty.C74445k;

/* compiled from: LodgingCardShoppingButtonSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lpy/g0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__adaptExSuccessActionTracking", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__actions", "d", "__icon", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py.g0 */
/* loaded from: classes15.dex */
public final class C61588g0 {

    /* renamed from: a */
    @NotNull
    public static final C61588g0 f244921a = new C61588g0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adaptExSuccessActionTracking;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AdaptexCampaignTrackingDetail", C41062e.m123518e("AdaptexCampaignTrackingDetail")).m146496c(C74445k.f300872a.m234496a()).m146494a());
        __adaptExSuccessActionTracking = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("actionId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("adaptExSuccessActionTracking", C46503v.m146497a(C46503v.m146498b(C50424s5.INSTANCE.m157131a()))).m146486e(listM123530q).m146484c(), new C46499t.a("analyticsPayload", C51324wk.INSTANCE.m161773a()).m146484c(), new C46499t.a("triggerType", ef3.INSTANCE.m149386a()).m146484c());
        __actions = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("actionId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(da3.INSTANCE.m148765a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("buttonType", C46503v.m146498b(xa3.INSTANCE.m162205a())).m146484c(), new C46499t.a("disabled", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q3).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m192301a() {
        return __root;
    }
}
