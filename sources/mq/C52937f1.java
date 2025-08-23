package mq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.bf1;
import md0.c71;
import md0.ef1;
import md0.qh1;
import md0.qr4;
import md0.sn3;
import md0.u82;
import md0.xm1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyHeadersSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lmq/f1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightsJourneySubheadingImage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__url1", "d", "__flightsJourneySubheadingMark", "e", "__journeyDurationAndStopsSubheading", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.f1 */
/* loaded from: classes14.dex */
public final class C52937f1 {

    /* renamed from: a */
    @NotNull
    public static final C52937f1 f212142a = new C52937f1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneySubheadingImage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __url1;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneySubheadingMark;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyDurationAndStopsSubheading;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c());
        __flightsJourneySubheadingImage = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __url1 = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", qh1.INSTANCE.m156200a()).m146486e(listM123530q2).m146484c(), new C46499t.a("size", companion.m149368a()).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __flightsJourneySubheadingMark = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("accessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("size", bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", sn3.INSTANCE.m158101a()).m146484c());
        __journeyDurationAndStopsSubheading = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("flightsJourneySubheading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("headingAccessibilityMessage", companion.m149368a()).m146484c(), new C46499t.a("flightsJourneySubheadingImage", xm1.INSTANCE.m162376a()).m146486e(listM123530q).m146484c(), new C46499t.a("flightsJourneySubheadingMark", u82.INSTANCE.m159029a()).m146486e(listM123530q3).m146484c(), new C46499t.a("journeyDurationAndStopsSubheading", c71.INSTANCE.m148166a()).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166422a() {
        return __root;
    }
}
