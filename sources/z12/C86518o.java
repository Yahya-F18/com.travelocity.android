package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalRatingConfig;
import qr1.IconRatingVO;
import y12.RatingConfig;

/* compiled from: RatingMapper.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Loo/u3;", "Ly12/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/u3;)Ly12/o0;", "", "ratingIcon", "Lqr1/i;", "b", "(Ly12/o0;Ljava/lang/String;)Lqr1/i;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z12.o */
/* loaded from: classes19.dex */
public final class C86518o {
    @NotNull
    /* renamed from: a */
    public static final RatingConfig m271523a(ExperimentalRatingConfig experimentalRatingConfig) {
        return new RatingConfig(experimentalRatingConfig != null ? experimentalRatingConfig.getAccessibility() : null, experimentalRatingConfig != null ? experimentalRatingConfig.getIconId() : null, experimentalRatingConfig != null ? Float.valueOf((float) experimentalRatingConfig.getRating()) : null);
    }

    @NotNull
    /* renamed from: b */
    public static final IconRatingVO m271524b(@NotNull RatingConfig ratingConfig, @NotNull String ratingIcon) {
        Intrinsics.checkNotNullParameter(ratingConfig, "<this>");
        Intrinsics.checkNotNullParameter(ratingIcon, "ratingIcon");
        return new IconRatingVO(ratingConfig.getRating(), ratingConfig.getAccessibility(), Intrinsics.m123810e(ratingIcon, "brightness1"), null);
    }
}
