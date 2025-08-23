package p413lo;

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
import md0.di0;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p384ko.C40986l0;

/* compiled from: DiscoveryRecentActivityModuleQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Llo/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__recentActivitiesModule", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lo.c */
/* loaded from: classes14.dex */
public final class C44437c {

    /* renamed from: a */
    @NotNull
    public static final C44437c f178418a = new C44437c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __recentActivitiesModule;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("DiscoveryItemsGroup", C41062e.m123518e("DiscoveryItemsGroup")).m146496c(C40986l0.f159630a.m122841a()).m146494a());
        __recentActivitiesModule = listM123530q;
        C46499t.a aVar = new C46499t.a("recentActivitiesModule", di0.INSTANCE.m148862a());
        v33.Companion companion = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m160393J8()).m146463b(new C46464b0("containerType")).m146462a(), new C46491p.a(companion.m160407K8()).m146463b(new C46464b0("cardContentSize")).m146462a(), new C46491p.a(companion.m160421L8()).m146463b(new C46464b0("ctx")).m146462a(), new C46491p.a(companion.m160435M8()).m146463b(new C46464b0("recentActivityContext")).m146462a(), new C46491p.a(companion.m160449N8()).m146463b(new C46464b0("regionId")).m146462a(), new C46491p.a(companion.m160463O8()).m146463b(new C46464b0("typeFilter")).m146462a())).m146486e(listM123530q).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m139886a() {
        return __root;
    }
}
