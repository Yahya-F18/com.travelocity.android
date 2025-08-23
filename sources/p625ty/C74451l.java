package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.bf1;
import md0.ef1;
import md0.lm0;
import md0.up0;
import md0.vr0;
import md0.wr0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p288he.C31937r1;
import p405le.C43643d;

/* compiled from: AllOffersIncludeSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lty/l;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__badges", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__collapseAnalytics", "d", "__expandAnalytics", "e", "__onEGDSExpandoPeek", PhoneLaunchActivity.TAG, "__expando", "g", "__uisPrimeMessages", "h", "__impressionAnalytics", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.l */
/* loaded from: classes15.dex */
public final class C74451l {

    /* renamed from: a */
    @NotNull
    public static final C74451l f300902a = new C74451l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badges;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collapseAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expandAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSExpandoPeek;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expando;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uisPrimeMessages;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(C31937r1.f120029a.m94624a()).m146494a());
        __badges = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __collapseAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __expandAnalytics = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("collapsedLabel", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("expandedLabel", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("expanded", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("collapseAnalytics", companion2.m147017a()).m146486e(listM123530q2).m146484c(), new C46499t.a("expandAnalytics", companion2.m147017a()).m146486e(listM123530q3).m146484c(), new C46499t.a("items", bf1.INSTANCE.m147782a()).m146484c());
        __onEGDSExpandoPeek = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSExpandoPeek", C41062e.m123518e("EGDSExpandoPeek")).m146496c(listM123530q4).m146494a());
        __expando = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a(UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, C46503v.m146498b(companion.m149368a())).m146484c());
        __uisPrimeMessages = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, vr0.INSTANCE.m161353a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("uisPrimeMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wr0.INSTANCE.m161879a())))).m146486e(listM123530q6).m146484c());
        __impressionAnalytics = listM123530q7;
        __root = C41063f.m123530q(new C46499t.a("badges", C46503v.m146497a(C46503v.m146498b(up0.INSTANCE.m159273a()))).m146486e(listM123530q).m146484c(), new C46499t.a("expando", lm0.INSTANCE.m153339a()).m146486e(listM123530q5).m146484c(), new C46499t.a("header", companion.m149368a()).m146484c(), new C46499t.a("impressionAnalytics", companion2.m147017a()).m146486e(listM123530q7).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234502a() {
        return __root;
    }
}
