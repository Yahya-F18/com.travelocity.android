package ug3;

import c02.AbstractC7318s;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.clickstream.schema_v5.Event;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n02.InterfaceC53526a;
import org.jetbrains.annotations.NotNull;
import p295ho.CollectionClickstreamAnalytics;
import r02.InterfaceC63523d;

/* compiled from: CollectionClickstreamAnalyticsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lug3/b;", "Lug3/a;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "Lr02/d;", "eventMapper", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lr02/d;)V", "Lfo/b$m;", "data", "Lc02/s;", "interaction", "", CarConstants.KEY_PAGE_IDENTIFIER, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfo/b$m;Lc02/s;Ljava/lang/String;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lfo/b$f;", "b", "(Lfo/b$m;I)Lfo/b$f;", "Ln02/a;", "event", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln02/a;Ljava/lang/String;)V", "Lcom/expedia/analytics/legacy/AppAnalytics;", "Lr02/d;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ug3.b */
/* loaded from: classes6.dex */
public final class C75621b implements InterfaceC75620a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AppAnalytics appAnalytics;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC63523d eventMapper;

    public C75621b(@NotNull AppAnalytics appAnalytics, @NotNull InterfaceC63523d eventMapper) {
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(eventMapper, "eventMapper");
        this.appAnalytics = appAnalytics;
        this.eventMapper = eventMapper;
    }

    @Override // ug3.InterfaceC75620a
    /* renamed from: a */
    public void mo236932a(@NotNull CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel data, @NotNull AbstractC7318s interaction, @NotNull String pageIdentifier) {
        CollectionClickstreamAnalytics collectionClickstreamAnalytics;
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesActionLink onIncentivesActionLink;
        CollectionLodgingCarouselComponentLoadQuery.SelectedAnalytics selectedAnalytics;
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesActionLink onIncentivesActionLink2;
        CollectionLodgingCarouselComponentLoadQuery.PresentedAnalytics presentedAnalytics;
        CollectionClickstreamAnalytics collectionClickstreamAnalytics2;
        CollectionClickstreamAnalytics collectionClickstreamAnalytics3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
        InterfaceC53526a hVar = null;
        hVar = null;
        hVar = null;
        hVar = null;
        hVar = null;
        hVar = null;
        hVar = null;
        collectionClickstreamAnalytics = null;
        collectionClickstreamAnalytics = null;
        CollectionClickstreamAnalytics collectionClickstreamAnalytics4 = null;
        hVar = null;
        if (interaction instanceof AbstractC7318s.p) {
            CollectionLodgingCarouselComponentLoadQuery.PresentedAnalytics2 presentedAnalytics2 = data.getPresentedAnalytics();
            if (presentedAnalytics2 != null && (collectionClickstreamAnalytics3 = presentedAnalytics2.getCollectionClickstreamAnalytics()) != null) {
                hVar = new InterfaceC53526a.g(collectionClickstreamAnalytics3);
            }
        } else if (interaction instanceof AbstractC7318s.l) {
            CollectionLodgingCarouselComponentLoadQuery.CardLink cardLinkM236933b = m236933b(data, ((AbstractC7318s.l) interaction).getIndex());
            if (cardLinkM236933b != null && (onIncentivesActionLink2 = cardLinkM236933b.getOnIncentivesActionLink()) != null && (presentedAnalytics = onIncentivesActionLink2.getPresentedAnalytics()) != null && (collectionClickstreamAnalytics2 = presentedAnalytics.getCollectionClickstreamAnalytics()) != null) {
                hVar = new InterfaceC53526a.e(collectionClickstreamAnalytics2);
            }
        } else if (interaction instanceof AbstractC7318s.j) {
            CollectionLodgingCarouselComponentLoadQuery.CardLink cardLinkM236933b2 = m236933b(data, ((AbstractC7318s.j) interaction).getIndex());
            if (cardLinkM236933b2 != null && (onIncentivesActionLink = cardLinkM236933b2.getOnIncentivesActionLink()) != null && (selectedAnalytics = onIncentivesActionLink.getSelectedAnalytics()) != null) {
                collectionClickstreamAnalytics4 = selectedAnalytics.getCollectionClickstreamAnalytics();
            }
            hVar = new InterfaceC53526a.f(collectionClickstreamAnalytics4);
        } else if ((interaction instanceof AbstractC7318s.i) && (collectionClickstreamAnalytics = ((AbstractC7318s.i) interaction).getCollectionClickstreamAnalytics()) != null) {
            hVar = new InterfaceC53526a.h(collectionClickstreamAnalytics);
        }
        m236934c(hVar, pageIdentifier);
    }

    /* renamed from: b */
    public final CollectionLodgingCarouselComponentLoadQuery.CardLink m236933b(@NotNull CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, int i14) {
        CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody onCollectionCarouselMediaTilesBody;
        List<CollectionLodgingCarouselComponentLoadQuery.Tile> listM82291d;
        CollectionLodgingCarouselComponentLoadQuery.Tile tile;
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesMediaTile onIncentivesMediaTile;
        Intrinsics.checkNotNullParameter(collectionLodgingCarousel, "<this>");
        CollectionLodgingCarouselComponentLoadQuery.CollectionBody collectionBody = collectionLodgingCarousel.getCollectionBody();
        if (collectionBody == null || (onCollectionCarouselMediaTilesBody = collectionBody.getOnCollectionCarouselMediaTilesBody()) == null || (listM82291d = onCollectionCarouselMediaTilesBody.m82291d()) == null || (tile = (CollectionLodgingCarouselComponentLoadQuery.Tile) CollectionsKt.m123365x0(listM82291d, i14)) == null || (onIncentivesMediaTile = tile.getOnIncentivesMediaTile()) == null) {
            return null;
        }
        return onIncentivesMediaTile.getCardLink();
    }

    /* renamed from: c */
    public final void m236934c(InterfaceC53526a event, String pageIdentifier) {
        Event eventMo197764a;
        if (event == null || (eventMo197764a = this.eventMapper.mo197764a(event, pageIdentifier)) == null) {
            return;
        }
        this.appAnalytics.trackClickStream(eventMo197764a, (String) null);
    }
}
