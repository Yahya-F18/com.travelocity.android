package je;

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
import md0.jr0;
import org.jetbrains.annotations.NotNull;
import r10.C63541c;

/* compiled from: EgdsOpenTravelerSelectorActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lje/f;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__travelerSelector", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: je.f */
/* loaded from: classes12.dex */
public final class C36545f {

    /* renamed from: a */
    @NotNull
    public static final C36545f f140162a = new C36545f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelerSelector;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("EGDSTravelerSelector", C41063f.m123530q("EGDSBasicTravelerSelector", "EGDSRoomsTravelerSelector")).m146496c(C36551l.f140191a.m109186a()).m146494a(), new C46501u.a("EGDSRoomsTravelerSelector", C41062e.m123518e("EGDSRoomsTravelerSelector")).m146496c(C36547h.f140167a.m109182a()).m146494a(), new C46501u.a("EGDSBasicTravelerSelector", C41062e.m123518e("EGDSBasicTravelerSelector")).m146496c(C63541c.f253411a.m197891a()).m146494a());
        __travelerSelector = listM123530q;
        __root = C41062e.m123518e(new C46499t.a("travelerSelector", C46503v.m146498b(jr0.INSTANCE.m152294a())).m146486e(listM123530q).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m109180a() {
        return __root;
    }
}
