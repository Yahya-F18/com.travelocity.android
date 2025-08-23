package p706wj;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.nf2;
import md0.v33;
import md0.wo1;
import org.jetbrains.annotations.NotNull;
import se.C68490qa;

/* compiled from: ShortJourneyLandingNotificationQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lwj/h1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__inlineNotification", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__notification", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.h1 */
/* loaded from: classes13.dex */
public final class C79521h1 {

    /* renamed from: a */
    @NotNull
    public static final C79521h1 f327980a = new C79521h1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inlineNotification;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __notification;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f327984e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("InlineNotification", C41062e.m123518e("InlineNotification")).m146496c(C68490qa.f274384a.m214398a()).m146494a());
        __inlineNotification = listM123530q;
        C46499t.a aVar = new C46499t.a("inlineNotification", C46503v.m146498b(wo1.INSTANCE.m161835a()));
        nf2.Companion companion = nf2.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m154387d()).m146463b(new C46464b0(CarConstants.KEY_LINE_OF_BUSINESS)).m146462a(), new C46491p.a(companion.m154388e()).m146463b(new C46464b0("notificationLocation")).m146462a(), new C46491p.a(companion.m154389f()).m146463b(new C46464b0("optionalContext")).m146462a(), new C46491p.a(companion.m154390g()).m146463b(new C46464b0("optionalPageId")).m146462a(), new C46491p.a(companion.m154391h()).m146463b(new C46464b0("pageLocation")).m146462a())).m146486e(listM123530q).m146484c());
        __notification = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("notification", C46503v.m146498b(companion.m154384a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160724h6()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
        f327984e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250697a() {
        return __root;
    }
}
