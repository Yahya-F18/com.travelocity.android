package p349jh;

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
import md0.lq0;
import md0.nq0;
import md0.qq0;
import org.jetbrains.annotations.NotNull;
import p288he.C31902i2;

/* compiled from: DealsBodySectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ljh/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__listItems", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onEGDSUnorderedList", "d", "__items", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh.c */
/* loaded from: classes13.dex */
public final class C36613c {

    /* renamed from: a */
    @NotNull
    public static final C36613c f140556a = new C36613c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listItems;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSUnorderedList;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextStandardListItem", C41062e.m123518e("EGDSTextStandardListItem")).m146496c(C31902i2.f119913a.m94589a()).m146494a());
        __listItems = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("listItems", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(nq0.INSTANCE.m154551a())))).m146486e(listM123530q).m146484c());
        __onEGDSUnorderedList = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSUnorderedList", C41062e.m123518e("EGDSUnorderedList")).m146496c(listM123518e).m146494a(), new C46499t.a("size", qq0.INSTANCE.m156338a()).m146484c());
        __items = listM123530q2;
        __root = C41062e.m123518e(new C46499t.a("items", C46503v.m146498b(lq0.INSTANCE.m153406a())).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m109414a() {
        return __root;
    }
}
