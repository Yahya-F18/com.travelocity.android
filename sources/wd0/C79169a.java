package wd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;
import yd0.C85265n0;
import yd0.C85272r;
import yd0.EnumC85269p0;

/* compiled from: CreditCardPaymentFopSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lwd0/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__paymentMethodAttribute", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wd0.a */
/* loaded from: classes17.dex */
public final class C79169a {

    /* renamed from: a */
    @NotNull
    public static final C79169a f326122a = new C79169a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paymentMethodAttribute;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(C85272r.INSTANCE.m268034a())).m146484c(), new C46501u.a("CreditCardPaymentMethodAttribute", C41062e.m123518e("CreditCardPaymentMethodAttribute")).m146496c(C79170b.f326125a.m249589a()).m146494a());
        __paymentMethodAttribute = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("paymentMethod", C46503v.m146498b(EnumC85269p0.INSTANCE.m268027a())).m146484c(), new C46499t.a("paymentMethodAttribute", C46503v.m146498b(C85265n0.INSTANCE.m268006a())).m146486e(listM123530q).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m249588a() {
        return __root;
    }
}
