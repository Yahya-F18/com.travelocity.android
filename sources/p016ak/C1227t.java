package p016ak;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.i10;
import md0.sq4;
import org.jetbrains.annotations.NotNull;
import p405le.C43644d0;
import p405le.C43645e;
import p405le.C43680x;

/* compiled from: LoyaltyBadgeSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lak/t;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__impressionAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onIcon", "d", "__onMark", "e", "__graphic", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak.t */
/* loaded from: classes13.dex */
public final class C1227t {

    /* renamed from: a */
    @NotNull
    public static final C1227t f6246a = new C1227t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMark;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C43645e.f174773a.m137081a()).m146494a());
        __impressionAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __onIcon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(C43644d0.f174770a.m137080a()).m146494a());
        __onMark = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(listM123530q2).m146494a(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(listM123530q3).m146494a());
        __graphic = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("egdsElementId", companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146482a("badgeText").m146484c(), new C46499t.a("theme", companion.m149368a()).m146482a("themeType").m146484c(), new C46499t.a("impressionAnalytics", i10.INSTANCE.m151380a()).m146486e(listM123530q).m146484c(), new C46499t.a("size", companion.m149368a()).m146484c(), new C46499t.a("graphic", sq4.INSTANCE.m158149a()).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3772a() {
        return __root;
    }
}
