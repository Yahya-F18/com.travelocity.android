package mt;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.EnumC46784am;
import md0.ef1;
import md0.kq0;
import md0.xq4;
import org.jetbrains.annotations.NotNull;
import p405le.C43666o0;
import se.C68305c7;

/* compiled from: HelpArticleSearchBarContentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lmt/r;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__searchBar", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__searchButton", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mt.r */
/* loaded from: classes14.dex */
public final class C53147r {

    /* renamed from: a */
    @NotNull
    public static final C53147r f213122a = new C53147r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchBar;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchButton;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f213126e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextInputField", C41062e.m123518e("EGDSTextInputField")).m146496c(C68305c7.f273420a.m214213a()).m146494a());
        __searchBar = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(C43666o0.f174847a.m137102a()).m146494a());
        __searchButton = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a(OTUXParamsKeys.OT_UX_SEARCH_BAR, C46503v.m146498b(kq0.INSTANCE.m152845a())).m146486e(listM123530q).m146484c(), new C46499t.a("searchButton", C46503v.m146498b(xq4.INSTANCE.m162441a())).m146486e(listM123530q2).m146484c(), new C46499t.a("searchType", C46503v.m146498b(EnumC46784am.INSTANCE.m147318a())).m146484c(), new C46499t.a("waitMessage", companion.m149368a()).m146484c());
        f213126e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166786a() {
        return __root;
    }
}
