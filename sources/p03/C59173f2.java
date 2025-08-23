package p03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;
import x03.C81300h0;
import x03.C81320l0;
import x03.C81325m0;
import x03.C81363t3;
import x03.EnumC81359t;
import x03.EnumC81374w;

/* compiled from: StandardLinkSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lp03/f2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__icon", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: p03.f2 */
/* loaded from: classes3.dex */
public final class C59173f2 {

    /* renamed from: a */
    @NotNull
    public static final C59173f2 f235294a = new C59173f2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C59192k1.f235358a.m185160a()).m146494a());
        __action = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C59226t.f235460a.m185194a()).m146494a());
        __icon = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m257161a())).m146484c(), new C46499t.a("size", C46503v.m146498b(EnumC81374w.INSTANCE.m257314a())).m146484c(), new C46499t.a("disabled", C46503v.m146498b(C81300h0.INSTANCE.m257083a())).m146484c(), new C46499t.a("egdsElementId", companion.m257161a()).m146484c(), new C46499t.a("iconPosition", EnumC81359t.INSTANCE.m257276a()).m146484c(), new C46499t.a("action", C46503v.m146498b(C81363t3.INSTANCE.m257285a())).m146486e(listM123530q).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, C81325m0.INSTANCE.m257183a()).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185141a() {
        return __root;
    }
}
