package p267gj;

import com.expedia.cars.utils.ReqResponseLog;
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
import md0.C49912po;
import md0.C50118qo;
import md0.C50964ut;
import md0.ef1;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import se.C68288b3;
import se.C68492r;

/* compiled from: BookingServicingCancelConfirmationLoadedMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lgj/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__response", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__toolbar", "d", "__cancelConfirmationLoaded", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gj.h */
/* loaded from: classes13.dex */
public final class C30176h {

    /* renamed from: a */
    @NotNull
    public static final C30176h f112748a = new C30176h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __response;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toolbar;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cancelConfirmationLoaded;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f112753f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingCancelConfirmationResponse", C41063f.m123530q("BookingServicingCancelConfirmationSuccess", "BookingServicingError", "CancelConfirmationError")).m146496c(C68492r.f274405a.m214400a()).m146494a());
        __response = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingToolbar", C41062e.m123518e("BookingServicingToolbar")).m146496c(C68288b3.f273340a.m214196a()).m146494a());
        __toolbar = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a(ReqResponseLog.KEY_RESPONSE, C46503v.m146498b(C50118qo.INSTANCE.m156303a())).m146486e(listM123530q).m146484c(), new C46499t.a("toolbar", C50964ut.INSTANCE.m159361a()).m146486e(listM123530q2).m146484c());
        __cancelConfirmationLoaded = listM123530q3;
        C46499t.a aVar = new C46499t.a("cancelConfirmationLoaded", C46503v.m146498b(C49912po.INSTANCE.m155733a()));
        sd2.Companion companion2 = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m157901u()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m157908v()).m146463b(new C46464b0("criteriaInput")).m146462a())).m146486e(listM123530q3).m146484c());
        f112753f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m90065a() {
        return __root;
    }
}
