package se;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.ef1;
import md0.fq0;
import md0.kl0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsCreditCardApplicationBasicCheckBoxSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lse/l6;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__label", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.l6 */
/* loaded from: classes13.dex */
public final class C68421l6 {

    /* renamed from: a */
    @NotNull
    public static final C68421l6 f274047a = new C68421l6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __label;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f274050d;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __label = listM123518e;
        C46499t c46499tM146484c = new C46499t.a("description", companion.m149368a()).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("egdsElementId", companion.m149368a()).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("enabled", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("errorMessage", companion.m149368a()).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(fq0.INSTANCE.m150115a())).m146482a("egdsText").m146486e(listM123518e).m146484c(), new C46499t.a("name", companion.m149368a()).m146484c(), new C46499t.a("required", C46503v.m146498b(companion2.m162790a())).m146482a("needed").m146484c(), new C46499t.a("state", C46503v.m146498b(kl0.INSTANCE.m152767a())).m146484c());
        f274050d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214329a() {
        return __root;
    }
}
