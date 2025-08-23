package p323ip;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bm0;
import md0.ef1;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailEgdsTextFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lip/p;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onEGDSPlainText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onEGDSStylizedText", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ip.p */
/* loaded from: classes14.dex */
public final class C35280p {

    /* renamed from: a */
    @NotNull
    public static final C35280p f134757a = new C35280p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSPlainText;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSStylizedText;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f134761e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onEGDSPlainText = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("decorative", bm0.INSTANCE.m147872a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", sn3.INSTANCE.m158101a()).m146484c(), new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, tn3.INSTANCE.m158686a()).m146484c(), new C46499t.a("size", companion.m149368a()).m146482a("stylizedSize").m146484c());
        __onEGDSStylizedText = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(listM123518e).m146494a(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(listM123530q).m146494a());
        f134761e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m105500a() {
        return __root;
    }
}
