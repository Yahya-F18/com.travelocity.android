package p242fh;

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
import md0.e93;
import md0.ef1;
import md0.rx1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p209eh.C24749n;

/* compiled from: LegalDisclaimerMessageQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lfh/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__disclaimerMessages", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__disclaimerMessagesWithInsurance", "d", "__legal", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fh.a */
/* loaded from: classes13.dex */
public final class C27258a {

    /* renamed from: a */
    @NotNull
    public static final C27258a f99770a = new C27258a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimerMessages;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimerMessagesWithInsurance;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __legal;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f99775f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Section", C41063f.m123530q("LegalCheckBoxSection", "LegalSection"));
        C24749n c24749n = C24749n.f88664a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c24749n.m73428a()).m146494a());
        __disclaimerMessages = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Section", C41063f.m123530q("LegalCheckBoxSection", "LegalSection")).m146496c(c24749n.m73428a()).m146494a());
        __disclaimerMessagesWithInsurance = listM123530q2;
        e93.Companion companion2 = e93.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("disclaimerMessages", C46503v.m146497a(C46503v.m146498b(companion2.m149292a()))).m146486e(listM123530q).m146484c(), new C46499t.a("disclaimerMessagesWithInsurance", C46503v.m146497a(C46503v.m146498b(companion2.m149292a()))).m146486e(listM123530q2).m146484c());
        __legal = listM123530q3;
        C46499t.a aVar2 = new C46499t.a("legal", C46503v.m146498b(rx1.INSTANCE.m157018a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160779l5()).m146463b(new C46464b0("cartId")).m146462a(), new C46491p.a(companion3.m160793m5()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160807n5()).m146463b(new C46464b0("messageId")).m146462a(), new C46491p.a(companion3.m160821o5()).m146463b(new C46464b0("sessionId")).m146462a(), new C46491p.a(companion3.m160835p5()).m146463b(new C46464b0("tripId")).m146462a())).m146486e(listM123530q3).m146484c());
        f99775f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m80795a() {
        return __root;
    }
}
