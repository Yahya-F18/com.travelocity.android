package p03;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;
import x03.C81320l0;
import x03.C81329n;
import x03.C81355s0;
import x03.C81366u1;

/* compiled from: IdentityButtonSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lp03/y;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__element", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__rules", "d", "__action", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: p03.y */
/* loaded from: classes3.dex */
public final class C59242y {

    /* renamed from: a */
    @NotNull
    public static final C59242y f235504a = new C59242y();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __element;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rules;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(C59232u1.f235472a.m185200a()).m146494a(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C59181h2.f235317a.m185149a()).m146494a());
        __element = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("IdentityNoErrorRule", C41062e.m123518e("IdentityNoErrorRule")).m146496c(C59216q1.f235432a.m185184a()).m146494a(), new C46501u.a("IdentityVisibilityRule", C41062e.m123518e("IdentityVisibilityRule")).m146496c(C59229t2.f235466a.m185197a()).m146494a(), new C46501u.a("IdentityAvailabilityRule", C41062e.m123518e("IdentityAvailabilityRule")).m146496c(C59150a.f235214a.m185118a()).m146494a());
        __rules = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("IdentitySubmitAction", C41062e.m123518e("IdentitySubmitAction")).m146496c(C59152a1.f235218a.m185120a()).m146494a(), new C46501u.a("IdentityOtherOptionsSignInAction", C41062e.m123518e("IdentityOtherOptionsSignInAction")).m146496c(C59203n0.f235395a.m185171a()).m146494a(), new C46501u.a("IdentityLegalPopupAction", C41062e.m123518e("IdentityLegalPopupAction")).m146496c(C59195l0.f235368a.m185163a()).m146494a());
        __action = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("egdsElementId", companion.m257161a()).m146484c(), new C46499t.a(ModuleResponse.JSON_PROPERTY_ELEMENT, C46503v.m146498b(C81329n.INSTANCE.m257193a())).m146486e(listM123530q).m146484c(), new C46499t.a("rules", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C81366u1.INSTANCE.m257291a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("action", C46503v.m146498b(C81355s0.INSTANCE.m257265a())).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185210a() {
        return __root;
    }
}
