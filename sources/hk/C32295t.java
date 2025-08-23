package hk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.dg3;
import md0.ef1;
import md0.eg3;
import md0.fg3;
import md0.yg3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lhk/t;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__smartFormHeading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__elements", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hk.t */
/* loaded from: classes13.dex */
public final class C32295t {

    /* renamed from: a */
    @NotNull
    public static final C32295t f121405a = new C32295t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __smartFormHeading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elements;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f121409e;

    static {
        C46499t c46499tM146484c = new C46499t.a("size", C46503v.m146498b(eg3.INSTANCE.m149403a())).m146484c();
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tag", C46503v.m146498b(fg3.INSTANCE.m149974a())).m146484c());
        __smartFormHeading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SmartFormInput", C41062e.m123518e("SmartFormInput")).m146496c(C32285j.f121354a.m95614a()).m146494a(), new C46501u.a("SmartFormText", C41062e.m123518e("SmartFormText")).m146496c(C32301z.f121433a.m95630a()).m146494a(), new C46501u.a("SmartFormFieldSet", C41062e.m123518e("SmartFormFieldSet")).m146496c(C32283h.f121347a.m95612a()).m146494a(), new C46501u.a("SmartFormCard", C41062e.m123518e("SmartFormCard")).m146496c(C32276b.f121317a.m95605a()).m146494a(), new C46501u.a("SmartFormPrefillSelection", C41062e.m123518e("SmartFormPrefillSelection")).m146496c(C32291p.f121382a.m95620a()).m146494a(), new C46501u.a("SmartFormMergeToggle", C41062e.m123518e("SmartFormMergeToggle")).m146496c(C32286k.f121360a.m95615a()).m146494a(), new C46501u.a("SmartFormSubSection", C41062e.m123518e("SmartFormSubSection")).m146496c(C32299x.f121424a.m95628a()).m146494a());
        __elements = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("smartFormHeading", dg3.INSTANCE.m148843a()).m146486e(listM123530q).m146484c(), new C46499t.a("elements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(yg3.INSTANCE.m162830a())))).m146486e(listM123530q2).m146484c());
        f121409e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m95624a() {
        return __root;
    }
}
