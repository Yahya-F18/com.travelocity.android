package p625ty;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.bf1;
import md0.ec0;
import md0.ef1;
import md0.o12;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyCalendarRateSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lty/t1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__date", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.t1 */
/* loaded from: classes15.dex */
public final class C74501t1 {

    /* renamed from: a */
    @NotNull
    public static final C74501t1 f301260a = new C74501t1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __date;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f301263d;

    static {
        bf1.Companion companion = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion.m147782a())).m146484c());
        __date = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("date", C46503v.m146498b(ec0.INSTANCE.m149322a())).m146486e(listM123530q).m146484c();
        ef1.Companion companion2 = ef1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("displayPrice", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("theme", o12.INSTANCE.m154780a()).m146484c());
        f301263d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234552a() {
        return __root;
    }
}
