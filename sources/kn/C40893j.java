package kn;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.C51324wk;
import md0.aw0;
import md0.bt0;
import md0.ct0;
import md0.cw0;
import md0.ef1;
import md0.et0;
import md0.fw0;
import md0.p50;
import md0.u93;
import md0.v33;
import md0.vq3;
import md0.zv0;
import org.jetbrains.annotations.NotNull;
import p215en.C25197h;
import p215en.C25198h0;
import p215en.C25200i0;
import p215en.C25204k0;
import p215en.C25208m0;
import p215en.C25210n0;
import p215en.C25212o0;
import p215en.C25214p0;

/* compiled from: DestinationTripCostEstimatorQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lkn/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__costEstimates", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__estimateDisplaySection", "d", "__sourceTypeahead", "e", "__destinationTypeahead", PhoneLaunchActivity.TAG, "__durationTextInput", "g", "__numDaysStepInput", "h", "__numRoomsStepInput", "i", "__numTravelersStepInput", "j", "__estimatorCTASection", "k", "__estimatorSheet", "l", "__button", "m", "__serverSideErrorDialog", "n", "__tripCostEstimator", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kn.j */
/* loaded from: classes14.dex */
public final class C40893j {

    /* renamed from: a */
    @NotNull
    public static final C40893j f159149a = new C40893j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __costEstimates;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __estimateDisplaySection;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sourceTypeahead;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destinationTypeahead;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __durationTextInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __numDaysStepInput;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __numRoomsStepInput;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __numTravelersStepInput;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __estimatorCTASection;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __estimatorSheet;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __serverSideErrorDialog;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripCostEstimator;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CostEstimates", C41062e.m123518e("CostEstimates")).m146496c(C25197h.f90677a.m74866a()).m146494a());
        __costEstimates = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EstimatorDisplaySection", C41062e.m123518e("EstimatorDisplaySection")).m146496c(C25198h0.f90682a.m74867a()).m146494a());
        __estimateDisplaySection = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ExploreEstimatorTypeaheadInputField", C41062e.m123518e("ExploreEstimatorTypeaheadInputField"));
        C25214p0 c25214p0 = C25214p0.f90749a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c25214p0.m74883a()).m146494a());
        __sourceTypeahead = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ExploreEstimatorTypeaheadInputField", C41062e.m123518e("ExploreEstimatorTypeaheadInputField")).m146496c(c25214p0.m74883a()).m146494a());
        __destinationTypeahead = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ExploreEstimatorTextInputField", C41062e.m123518e("ExploreEstimatorTextInputField")).m146496c(C25212o0.f90742a.m74881a()).m146494a());
        __durationTextInput = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("ExploreEstimatorBasicStepInput", C41062e.m123518e("ExploreEstimatorBasicStepInput"));
        C25208m0 c25208m0 = C25208m0.f90729a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c25208m0.m74877a()).m146494a());
        __numDaysStepInput = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ExploreEstimatorBasicStepInput", C41062e.m123518e("ExploreEstimatorBasicStepInput")).m146496c(c25208m0.m74877a()).m146494a());
        __numRoomsStepInput = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ExploreEstimatorBasicStepInput", C41062e.m123518e("ExploreEstimatorBasicStepInput")).m146496c(c25208m0.m74877a()).m146494a());
        __numTravelersStepInput = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EstimatorCTASection", C41062e.m123518e("EstimatorCTASection")).m146496c(C25200i0.f90690a.m74869a()).m146494a());
        __estimatorCTASection = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EstimatorSheet", C41062e.m123518e("EstimatorSheet")).m146496c(C25204k0.f90707a.m74873a()).m146494a());
        __estimatorSheet = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ExploreEstimatorButton", C41062e.m123518e("ExploreEstimatorButton")).m146496c(C25210n0.f90736a.m74879a()).m146494a());
        __button = listM123530q11;
        C51324wk.Companion companion2 = C51324wk.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("analyticsPayload", companion2.m161773a()).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.m149368a()).m146484c(), new C46499t.a("button", aw0.INSTANCE.m147477a()).m146486e(listM123530q11).m146484c());
        __serverSideErrorDialog = listM123530q12;
        C46499t c46499tM146484c3 = new C46499t.a("analyticsPayload", companion2.m161773a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("heading", companion.m149368a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("subHeading", companion.m149368a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("costEstimates", p50.INSTANCE.m155418a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("estimateDisplaySection", ct0.INSTANCE.m148501a()).m146486e(listM123530q2).m146484c();
        fw0.Companion companion3 = fw0.INSTANCE;
        C46499t c46499tM146484c8 = new C46499t.a("sourceTypeahead", companion3.m150192a()).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("destinationTypeahead", companion3.m150192a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("durationTextInput", cw0.INSTANCE.m148537a()).m146486e(listM123530q5).m146484c();
        zv0.Companion companion4 = zv0.INSTANCE;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, new C46499t.a("numDaysStepInput", companion4.m163618a()).m146486e(listM123530q6).m146484c(), new C46499t.a("numRoomsStepInput", companion4.m163618a()).m146486e(listM123530q7).m146484c(), new C46499t.a("numTravelersStepInput", companion4.m163618a()).m146486e(listM123530q8).m146484c(), new C46499t.a("estimatorCTASection", bt0.INSTANCE.m147975a()).m146486e(listM123530q9).m146484c(), new C46499t.a("estimatorSheet", et0.INSTANCE.m149598a()).m146486e(listM123530q10).m146484c(), new C46499t.a("serverSideErrorDialog", u93.INSTANCE.m159045a()).m146486e(listM123530q12).m146484c());
        __tripCostEstimator = listM123530q13;
        C46499t.a aVar3 = new C46499t.a("tripCostEstimator", C46503v.m146498b(vq3.INSTANCE.m161340a()));
        v33.Companion companion5 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar3.m146483b(C41063f.m123530q(new C46491p.a(companion5.m160297Ca()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion5.m160311Da()).m146463b(new C46464b0("costEstimatorInput")).m146462a())).m146486e(listM123530q13).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122645a() {
        return __root;
    }
}
