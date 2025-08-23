package lc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47181ch;
import md0.C51449x6;
import md0.ef1;
import md0.gq0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateTexAreaFieldSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Llc/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__input", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analytics", "d", "__selectionAction", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.h */
/* loaded from: classes12.dex */
public final class C43457h {

    /* renamed from: a */
    @NotNull
    public static final C43457h f173772a = new C43457h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __input;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectionAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f173777f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextAreaInputField", C41062e.m123518e("EGDSTextAreaInputField")).m146496c(C43420c7.f173567a.m136824a()).m146494a());
        __input = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesAnalyticEvent", C41063f.m123530q("AffiliatesImpressionAnalyticEvent", "AffiliatesInteractionAnalyticEvent")).m146496c(C43561u.f174381a.m136965a()).m146494a());
        __analytics = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("analytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C51449x6.INSTANCE.m162136a())))).m146486e(listM123530q2).m146484c());
        __selectionAction = listM123518e;
        __root = C41063f.m123530q(new C46499t.a("input", C46503v.m146498b(gq0.INSTANCE.m150658a())).m146486e(listM123530q).m146484c(), new C46499t.a("selectionAction", C46503v.m146498b(C47181ch.INSTANCE.m148318a())).m146486e(listM123518e).m146484c());
        f173777f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136861a() {
        return __root;
    }
}
