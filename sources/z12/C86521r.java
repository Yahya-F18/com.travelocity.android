package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ln3;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalAnalytics;
import p485oo.ExperimentalTab;
import p485oo.ExperimentalTabsConfig;
import y12.Tab;
import y12.TabsConfig;

/* compiled from: TabsMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Loo/e4;", "Ly12/t0;", "b", "(Loo/e4;)Ly12/t0;", "Loo/e4$a;", "Ly12/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/e4$a;)Ly12/s0;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z12.r */
/* loaded from: classes19.dex */
public final class C86521r {
    /* renamed from: a */
    public static final Tab m271528a(ExperimentalTabsConfig.Tab tab) {
        ExperimentalAnalytics experimentalAnalytics;
        ExperimentalAnalytics.Client client;
        String title = tab.getExperimentalTab().getTitle();
        String target = tab.getExperimentalTab().getTarget();
        boolean disabled = tab.getExperimentalTab().getDisabled();
        ExperimentalTab.Analytics analytics = tab.getExperimentalTab().getAnalytics();
        return new Tab(title, target, disabled, (analytics == null || (experimentalAnalytics = analytics.getExperimentalAnalytics()) == null || (client = experimentalAnalytics.getClient()) == null) ? null : client.getUisPrimeClientAnalytics());
    }

    @NotNull
    /* renamed from: b */
    public static final TabsConfig m271529b(@NotNull ExperimentalTabsConfig experimentalTabsConfig) {
        Intrinsics.checkNotNullParameter(experimentalTabsConfig, "<this>");
        boolean border = experimentalTabsConfig.getBorder();
        ln3 type = experimentalTabsConfig.getType();
        boolean isJumpLink = experimentalTabsConfig.getIsJumpLink();
        boolean scrollTo = experimentalTabsConfig.getScrollTo();
        int selectedIndex = experimentalTabsConfig.getSelectedIndex();
        List<ExperimentalTabsConfig.Tab> listM181449d = experimentalTabsConfig.m181449d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM181449d, 10));
        Iterator<T> it = listM181449d.iterator();
        while (it.hasNext()) {
            arrayList.add(m271528a((ExperimentalTabsConfig.Tab) it.next()));
        }
        return new TabsConfig(border, type, isJumpLink, scrollTo, selectedIndex, arrayList);
    }
}
