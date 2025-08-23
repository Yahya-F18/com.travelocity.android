package p706wj;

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
import md0.b70;
import md0.b90;
import md0.bo0;
import md0.c70;
import md0.ef1;
import md0.k90;
import md0.n70;
import md0.pa0;
import md0.t70;
import md0.v33;
import md0.x60;
import org.jetbrains.annotations.NotNull;
import se.C68329e5;
import se.C68342f5;
import se.C68367h4;
import se.C68406k4;
import se.C68419l4;
import se.C68447n6;
import se.C68594z4;

/* compiled from: CreditCardApplicationPrefillScreenQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lwj/s;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__header", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__inactivityAndTimeout", "d", "__phoneNumber", "e", "__phoneNumberDescriptionExpando", PhoneLaunchActivity.TAG, "__ssnItinInputField", "g", "__buttons", "h", "__earlyExitDialog", "i", "__creditCardApplicationPrefillScreen", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.s */
/* loaded from: classes13.dex */
public final class C79550s {

    /* renamed from: a */
    @NotNull
    public static final C79550s f328238a = new C79550s();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inactivityAndTimeout;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __phoneNumber;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __phoneNumberDescriptionExpando;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ssnItinInputField;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttons;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __earlyExitDialog;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __creditCardApplicationPrefillScreen;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f328248k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardApplicationFormHeader", C41063f.m123530q("CreditCardApplicationBanner", "CreditCardApplicationBenefitHeader")).m146496c(C68406k4.f273977a.m214314a()).m146494a());
        __header = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardApplicationInactivityAndTimeout", C41062e.m123518e("CreditCardApplicationInactivityAndTimeout")).m146496c(C68342f5.f273626a.m214250a()).m146494a());
        __inactivityAndTimeout = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardApplicationFormMaskedNumberInputField", C41062e.m123518e("CreditCardApplicationFormMaskedNumberInputField")).m146496c(C68419l4.f274040a.m214327a()).m146494a());
        __phoneNumber = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardExpandoPeek", C41062e.m123518e("CreditCardExpandoPeek")).m146496c(C68329e5.f273555a.m214237a()).m146494a());
        __phoneNumberDescriptionExpando = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSNumberInputField", C41062e.m123518e("EGDSNumberInputField")).m146496c(C68447n6.f274179a.m214355a()).m146494a());
        __ssnItinInputField = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardCtaButton", C41062e.m123518e("CreditCardCtaButton")).m146496c(C68594z4.f274929a.m214502a()).m146494a());
        __buttons = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardApplicationEarlyExitDialog", C41062e.m123518e("CreditCardApplicationEarlyExitDialog")).m146496c(C68367h4.f273756a.m214275a()).m146494a());
        __earlyExitDialog = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("acquisitionId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("toolbarTitle", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("header", C46503v.m146498b(b70.INSTANCE.m147676a())).m146486e(listM123530q).m146484c(), new C46499t.a("cardType", C46503v.m146498b(pa0.INSTANCE.m155491a())).m146484c(), new C46499t.a("inactivityAndTimeout", C46503v.m146498b(n70.INSTANCE.m154269a())).m146486e(listM123530q2).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subtitles", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("phoneNumber", C46503v.m146498b(c70.INSTANCE.m148164a())).m146486e(listM123530q3).m146484c(), new C46499t.a("phoneNumberDescriptionExpando", C46503v.m146498b(k90.INSTANCE.m152599a())).m146486e(listM123530q4).m146484c(), new C46499t.a("ssnItinInputField", C46503v.m146498b(bo0.INSTANCE.m147908a())).m146486e(listM123530q5).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_BUTTONS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(b90.INSTANCE.m147704a())))).m146486e(listM123530q6).m146484c(), new C46499t.a("earlyExitDialog", C46503v.m146498b(x60.INSTANCE.m162138a())).m146486e(listM123530q7).m146484c());
        __creditCardApplicationPrefillScreen = listM123530q8;
        C46499t.a aVar = new C46499t.a("creditCardApplicationPrefillScreen", t70.INSTANCE.m158430a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160762k2()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160776l2()).m146463b(new C46464b0("input")).m146462a())).m146486e(listM123530q8).m146484c());
        f328248k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250726a() {
        return __root;
    }
}
