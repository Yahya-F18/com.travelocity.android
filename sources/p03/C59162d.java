package p03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;
import x03.C81290f0;
import x03.C81294g;
import x03.C81300h0;
import x03.C81320l0;
import x03.EnumC81339p;

/* compiled from: CheckBoxSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lp03/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__label", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__checkedAnalytics", "d", "__uncheckedAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: p03.d */
/* loaded from: classes3.dex */
public final class C59162d {

    /* renamed from: a */
    @NotNull
    public static final C59162d f235249a = new C59162d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __label;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkedAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uncheckedAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(C59228t1.f235464a.m185196a()).m146494a(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(C59169e2.f235282a.m185137a()).m146494a());
        __label = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C59170f c59170f = C59170f.f235285a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c59170f.m185138a()).m146494a());
        __checkedAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c59170f.m185138a()).m146494a());
        __uncheckedAnalytics = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("egdsElementId", companion.m257161a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("name", companion.m257161a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("state", C46503v.m146498b(EnumC81339p.INSTANCE.m257224a())).m146484c();
        C81300h0.Companion companion2 = C81300h0.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("enabled", C46503v.m146498b(companion2.m257083a())).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("required", C46503v.m146498b(companion2.m257083a())).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(C81290f0.INSTANCE.m257049a())).m146482a("egdsTextLabel").m146486e(listM123530q).m146484c();
        C81294g.Companion companion3 = C81294g.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("checkedAnalytics", companion3.m257063a()).m146486e(listM123530q2).m146484c(), new C46499t.a("uncheckedAnalytics", companion3.m257063a()).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185130a() {
        return __root;
    }
}
