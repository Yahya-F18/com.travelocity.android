package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalAction;
import p485oo.ExperimentalAnalytics;
import p485oo.ExperimentalInfoSection;
import p485oo.ExperimentalInfoSectionButton;
import y12.ClientSideAnalytics;
import y12.ExperimentalAction;
import y12.ExperimentalButton;

/* compiled from: ButtonMapper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Loo/q1$b;", "Ly12/o;", "d", "(Loo/q1$b;)Ly12/o;", "Loo/r1$a;", "Ly12/m;", "b", "(Loo/r1$a;)Ly12/m;", "Loo/e$a;", "Ly12/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loo/e$a;)Ly12/n;", "Loo/i$a;", "Ly12/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/i$a;)Ly12/g;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z12.c */
/* loaded from: classes19.dex */
public final class C86506c {
    /* renamed from: a */
    public static final ClientSideAnalytics m271463a(ExperimentalAnalytics.Client client) {
        return new ClientSideAnalytics(client.getUisPrimeClientAnalytics().getEventType(), client.getUisPrimeClientAnalytics().getLinkName(), client.getUisPrimeClientAnalytics().getReferrerId(), C86505b.m271462h(client.getUisPrimeClientAnalytics().m181627d()));
    }

    /* renamed from: b */
    public static final ExperimentalAction m271464b(ExperimentalInfoSectionButton.Action action) {
        ExperimentalAction.Analytics analytics = action.getExperimentalAction().getAnalytics();
        return new y12.ExperimentalAction(action.getExperimentalAction().getTypeV2(), C86514k.m271494e(action.getExperimentalAction().getData()), analytics != null ? m271465c(analytics) : null);
    }

    @NotNull
    /* renamed from: c */
    public static final y12.ExperimentalAnalytics m271465c(@NotNull ExperimentalAction.Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        return new y12.ExperimentalAnalytics(analytics.getExperimentalAnalytics().getAppendToReferrerId(), m271463a(analytics.getExperimentalAnalytics().getClient()));
    }

    @NotNull
    /* renamed from: d */
    public static final ExperimentalButton m271466d(@NotNull ExperimentalInfoSection.Button button) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        ExperimentalInfoSectionButton experimentalInfoSectionButton = button.getExperimentalInfoSectionButton();
        return new ExperimentalButton(m271464b(experimentalInfoSectionButton.getAction()), experimentalInfoSectionButton.getType(), experimentalInfoSectionButton.getIsFullWidth());
    }
}
