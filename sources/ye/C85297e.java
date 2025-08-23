package ye;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.fp2;
import md0.mm2;
import md0.nq2;
import md0.th1;
import md0.wp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31945t1;
import p405le.C43680x;

/* compiled from: PaymentCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lye/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__card", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__leftIcon", "d", "__cardContent", "e", "__cardActionLinks", PhoneLaunchActivity.TAG, "__clickAction", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ye.e */
/* loaded from: classes13.dex */
public final class C85297e {

    /* renamed from: a */
    @NotNull
    public static final C85297e f351998a = new C85297e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leftIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardContent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardActionLinks;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAction;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f352005h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C31945t1.f120060a.m94632a()).m146494a());
        __card = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __leftIcon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentText", C41062e.m123518e("PaymentText")).m146496c(C85311s.f352062a.m268097a()).m146494a());
        __cardContent = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentLink", C41062e.m123518e("PaymentLink")).m146496c(C85305m.f352035a.m268091a()).m146494a());
        __cardActionLinks = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentAction", C41063f.m123530q("PaymentApplyErrorMessageFallbackAction", "PaymentGiftCardApplyAction", "PaymentGiftCardClearAction", "PaymentGiftCardRemoveAction", "PaymentHideChallengeSheetAction", "PaymentHideGiftCardSheetAction", "PaymentHideHelpSheetAction", "PaymentHideWarningSheetAction", "PaymentMethodSwitchAction", "PaymentNavigateToExternalLink", "PaymentPublishAnalyticsAction", "PaymentPublishSignalAction", "PaymentShowDialogAction", "PaymentShowErrorMessageAction", "PaymentShowGiftCardSheetAction", "PaymentShowHelpSheetAction", "PaymentShowToastMessageAction", "PaymentShowWarningAction", "PaymentShowWarningSheetAction")).m146496c(C85296d.f351984a.m268082a()).m146494a());
        __clickAction = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("card", C46503v.m146498b(wp0.INSTANCE.m161845a())).m146486e(listM123530q).m146484c(), new C46499t.a("leftIcon", th1.INSTANCE.m158586a()).m146486e(listM123530q2).m146484c(), new C46499t.a("cardContent", C46503v.m146497a(C46503v.m146498b(nq2.INSTANCE.m154555a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("cardActionLinks", C46503v.m146497a(C46503v.m146498b(fp2.INSTANCE.m150103a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("clickAction", mm2.INSTANCE.m153925a()).m146486e(listM123530q5).m146484c());
        f352005h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m268083a() {
        return __root;
    }
}
