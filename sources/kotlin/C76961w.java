package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComplexDouble.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "num", "Lv/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(D)Lv/v;", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.w */
/* loaded from: classes.dex */
public final class C76961w {
    @NotNull
    /* renamed from: a */
    public static final ComplexDouble m241251a(double d14) {
        return d14 < MapConstants.DEFAULT_COORDINATE ? new ComplexDouble(MapConstants.DEFAULT_COORDINATE, Math.sqrt(Math.abs(d14))) : new ComplexDouble(Math.sqrt(d14), MapConstants.DEFAULT_COORDINATE);
    }
}
