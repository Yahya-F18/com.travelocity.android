package se;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.ef1;
import md0.hn0;
import md0.pr4;
import md0.th1;
import md0.tq4;
import md0.uq4;
import md0.vm0;
import md0.vr0;
import md0.wr0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43674s0;
import p405le.C43680x;

/* compiled from: ClaimIncentivesLinkSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lse/j3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__icon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__resource", "d", "__uisPrimeMessages", "e", "__analytics", PhoneLaunchActivity.TAG, "__action", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.j3 */
/* loaded from: classes13.dex */
public final class C68392j3 {

    /* renamed from: a */
    @NotNull
    public static final C68392j3 f273894a = new C68392j3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uisPrimeMessages;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f273901h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("URI", C41063f.m123530q("ClipboardURI", "FBMessengerURI", "GenericURI", "GeoURI", "HttpURI", "MailToURI", "MobileAppURI", "RelativeURI", "SelfReferencedURI", "SMSToURI", "TelURI", "Uri", "WhatsappURI")).m146496c(C43674s0.f174879a.m137110a()).m146494a());
        __resource = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a(UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, C46503v.m146498b(companion.m149368a())).m146484c());
        __uisPrimeMessages = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, vr0.INSTANCE.m161353a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("uisPrimeMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wr0.INSTANCE.m161879a())))).m146486e(listM123530q3).m146484c());
        __analytics = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("resource", C46503v.m146498b(pr4.INSTANCE.m155782a())).m146486e(listM123530q2).m146484c(), new C46499t.a("target", C46503v.m146498b(uq4.INSTANCE.m159326a())).m146484c(), new C46499t.a("analytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q4).m146484c());
        __action = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("disabled", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a("size", C46503v.m146498b(hn0.INSTANCE.m151153a())).m146484c(), new C46499t.a("iconPosition", vm0.INSTANCE.m161258a()).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q).m146484c(), new C46499t.a("action", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q5).m146484c());
        f273901h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214300a() {
        return __root;
    }
}
