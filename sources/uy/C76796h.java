package uy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.C49901pm;
import md0.C50107qm;
import md0.C50311rm;
import md0.EnumC51616xz;
import md0.bf1;
import md0.ec0;
import md0.ef1;
import md0.n00;
import md0.rm3;
import md0.v33;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p625ty.C74469o;

/* compiled from: PropertyAvailabilityQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Luy/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__beginDate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__endDate", "d", "__defaultStayConstraints", "e", "__configuration", PhoneLaunchActivity.TAG, "__date", "g", "__stayConstraints", "h", "__days", "i", "__propertyAvailabilityCalendars", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uy.h */
/* loaded from: classes15.dex */
public final class C76796h {

    /* renamed from: a */
    @NotNull
    public static final C76796h f311579a = new C76796h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __beginDate;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __endDate;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __defaultStayConstraints;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __configuration;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __date;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stayConstraints;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __days;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyAvailabilityCalendars;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f311589k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Date", C41062e.m123518e("Date"));
        C74469o c74469o = C74469o.f301012a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c74469o.m234520a()).m146494a());
        __beginDate = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(c74469o.m234520a()).m146494a());
        __endDate = listM123530q2;
        bf1.Companion companion2 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("stayIncrementInDays", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("minimumStayInDays", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("maximumStayInDays", C46503v.m146498b(companion2.m147782a())).m146484c());
        __defaultStayConstraints = listM123530q3;
        ec0.Companion companion3 = ec0.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("beginDate", C46503v.m146498b(companion3.m149322a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("endDate", C46503v.m146498b(companion3.m149322a())).m146486e(listM123530q2).m146484c();
        ye1.Companion companion4 = ye1.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("availableByDefault", C46503v.m146498b(companion4.m162790a())).m146484c();
        rm3.Companion companion5 = rm3.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("defaultStayConstraints", C46503v.m146498b(companion5.m156861a())).m146486e(listM123530q3).m146484c();
        EnumC51616xz.Companion companion6 = EnumC51616xz.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a("defaultCheckinValidityAfterEndDate", C46503v.m146498b(companion6.m162566a())).m146484c();
        n00.Companion companion7 = n00.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("defaultCheckoutValidityWhenWithinConstraints", C46503v.m146498b(companion7.m154165a())).m146484c());
        __configuration = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(c74469o.m234520a()).m146494a());
        __date = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("minimumStayInDays", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("maximumStayInDays", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("stayIncrementInDays", C46503v.m146498b(companion2.m147782a())).m146484c());
        __stayConstraints = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("date", C46503v.m146498b(companion3.m149322a())).m146486e(listM123530q5).m146484c(), new C46499t.a("available", C46503v.m146498b(companion4.m162790a())).m146484c(), new C46499t.a("stayConstraints", C46503v.m146498b(companion5.m156861a())).m146486e(listM123530q6).m146484c(), new C46499t.a("checkinValidity", C46503v.m146498b(companion6.m162566a())).m146484c(), new C46499t.a("checkoutValidity", C46503v.m146498b(companion7.m154165a())).m146484c());
        __days = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("configuration", C46503v.m146498b(C50107qm.INSTANCE.m156270a())).m146486e(listM123530q4).m146484c(), new C46499t.a("days", C46503v.m146497a(C46503v.m146498b(C50311rm.INSTANCE.m156853a()))).m146486e(listM123530q7).m146484c());
        __propertyAvailabilityCalendars = listM123530q8;
        C46499t.a aVar2 = new C46499t.a("propertyAvailabilityCalendars", C46503v.m146497a(C46503v.m146498b(C49901pm.INSTANCE.m155708a())));
        v33.Companion companion8 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion8.m160434M7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion8.m160448N7()).m146463b(new C46464b0("dateRange")).m146462a(), new C46491p.a(companion8.m160462O7()).m146463b(new C46464b0("propertyId")).m146462a())).m146486e(listM123530q8).m146484c());
        f311589k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m240594a() {
        return __root;
    }
}
