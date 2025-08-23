package p731x8;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemIdInfo.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lx8/m;", "generationalId", "", "systemId", "Lx8/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx8/m;I)Lx8/i;", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x8.l */
/* loaded from: classes12.dex */
public final class C81806l {
    @NotNull
    /* renamed from: a */
    public static final SystemIdInfo m259122a(@NotNull WorkGenerationalId generationalId, int i14) {
        Intrinsics.checkNotNullParameter(generationalId, "generationalId");
        return new SystemIdInfo(generationalId.getWorkSpecId(), generationalId.getGeneration(), i14);
    }
}
