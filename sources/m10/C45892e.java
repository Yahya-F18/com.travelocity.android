package m10;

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
import md0.ef1;
import md0.fq0;
import md0.i10;
import md0.jn0;
import org.jetbrains.annotations.NotNull;
import p288he.C31948u0;

/* compiled from: EGDSErrorSummaryFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lm10/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__headingTemplate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__body", "d", "__impressionAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m10.e */
/* loaded from: classes15.dex */
public final class C45892e {

    /* renamed from: a */
    @NotNull
    public static final C45892e f184311a = new C45892e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __headingTemplate;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __body;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSLocalizedText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText")).m146496c(C31948u0.f120086a.m94635a()).m146494a());
        __headingTemplate = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __body = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C45888b.f184297a.m144594a()).m146494a());
        __impressionAnalytics = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("egdsElementId", companion.m149368a()).m146484c(), new C46499t.a("goToErrorLinkText", companion.m149368a()).m146484c(), new C46499t.a("goToFirstErrorLinkText", companion.m149368a()).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("headingTemplate", jn0.INSTANCE.m152239a()).m146486e(listM123530q).m146484c(), new C46499t.a("body", fq0.INSTANCE.m150115a()).m146486e(listM123518e).m146484c(), new C46499t.a("impressionAnalytics", i10.INSTANCE.m151380a()).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m144598a() {
        return __root;
    }
}
