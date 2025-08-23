package p645ul;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46834av;
import md0.C47257cv;
import md0.C48710jw;
import md0.bf1;
import md0.ef1;
import md0.l50;
import md0.th1;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;

/* compiled from: CarMapSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lul/p;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__center", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__closeIcon", "d", "__closeAction", "e", "__mapButton", PhoneLaunchActivity.TAG, "__markers", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ul.p */
/* loaded from: classes14.dex */
public final class C75915p {

    /* renamed from: a */
    @NotNull
    public static final C75915p f307556a = new C75915p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __center;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mapButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __markers;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f307563h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Coordinates", C41062e.m123518e("Coordinates")).m146496c(C75906k0.f307498a.m237896a()).m146494a());
        __center = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __closeIcon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAction", C41062e.m123518e("CarAction")).m146496c(C75885a.f307335a.m237875a()).m146494a());
        __closeAction = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarActionableItem", C41062e.m123518e("CarActionableItem")).m146496c(C75887b.f307389a.m237877a()).m146494a());
        __mapButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarMapMarker", C41062e.m123518e("CarItemCardMapMarker")).m146496c(C75913o.f307543a.m237903a()).m146494a());
        __markers = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("center", C46503v.m146498b(l50.INSTANCE.m153105a())).m146486e(listM123530q).m146484c(), new C46499t.a("closeIcon", C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q2).m146484c(), new C46499t.a(DialogElement.JSON_PROPERTY_CLOSE_ACTION, C46503v.m146498b(C46834av.INSTANCE.m147463a())).m146486e(listM123530q3).m146484c(), new C46499t.a("mapButton", C46503v.m146498b(C47257cv.INSTANCE.m148523a())).m146486e(listM123530q4).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("zoomLevel", C46503v.m146498b(bf1.INSTANCE.m147782a())).m146484c(), new C46499t.a("markers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C48710jw.INSTANCE.m152370a())))).m146486e(listM123530q5).m146484c());
        f307563h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m237905a() {
        return __root;
    }
}
