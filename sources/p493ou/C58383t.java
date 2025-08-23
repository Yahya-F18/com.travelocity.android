package p493ou;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ds1;
import md0.ef1;
import md0.hs1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechPurchaseConfirmationDetailsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lou/t;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__footer", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onInsurtechConfirmationNotification", "d", "__notice", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ou.t */
/* loaded from: classes15.dex */
public final class C58383t {

    /* renamed from: a */
    @NotNull
    public static final C58383t f232315a = new C58383t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onInsurtechConfirmationNotification;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __notice;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f232320f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechLegalInformationSection", C41062e.m123518e("InsurtechLegalInformationSection")).m146496c(C58374k.f232262a.m182642a()).m146494a());
        __footer = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechNotificationSection", C41063f.m123530q("InsurtechConfirmationNotification", "InsurtechUrgencySection")).m146496c(C58375l.f232268a.m182643a()).m146494a());
        __onInsurtechConfirmationNotification = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechConfirmationNotification", C41062e.m123518e("InsurtechConfirmationNotification")).m146496c(listM123530q2).m146494a());
        __notice = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("footer", C46503v.m146498b(hs1.INSTANCE.m151220a())).m146486e(listM123530q).m146484c(), new C46499t.a("notice", ds1.INSTANCE.m149043a()).m146486e(listM123530q3).m146484c());
        f232320f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m182651a() {
        return __root;
    }
}
