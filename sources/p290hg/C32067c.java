package p290hg;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.cb2;
import md0.ef1;
import md0.ic2;
import md0.ja2;
import md0.ka2;
import md0.ma2;
import md0.na2;
import md0.nw0;
import md0.qr4;
import md0.rr4;
import md0.ya2;
import org.jetbrains.annotations.NotNull;
import p790yw.C86225g;

/* compiled from: PrepareCheckoutResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lhg/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__primary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__secondaries", "d", "__onMishopUIDialogErrorElement", "e", "__elements", PhoneLaunchActivity.TAG, "__content", "g", "__onMishopUIDialogHomeButton", "h", "__onMishopUIDialogRetryButton", "i", "__buttons", "j", "__footer", "k", "__failureDialog", "l", "__onCheckoutFailureReason", "m", "__failureReason", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hg.c */
/* loaded from: classes13.dex */
public final class C32067c {

    /* renamed from: a */
    @NotNull
    public static final C32067c f120552a = new C32067c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIDialogErrorElement;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elements;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIDialogHomeButton;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIDialogRetryButton;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttons;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __failureDialog;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCheckoutFailureReason;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __failureReason;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __primary = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __secondaries = listM123518e2;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(ya2.INSTANCE.m162736a())).m146486e(listM123518e).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ic2.INSTANCE.m151548a())))).m146486e(listM123518e2).m146484c());
        __onMishopUIDialogErrorElement = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIDialogErrorElement", C41062e.m123518e("MishopUIDialogErrorElement")).m146496c(listM123530q).m146494a());
        __elements = listM123530q2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("elements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ka2.INSTANCE.m152623a())))).m146486e(listM123530q2).m146484c());
        __content = listM123518e3;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("MishopUIDialogFooterButton", C41063f.m123530q("MishopUIDialogCloseButton", "MishopUIDialogHomeButton", "MishopUIDialogRetryButton"));
        C86225g c86225g = C86225g.f355901a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c86225g.m270700a()).m146494a());
        __onMishopUIDialogHomeButton = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIDialogFooterButton", C41063f.m123530q("MishopUIDialogCloseButton", "MishopUIDialogHomeButton", "MishopUIDialogRetryButton")).m146496c(c86225g.m270700a()).m146494a());
        __onMishopUIDialogRetryButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIDialogHomeButton", C41062e.m123518e("MishopUIDialogHomeButton")).m146496c(listM123530q3).m146494a(), new C46501u.a("MishopUIDialogRetryButton", C41062e.m123518e("MishopUIDialogRetryButton")).m146496c(listM123530q4).m146494a());
        __buttons = listM123530q5;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a(OTUXParamsKeys.OT_UX_BUTTONS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(na2.INSTANCE.m154309a())))).m146486e(listM123530q5).m146484c());
        __footer = listM123518e4;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(ja2.INSTANCE.m152056a())).m146486e(listM123518e3).m146484c(), new C46499t.a("footer", C46503v.m146498b(ma2.INSTANCE.m153761a())).m146486e(listM123518e4).m146484c());
        __failureDialog = listM123530q6;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("failureDialog", C46503v.m146498b(cb2.INSTANCE.m148240a())).m146486e(listM123530q6).m146484c());
        __onCheckoutFailureReason = listM123518e5;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CheckoutFailureReason", C41062e.m123518e("CheckoutFailureReason")).m146496c(listM123518e5).m146494a());
        __failureReason = listM123530q7;
        __root = C41063f.m123530q(new C46499t.a(PackagesConstants.PACKAGES_CHECKOUT_URL, qr4.INSTANCE.m156363a()).m146484c(), new C46499t.a("failureReason", nw0.INSTANCE.m154700a()).m146486e(listM123530q7).m146484c(), new C46499t.a("tripId", rr4.INSTANCE.m156934a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m94950a() {
        return __root;
    }
}
