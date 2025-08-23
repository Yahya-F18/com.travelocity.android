package th;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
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
import md0.kr4;
import md0.n52;
import org.jetbrains.annotations.NotNull;
import se.C68361gb;

/* compiled from: LoyaltyEarnCalculationWidgetCTASelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lth/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__widgetButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__widgetContent", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: th.d */
/* loaded from: classes13.dex */
public final class C72560d {

    /* renamed from: a */
    @NotNull
    public static final C72560d f293017a = new C72560d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __widgetButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __widgetContent;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f293021e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C68361gb.f273731a.m214269a()).m146494a());
        __widgetButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyEarnCalculationWidgetCTAContent", C41062e.m123518e("LoyaltyEarnCalculationWidgetCTAContent")).m146496c(C72559c.f293012a.m228639a()).m146494a());
        __widgetContent = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("widgetButton", C46503v.m146498b(kr4.INSTANCE.m152872a())).m146486e(listM123530q).m146484c(), new C46499t.a("widgetContent", C46503v.m146498b(n52.INSTANCE.m154245a())).m146486e(listM123530q2).m146484c());
        f293021e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m228640a() {
        return __root;
    }
}
