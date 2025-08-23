package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.iv0;
import md0.kv0;
import md0.nc2;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalModalConfig;
import p485oo.ExperimentalModalToolbar;
import y12.ExperimentalAnalytics;
import y12.ExperimentalModal;
import y12.ModalConfig;
import y12.ModalToolbar;

/* compiled from: ModalMapper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Loo/j3;", "Ly12/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loo/j3;)Ly12/j0;", "Loo/j3$b;", "Ly12/k0;", "d", "(Loo/j3$b;)Ly12/k0;", "Loo/p3$a;", "Ly12/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/p3$a;)Ly12/n;", "Loo/j3$a;", "Ly12/r;", "b", "(Loo/j3$a;)Ly12/r;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z12.m */
/* loaded from: classes19.dex */
public final class C86516m {
    /* renamed from: a */
    public static final ExperimentalAnalytics m271515a(ExperimentalModalToolbar.Analytics analytics) {
        return new ExperimentalAnalytics(analytics.getExperimentalAnalytics().getAppendToReferrerId(), C86505b.m271459e(analytics.getExperimentalAnalytics().getClient().getUisPrimeClientAnalytics()));
    }

    /* renamed from: b */
    public static final ExperimentalModal m271516b(ExperimentalModalConfig.ModalId modalId) {
        return new ExperimentalModal(modalId.getExperimentalModalId().getId(), modalId.getExperimentalModalId().getQueryKey());
    }

    @NotNull
    /* renamed from: c */
    public static final ModalConfig m271517c(@NotNull ExperimentalModalConfig experimentalModalConfig) {
        Intrinsics.checkNotNullParameter(experimentalModalConfig, "<this>");
        boolean fullWidth = experimentalModalConfig.getFullWidth();
        boolean isExpanded = experimentalModalConfig.getIsExpanded();
        ExperimentalModal experimentalModalM271516b = m271516b(experimentalModalConfig.getModalId());
        iv0 position = experimentalModalConfig.getPosition();
        nc2 sideSheetLayout = experimentalModalConfig.getSideSheetLayout();
        kv0 type = experimentalModalConfig.getType();
        ExperimentalModalConfig.Toolbar toolbar = experimentalModalConfig.getToolbar();
        return new ModalConfig(fullWidth, isExpanded, toolbar != null ? m271518d(toolbar) : null, experimentalModalM271516b, type, position, sideSheetLayout);
    }

    /* renamed from: d */
    public static final ModalToolbar m271518d(ExperimentalModalConfig.Toolbar toolbar) {
        String title = toolbar.getExperimentalModalToolbar().getTitle();
        ExperimentalModalToolbar.Analytics analytics = toolbar.getExperimentalModalToolbar().getAnalytics();
        return new ModalToolbar(title, toolbar.getExperimentalModalToolbar().getCloseLabel(), toolbar.getExperimentalModalToolbar().getNavType(), analytics != null ? m271515a(analytics) : null);
    }
}
