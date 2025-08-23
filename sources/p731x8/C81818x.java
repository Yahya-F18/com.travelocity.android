package p731x8;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkSpec.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lx8/u;", "Lx8/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx8/u;)Lx8/m;", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x8.x */
/* loaded from: classes12.dex */
public final class C81818x {
    @NotNull
    /* renamed from: a */
    public static final WorkGenerationalId m259199a(@NotNull C81815u c81815u) {
        Intrinsics.checkNotNullParameter(c81815u, "<this>");
        return new WorkGenerationalId(c81815u.id, c81815u.getGeneration());
    }
}
