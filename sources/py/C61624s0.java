package py;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bf1;
import md0.ef1;
import md0.p92;
import md0.q92;
import md0.s92;
import md0.t92;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p405le.C43682z;

/* compiled from: MessageResultSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpy/s0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__title", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__subtitle", "d", "__primary", "e", "__secondary", PhoneLaunchActivity.TAG, "__action", "g", "__featuredImage", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py.s0 */
/* loaded from: classes15.dex */
public final class C61624s0 {

    /* renamed from: a */
    @NotNull
    public static final C61624s0 f245098a = new C61624s0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subtitle;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondary;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __featuredImage;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("MessagingResultTitle", C41062e.m123518e("MessagingResultTitle"));
        C61630u0 c61630u0 = C61630u0.f245125a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c61630u0.m192343a()).m146494a());
        __title = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MessagingResultTitle", C41062e.m123518e("MessagingResultTitle")).m146496c(c61630u0.m192343a()).m146494a());
        __subtitle = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("MessagingAction", C41062e.m123518e("MessagingAction"));
        C61627t0 c61627t0 = C61627t0.f245114a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c61627t0.m192340a()).m146494a());
        __primary = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MessagingAction", C41062e.m123518e("MessagingAction")).m146496c(c61627t0.m192340a()).m146494a());
        __secondary = listM123530q4;
        q92.Companion companion2 = q92.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("primary", companion2.m156083a()).m146486e(listM123530q3).m146484c(), new C46499t.a("secondary", companion2.m156083a()).m146486e(listM123530q4).m146484c());
        __action = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a());
        __featuredImage = listM123530q6;
        t92.Companion companion3 = t92.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("title", companion3.m158482a()).m146486e(listM123530q).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion3.m158482a()).m146486e(listM123530q2).m146484c(), new C46499t.a("action", s92.INSTANCE.m157193a()).m146486e(listM123530q5).m146484c(), new C46499t.a(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a("type", p92.INSTANCE.m155479a()).m146484c(), new C46499t.a("featuredImage", xm1.INSTANCE.m162376a()).m146486e(listM123530q6).m146484c(), new C46499t.a("footerText", companion.m149368a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m192337a() {
        return __root;
    }
}
