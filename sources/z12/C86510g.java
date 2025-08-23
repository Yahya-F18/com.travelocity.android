package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalCardConfig;
import p485oo.ExperimentalCarouselConfig;
import p485oo.ExperimentalClickableConfig;
import p485oo.ExperimentalComponent;
import p485oo.ExperimentalConfig;
import p485oo.ExperimentalFlexContainerConfig;
import p485oo.ExperimentalInfoSection;
import p485oo.ExperimentalIntersection;
import p485oo.ExperimentalLayoutGrid;
import p485oo.ExperimentalMediaConfig;
import p485oo.ExperimentalModalConfig;
import p485oo.ExperimentalRatingConfig;
import p485oo.ExperimentalSpacing;
import p485oo.ExperimentalTabsConfig;
import p825zx.ProductTextInfoSection;
import y12.CardConfig;
import y12.CarouselConfig;
import y12.ClickableConfig;
import y12.Config;
import y12.ContainerConfig;
import y12.GridConfig;
import y12.ImpressionTrackerConfig;
import y12.InfoSectionConfig;
import y12.MediaConfig;
import y12.ModalConfig;
import y12.RatingConfig;
import y12.SpacingConfig;
import y12.TabsConfig;
import y12.TooltipConfig;

/* compiled from: ConfigMapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Loo/h0$a;", "Ly12/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/h0$a;)Ly12/h;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z12.g */
/* loaded from: classes19.dex */
public final class C86510g {
    @NotNull
    /* renamed from: a */
    public static final Config m271476a(@NotNull ExperimentalComponent.Config config) {
        ExperimentalClickableConfig experimentalClickableConfig;
        ExperimentalTabsConfig experimentalTabsConfig;
        ExperimentalIntersection experimentalIntersection;
        ExperimentalModalConfig experimentalModalConfig;
        ExperimentalMediaConfig experimentalMediaConfig;
        ProductTextInfoSection productTextInfoSection;
        ExperimentalRatingConfig experimentalRatingConfig;
        ExperimentalSpacing experimentalSpacing;
        ExperimentalInfoSection experimentalInfoSection;
        ExperimentalLayoutGrid experimentalLayoutGrid;
        ExperimentalFlexContainerConfig experimentalFlexContainerConfig;
        ExperimentalCarouselConfig experimentalCarouselConfig;
        ExperimentalCardConfig experimentalCardConfig;
        Intrinsics.checkNotNullParameter(config, "<this>");
        ExperimentalConfig.Card card = config.getExperimentalConfig().getCard();
        ClickableConfig clickableConfigM271474a = null;
        CardConfig cardConfigM271467a = (card == null || (experimentalCardConfig = card.getExperimentalCardConfig()) == null) ? null : C86507d.m271467a(experimentalCardConfig);
        ExperimentalConfig.Carousel carousel = config.getExperimentalConfig().getCarousel();
        CarouselConfig carouselConfigM271471a = (carousel == null || (experimentalCarouselConfig = carousel.getExperimentalCarouselConfig()) == null) ? null : C86508e.m271471a(experimentalCarouselConfig);
        ExperimentalConfig.Container container = config.getExperimentalConfig().getContainer();
        ContainerConfig containerConfigM271477a = (container == null || (experimentalFlexContainerConfig = container.getExperimentalFlexContainerConfig()) == null) ? null : C86511h.m271477a(experimentalFlexContainerConfig);
        ExperimentalConfig.Grid grid = config.getExperimentalConfig().getGrid();
        GridConfig gridConfigM271488b = (grid == null || (experimentalLayoutGrid = grid.getExperimentalLayoutGrid()) == null) ? null : C86513j.m271488b(experimentalLayoutGrid);
        ExperimentalConfig.InfoSection infoSection = config.getExperimentalConfig().getInfoSection();
        InfoSectionConfig infoSectionConfigM271502m = (infoSection == null || (experimentalInfoSection = infoSection.getExperimentalInfoSection()) == null) ? null : C86514k.m271502m(experimentalInfoSection);
        ExperimentalConfig.Spacing spacing = config.getExperimentalConfig().getSpacing();
        SpacingConfig spacingConfigM271527b = (spacing == null || (experimentalSpacing = spacing.getExperimentalSpacing()) == null) ? null : C86520q.m271527b(experimentalSpacing);
        ExperimentalConfig.Rating rating = config.getExperimentalConfig().getRating();
        RatingConfig ratingConfigM271523a = (rating == null || (experimentalRatingConfig = rating.getExperimentalRatingConfig()) == null) ? null : C86518o.m271523a(experimentalRatingConfig);
        ExperimentalConfig.TextIconTooltip textIconTooltip = config.getExperimentalConfig().getTextIconTooltip();
        TooltipConfig tooltipConfigM271532c = (textIconTooltip == null || (productTextInfoSection = textIconTooltip.getProductTextInfoSection()) == null) ? null : C86522s.m271532c(productTextInfoSection);
        ExperimentalConfig.Media media = config.getExperimentalConfig().getMedia();
        MediaConfig mediaConfigM271510a = (media == null || (experimentalMediaConfig = media.getExperimentalMediaConfig()) == null) ? null : C86515l.m271510a(experimentalMediaConfig);
        ExperimentalConfig.Modal modal = config.getExperimentalConfig().getModal();
        ModalConfig modalConfigM271517c = (modal == null || (experimentalModalConfig = modal.getExperimentalModalConfig()) == null) ? null : C86516m.m271517c(experimentalModalConfig);
        ExperimentalConfig.Intersection intersection = config.getExperimentalConfig().getIntersection();
        ImpressionTrackerConfig impressionTrackerConfigM271460f = (intersection == null || (experimentalIntersection = intersection.getExperimentalIntersection()) == null) ? null : C86505b.m271460f(experimentalIntersection);
        ExperimentalConfig.Tabs tabs = config.getExperimentalConfig().getTabs();
        TabsConfig tabsConfigM271529b = (tabs == null || (experimentalTabsConfig = tabs.getExperimentalTabsConfig()) == null) ? null : C86521r.m271529b(experimentalTabsConfig);
        ExperimentalConfig.Clickable clickable = config.getExperimentalConfig().getClickable();
        if (clickable != null && (experimentalClickableConfig = clickable.getExperimentalClickableConfig()) != null) {
            clickableConfigM271474a = C86509f.m271474a(experimentalClickableConfig);
        }
        return new Config(cardConfigM271467a, carouselConfigM271471a, clickableConfigM271474a, containerConfigM271477a, gridConfigM271488b, infoSectionConfigM271502m, impressionTrackerConfigM271460f, mediaConfigM271510a, modalConfigM271517c, ratingConfigM271523a, spacingConfigM271527b, tabsConfigM271529b, tooltipConfigM271532c);
    }
}
