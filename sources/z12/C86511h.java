package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.hl3;
import md0.mu0;
import md0.ou0;
import md0.pu0;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalAction;
import p485oo.ExperimentalFlexContainer;
import p485oo.ExperimentalFlexContainerConfig;
import p485oo.ExperimentalImpressionTracker;
import y12.ContainerConfig;
import y12.ExperimentalPadding;
import y12.FlexContainer;
import y12.ImpressionTrackerConfig;

/* compiled from: ContainerMapper.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012*\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Loo/e1;", "Ly12/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/e1;)Ly12/i;", "Loo/d1;", "Ly12/v;", "d", "(Loo/d1;)Ly12/v;", "Loo/d1$a;", "Ly12/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loo/d1$a;)Ly12/s;", "Loo/n1;", "Ly12/d0;", "e", "(Loo/n1;)Ly12/d0;", "Loo/e;", "Ly12/m;", "Lcom/eg/shareduicomponents/fastTrack/domain/ActionContainer;", "b", "(Loo/e;)Ly12/m;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z12.h */
/* loaded from: classes19.dex */
public final class C86511h {
    @NotNull
    /* renamed from: a */
    public static final ContainerConfig m271477a(@NotNull ExperimentalFlexContainerConfig experimentalFlexContainerConfig) {
        ExperimentalImpressionTracker experimentalImpressionTracker;
        ExperimentalAction experimentalAction;
        ExperimentalFlexContainer experimentalFlexContainer;
        Intrinsics.checkNotNullParameter(experimentalFlexContainerConfig, "<this>");
        ExperimentalFlexContainerConfig.Flex flex = experimentalFlexContainerConfig.getFlex();
        ImpressionTrackerConfig impressionTrackerConfigM271481e = null;
        FlexContainer flexContainerM271480d = (flex == null || (experimentalFlexContainer = flex.getExperimentalFlexContainer()) == null) ? null : m271480d(experimentalFlexContainer);
        ExperimentalFlexContainerConfig.Action action = experimentalFlexContainerConfig.getAction();
        y12.ExperimentalAction experimentalActionM271478b = (action == null || (experimentalAction = action.getExperimentalAction()) == null) ? null : m271478b(experimentalAction);
        ExperimentalFlexContainerConfig.Impression impression = experimentalFlexContainerConfig.getImpression();
        if (impression != null && (experimentalImpressionTracker = impression.getExperimentalImpressionTracker()) != null) {
            impressionTrackerConfigM271481e = m271481e(experimentalImpressionTracker);
        }
        return new ContainerConfig(flexContainerM271480d, experimentalActionM271478b, impressionTrackerConfigM271481e);
    }

    /* renamed from: b */
    public static final y12.ExperimentalAction m271478b(ExperimentalAction experimentalAction) {
        ExperimentalAction.Analytics analytics = experimentalAction.getAnalytics();
        return new y12.ExperimentalAction(experimentalAction.getTypeV2(), C86514k.m271494e(experimentalAction.getData()), analytics != null ? C86506c.m271465c(analytics) : null);
    }

    /* renamed from: c */
    public static final ExperimentalPadding m271479c(ExperimentalFlexContainer.Padding padding) {
        return new ExperimentalPadding(padding.getExperimentalPadding().getTop(), padding.getExperimentalPadding().getEnd(), padding.getExperimentalPadding().getStart(), padding.getExperimentalPadding().getBottom());
    }

    /* renamed from: d */
    public static final FlexContainer m271480d(ExperimentalFlexContainer experimentalFlexContainer) {
        ou0 direction = experimentalFlexContainer.getDirection();
        pu0 horizontal = experimentalFlexContainer.getHorizontal();
        mu0 vertical = experimentalFlexContainer.getVertical();
        hl3 spaceBetween = experimentalFlexContainer.getSpaceBetween();
        String strM271526a = spaceBetween != null ? C86520q.m271526a(spaceBetween) : null;
        if (strM271526a == null) {
            strM271526a = "";
        }
        String str = strM271526a;
        ExperimentalFlexContainer.Padding padding = experimentalFlexContainer.getPadding();
        return new FlexContainer(direction, horizontal, vertical, padding != null ? m271479c(padding) : null, str);
    }

    /* renamed from: e */
    public static final ImpressionTrackerConfig m271481e(ExperimentalImpressionTracker experimentalImpressionTracker) {
        return new ImpressionTrackerConfig(C86505b.m271455a(experimentalImpressionTracker.getAnalytics().getClientSideAnalytics()), experimentalImpressionTracker.getTrackOnce());
    }
}
