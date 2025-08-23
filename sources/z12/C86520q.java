package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.hl3;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalSpacing;
import y12.SpacingConfig;

/* compiled from: SpacingMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Loo/z3;", "Ly12/q0;", "b", "(Loo/z3;)Ly12/q0;", "Lmd0/hl3;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/hl3;)Ljava/lang/String;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z12.q */
/* loaded from: classes19.dex */
public final class C86520q {
    @NotNull
    /* renamed from: a */
    public static final String m271526a(@NotNull hl3 hl3Var) {
        Intrinsics.checkNotNullParameter(hl3Var, "<this>");
        return hl3Var.getRawValue();
    }

    @NotNull
    /* renamed from: b */
    public static final SpacingConfig m271527b(ExperimentalSpacing experimentalSpacing) {
        hl3 paddingSpace;
        hl3 marginSpace;
        String strM271526a = null;
        String strM271526a2 = (experimentalSpacing == null || (marginSpace = experimentalSpacing.getMarginSpace()) == null) ? null : m271526a(marginSpace);
        if (experimentalSpacing != null && (paddingSpace = experimentalSpacing.getPaddingSpace()) != null) {
            strM271526a = m271526a(paddingSpace);
        }
        return new SpacingConfig(strM271526a2, strM271526a);
    }
}
