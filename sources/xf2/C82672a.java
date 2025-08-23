package xf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kz0.Event;
import kz0.ExpediaTravelerPreferenceClosed;
import kz0.Experience;
import lz0.ExpediaTravelerPreferenceDialogPresented;
import lz0.Experience;
import md0.an3;
import org.jetbrains.annotations.NotNull;
import sy.Offer;
import sy.PropertyPrice;
import sy.RatePlan;
import tz2.InterfaceC74590v;

/* compiled from: ETPAnalytics.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e*\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lxf2/a;", "", "<init>", "()V", "Lsy/qt;", "ratePlan", "Ltz2/o;", "experimentProvider", "Lxf2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/qt;Ltz2/o;)Lxf2/b;", "Ltz2/v;", "", "payload", "", "e", "(Ltz2/v;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "b", "(Lsy/qt;)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xf2.a */
/* loaded from: classes19.dex */
public final class C82672a {

    /* renamed from: a */
    @NotNull
    public static final C82672a f341326a = new C82672a();

    /* renamed from: d */
    public static /* synthetic */ void m261143d(C82672a c82672a, InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        c82672a.m261146c(interfaceC74590v, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6 A[PHI: r1
  0x00a6: PHI (r1v5 md0.y13) = (r1v3 md0.y13), (r1v4 md0.y13) binds: [B:28:0x00a4, B:31:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final xf2.C82673b m261144a(@org.jetbrains.annotations.NotNull sy.RatePlan r9, @org.jetbrains.annotations.NotNull tz2.AbstractC74583o r10) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xf2.C82672a.m261144a(sy.qt, tz2.o):xf2.b");
    }

    /* renamed from: b */
    public final boolean m261145b(RatePlan ratePlan) {
        Offer offer;
        Offer.Price price;
        PropertyPrice propertyPrice;
        an3 strikeOutType;
        RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(ratePlan.m221648q());
        return Intrinsics.m123810e((priceDetail == null || (offer = priceDetail.getOffer()) == null || (price = offer.getPrice()) == null || (propertyPrice = price.getPropertyPrice()) == null || (strikeOutType = propertyPrice.getStrikeOutType()) == null) ? null : strikeOutType.name(), PackagesConstants.UDP_LOB);
    }

    /* renamed from: c */
    public final void m261146c(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Event eventM133888a = Event.INSTANCE.m133889a().m133888a();
        Experience.a aVarM133894a = Experience.INSTANCE.m133894a("Product Details");
        aVarM133894a.m133893b("Product Details Lodging Dated");
        interfaceC74590v.track(ExpediaTravelerPreferenceClosed.INSTANCE.m133891a(eventM133888a, aVarM133894a.m133892a()).m133890a(), str);
    }

    /* renamed from: e */
    public final void m261147e(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        lz0.Event eventM143951a = lz0.Event.INSTANCE.m143952a().m143951a();
        Experience.a aVarM143957a = lz0.Experience.INSTANCE.m143957a("Product Details");
        aVarM143957a.m143956b("Product Details Lodging Dated");
        interfaceC74590v.track(ExpediaTravelerPreferenceDialogPresented.INSTANCE.m143954a(eventM143951a, aVarM143957a.m143955a()).m143953a(), str);
    }
}
