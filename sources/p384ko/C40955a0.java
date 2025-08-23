package p384ko;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ao0;
import md0.ef1;
import md0.fq0;
import md0.lq0;
import md0.nq0;
import md0.th1;
import md0.zn0;
import org.jetbrains.annotations.NotNull;
import p288he.C31929p1;

/* compiled from: DiscoveryDetailsListSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lko/a0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__listItems", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onEGDSBulletedList", "d", "__onEGDSTextIconList", "e", "__onEGDSTextStandardListItem", PhoneLaunchActivity.TAG, "__icon", "g", "__onEGDSNestedLevelOneIconListItem", "h", "__items", "i", "__nestedLevelOneList", "j", "__onEGDSTextIconListItem", "k", "__listItems1", "l", "__onEGDSUnorderedList", "m", "__additionalDescription", "n", "__onEGDSTextIconList1", "o", "__list", "p", "__onEnrichedDetailsList", "q", "__onEGDSSpannableList", "r", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ko.a0 */
/* loaded from: classes14.dex */
public final class C40955a0 {

    /* renamed from: a */
    @NotNull
    public static final C40955a0 f159482a = new C40955a0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listItems;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSBulletedList;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSTextIconList;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSTextStandardListItem;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSNestedLevelOneIconListItem;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nestedLevelOneList;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSTextIconListItem;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listItems1;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSUnorderedList;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __additionalDescription;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSTextIconList1;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __list;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEnrichedDetailsList;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSSpannableList;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __listItems = listM123518e;
        nq0.Companion companion2 = nq0.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("listItems", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m154551a())))).m146486e(listM123518e).m146484c());
        __onEGDSBulletedList = listM123518e2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSTextIconList", C41062e.m123518e("EGDSTextIconList"));
        C40958b0 c40958b0 = C40958b0.f159509a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c40958b0.m122813a()).m146494a());
        __onEGDSTextIconList = listM123530q;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onEGDSTextStandardListItem = listM123518e3;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C40970f0.f159562a.m122825a()).m146494a());
        __icon = listM123530q2;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q2).m146484c());
        __onEGDSNestedLevelOneIconListItem = listM123518e4;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSNestedLevelOneIconListItem", C41062e.m123518e("EGDSNestedLevelOneIconListItem")).m146496c(listM123518e4).m146494a());
        __items = listM123530q3;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ao0.INSTANCE.m147372a())))).m146486e(listM123530q3).m146484c());
        __nestedLevelOneList = listM123518e5;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("nestedLevelOneList", zn0.INSTANCE.m163484a()).m146486e(listM123518e5).m146484c());
        __onEGDSTextIconListItem = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextStandardListItem", C41062e.m123518e("EGDSTextStandardListItem")).m146496c(listM123518e3).m146494a(), new C46501u.a("EGDSTextIconListItem", C41062e.m123518e("EGDSTextIconListItem")).m146496c(listM123530q4).m146494a());
        __listItems1 = listM123530q5;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a("listItems", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m154551a())))).m146486e(listM123530q5).m146484c());
        __onEGDSUnorderedList = listM123518e6;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(C40993p.f159666a.m122848a()).m146494a());
        __additionalDescription = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextIconList", C41062e.m123518e("EGDSTextIconList")).m146496c(c40958b0.m122813a()).m146494a());
        __onEGDSTextIconList1 = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextIconList", C41062e.m123518e("EGDSTextIconList")).m146496c(listM123530q7).m146494a());
        __list = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("additionalDescription", fq0.INSTANCE.m150115a()).m146486e(listM123530q6).m146484c(), new C46499t.a("list", lq0.INSTANCE.m153406a()).m146486e(listM123530q8).m146484c());
        __onEnrichedDetailsList = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableList", C41062e.m123518e("EGDSSpannableList")).m146496c(C31929p1.f120000a.m94616a()).m146494a());
        __onEGDSSpannableList = listM123530q10;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBulletedList", C41062e.m123518e("EGDSBulletedList")).m146496c(listM123518e2).m146494a(), new C46501u.a("EGDSTextIconList", C41062e.m123518e("EGDSTextIconList")).m146496c(listM123530q).m146494a(), new C46501u.a("EGDSUnorderedList", C41062e.m123518e("EGDSUnorderedList")).m146496c(listM123518e6).m146494a(), new C46501u.a("EnrichedDetailsList", C41062e.m123518e("EnrichedDetailsList")).m146496c(listM123530q9).m146494a(), new C46501u.a("EGDSSpannableList", C41062e.m123518e("EGDSSpannableList")).m146496c(listM123530q10).m146494a());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122810a() {
        return __root;
    }
}
