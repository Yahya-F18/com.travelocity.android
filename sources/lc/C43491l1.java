package lc;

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
import md0.C47561ec;
import md0.C47794fh;
import md0.C47949g7;
import md0.C50025q7;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCustomLinkFormSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Llc/l1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cancelButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__customValidationRules", "d", "__includeDates", "e", "__pageHandle", PhoneLaunchActivity.TAG, "__saveButton", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.l1 */
/* loaded from: classes12.dex */
public final class C43491l1 {

    /* renamed from: a */
    @NotNull
    public static final C43491l1 f173960a = new C43491l1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cancelButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __customValidationRules;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __includeDates;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pageHandle;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveButton;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f173967h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton"));
        C43601z c43601z = C43601z.f174594a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43601z.m137005a()).m146494a());
        __cancelButton = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("errorMessage", C46503v.m146498b(companion.m149368a())).m146484c());
        __customValidationRules = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCheckbox", C41062e.m123518e("AffiliatesCheckbox")).m146496c(C43440f0.f173678a.m136844a()).m146494a());
        __includeDates = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesTextInputField", C41062e.m123518e("AffiliatesTextInputField")).m146496c(C43559t5.f174371a.m136963a()).m146494a());
        __pageHandle = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(c43601z.m137005a()).m146494a());
        __saveButton = listM123530q4;
        C47949g7.Companion companion2 = C47949g7.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("cancelButton", C46503v.m146498b(companion2.m150370a())).m146486e(listM123530q).m146484c(), new C46499t.a("customValidationRules", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47561ec.INSTANCE.m149320a())))).m146486e(listM123518e).m146484c(), new C46499t.a("includeDates", C50025q7.INSTANCE.m156048a()).m146486e(listM123530q2).m146484c(), new C46499t.a("pageHandle", C46503v.m146498b(C47794fh.INSTANCE.m149979a())).m146486e(listM123530q3).m146484c(), new C46499t.a("saveButton", C46503v.m146498b(companion2.m150370a())).m146486e(listM123530q4).m146484c(), new C46499t.a("serviceFailureError", companion.m149368a()).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c());
        f173967h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136895a() {
        return __root;
    }
}
