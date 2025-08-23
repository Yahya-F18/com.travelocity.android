package km;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.at4;
import md0.bu4;
import md0.ef1;
import md0.m30;
import md0.wt4;
import org.jetbrains.annotations.NotNull;
import p646um.C75967a;

/* compiled from: UniversalProfileCommunicationPreferencesCheckBoxComponentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lkm/p;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__universalProfileBasicCheckBox", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__commPrefsSMSContactInfo", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: km.p */
/* loaded from: classes14.dex */
public final class C40839p {

    /* renamed from: a */
    @NotNull
    public static final C40839p f158842a = new C40839p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __universalProfileBasicCheckBox;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __commPrefsSMSContactInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f158846e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileBasicCheckBox", C41062e.m123518e("UniversalProfileBasicCheckBox")).m146496c(C75967a.f307857a.m238040a()).m146494a());
        __universalProfileBasicCheckBox = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileCommunicationPreferencesSMSContactInfoForm", C41062e.m123518e("UniversalProfileCommunicationPreferencesSMSContactInfoForm")).m146496c(C40840q.f158847a.m122533a()).m146494a());
        __commPrefsSMSContactInfo = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("categoryType", wt4.INSTANCE.m161918a()).m146484c(), new C46499t.a("channelType", m30.INSTANCE.m153636a()).m146484c(), new C46499t.a("universalProfileBasicCheckBox", C46503v.m146498b(at4.INSTANCE.m147447a())).m146486e(listM123530q).m146484c(), new C46499t.a("commPrefsSMSContactInfo", bu4.INSTANCE.m147996a()).m146486e(listM123530q2).m146484c());
        f158846e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122532a() {
        return __root;
    }
}
