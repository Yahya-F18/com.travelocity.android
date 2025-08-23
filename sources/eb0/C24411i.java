package eb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import l50.C42997b;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a54;
import md0.bl4;
import md0.c94;
import md0.ef1;
import md0.fm4;
import md0.oi4;
import md0.r84;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p405le.C43682z;
import q60.C62027j;
import u50.C74827k0;
import u50.C74845w;

/* compiled from: TripsUIScheduleItemCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Leb0/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__badge", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__clickstreamAnalytics", "d", "__logo", "e", "__media", PhoneLaunchActivity.TAG, "__rating", "g", "__scheduleItemAction", "h", "__secondaries", "i", "__trailingButton", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb0.i */
/* loaded from: classes16.dex */
public final class C24411i {

    /* renamed from: a */
    @NotNull
    public static final C24411i f86828a = new C24411i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickstreamAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __logo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __media;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rating;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __scheduleItemAction;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trailingButton;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f86838k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIPlannedItemCardBadge", C41063f.m123530q("EGDSStandardBadge", "TripsUISavedBadge")).m146496c(C24406d.f86809a.m72145a()).m146494a());
        __badge = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(C42997b.f171405a.m135618a()).m146494a());
        __clickstreamAnalytics = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Image", C41062e.m123518e("Image"));
        C43682z c43682z = C43682z.f174896a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43682z.m137118a()).m146494a());
        __logo = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(c43682z.m137118a()).m146494a());
        __media = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIExternalRating", C41063f.m123530q("TripsUIExternalItemIconRating", "TripsUIExternalItemImageRating")).m146496c(C62027j.f246668a.m193396a()).m146494a());
        __rating = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIScheduleItemCardSheet", C41062e.m123518e("TripsUIScheduleItemCardSheet")).m146496c(C24412j.f86839a.m72151a()).m146494a());
        __scheduleItemAction = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIEnrichedSecondary", C41063f.m123530q("EGDSGraphicText", "EGDSPlainText", "EGDSStylizedText", "TripsUIBadgeText", "TripsUIEnrichedSecondaryGroup", "TripsUITruncatedText")).m146496c(C74845w.f302618a.m235120a()).m146494a());
        __secondaries = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUITertiaryButton", C41062e.m123518e("TripsUITertiaryButton")).m146496c(C74827k0.f302529a.m235102a()).m146494a());
        __trailingButton = listM123530q8;
        C46499t c46499tM146484c2 = new C46499t.a("background", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("badge", C46503v.m146498b(oi4.INSTANCE.m155058a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("clickstreamAnalytics", a54.INSTANCE.m147094a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a(ConditionArgument.JSON_PROPERTY_IDENTIFIER, C46503v.m146498b(companion.m149368a())).m146484c();
        xm1.Companion companion2 = xm1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, new C46499t.a("logo", companion2.m162376a()).m146486e(listM123530q3).m146484c(), new C46499t.a("media", companion2.m162376a()).m146486e(listM123530q4).m146484c(), new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("rating", c94.INSTANCE.m148200a()).m146486e(listM123530q5).m146484c(), new C46499t.a("scheduleItemAction", bl4.INSTANCE.m147861a()).m146486e(listM123530q6).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(r84.INSTANCE.m156643a())))).m146486e(listM123530q7).m146484c(), new C46499t.a("trailingButton", fm4.INSTANCE.m150067a()).m146486e(listM123530q8).m146484c());
        f86838k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m72150a() {
        return __root;
    }
}
