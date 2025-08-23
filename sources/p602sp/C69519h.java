package p602sp;

import bs.C6935b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.ed1;
import md0.ef1;
import md0.f21;
import md0.fd1;
import md0.nk0;
import md0.rd1;
import mq.C52927d;
import np.C55824z;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsTravelerTabsFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lsp/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__clickAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__egcsOnClickAnalytics", "d", "__subLabelLocalized", "e", "__subLabel", PhoneLaunchActivity.TAG, "__tab", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sp.h */
/* loaded from: classes14.dex */
public final class C69519h {

    /* renamed from: a */
    @NotNull
    public static final C69519h f278644a = new C69519h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsOnClickAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subLabelLocalized;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subLabel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tab;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f278651h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C52927d.f212077a.m166412a()).m146494a());
        __clickAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClickStreamAnalytics", C41062e.m123518e("FlightsClickStreamAnalytics")).m146496c(C55824z.f221392a.m174096a()).m146494a());
        __egcsOnClickAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText")).m146496c(C6935b.f36249a.m29753a()).m146494a());
        __subLabelLocalized = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("accessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("selectionState", C46503v.m146498b(fd1.INSTANCE.m149902a())).m146484c(), new C46499t.a("subLabelLocalized", C46503v.m146498b(nk0.INSTANCE.m154451a())).m146486e(listM123530q3).m146484c());
        __subLabel = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("clickAnalytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q).m146484c(), new C46499t.a("egcsOnClickAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(f21.INSTANCE.m149733a())))).m146486e(listM123530q2).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subLabel", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(rd1.INSTANCE.m156726a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("tabId", C46503v.m146498b(companion.m149368a())).m146484c());
        __tab = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("selectedTabId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tab", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ed1.INSTANCE.m149342a())))).m146486e(listM123530q5).m146484c());
        f278651h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m217137a() {
        return __root;
    }
}
