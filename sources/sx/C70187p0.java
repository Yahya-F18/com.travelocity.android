package sx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.fv2;
import md0.gv2;
import md0.hv2;
import md0.jv2;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalInformationPopoverGridSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b0\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lsx/p0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onPriceLineHeading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onPriceLineText", "d", "__primaryMessage", "e", "__name", PhoneLaunchActivity.TAG, "__header", "g", "__onPriceLineHeading1", "h", "__onPriceLineText1", "i", "__primaryMessage1", "j", "__onPriceLineHeading2", "k", "__onPriceLineText2", "l", "__secondaryMessages", "m", "__name1", "n", "__onPriceLineHeading3", "o", "__onPriceLineText3", "p", "__primaryMessage2", "q", "__onPriceLineHeading4", "r", "__onPriceLineText4", "s", "__secondaryMessages1", "t", "__enrichedValue", "u", "__items", Defaults.ABLY_VERSION_PARAM, "__subSections", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sx.p0 */
/* loaded from: classes15.dex */
public final class C70187p0 {

    /* renamed from: a */
    @NotNull
    public static final C70187p0 f280965a = new C70187p0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPriceLineHeading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPriceLineText;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryMessage;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __name;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPriceLineHeading1;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPriceLineText1;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryMessage1;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPriceLineHeading2;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPriceLineText2;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaryMessages;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __name1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPriceLineHeading3;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPriceLineText3;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryMessage2;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPriceLineHeading4;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPriceLineText4;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaryMessages1;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __enrichedValue;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subSections;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c());
        __onPriceLineHeading = listM123518e;
        C46499t c46499tM146484c = new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c();
        sn3.Companion companion2 = sn3.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("theme", companion2.m158101a()).m146484c();
        tn3.Companion companion3 = tn3.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, companion3.m158686a()).m146484c());
        __onPriceLineText = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceLineHeading", C41062e.m123518e("PriceLineHeading")).m146496c(listM123518e).m146494a(), new C46501u.a("PriceLineText", C41062e.m123518e("PriceLineText")).m146496c(listM123530q).m146494a());
        __primaryMessage = listM123530q2;
        hv2.Companion companion4 = hv2.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("primaryMessage", C46503v.m146498b(companion4.m151273a())).m146486e(listM123530q2).m146484c());
        __name = listM123518e2;
        gv2.Companion companion5 = gv2.INSTANCE;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("name", C46503v.m146498b(companion5.m150741a())).m146486e(listM123518e2).m146484c());
        __header = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c());
        __onPriceLineHeading1 = listM123518e4;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", companion2.m158101a()).m146484c(), new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, companion3.m158686a()).m146484c());
        __onPriceLineText1 = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceLineHeading", C41062e.m123518e("PriceLineHeading")).m146496c(listM123518e4).m146494a(), new C46501u.a("PriceLineText", C41062e.m123518e("PriceLineText")).m146496c(listM123530q3).m146494a());
        __primaryMessage1 = listM123530q4;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c());
        __onPriceLineHeading2 = listM123518e5;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", companion2.m158101a()).m146484c(), new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, companion3.m158686a()).m146484c());
        __onPriceLineText2 = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceLineHeading", C41062e.m123518e("PriceLineHeading")).m146496c(listM123518e5).m146494a(), new C46501u.a("PriceLineText", C41062e.m123518e("PriceLineText")).m146496c(listM123530q5).m146494a());
        __secondaryMessages = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("primaryMessage", C46503v.m146498b(companion4.m151273a())).m146486e(listM123530q4).m146484c(), new C46499t.a("secondaryMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m151273a())))).m146486e(listM123530q6).m146484c());
        __name1 = listM123530q7;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c());
        __onPriceLineHeading3 = listM123518e6;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", companion2.m158101a()).m146484c(), new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, companion3.m158686a()).m146484c());
        __onPriceLineText3 = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceLineHeading", C41062e.m123518e("PriceLineHeading")).m146496c(listM123518e6).m146494a(), new C46501u.a("PriceLineText", C41062e.m123518e("PriceLineText")).m146496c(listM123530q8).m146494a());
        __primaryMessage2 = listM123530q9;
        List<AbstractC46511z> listM123518e7 = C41062e.m123518e(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c());
        __onPriceLineHeading4 = listM123518e7;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", companion2.m158101a()).m146484c(), new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, companion3.m158686a()).m146484c());
        __onPriceLineText4 = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceLineHeading", C41062e.m123518e("PriceLineHeading")).m146496c(listM123518e7).m146494a(), new C46501u.a("PriceLineText", C41062e.m123518e("PriceLineText")).m146496c(listM123530q10).m146494a());
        __secondaryMessages1 = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("primaryMessage", C46503v.m146498b(companion4.m151273a())).m146486e(listM123530q9).m146484c(), new C46499t.a("secondaryMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m151273a())))).m146486e(listM123530q11).m146484c());
        __enrichedValue = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("name", C46503v.m146498b(companion5.m150741a())).m146486e(listM123530q7).m146484c(), new C46499t.a("enrichedValue", companion5.m150741a()).m146486e(listM123530q12).m146484c());
        __items = listM123530q13;
        fv2.Companion companion6 = fv2.INSTANCE;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("header", companion6.m150180a()).m146486e(listM123518e3).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m150180a())))).m146486e(listM123530q13).m146484c());
        __subSections = listM123530q14;
        __root = C41062e.m123518e(new C46499t.a("subSections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(jv2.INSTANCE.m152364a())))).m146486e(listM123530q14).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m218896a() {
        return __root;
    }
}
