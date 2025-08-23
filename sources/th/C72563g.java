package th;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.ef1;
import md0.k52;
import md0.so0;
import md0.sq4;
import md0.v00;
import mq.C52990s2;
import org.jetbrains.annotations.NotNull;
import p016ak.C1233v;
import p288he.C31909k1;
import p405le.C43639b;

/* compiled from: LoyaltySaveYourWayBannerCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lth/g;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__graphic", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__dialogAction", "d", "__egdsRadioGroup", "e", "__egClickStreamAnalytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: th.g */
/* loaded from: classes13.dex */
public final class C72563g {

    /* renamed from: a */
    @NotNull
    public static final C72563g f293030a = new C72563g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialogAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egdsRadioGroup;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egClickStreamAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f293036g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIGraphic", C41063f.m123530q("Icon", "Illustration", "Mark")).m146496c(C52990s2.f212365a.m166475a()).m146494a());
        __graphic = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyDialogWithTrigger", C41062e.m123518e("LoyaltyDialogWithTrigger")).m146496c(C1233v.f6282a.m3778a()).m146494a());
        __dialogAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSRadioGroup", C41063f.m123530q("DirectFeedbackRadioGroup", "EGDSBasicRadioGroup", "EGDSTravelerInfantSeatSelection", "FlightsBaggageRadioButtonGroup", "FlightSelectableAncillary", "FlightSelectableBaggageAncillary", "ProfileRadioButtonGroup")).m146496c(C31909k1.f119935a.m94596a()).m146494a());
        __egdsRadioGroup = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClickstreamAnalyticsData", C41062e.m123518e("ClickstreamAnalyticsData")).m146496c(C43639b.f174753a.m137075a()).m146494a());
        __egClickStreamAnalytics = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("financialAdjustmentId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c(), new C46499t.a("graphic", sq4.INSTANCE.m158149a()).m146486e(listM123530q).m146484c(), new C46499t.a("dialogAction", k52.INSTANCE.m152554a()).m146486e(listM123530q2).m146484c(), new C46499t.a("egdsRadioGroup", C46503v.m146498b(so0.INSTANCE.m158107a())).m146486e(listM123530q3).m146484c(), new C46499t.a("egClickStreamAnalytics", v00.INSTANCE.m159464a()).m146486e(listM123530q4).m146484c());
        f293036g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m228643a() {
        return __root;
    }
}
