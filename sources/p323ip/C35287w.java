package p323ip;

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
import md0.dx1;
import md0.ef1;
import md0.mo0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailJourneySectionFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lip/w;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__sectionLabel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onFlightsConnectionInformation", "d", "__onAdditionalInformation", "e", "__journeyConnectionInformation", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ip.w */
/* loaded from: classes14.dex */
public final class C35287w {

    /* renamed from: a */
    @NotNull
    public static final C35287w f134798a = new C35287w();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sectionLabel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsConnectionInformation;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAdditionalInformation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyConnectionInformation;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f134804g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(C35278n.f134749a.m105498a()).m146494a());
        __sectionLabel = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsConnectionInformation", C41062e.m123518e("FlightsConnectionInformation")).m146496c(C35271g.f134704a.m105491a()).m146494a());
        __onFlightsConnectionInformation = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AdditionalInformation", C41062e.m123518e("AdditionalInformation")).m146496c(C35262b.f134669a.m105482a()).m146494a());
        __onAdditionalInformation = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsConnectionInformation", C41062e.m123518e("FlightsConnectionInformation")).m146496c(listM123530q2).m146494a(), new C46501u.a("AdditionalInformation", C41062e.m123518e("AdditionalInformation")).m146496c(listM123530q3).m146494a());
        __journeyConnectionInformation = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("sectionLabel", mo0.INSTANCE.m153949a()).m146486e(listM123530q).m146484c(), new C46499t.a("journeyConnectionInformation", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(dx1.INSTANCE.m149110a())))).m146486e(listM123530q4).m146484c());
        f134804g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m105507a() {
        return __root;
    }
}
