package at;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46503v;
import ma.CompiledCondition;
import md0.ef1;
import md0.lz4;
import md0.nx1;
import md0.v33;
import org.jetbrains.annotations.NotNull;

/* compiled from: LatestActivitySignalQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lat/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__latestActivitySignal", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "common-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: at.a */
/* loaded from: classes14.dex */
public final class C5383a {

    /* renamed from: a */
    @NotNull
    public static final C5383a f29113a = new C5383a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __latestActivitySignal;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        lz4.Companion companion2 = lz4.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a("signal", companion2.m153569a()).m146485d(C41062e.m123518e(new CompiledCondition("queryNewField", true))).m146484c(), new C46499t.a("epochMilliSeconds", companion.m149368a()).m146485d(C41062e.m123518e(new CompiledCondition("queryNewField", true))).m146484c(), new C46499t.a("userStateSignal", companion2.m153569a()).m146485d(C41062e.m123518e(new CompiledCondition("queryNewField", false))).m146484c());
        __latestActivitySignal = listM123530q;
        __root = C41062e.m123518e(new C46499t.a("latestActivitySignal", nx1.INSTANCE.m154718a()).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160737i5()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m25074a() {
        return __root;
    }
}
