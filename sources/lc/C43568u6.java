package lc;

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
import md0.C46968bh;
import md0.C47123c7;
import md0.C47331d7;
import md0.C47533e7;
import md0.C47584eg;
import md0.C47739f7;
import md0.C47788fg;
import md0.C47794fh;
import md0.C47949g7;
import md0.C51449x6;
import md0.ef1;
import md0.pk0;
import md0.th1;
import md0.uk0;
import org.jetbrains.annotations.NotNull;
import p288he.C31899i;
import p288he.C31923o;
import p405le.C43680x;

/* compiled from: CreateCollectionFormSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Llc/u6;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__nameField", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__descriptionField", "d", "__dismissButton", "e", "__inlineContent", PhoneLaunchActivity.TAG, "__formDescription", "g", "__saveButton", "h", "__content", "i", "__icon", "j", "__analytics", "k", "__selectionAction", "l", "__inputOptions", "m", "__input", "n", "__analytics1", "o", "__selectionAction1", "p", "__visibilityField", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.u6 */
/* loaded from: classes12.dex */
public final class C43568u6 {

    /* renamed from: a */
    @NotNull
    public static final C43568u6 f174409a = new C43568u6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nameField;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __descriptionField;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismissButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inlineContent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __formDescription;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveButton;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectionAction;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inputOptions;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __input;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics1;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectionAction1;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __visibilityField;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: r */
    public static final int f174426r;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesTextInputField", C41062e.m123518e("AffiliatesTextInputField")).m146496c(C43546s0.f174296a.m136950a()).m146494a());
        __nameField = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesTextAreaField", C41062e.m123518e("AffiliatesTextAreaField")).m146496c(C43457h.f173772a.m136861a()).m146494a());
        __descriptionField = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton"));
        C43412c c43412c = C43412c.f173525a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43412c.m136816a()).m146494a());
        __dismissButton = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __inlineContent = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("inlineContent", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47788fg.INSTANCE.m149963a())))).m146486e(listM123518e).m146484c());
        __formDescription = listM123518e2;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(c43412c.m136816a()).m146494a());
        __saveButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicOption", C41062e.m123518e("EGDSBasicOption")).m146496c(C31899i.f119904a.m94586a()).m146494a());
        __content = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q6;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("AffiliatesAnalyticEvent", C41063f.m123530q("AffiliatesImpressionAnalyticEvent", "AffiliatesInteractionAnalyticEvent"));
        C43561u c43561u = C43561u.f174381a;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c43561u.m136965a()).m146494a());
        __analytics = listM123530q7;
        C51449x6.Companion companion2 = C51449x6.INSTANCE;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("analytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m162136a())))).m146486e(listM123530q7).m146484c());
        __selectionAction = listM123518e3;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(pk0.INSTANCE.m155686a())).m146486e(listM123530q5).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q6).m146484c(), new C46499t.a("selectionAction", C46503v.m146498b(C47331d7.INSTANCE.m148717a())).m146486e(listM123518e3).m146484c());
        __inputOptions = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicSelect", C41062e.m123518e("EGDSBasicSelect")).m146496c(C31923o.f119979a.m94610a()).m146494a());
        __input = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesAnalyticEvent", C41063f.m123530q("AffiliatesImpressionAnalyticEvent", "AffiliatesInteractionAnalyticEvent")).m146496c(c43561u.m136965a()).m146494a());
        __analytics1 = listM123530q10;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("analytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m162136a())))).m146486e(listM123530q10).m146484c());
        __selectionAction1 = listM123518e4;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("inputOptions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47123c7.INSTANCE.m148162a())))).m146486e(listM123530q8).m146484c(), new C46499t.a("input", C46503v.m146498b(uk0.INSTANCE.m159196a())).m146486e(listM123530q9).m146484c(), new C46499t.a("selectionAction", C46503v.m146498b(C47739f7.INSTANCE.m149815a())).m146486e(listM123518e4).m146484c());
        __visibilityField = listM123530q11;
        C46499t c46499tM146484c3 = new C46499t.a("formTitle", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("nameField", C46503v.m146498b(C47794fh.INSTANCE.m149979a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("descriptionField", C46503v.m146498b(C46968bh.INSTANCE.m147806a())).m146486e(listM123530q2).m146484c();
        C47949g7.Companion companion3 = C47949g7.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, new C46499t.a("dismissButton", C46503v.m146498b(companion3.m150370a())).m146486e(listM123530q3).m146484c(), new C46499t.a("formDescription", C46503v.m146498b(C47584eg.INSTANCE.m149391a())).m146486e(listM123518e2).m146484c(), new C46499t.a("saveButton", C46503v.m146498b(companion3.m150370a())).m146486e(listM123530q4).m146484c(), new C46499t.a("visibilityField", C47533e7.INSTANCE.m149261a()).m146486e(listM123530q11).m146484c());
        f174426r = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136972a() {
        return __root;
    }
}
