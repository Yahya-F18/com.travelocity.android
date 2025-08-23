package mt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.gg1;
import md0.hg1;
import md0.th1;
import md0.zf1;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;

/* compiled from: HelpArticleCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lmt/p;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__icon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__helpArticleHeadingSection", "d", "__helpArticlesInCard", "e", "__moreHelpArticleLink", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mt.p */
/* loaded from: classes14.dex */
public final class C53145p {

    /* renamed from: a */
    @NotNull
    public static final C53145p f213104a = new C53145p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __helpArticleHeadingSection;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __helpArticlesInCard;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __moreHelpArticleLink;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f213110g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("headingText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q).m146484c());
        __helpArticleHeadingSection = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HelpArticle", C41062e.m123518e("HelpArticle")).m146496c(C53135f.f213052a.m166774a()).m146494a());
        __helpArticlesInCard = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HelpArticleMoreSection", C41062e.m123518e("HelpArticleMoreSection")).m146496c(C53152w.f213148a.m166791a()).m146494a());
        __moreHelpArticleLink = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("helpArticleHeadingSection", C46503v.m146498b(gg1.INSTANCE.m150511a())).m146486e(listM123530q2).m146484c(), new C46499t.a("helpArticlesInCard", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(zf1.INSTANCE.m163364a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("moreHelpArticleLink", hg1.INSTANCE.m151049a()).m146486e(listM123530q4).m146484c());
        f213110g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166784a() {
        return __root;
    }
}
