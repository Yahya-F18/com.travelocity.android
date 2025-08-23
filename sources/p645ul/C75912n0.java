package p645ul;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.EnumC47483dz;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogContentCarPhraseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lul/n0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onCarPhraseText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onCarsRichText", "d", "__onCarActionableItem", "e", "__onCarOfferBadge", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ul.n0 */
/* loaded from: classes14.dex */
public final class C75912n0 {

    /* renamed from: a */
    @NotNull
    public static final C75912n0 f307536a = new C75912n0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCarPhraseText;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCarsRichText;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCarActionableItem;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCarOfferBadge;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f307542g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onCarPhraseText = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("style", EnumC47483dz.INSTANCE.m149136a()).m146484c());
        __onCarsRichText = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarActionableItem", C41062e.m123518e("CarActionableItem")).m146496c(C75887b.f307389a.m237877a()).m146494a());
        __onCarActionableItem = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarOfferBadge", C41062e.m123518e("CarOfferBadge")).m146496c(C75919r.f307592a.m237909a()).m146494a());
        __onCarOfferBadge = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhraseText", C41062e.m123518e("CarPhraseText")).m146496c(listM123518e).m146494a(), new C46501u.a("CarsRichText", C41062e.m123518e("CarsRichText")).m146496c(listM123530q).m146494a(), new C46501u.a("CarActionableItem", C41062e.m123518e("CarActionableItem")).m146496c(listM123530q2).m146494a(), new C46501u.a("CarOfferBadge", C41062e.m123518e("CarOfferBadge")).m146496c(listM123530q3).m146494a());
        f307542g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m237902a() {
        return __root;
    }
}
