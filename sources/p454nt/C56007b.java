package p454nt;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.dg1;
import md0.ef1;
import md0.sg1;
import md0.v33;
import mt.C53132c;
import mt.C53133d;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArticleByIDQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lnt/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__articlesById", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__searchHelpArticles", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nt.b */
/* loaded from: classes14.dex */
public final class C56007b {

    /* renamed from: a */
    @NotNull
    public static final C56007b f222336a = new C56007b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __articlesById;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchHelpArticles;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f222340e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("HelpArticleData", C41062e.m123518e("HelpArticleData")).m146496c(C53132c.f213037a.m166771a()).m146494a(), new C46501u.a("HelpArticleErrorView", C41062e.m123518e("HelpArticleErrorView")).m146496c(C53133d.f213045a.m166772a()).m146494a());
        __articlesById = listM123530q;
        C46499t.a aVar = new C46499t.a("articlesById", C46503v.m146498b(dg1.INSTANCE.m148839a()));
        sg1.Companion companion = sg1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion.m157987b()).m146463b(C41077t.m123594n(TuplesKt.m122991a("helpArticleId", new C46464b0("helpArticleId")), TuplesKt.m122991a("product", new C46464b0("product")), TuplesKt.m122991a("productId", new C46464b0("productId")))).m146462a())).m146486e(listM123530q).m146484c());
        __searchHelpArticles = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("searchHelpArticles", C46503v.m146498b(companion.m157986a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160811n9()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
        f222340e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m174797a() {
        return __root;
    }
}
