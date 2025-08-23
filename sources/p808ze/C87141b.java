package p808ze;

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
import md0.bq2;
import md0.ef1;
import md0.eq2;
import md0.mm2;
import md0.v33;
import md0.xq2;
import org.jetbrains.annotations.NotNull;
import ye.C85296d;
import ye.C85297e;
import ye.C85309q;

/* compiled from: GiftCardQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lze/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__actions", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__elements", "d", "__giftCard", "e", "__payment", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ze.b */
/* loaded from: classes13.dex */
public final class C87141b {

    /* renamed from: a */
    @NotNull
    public static final C87141b f360217a = new C87141b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elements;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __giftCard;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __payment;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f360223g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentAction", C41063f.m123530q("PaymentApplyErrorMessageFallbackAction", "PaymentGiftCardApplyAction", "PaymentGiftCardClearAction", "PaymentGiftCardRemoveAction", "PaymentHideChallengeSheetAction", "PaymentHideGiftCardSheetAction", "PaymentHideHelpSheetAction", "PaymentHideWarningSheetAction", "PaymentMethodSwitchAction", "PaymentNavigateToExternalLink", "PaymentPublishAnalyticsAction", "PaymentPublishSignalAction", "PaymentShowDialogAction", "PaymentShowErrorMessageAction", "PaymentShowGiftCardSheetAction", "PaymentShowHelpSheetAction", "PaymentShowToastMessageAction", "PaymentShowWarningAction", "PaymentShowWarningSheetAction")).m146496c(C85296d.f351984a.m268082a()).m146494a());
        __actions = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentCard", C41062e.m123518e("PaymentCard")).m146496c(C85297e.f351998a.m268083a()).m146494a(), new C46501u.a("PaymentSheet", C41062e.m123518e("PaymentSheet")).m146496c(C85309q.f352052a.m268095a()).m146494a());
        __elements = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(mm2.INSTANCE.m153925a()))).m146486e(listM123530q).m146484c(), new C46499t.a("elements", C46503v.m146497a(C46503v.m146498b(xq2.INSTANCE.m162437a()))).m146486e(listM123530q2).m146484c());
        __giftCard = listM123530q3;
        C46499t.a aVar = new C46499t.a("giftCard", C46503v.m146498b(eq2.INSTANCE.m149550a()));
        bq2.Companion companion2 = bq2.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m147942b()).m146463b(new C46464b0("giftCardRequest")).m146462a())).m146486e(listM123530q3).m146484c());
        __payment = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("payment", C46503v.m146498b(companion2.m147941a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160559V6()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
        f360223g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m273457a() {
        return __root;
    }
}
