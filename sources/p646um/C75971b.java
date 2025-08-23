package p646um;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51324wk;
import md0.bs4;
import md0.ef1;
import md0.lv4;
import md0.nv4;
import md0.os4;
import org.jetbrains.annotations.NotNull;
import p253fy.C28528z;

/* compiled from: GenerateUploadUrlErrorResponseFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lum/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__accountTakeOverWidgets", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__errorFields", "d", "__errorSummary", "e", "__clickstreamAnalytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: um.b */
/* loaded from: classes14.dex */
public final class C75971b {

    /* renamed from: a */
    @NotNull
    public static final C75971b f307876a = new C75971b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accountTakeOverWidgets;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorFields;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorSummary;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickstreamAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f307882g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileAccountTakeOverWidget", C41063f.m123530q("UniversalProfileAccountTakeOverCaptchaWidget", "UniversalProfileAccountTakeOverCsrfWidget")).m146496c(C76003j.f308029a.m238076a()).m146494a());
        __accountTakeOverWidgets = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileErrorField", C41062e.m123518e("UniversalProfileErrorField")).m146496c(C75985e1.f307948a.m238058a()).m146494a());
        __errorFields = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileErrorSummary", C41062e.m123518e("UniversalProfileErrorSummary")).m146496c(C28528z.f105876a.m84967a()).m146494a());
        __errorSummary = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("payload", C46503v.m146498b(C51324wk.INSTANCE.m161773a())).m146484c());
        __clickstreamAnalytics = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("accountTakeOverWidgets", C46503v.m146497a(C46503v.m146498b(bs4.INSTANCE.m147971a()))).m146486e(listM123530q).m146484c(), new C46499t.a("errorFields", C46503v.m146497a(C46503v.m146498b(lv4.INSTANCE.m153506a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("errorSummary", nv4.INSTANCE.m154696a()).m146486e(listM123530q3).m146484c(), new C46499t.a("clickstreamAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(os4.INSTANCE.m155200a())))).m146486e(listM123530q4).m146484c());
        f307882g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m238044a() {
        return __root;
    }
}
