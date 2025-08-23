package se;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51165vt;
import md0.C51373wt;
import md0.EnumC51792yt;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingToolbarFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lse/b3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__dialog", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__navigation", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.b3 */
/* loaded from: classes13.dex */
public final class C68288b3 {

    /* renamed from: a */
    @NotNull
    public static final C68288b3 f273340a = new C68288b3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __navigation;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f273344e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingToolbarDialog", C41062e.m123518e("BookingServicingExitDialog")).m146496c(C68275a3.f273273a.m214183a()).m146494a());
        __dialog = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingToolbarNavigation", C41062e.m123518e("BookingServicingToolbarNavigation")).m146496c(C68301c3.f273405a.m214209a()).m146494a());
        __navigation = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("type", EnumC51792yt.INSTANCE.m163033a()).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion.m149368a()).m146484c(), new C46499t.a("dialog", C51165vt.INSTANCE.m161376a()).m146486e(listM123530q).m146484c(), new C46499t.a("navigation", C46503v.m146498b(C51373wt.INSTANCE.m161901a())).m146486e(listM123530q2).m146484c());
        f273344e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214196a() {
        return __root;
    }
}
