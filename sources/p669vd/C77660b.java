package p669vd;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import md0.ef1;
import md0.lq4;
import md0.rj3;
import md0.sd2;
import md0.wj3;
import md0.zq0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SavePublicProfileSettingsMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvd/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__toast", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", "__onSocialConnectionsSaveProfileSettingsSuccessResponse", "e", "__error", PhoneLaunchActivity.TAG, "__onSocialConnectionsSaveProfileSettingsFailureResponse", "g", "__savePublicProfileSettings", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vd.b */
/* loaded from: classes12.dex */
public final class C77660b {

    /* renamed from: a */
    @NotNull
    public static final C77660b f316728a = new C77660b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toast;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onSocialConnectionsSaveProfileSettingsSuccessResponse;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __error;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onSocialConnectionsSaveProfileSettingsFailureResponse;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __savePublicProfileSettings;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f316736i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __toast = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("toast", C46503v.m146498b(zq0.INSTANCE.m163532a())).m146486e(listM123518e).m146484c());
        __action = listM123518e2;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("action", C46503v.m146498b(wj3.INSTANCE.m161765a())).m146486e(listM123518e2).m146484c());
        __onSocialConnectionsSaveProfileSettingsSuccessResponse = listM123530q;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c());
        __error = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("error", C46503v.m146498b(lq4.INSTANCE.m153418a())).m146486e(listM123518e3).m146484c());
        __onSocialConnectionsSaveProfileSettingsFailureResponse = listM123518e4;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SocialConnectionsSaveProfileSettingsSuccessResponse", C41062e.m123518e("SocialConnectionsSaveProfileSettingsSuccessResponse")).m146496c(listM123530q).m146494a(), new C46501u.a("SocialConnectionsSaveProfileSettingsFailureResponse", C41062e.m123518e("SocialConnectionsSaveProfileSettingsFailureResponse")).m146496c(listM123518e4).m146494a());
        __savePublicProfileSettings = listM123530q2;
        C46499t.a aVar = new C46499t.a("savePublicProfileSettings", C46503v.m146498b(rj3.INSTANCE.m156817a()));
        sd2.Companion companion2 = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m157634F3()).m146463b(new C46464b0("clientContext")).m146462a(), new C46491p.a(companion2.m157641G3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m157648H3()).m146463b(new C46464b0(ReqResponseLog.KEY_REQUEST)).m146462a())).m146486e(listM123530q2).m146484c());
        f316736i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m243599a() {
        return __root;
    }
}
