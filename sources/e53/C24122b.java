package e53;

import android.content.res.Resources;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e53.AbstractC24121a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDimension.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Le53/a;", "Landroid/content/res/Resources;", "resources", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le53/a;Landroid/content/res/Resources;)I", "egcomponents_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e53.b */
/* loaded from: classes3.dex */
public final class C24122b {
    /* renamed from: a */
    public static final int m71045a(@NotNull AbstractC24121a abstractC24121a, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(abstractC24121a, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (abstractC24121a instanceof AbstractC24121a.Size) {
            return ((AbstractC24121a.Size) abstractC24121a).getSize();
        }
        if (abstractC24121a instanceof AbstractC24121a.ResId) {
            return resources.getDimensionPixelSize(((AbstractC24121a.ResId) abstractC24121a).getId());
        }
        if (abstractC24121a instanceof AbstractC24121a.a) {
            return -1;
        }
        throw new NoWhenBranchMatchedException();
    }
}
