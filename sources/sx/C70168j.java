package sx;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.ef1;
import md0.sn3;
import md0.tn3;
import md0.ze1;
import md0.zp0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightLegendLabelSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lsx/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__text", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__content", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sx.j */
/* loaded from: classes15.dex */
public final class C70168j {

    /* renamed from: a */
    @NotNull
    public static final C70168j f280868a = new C70168j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __text;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __text = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("size", companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", sn3.INSTANCE.m158101a()).m146484c(), new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, tn3.INSTANCE.m158686a()).m146484c());
        __content = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("normalisedPosition", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c();
        zp0.Companion companion2 = zp0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion2.m163516a())).m146486e(listM123518e).m146484c(), new C46499t.a("content", C46503v.m146498b(companion2.m163516a())).m146486e(listM123530q).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m218877a() {
        return __root;
    }
}
