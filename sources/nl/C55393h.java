package nl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46778al;
import md0.C46990bl;
import md0.C49895pl;
import md0.a10;
import md0.cq4;
import md0.ef1;
import md0.fo0;
import md0.nq0;
import md0.v33;
import ml.C52419a;
import ml.C52424e;
import ml.C52432m;
import ml.C52436q;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: TriviaHowToQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lnl/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__clientSideAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__actionStart", "d", "__serverSideErrorDialog", "e", "__clientSideErrorDialog", PhoneLaunchActivity.TAG, "__listItems", "g", "__instructions", "h", "__closeAction", "i", "__triviaHowTo", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nl.h */
/* loaded from: classes13.dex */
public final class C55393h {

    /* renamed from: a */
    @NotNull
    public static final C55393h f219319a = new C55393h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionStart;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __serverSideErrorDialog;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideErrorDialog;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listItems;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __instructions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeAction;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __triviaHowTo;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f219329k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __clientSideAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthButton", C41062e.m123518e("AppGrowthButton")).m146496c(C52419a.f209865a.m164869a()).m146494a());
        __actionStart = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("AppGrowthDialog", C41062e.m123518e("AppGrowthDialog"));
        C52436q c52436q = C52436q.f209970a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52436q.m164886a()).m146494a());
        __serverSideErrorDialog = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthDialog", C41062e.m123518e("AppGrowthDialog")).m146496c(c52436q.m164886a()).m146494a());
        __clientSideErrorDialog = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextIconListItem", C41062e.m123518e("EGDSTextIconListItem")).m146496c(C52432m.f209944a.m164882a()).m146494a());
        __listItems = listM123530q5;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("listItems", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(nq0.INSTANCE.m154551a())))).m146486e(listM123530q5).m146484c());
        __instructions = listM123518e;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthTextIconLinkListItem", C41062e.m123518e("AppGrowthTextIconLinkListItem")).m146496c(C52424e.f209899a.m164874a()).m146494a());
        __closeAction = listM123530q6;
        C46499t c46499tM146484c2 = new C46499t.a("clientSideAnalytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("heading", companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("actionStart", C46503v.m146498b(C46778al.INSTANCE.m147303a())).m146486e(listM123530q2).m146484c();
        C46990bl.Companion companion2 = C46990bl.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("serverSideErrorDialog", companion2.m147851a()).m146486e(listM123530q3).m146484c(), new C46499t.a("clientSideErrorDialog", C46503v.m146498b(companion2.m147851a())).m146486e(listM123530q4).m146484c(), new C46499t.a("instructions", C46503v.m146498b(fo0.INSTANCE.m150087a())).m146486e(listM123518e).m146484c(), new C46499t.a(DialogElement.JSON_PROPERTY_CLOSE_ACTION, C49895pl.INSTANCE.m155696a()).m146486e(listM123530q6).m146484c());
        __triviaHowTo = listM123530q7;
        C46499t.a aVar2 = new C46499t.a("triviaHowTo", C46503v.m146498b(cq4.INSTANCE.m148459a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160856qc()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160870rc()).m146463b(new C46464b0(ReqResponseLog.KEY_REQUEST)).m146462a())).m146486e(listM123530q7).m146484c());
        f219329k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m172513a() {
        return __root;
    }
}
