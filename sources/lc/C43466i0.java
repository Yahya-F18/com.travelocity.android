package lc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47584eg;
import md0.C47788fg;
import md0.C47949g7;
import md0.bf1;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCoachMarkSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Llc/i0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__dismissButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onAffiliatesSpannableTextItem", "d", "__inlineContent", "e", "__onAffiliatesSpannableText", PhoneLaunchActivity.TAG, "__instructions", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.i0 */
/* loaded from: classes12.dex */
public final class C43466i0 {

    /* renamed from: a */
    @NotNull
    public static final C43466i0 f173818a = new C43466i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismissButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAffiliatesSpannableTextItem;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inlineContent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAffiliatesSpannableText;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __instructions;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f173825h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(C43601z.f174594a.m137005a()).m146494a());
        __dismissButton = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onAffiliatesSpannableTextItem = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesSpannableTextItem", C41063f.m123530q("AffiliatesInlineLink", "AffiliatesText")).m146496c(listM123518e).m146494a());
        __inlineContent = listM123530q2;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("inlineContent", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47788fg.INSTANCE.m149963a())))).m146486e(listM123530q2).m146484c());
        __onAffiliatesSpannableText = listM123518e2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesSpannableText", C41062e.m123518e("AffiliatesSpannableText")).m146496c(listM123518e2).m146494a());
        __instructions = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("autoDismissAfterSecs", C46503v.m146498b(bf1.INSTANCE.m147782a())).m146484c(), new C46499t.a("dismissButton", C47949g7.INSTANCE.m150370a()).m146486e(listM123530q).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("instructions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47584eg.INSTANCE.m149391a())))).m146486e(listM123530q3).m146484c());
        f173825h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136870a() {
        return __root;
    }
}
