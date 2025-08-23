package uy;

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
import md0.d03;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p625ty.C74430h2;

/* compiled from: PropertySpacesQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Luy/o;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__propertySpaces", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__propertySpaces1", "d", "__propertySpaces2", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uy.o */
/* loaded from: classes15.dex */
public final class C76803o {

    /* renamed from: a */
    @NotNull
    public static final C76803o f311616a = new C76803o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertySpaces;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertySpaces1;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertySpaces2;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f311621f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("PropertyContentSectionGroup", C41062e.m123518e("PropertyContentSectionGroup"));
        C74430h2 c74430h2 = C74430h2.f300743a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c74430h2.m234481a()).m146494a());
        __propertySpaces = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyContentSectionGroup", C41062e.m123518e("PropertyContentSectionGroup")).m146496c(c74430h2.m234481a()).m146494a());
        __propertySpaces1 = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyContentSectionGroup", C41062e.m123518e("PropertyContentSectionGroup")).m146496c(c74430h2.m234481a()).m146494a());
        __propertySpaces2 = listM123530q3;
        d03.Companion companion2 = d03.INSTANCE;
        C46499t.a aVar2 = new C46499t.a("propertySpaces", companion2.m148624a());
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41063f.m123530q(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160267A8()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160281B8()).m146463b(new C46464b0("propertyContentType")).m146462a(), new C46491p.a(companion3.m160295C8()).m146463b(new C46464b0("propertyId")).m146462a())).m146486e(listM123530q).m146484c(), new C46499t.a("propertySpaces", companion2.m148624a()).m146482a("detailed").m146483b(C41063f.m123530q(new C46491p.a(companion3.m160267A8()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160281B8()).m146463b("DETAILED").m146462a(), new C46491p.a(companion3.m160295C8()).m146463b(new C46464b0("propertyId")).m146462a())).m146486e(listM123530q2).m146484c(), new C46499t.a("propertySpaces", companion2.m148624a()).m146482a("card").m146483b(C41063f.m123530q(new C46491p.a(companion3.m160267A8()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160281B8()).m146463b("CARD").m146462a(), new C46491p.a(companion3.m160295C8()).m146463b(new C46464b0("propertyId")).m146462a())).m146486e(listM123530q3).m146484c());
        f311621f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m240601a() {
        return __root;
    }
}
