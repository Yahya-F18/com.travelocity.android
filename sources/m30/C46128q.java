package m30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.cf1;
import md0.dk0;
import md0.ef1;
import md0.gg0;
import md0.hg0;
import md0.ip3;
import md0.wg0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43637a;
import p405le.C43643d;

/* compiled from: TravellerSearchFeedbackSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lm30/q;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__clickEvent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__clickAnalytics", "d", "__clickEvent1", "e", "__clickAction", PhoneLaunchActivity.TAG, "__contextValues", "g", "__callToAction", "h", "__postSubmitDisplay", "i", "__directFeedbackCallToAction", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m30.q */
/* loaded from: classes15.dex */
public final class C46128q {

    /* renamed from: a */
    @NotNull
    public static final C46128q f185188a = new C46128q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickEvent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickEvent1;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAction;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contextValues;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __callToAction;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __postSubmitDisplay;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __directFeedbackCallToAction;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f185198k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGClickstreamEvent", C41062e.m123518e("EGClickstreamEvent"));
        C43637a c43637a = C43637a.f174749a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43637a.m137073a()).m146494a());
        __clickEvent = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __clickAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGClickstreamEvent", C41062e.m123518e("EGClickstreamEvent")).m146496c(c43637a.m137073a()).m146494a());
        __clickEvent1 = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("clickAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q2).m146484c();
        dk0.Companion companion2 = dk0.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("clickEvent", companion2.m148885a()).m146486e(listM123530q3).m146484c());
        __clickAction = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __contextValues = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSInlineLink", C41062e.m123518e("EGDSInlineLink")).m146496c(C46116e.f185121a.m145480a()).m146494a());
        __callToAction = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(C46124m.f185159a.m145488a()).m146494a());
        __postSubmitDisplay = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("promptId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("eager", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a("contextValues", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(cf1.INSTANCE.m148294a())))).m146486e(listM123530q5).m146484c(), new C46499t.a("callToAction", C46503v.m146498b(hg0.INSTANCE.m151047a())).m146486e(listM123530q6).m146484c(), new C46499t.a("postSubmitDisplay", wg0.INSTANCE.m161723a()).m146486e(listM123530q7).m146484c());
        __directFeedbackCallToAction = listM123530q8;
        __root = C41063f.m123530q(new C46499t.a("clickEvent", companion2.m148885a()).m146486e(listM123530q).m146484c(), new C46499t.a("clickAction", ip3.INSTANCE.m151733a()).m146486e(listM123530q4).m146484c(), new C46499t.a("directFeedbackCallToAction", gg0.INSTANCE.m150509a()).m146486e(listM123530q8).m146484c());
        f185198k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m145492a() {
        return __root;
    }
}
