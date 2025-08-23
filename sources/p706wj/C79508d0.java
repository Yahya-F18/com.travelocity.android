package p706wj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.ja0;
import md0.sd2;
import md0.w90;
import md0.z60;
import org.jetbrains.annotations.NotNull;
import se.C68393j4;

/* compiled from: CreditCardPrefillSendTextMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lwj/d0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__creditCardApplicationFormError", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__creditCardPrefillSendText", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.d0 */
/* loaded from: classes13.dex */
public final class C79508d0 {

    /* renamed from: a */
    @NotNull
    public static final C79508d0 f327858a = new C79508d0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __creditCardApplicationFormError;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __creditCardPrefillSendText;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f327862e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("CreditCardApplicationFormError", C41062e.m123518e("CreditCardApplicationFormError")).m146496c(C68393j4.f273902a.m214301a()).m146494a());
        __creditCardApplicationFormError = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("creditCardApplicationFormError", z60.INSTANCE.m163244a()).m146486e(listM123530q).m146484c(), new C46499t.a("nextScreen", ja0.INSTANCE.m152051a()).m146484c());
        __creditCardPrefillSendText = listM123530q2;
        C46499t.a aVar = new C46499t.a("creditCardPrefillSendText", C46503v.m146498b(w90.INSTANCE.m161631a()));
        sd2.Companion companion = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m157631F0()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m157638G0()).m146463b(new C46464b0("input")).m146462a())).m146486e(listM123530q2).m146484c());
        f327862e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250684a() {
        return __root;
    }
}
