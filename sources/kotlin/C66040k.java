package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItemUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lru2/k;", "", "<init>", "()V", "", "primary", "fallback", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ru2.k */
/* loaded from: classes2.dex */
public final class C66040k {

    /* renamed from: a */
    @NotNull
    public static final C66040k f265250a = new C66040k();

    @NotNull
    /* renamed from: a */
    public final String m207186a(String primary, @NotNull String fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (primary == null || primary.length() == 0) {
            primary = null;
        }
        return primary == null ? fallback : primary;
    }
}
