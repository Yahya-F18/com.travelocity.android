package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalAction;
import p485oo.ExperimentalClickableConfig;
import y12.ClickableConfig;
import y12.ExperimentalAction;

/* compiled from: ClickableMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Loo/e0;", "Ly12/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/e0;)Ly12/f;", "Loo/e0$a;", "Ly12/m;", "b", "(Loo/e0$a;)Ly12/m;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z12.f */
/* loaded from: classes19.dex */
public final class C86509f {
    @NotNull
    /* renamed from: a */
    public static final ClickableConfig m271474a(@NotNull ExperimentalClickableConfig experimentalClickableConfig) {
        Intrinsics.checkNotNullParameter(experimentalClickableConfig, "<this>");
        return new ClickableConfig(m271475b(experimentalClickableConfig.getAction()));
    }

    @NotNull
    /* renamed from: b */
    public static final ExperimentalAction m271475b(@NotNull ExperimentalClickableConfig.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        ExperimentalAction.Analytics analytics = action.getExperimentalAction().getAnalytics();
        return new y12.ExperimentalAction(action.getExperimentalAction().getTypeV2(), C86514k.m271494e(action.getExperimentalAction().getData()), analytics != null ? C86506c.m271465c(analytics) : null);
    }
}
