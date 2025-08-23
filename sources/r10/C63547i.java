package r10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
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
import md0.bl0;
import md0.ef1;
import md0.hr0;
import md0.jn0;
import md0.yp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31943t;
import p288he.C31948u0;

/* compiled from: EGDSTravelerSelectorRoomFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lr10/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__adults", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__children", "d", "__infantsInSeat", "e", "__infantsOnLap", PhoneLaunchActivity.TAG, "__label", "g", "__removeRoomButton", "h", "__travelerNote", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r10.i */
/* loaded from: classes15.dex */
public final class C63547i {

    /* renamed from: a */
    @NotNull
    public static final C63547i f253442a = new C63547i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adults;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __children;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __infantsInSeat;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __infantsOnLap;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __label;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __removeRoomButton;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelerNote;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTravelerStepInput", C41062e.m123518e("EGDSTravelerStepInput")).m146496c(C63548j.f253451a.m197898a()).m146494a());
        __adults = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTravelerChildren", C41062e.m123518e("EGDSTravelerChildren")).m146496c(C63545g.f253432a.m197895a()).m146494a());
        __children = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSTravelerInfant", C41062e.m123518e("EGDSTravelerInfant"));
        C63546h c63546h = C63546h.f253437a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c63546h.m197896a()).m146494a());
        __infantsInSeat = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTravelerInfant", C41062e.m123518e("EGDSTravelerInfant")).m146496c(c63546h.m197896a()).m146494a());
        __infantsOnLap = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("EGDSLocalizedText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText"));
        C31948u0 c31948u0 = C31948u0.f120086a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c31948u0.m94635a()).m146494a());
        __label = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C31943t.f120053a.m94630a()).m146494a());
        __removeRoomButton = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSLocalizedText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText")).m146496c(c31948u0.m94635a()).m146494a());
        __travelerNote = listM123530q7;
        C46499t c46499tM146484c3 = new C46499t.a("adults", C46503v.m146498b(yp0.INSTANCE.m162941a())).m146486e(listM123530q).m146484c();
        hr0.Companion companion2 = hr0.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("children", C46503v.m146498b(companion2.m151206a())).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("infantsInSeat", companion2.m151206a()).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("infantsOnLap", companion2.m151206a()).m146486e(listM123530q4).m146484c();
        jn0.Companion companion3 = jn0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion3.m152239a())).m146486e(listM123530q5).m146484c(), new C46499t.a("removeRoomButton", bl0.INSTANCE.m147853a()).m146486e(listM123530q6).m146484c(), new C46499t.a("travelerNote", companion3.m152239a()).m146486e(listM123530q7).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m197897a() {
        return __root;
    }
}
