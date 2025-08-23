package pm;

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
import md0.ac0;
import md0.ef1;
import md0.mb0;
import md0.qr4;
import md0.rb0;
import md0.zb0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationPhraseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lpm/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__actions", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onCustomerNotificationPhraseLinkNode", "d", "__items", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pm.c */
/* loaded from: classes14.dex */
public final class C60559c {

    /* renamed from: a */
    @NotNull
    public static final C60559c f240734a = new C60559c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCustomerNotificationPhraseLinkNode;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CustomerNotificationAction", C41063f.m123530q("CustomerNotificationAnalytics", "CustomerNotificationCookie", "CustomerNotificationMarketing", "CustomerNotificationModifiableAttributes", "CustomerNotificationSpecifications")).m146496c(C60557a.f240725a.m189146a()).m146494a());
        __actions = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("url", qr4.INSTANCE.m156363a()).m146484c(), new C46499t.a("target", rb0.INSTANCE.m156699a()).m146484c(), new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(mb0.INSTANCE.m153769a()))).m146486e(listM123530q).m146484c());
        __onCustomerNotificationPhraseLinkNode = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("styles", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ac0.INSTANCE.m147175a())))).m146484c(), new C46501u.a("CustomerNotificationPhraseLinkNode", C41062e.m123518e("CustomerNotificationPhraseLinkNode")).m146496c(listM123530q2).m146494a());
        __items = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(zb0.INSTANCE.m163308a())))).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m189148a() {
        return __root;
    }
}
