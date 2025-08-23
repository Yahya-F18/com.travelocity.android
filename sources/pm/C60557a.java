package pm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lpm/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onCustomerNotificationAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onCustomerNotificationCookie", "d", "__onCustomerNotificationMarketing", "e", "__onCustomerNotificationModifiableAttributes", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pm.a */
/* loaded from: classes14.dex */
public final class C60557a {

    /* renamed from: a */
    @NotNull
    public static final C60557a f240725a = new C60557a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCustomerNotificationAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCustomerNotificationCookie;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCustomerNotificationMarketing;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCustomerNotificationModifiableAttributes;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __onCustomerNotificationAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("name", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("expires", C46503v.m146498b(companion.m149368a())).m146484c());
        __onCustomerNotificationCookie = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("marketingCode", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.INBOX_MARKETING_CODE_DETAIL, C46503v.m146498b(companion.m149368a())).m146484c());
        __onCustomerNotificationMarketing = listM123530q3;
        ye1.Companion companion2 = ye1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("dismiss", companion2.m162790a()).m146484c(), new C46499t.a("read", companion2.m162790a()).m146484c(), new C46499t.a("seen", companion2.m162790a()).m146484c(), new C46499t.a("id", companion.m149368a()).m146484c());
        __onCustomerNotificationModifiableAttributes = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CustomerNotificationAnalytics", C41062e.m123518e("CustomerNotificationAnalytics")).m146496c(listM123530q).m146494a(), new C46501u.a("CustomerNotificationCookie", C41062e.m123518e("CustomerNotificationCookie")).m146496c(listM123530q2).m146494a(), new C46501u.a("CustomerNotificationMarketing", C41062e.m123518e("CustomerNotificationMarketing")).m146496c(listM123530q3).m146494a(), new C46501u.a("CustomerNotificationModifiableAttributes", C41062e.m123518e("CustomerNotificationModifiableAttributes")).m146496c(listM123530q4).m146494a());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m189146a() {
        return __root;
    }
}
