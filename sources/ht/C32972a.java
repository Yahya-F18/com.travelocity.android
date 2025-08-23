package ht;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import fm.C27521d;
import gt.C30640a;
import gt.C30641b;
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
import md0.fx2;
import md0.gx2;
import md0.nw2;
import md0.v33;
import md0.wm0;
import md0.wy2;
import org.jetbrains.annotations.NotNull;
import p288he.C31924o0;

/* compiled from: ProductHeadlineQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lht/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__addressDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__rating", "d", "__featuredMessages", "e", "__highlights", PhoneLaunchActivity.TAG, "__supportingMessages", "g", "__productHeadline", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ht.a */
/* loaded from: classes14.dex */
public final class C32972a {

    /* renamed from: a */
    @NotNull
    public static final C32972a f124299a = new C32972a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __addressDetails;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rating;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __featuredMessages;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __highlights;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __supportingMessages;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productHeadline;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f124307i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductAddressDetails", C41062e.m123518e("ProductAddressDetails")).m146496c(C30640a.f114477a.m91473a()).m146494a());
        __addressDetails = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSIconRating", C41062e.m123518e("EGDSIconRating")).m146496c(C31924o0.f119984a.m94611a()).m146494a());
        __rating = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ProductSupportingMessage", C41063f.m123530q("EGDSGraphicText", "EGDSInlineLink", "EGDSParagraph", "EGDSPlainText", "EGDSStandardBadge", "LoyaltyDialogWithTrigger", "EGDSLoyaltyBadge"));
        C27521d c27521d = C27521d.f101220a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c27521d.m81862a()).m146494a());
        __featuredMessages = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductHeadlineSupportingMessage", C41063f.m123530q("EGDSGraphicText", "EGDSPlainText", "EGDSStandardBadge")).m146496c(C30641b.f114484a.m91474a()).m146494a());
        __highlights = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductSupportingMessage", C41063f.m123530q("EGDSGraphicText", "EGDSInlineLink", "EGDSParagraph", "EGDSPlainText", "EGDSStandardBadge", "LoyaltyDialogWithTrigger", "EGDSLoyaltyBadge")).m146496c(c27521d.m81862a()).m146494a());
        __supportingMessages = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("addressDetails", nw2.INSTANCE.m154704a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("secondary", companion.m149368a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("rating", wm0.INSTANCE.m161805a()).m146486e(listM123530q2).m146484c();
        wy2.Companion companion2 = wy2.INSTANCE;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("featuredMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m161985a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("highlights", C46503v.m146497a(C46503v.m146498b(gx2.INSTANCE.m150768a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("supportingMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m161985a())))).m146486e(listM123530q5).m146484c());
        __productHeadline = listM123530q6;
        C46499t.a aVar2 = new C46499t.a("productHeadline", fx2.INSTANCE.m150216a());
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160963y7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160977z7()).m146463b(new C46464b0("productIdentifier")).m146462a())).m146486e(listM123530q6).m146484c());
        f124307i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m97813a() {
        return __root;
    }
}
