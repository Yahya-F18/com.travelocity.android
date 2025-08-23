package h00;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import md0.ef1;
import md0.v33;
import md0.w53;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTranslateReviewQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lh00/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__translateReview", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h00.d */
/* loaded from: classes15.dex */
public final class C31136d {

    /* renamed from: a */
    @NotNull
    public static final C31136d f116677a = new C31136d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __translateReview;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f116680d;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c());
        __translateReview = listM123530q;
        C46499t.a aVar = new C46499t.a("translateReview", w53.INSTANCE.m161585a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160492Q9()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160506R9()).m146463b(new C46464b0("targetLocale")).m146462a(), new C46491p.a(companion2.m160520S9()).m146463b(new C46464b0("reviewId")).m146462a())).m146486e(listM123530q).m146484c());
        f116680d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m92868a() {
        return __root;
    }
}
