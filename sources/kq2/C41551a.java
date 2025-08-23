package kq2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e20.PackagesSearchFormFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCacheManager.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u0003R\"\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lkq2/a;", "", "<init>", "()V", "Lmd0/ak2;", "packageType", "Le20/a;", "fragment", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/ak2;Le20/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/ak2;)Le20/a;", "b", "", "Ljava/util/Map;", Constants.SERVICE_PACKAGES, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kq2.a */
/* loaded from: classes2.dex */
public final class C41551a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<ak2, PackagesSearchFormFragment> packages = new LinkedHashMap();

    /* renamed from: a */
    public final PackagesSearchFormFragment m130929a(ak2 packageType) {
        return this.packages.get(packageType);
    }

    /* renamed from: b */
    public final void m130930b() {
        this.packages.clear();
    }

    /* renamed from: c */
    public final void m130931c(ak2 packageType, @NotNull PackagesSearchFormFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.packages.put(packageType, fragment);
    }
}
