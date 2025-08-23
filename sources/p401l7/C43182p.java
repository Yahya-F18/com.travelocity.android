package p401l7;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43153a1;

/* compiled from: HintHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ll7/a1;", "previous", "Ll7/w;", "loadType", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/a1;Ll7/a1;Ll7/w;)Z", "paging-common"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.p */
/* loaded from: classes12.dex */
public final class C43182p {
    /* renamed from: a */
    public static final boolean m136316a(@NotNull AbstractC43153a1 abstractC43153a1, AbstractC43153a1 abstractC43153a12, @NotNull EnumC43196w loadType) {
        Intrinsics.checkNotNullParameter(abstractC43153a1, "<this>");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (abstractC43153a12 == null) {
            return true;
        }
        if ((abstractC43153a12 instanceof AbstractC43153a1.b) && (abstractC43153a1 instanceof AbstractC43153a1.a)) {
            return true;
        }
        if ((abstractC43153a1 instanceof AbstractC43153a1.b) && (abstractC43153a12 instanceof AbstractC43153a1.a)) {
            return false;
        }
        return (abstractC43153a1.getOriginalPageOffsetFirst() == abstractC43153a12.getOriginalPageOffsetFirst() && abstractC43153a1.getOriginalPageOffsetLast() == abstractC43153a12.getOriginalPageOffsetLast() && abstractC43153a12.m136064e(loadType) <= abstractC43153a1.m136064e(loadType)) ? false : true;
    }
}
