package p780yl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46503v;
import md0.C49345mz;
import md0.C49553nz;
import md0.C49974pz;
import md0.ef1;
import md0.qh1;
import md0.v33;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatbotConfigQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lyl/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__auth", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__wrapperUrl", "d", "__version", "e", "__chatbotConfig", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yl.a */
/* loaded from: classes14.dex */
public final class C85695a {

    /* renamed from: a */
    @NotNull
    public static final C85695a f353510a = new C85695a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __auth;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __wrapperUrl;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __version;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __chatbotConfig;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, companion.m149368a()).m146484c(), new C46499t.a("token", companion.m149368a()).m146484c());
        __auth = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __wrapperUrl = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("wrapperUrl", qh1.INSTANCE.m156200a()).m146486e(listM123518e).m146484c());
        __version = listM123518e2;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("auth", C46503v.m146498b(C49345mz.INSTANCE.m154146a())).m146486e(listM123530q).m146484c(), new C46499t.a("version", C46503v.m146498b(C49974pz.INSTANCE.m155897a())).m146486e(listM123518e2).m146484c(), new C46499t.a("channelOriginId", C46503v.m146498b(companion.m149368a())).m146484c());
        __chatbotConfig = listM123530q2;
        C46499t.a aVar = new C46499t.a("chatbotConfig", C49553nz.INSTANCE.m154744a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160621a1()).m146463b(new C46464b0("applicationName")).m146462a(), new C46491p.a(companion2.m160635b1()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160649c1()).m146463b(new C46464b0("intentMessage")).m146462a())).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m269153a() {
        return __root;
    }
}
