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
import md0.ef1;
import md0.ht4;
import md0.p30;
import md0.vv4;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileCategoryChannelsResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lkm/l;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__categoryChannels", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__formSubmitConfirmationDialog", "d", "__updateButton", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: km.l */
/* loaded from: classes14.dex */
public final class C40835l {

    /* renamed from: a */
    @NotNull
    public static final C40835l f158820a = new C40835l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __categoryChannels;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __formSubmitConfirmationDialog;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __updateButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f158825f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CommunicationPreferencesChannelSelectionForm", C41062e.m123518e("CommunicationPreferencesChannelSelectionForm")).m146496c(C40826c.f158777a.m122519a()).m146494a());
        __categoryChannels = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileFormSubmitConfirmationDialog", C41062e.m123518e("UniversalProfileFormSubmitConfirmationDialog")).m146496c(C40842s.f158856a.m122535a()).m146494a());
        __formSubmitConfirmationDialog = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileButton", C41062e.m123518e("UniversalProfileButton")).m146496c(C40834k.f158815a.m122527a()).m146494a());
        __updateButton = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("categoryChannels", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(p30.INSTANCE.m155378a())))).m146486e(listM123530q).m146484c(), new C46499t.a("formSubmitConfirmationDialog", vv4.INSTANCE.m161418a()).m146486e(listM123530q2).m146484c(), new C46499t.a("updateButton", C46503v.m146498b(ht4.INSTANCE.m151251a())).m146486e(listM123530q3).m146484c());
        f158825f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122528a() {
        return __root;
    }
}
