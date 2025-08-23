package gw;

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
import md0.jk1;
import md0.kj1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoginPhoneNumberFieldSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lgw/w1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__countryCode", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__phoneNumber", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw.w1 */
/* loaded from: classes15.dex */
public final class C30858w1 {

    /* renamed from: a */
    @NotNull
    public static final C30858w1 f115397a = new C30858w1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __countryCode;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __phoneNumber;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f115401e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityBasicSelect", C41062e.m123518e("IdentityBasicSelect")).m146496c(C30852u1.f115365a.m91943a()).m146494a());
        __countryCode = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityNumberInputField", C41062e.m123518e("IdentityNumberInputField")).m146496c(C30855v1.f115382a.m91946a()).m146494a());
        __phoneNumber = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("countryCode", C46503v.m146498b(kj1.INSTANCE.m152741a())).m146486e(listM123530q).m146484c(), new C46499t.a("phoneNumber", C46503v.m146498b(jk1.INSTANCE.m152205a())).m146486e(listM123530q2).m146484c());
        f115401e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m91949a() {
        return __root;
    }
}
