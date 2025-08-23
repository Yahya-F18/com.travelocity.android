package p03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;
import x03.C81294g;
import x03.C81320l0;
import x03.C81393z3;
import x03.EnumC81279d;

/* compiled from: IdentityImgSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lp03/h0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__thumbnailClickAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: p03.h0 */
/* loaded from: classes3.dex */
public final class C59179h0 {

    /* renamed from: a */
    @NotNull
    public static final C59179h0 f235311a = new C59179h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __thumbnailClickAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C59170f.f235285a.m185138a()).m146494a());
        __thumbnailClickAnalytics = listM123530q;
        __root = C41063f.m123530q(new C46499t.a(ImageElement.JSON_PROPERTY_ASPECT_RATIO, EnumC81279d.INSTANCE.m257012a()).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m257161a())).m146484c(), new C46499t.a("thumbnailClickAnalytics", C81294g.INSTANCE.m257063a()).m146486e(listM123530q).m146484c(), new C46499t.a("url", C46503v.m146498b(C81393z3.INSTANCE.m257361a())).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185147a() {
        return __root;
    }
}
