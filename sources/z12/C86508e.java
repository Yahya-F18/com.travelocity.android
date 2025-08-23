package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalCarouselAnalytics;
import p485oo.ExperimentalCarouselConfig;
import y12.CarouselConfig;
import y12.ClientSideAnalytics;
import y12.ImagesList;
import y12.ItemsVisible;

/* compiled from: CarouselMapper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Loo/z;", "Ly12/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/z;)Ly12/e;", "Loo/z$c;", "Ly12/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loo/z$c;)Ly12/f0;", "Loo/z$b;", "Ly12/c0;", "b", "(Loo/z$b;)Ly12/c0;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z12.e */
/* loaded from: classes19.dex */
public final class C86508e {
    @NotNull
    /* renamed from: a */
    public static final CarouselConfig m271471a(@NotNull ExperimentalCarouselConfig experimentalCarouselConfig) {
        List listM123527n;
        ExperimentalCarouselAnalytics experimentalCarouselAnalytics;
        ExperimentalCarouselAnalytics.ScrollEvent scrollEvent;
        ExperimentalCarouselAnalytics experimentalCarouselAnalytics2;
        ExperimentalCarouselAnalytics.Viewed viewed;
        ItemsVisible itemsVisibleM271473c;
        Intrinsics.checkNotNullParameter(experimentalCarouselConfig, "<this>");
        boolean hideNav = experimentalCarouselConfig.getHideNav();
        String nextButton = experimentalCarouselConfig.getNextButton();
        String prevButton = experimentalCarouselConfig.getPrevButton();
        List<ExperimentalCarouselConfig.ImagesList> listM181836c = experimentalCarouselConfig.m181836c();
        if (listM181836c != null) {
            List<ExperimentalCarouselConfig.ImagesList> list = listM181836c;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(m271472b((ExperimentalCarouselConfig.ImagesList) it.next()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        List list2 = listM123527n;
        ExperimentalCarouselConfig.ItemsVisible itemsVisible = experimentalCarouselConfig.getItemsVisible();
        ItemsVisible itemsVisible2 = (itemsVisible == null || (itemsVisibleM271473c = m271473c(itemsVisible)) == null) ? new ItemsVisible(0, 0, 0, 0, 15, null) : itemsVisibleM271473c;
        ExperimentalCarouselConfig.Analytics analytics = experimentalCarouselConfig.getAnalytics();
        ClientSideAnalytics clientSideAnalyticsM271457c = null;
        ClientSideAnalytics clientSideAnalyticsM271458d = (analytics == null || (experimentalCarouselAnalytics2 = analytics.getExperimentalCarouselAnalytics()) == null || (viewed = experimentalCarouselAnalytics2.getViewed()) == null) ? null : C86505b.m271458d(viewed);
        ExperimentalCarouselConfig.Analytics analytics2 = experimentalCarouselConfig.getAnalytics();
        if (analytics2 != null && (experimentalCarouselAnalytics = analytics2.getExperimentalCarouselAnalytics()) != null && (scrollEvent = experimentalCarouselAnalytics.getScrollEvent()) != null) {
            clientSideAnalyticsM271457c = C86505b.m271457c(scrollEvent);
        }
        return new CarouselConfig(experimentalCarouselConfig.getPeek(), hideNav, itemsVisible2, nextButton, prevButton, list2, clientSideAnalyticsM271457c, clientSideAnalyticsM271458d, experimentalCarouselConfig.getNaturalWidth());
    }

    /* renamed from: b */
    public static final ImagesList m271472b(ExperimentalCarouselConfig.ImagesList imagesList) {
        return new ImagesList(imagesList.getImage().m120541e(), imagesList.getImage().m120543g());
    }

    /* renamed from: c */
    public static final ItemsVisible m271473c(ExperimentalCarouselConfig.ItemsVisible itemsVisible) {
        return new ItemsVisible(itemsVisible.getBreakpointConfig().getSm(), itemsVisible.getBreakpointConfig().getMd(), itemsVisible.getBreakpointConfig().getLg(), itemsVisible.getBreakpointConfig().getXl());
    }
}
