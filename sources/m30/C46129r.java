package m30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.ip3;
import md0.kp3;
import md0.kq0;
import md0.rp3;
import org.jetbrains.annotations.NotNull;
import p288he.C31882d2;

/* compiled from: TravellerSearchInputSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lm30/r;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__searchButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__inputAction", "d", "__textInput", "e", "__searchInputField", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m30.r */
/* loaded from: classes15.dex */
public final class C46129r {

    /* renamed from: a */
    @NotNull
    public static final C46129r f185199a = new C46129r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inputAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __textInput;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchInputField;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f185205g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TravellerSearchButton", C41062e.m123518e("TravellerSearchButton")).m146496c(C46122k.f185150a.m145486a()).m146494a());
        __searchButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TravellerClickAction", C41062e.m123518e("TravellerClickAction")).m146496c(C46112a.f185099a.m145476a()).m146494a());
        __inputAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextInputField", C41062e.m123518e("EGDSTextInputField")).m146496c(C31882d2.f119850a.m94569a()).m146494a());
        __textInput = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("inputAction", ip3.INSTANCE.m151733a()).m146486e(listM123530q2).m146484c(), new C46499t.a("textInput", C46503v.m146498b(kq0.INSTANCE.m152845a())).m146486e(listM123530q3).m146484c());
        __searchInputField = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("searchButton", C46503v.m146498b(kp3.INSTANCE.m152839a())).m146486e(listM123530q).m146484c(), new C46499t.a("searchInputField", C46503v.m146498b(rp3.INSTANCE.m156902a())).m146486e(listM123530q4).m146484c());
        f185205g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m145493a() {
        return __root;
    }
}
