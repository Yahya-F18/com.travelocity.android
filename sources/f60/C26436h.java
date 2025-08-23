package f60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ec4;
import md0.ef1;
import md0.i10;
import md0.n54;
import md0.r84;
import org.jetbrains.annotations.NotNull;
import p405le.C43645e;
import p405le.C43682z;
import u50.C74845w;

/* compiled from: TripsUICommentsAndVotesSheetItemReplayCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lf60/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__impressionAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__media", "d", "__secondaries", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f60.h */
/* loaded from: classes16.dex */
public final class C26436h {

    /* renamed from: a */
    @NotNull
    public static final C26436h f96425a = new C26436h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __media;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f96430f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C43645e.f174773a.m137081a()).m146494a());
        __impressionAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a(), new C46501u.a("TripsUIItemCardMediaGalleryImage", C41062e.m123518e("TripsUIItemCardMediaGalleryImage")).m146496c(C26444p.f96468a.m78634a()).m146494a());
        __media = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIEnrichedSecondary", C41063f.m123530q("EGDSGraphicText", "EGDSPlainText", "EGDSStylizedText", "TripsUIBadgeText", "TripsUIEnrichedSecondaryGroup", "TripsUITruncatedText")).m146496c(C74845w.f302618a.m235120a()).m146494a());
        __secondaries = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("impressionAnalytics", C46503v.m146498b(i10.INSTANCE.m151380a())).m146486e(listM123530q).m146484c(), new C46499t.a("media", n54.INSTANCE.m154249a()).m146486e(listM123530q2).m146484c(), new C46499t.a("mediaPosition", C46503v.m146498b(ec4.INSTANCE.m149335a())).m146484c(), new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("secondaries", C46503v.m146497a(C46503v.m146498b(r84.INSTANCE.m156643a()))).m146486e(listM123530q3).m146484c());
        f96430f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m78626a() {
        return __root;
    }
}
