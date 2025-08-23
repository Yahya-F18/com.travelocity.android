package mq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import md0.ef1;
import md0.gq1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsuranceCriteriaFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lmq/f2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__insuranceCriteria", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.f2 */
/* loaded from: classes14.dex */
public final class C52938f2 {

    /* renamed from: a */
    @NotNull
    public static final C52938f2 f212148a = new C52938f2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __insuranceCriteria;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("freePmpCustomerPlacement", companion.m149368a()).m146484c(), new C46499t.a("selectedProductId", companion.m149368a()).m146484c(), new C46499t.a("insuranceContinuationToken", companion.m149368a()).m146484c(), new C46499t.a("insuranceOfferToken", companion.m149368a()).m146484c());
        __insuranceCriteria = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("insuranceCriteria", gq1.INSTANCE.m150660a()).m146486e(listM123530q).m146484c(), new C46499t.a("checkedAccessibilityAnnouncement", companion.m149368a()).m146484c(), new C46499t.a("uncheckedAccessibilityAnnouncement", companion.m149368a()).m146484c(), new C46499t.a("jcid", companion.m149368a()).m146482a("jcidWithoutInsurance").m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166423a() {
        return __root;
    }
}
