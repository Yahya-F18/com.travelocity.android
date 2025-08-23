package se;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a02;
import md0.b02;
import md0.c02;
import md0.d02;
import md0.e02;
import md0.ef1;
import md0.ez1;
import md0.xq4;
import md0.yz1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompareSectionFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lse/a4;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__featuresCard", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__mediaRow", "d", "__cells", "e", "__compareRows", PhoneLaunchActivity.TAG, "__viewRow", "g", "__removeRow", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.a4 */
/* loaded from: classes13.dex */
public final class C68276a4 {

    /* renamed from: a */
    @NotNull
    public static final C68276a4 f273276a = new C68276a4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __featuresCard;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mediaRow;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cells;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __compareRows;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __viewRow;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __removeRow;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f273284i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCompareFeaturesCard", C41062e.m123518e("LodgingCompareFeaturesCard")).m146496c(C68585y7.f274879a.m214493a()).m146494a());
        __featuresCard = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCardMediaSection", C41062e.m123518e("LodgingCardMediaSection")).m146496c(C68569x3.f274791a.m214477a()).m146494a());
        __mediaRow = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCompareCell", C41062e.m123518e("LodgingCompareCell")).m146496c(C68545v3.f274681a.m214453a()).m146494a());
        __cells = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("cells", C46503v.m146498b(C46503v.m146497a(yz1.INSTANCE.m163131a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("section", d02.INSTANCE.m148621a()).m146484c(), new C46499t.a("theme", C46503v.m146498b(e02.INSTANCE.m149160a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __compareRows = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(C68302c4.f273409a.m214210a()).m146494a());
        __viewRow = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCompareRemoveAction", C41062e.m123518e("LodgingCompareRemoveAction")).m146496c(C68593z3.f274925a.m214501a()).m146494a());
        __removeRow = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a("featuresCard", a02.INSTANCE.m147007a()).m146486e(listM123530q).m146484c(), new C46499t.a("mediaRow", C46503v.m146497a(ez1.INSTANCE.m149685a())).m146486e(listM123530q2).m146484c(), new C46499t.a("compareRows", C46503v.m146498b(C46503v.m146497a(c02.INSTANCE.m148074a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("viewRow", C46503v.m146497a(xq4.INSTANCE.m162441a())).m146486e(listM123530q5).m146484c(), new C46499t.a("removeRow", C46503v.m146497a(b02.INSTANCE.m147546a())).m146486e(listM123530q6).m146484c(), new C46499t.a("accessibilityHeaderRow", C46503v.m146498b(C46503v.m146497a(companion.m149368a()))).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("propertyIds", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c());
        f273284i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214184a() {
        return __root;
    }
}
