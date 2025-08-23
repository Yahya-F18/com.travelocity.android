package p401l7;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PageFetcherSnapshot.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ll7/n;", "previous", "Ll7/w;", "loadType", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/n;Ll7/n;Ll7/w;)Z", "paging-common"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.g0 */
/* loaded from: classes12.dex */
public final class C43165g0 {
    /* renamed from: a */
    public static final boolean m136177a(@NotNull GenerationalViewportHint generationalViewportHint, @NotNull GenerationalViewportHint previous, @NotNull EnumC43196w loadType) {
        Intrinsics.checkNotNullParameter(generationalViewportHint, "<this>");
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (generationalViewportHint.getGenerationId() > previous.getGenerationId()) {
            return true;
        }
        if (generationalViewportHint.getGenerationId() < previous.getGenerationId()) {
            return false;
        }
        return C43182p.m136316a(generationalViewportHint.getHint(), previous.getHint(), loadType);
    }
}
