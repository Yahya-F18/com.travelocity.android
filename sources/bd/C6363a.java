package bd;

import ad.C0655a;
import ad.C0656b;
import ad.C0657c;
import ad.C0658d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.C50523sn;
import md0.C51824yz;
import md0.a00;
import md0.b00;
import md0.c00;
import md0.d00;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutDetailsBookButtonQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lbd/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__defaultButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__buttons", "d", "__checkoutBookButton", "e", "__dialogs", PhoneLaunchActivity.TAG, "__defaultDialog", "g", "__dialogList", "h", "__checkoutBookingDialogGroup", "i", "__checkout", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bd.a */
/* loaded from: classes12.dex */
public final class C6363a {

    /* renamed from: a */
    @NotNull
    public static final C6363a f33163a = new C6363a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __defaultButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttons;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkoutBookButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialogs;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __defaultDialog;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialogList;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkoutBookingDialogGroup;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkout;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f33173k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("CheckoutPrimaryBookButton", C41062e.m123518e("CheckoutPrimaryBookButton"));
        C0658d c0658d = C0658d.f3187a;
        C46501u c46501uM146494a = aVar.m146496c(c0658d.m2075a()).m146494a();
        C46501u.a aVar2 = new C46501u.a("CheckoutExternalBookButton", C41062e.m123518e("CheckoutExternalBookButton"));
        C0657c c0657c = C0657c.f3182a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, c46501uM146494a, aVar2.m146496c(c0657c.m2074a()).m146494a());
        __defaultButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CheckoutPrimaryBookButton", C41062e.m123518e("CheckoutPrimaryBookButton")).m146496c(c0658d.m2075a()).m146494a(), new C46501u.a("CheckoutExternalBookButton", C41062e.m123518e("CheckoutExternalBookButton")).m146496c(c0657c.m2074a()).m146494a());
        __buttons = listM123530q2;
        C51824yz.Companion companion2 = C51824yz.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("defaultButton", C46503v.m146498b(companion2.m163127a())).m146486e(listM123530q).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_BUTTONS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m163127a())))).m146486e(listM123530q2).m146484c());
        __checkoutBookButton = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CheckoutDialog", C41062e.m123518e("CheckoutDialog")).m146496c(C0656b.f3176a.m2073a()).m146494a());
        __dialogs = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("paymentMethod", companion.m149368a()).m146484c(), new C46499t.a("dialogs", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(d00.INSTANCE.m148610a())))).m146486e(listM123530q4).m146484c());
        __defaultDialog = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingDialog", C41062e.m123518e("BookingDialog")).m146496c(C0655a.f3172a.m2072a()).m146494a());
        __dialogList = listM123530q6;
        C50523sn.Companion companion3 = C50523sn.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("defaultDialog", C46503v.m146498b(companion3.m158085a())).m146486e(listM123530q5).m146484c(), new C46499t.a("dialogList", C46503v.m146497a(C46503v.m146498b(companion3.m158085a()))).m146486e(listM123530q6).m146484c());
        __checkoutBookingDialogGroup = listM123530q7;
        C46499t.a aVar3 = new C46499t.a("checkoutBookButton", a00.INSTANCE.m147003a());
        c00.Companion companion4 = c00.INSTANCE;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(aVar3.m146483b(C41062e.m123518e(new C46491p.a(companion4.m148069b()).m146463b(new C46464b0("sessionId")).m146462a())).m146486e(listM123530q3).m146484c(), new C46499t.a("checkoutBookingDialogGroup", b00.INSTANCE.m147535a()).m146483b(C41062e.m123518e(new C46491p.a(companion4.m148070c()).m146463b(new C46464b0("sessionId")).m146462a())).m146486e(listM123530q7).m146484c());
        __checkout = listM123530q8;
        __root = C41062e.m123518e(new C46499t.a("checkout", C46503v.m146498b(companion4.m148068a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160761k1()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q8).m146484c());
        f33173k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m27728a() {
        return __root;
    }
}
