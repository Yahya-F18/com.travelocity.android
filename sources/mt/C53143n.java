package mt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.kq0;
import md0.m40;
import md0.uk0;
import md0.xq4;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p288he.C31923o;
import se.C68305c7;
import se.C68408k6;

/* compiled from: ContactUsFormSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmt/n;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__phoneNumber", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__itineraryNumber", "d", "__categorySelect", "e", "__intentSelect", PhoneLaunchActivity.TAG, "__customerFormContent", "g", "__seeContactUsOptions", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mt.n */
/* loaded from: classes14.dex */
public final class C53143n {

    /* renamed from: a */
    @NotNull
    public static final C53143n f213090a = new C53143n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __phoneNumber;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __itineraryNumber;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __categorySelect;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __intentSelect;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __customerFormContent;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seeContactUsOptions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f213098i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSTextInputField", C41062e.m123518e("EGDSTextInputField"));
        C68305c7 c68305c7 = C68305c7.f273420a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c68305c7.m214213a()).m146494a());
        __phoneNumber = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextInputField", C41062e.m123518e("EGDSTextInputField")).m146496c(c68305c7.m214213a()).m146494a());
        __itineraryNumber = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("EGDSBasicSelect", C41062e.m123518e("EGDSBasicSelect"));
        C31923o c31923o = C31923o.f119979a;
        C46501u c46501uM146494a = aVar2.m146496c(c31923o.m94610a()).m146494a();
        ye1.Companion companion2 = ye1.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, c46501uM146494a, new C46499t.a("required", companion2.m162790a()).m146484c());
        __categorySelect = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicSelect", C41062e.m123518e("EGDSBasicSelect")).m146496c(c31923o.m94610a()).m146494a(), new C46499t.a("required", companion2.m162790a()).m146484c());
        __intentSelect = listM123530q4;
        kq0.Companion companion3 = kq0.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("phoneNumber", C46503v.m146498b(companion3.m152845a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("itineraryNumber", C46503v.m146498b(companion3.m152845a())).m146486e(listM123530q2).m146484c();
        uk0.Companion companion4 = uk0.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, new C46499t.a("categorySelect", C46503v.m146498b(companion4.m159196a())).m146486e(listM123530q3).m146484c(), new C46499t.a("intentSelect", C46503v.m146498b(companion4.m159196a())).m146486e(listM123530q4).m146484c());
        __customerFormContent = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C68408k6.f273984a.m214316a()).m146494a());
        __seeContactUsOptions = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subheading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("customerFormContent", C46503v.m146498b(m40.INSTANCE.m153668a())).m146486e(listM123530q5).m146484c(), new C46499t.a("seeContactUsOptions", C46503v.m146498b(xq4.INSTANCE.m162441a())).m146486e(listM123530q6).m146484c());
        f213098i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166782a() {
        return __root;
    }
}
