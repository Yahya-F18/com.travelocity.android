package r10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.bf1;
import md0.ef1;
import md0.jn0;
import org.jetbrains.annotations.NotNull;
import p288he.C31948u0;
import p405le.C43643d;

/* compiled from: EGDSTravelerStepInputFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lr10/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__decreaseAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__decreaseTextTemplate", "d", "__increaseAnalytics", "e", "__increaseTextTemplate", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r10.j */
/* loaded from: classes15.dex */
public final class C63548j {

    /* renamed from: a */
    @NotNull
    public static final C63548j f253451a = new C63548j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __decreaseAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __decreaseTextTemplate;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __increaseAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __increaseTextTemplate;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __decreaseAnalytics = listM123530q;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("EGDSLocalizedText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText"));
        C31948u0 c31948u0 = C31948u0.f120086a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c31948u0.m94635a()).m146494a());
        __decreaseTextTemplate = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __increaseAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSLocalizedText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText")).m146496c(c31948u0.m94635a()).m146494a());
        __increaseTextTemplate = listM123530q4;
        a10.Companion companion2 = a10.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("decreaseAnalytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("decreaseText", companion.m149368a()).m146484c();
        jn0.Companion companion3 = jn0.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("decreaseTextTemplate", companion3.m152239a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("egdsElementId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("increaseAnalytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("increaseText", companion.m149368a()).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("increaseTextTemplate", companion3.m152239a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a(Element.JSON_PROPERTY_KEY, companion.m149368a()).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c();
        bf1.Companion companion4 = bf1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, new C46499t.a("max", companion4.m147782a()).m146484c(), new C46499t.a("min", companion4.m147782a()).m146484c(), new C46499t.a("step", C46503v.m146498b(companion4.m147782a())).m146484c(), new C46499t.a("subLabel", companion.m149368a()).m146484c(), new C46499t.a("value", C46503v.m146498b(companion4.m147782a())).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m197898a() {
        return __root;
    }
}
