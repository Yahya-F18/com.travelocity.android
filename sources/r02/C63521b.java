package r02;

import c02.AbstractC7318s;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.clickstream.schema_v5.Event;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import n02.InterfaceC53526a;
import org.jetbrains.annotations.NotNull;
import p295ho.CollectionClickstreamAnalytics;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: CollectionClickstreamAnalyticsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001f¨\u0006!"}, m122960d2 = {"Lr02/b;", "Lr02/a;", "Ltz2/w;", "trackingProvider", "Lr02/d;", "analyticsToEventMapper", "", "pageName", "<init>", "(Ltz2/w;Lr02/d;Ljava/lang/String;)V", "Lfo/b$m;", "data", "Lc02/s;", "interaction", "Lkotlin/Function1;", "", "fallback", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfo/b$m;Lc02/s;Lkotlin/jvm/functions/Function1;)V", "Ln02/a;", "clickstreamEvent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln02/a;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lfo/b$f;", "b", "(Lfo/b$m;I)Lfo/b$f;", "Lr02/d;", "Ljava/lang/String;", "Ltz2/v;", "Ltz2/v;", "tracking", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r02.b */
/* loaded from: classes19.dex */
public final class C63521b implements InterfaceC63520a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC63523d analyticsToEventMapper;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String pageName;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    public C63521b(@NotNull InterfaceC74591w trackingProvider, @NotNull InterfaceC63523d analyticsToEventMapper, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(analyticsToEventMapper, "analyticsToEventMapper");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.analyticsToEventMapper = analyticsToEventMapper;
        this.pageName = pageName;
        this.tracking = C74592x.m234673a(trackingProvider);
    }

    @Override // r02.InterfaceC63520a
    /* renamed from: a */
    public void mo197760a(@NotNull CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel data, @NotNull AbstractC7318s interaction, @NotNull Function1<? super AbstractC7318s, Unit> fallback) {
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesActionLink onIncentivesActionLink;
        CollectionLodgingCarouselComponentLoadQuery.SelectedAnalytics selectedAnalytics;
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesActionLink onIncentivesActionLink2;
        CollectionLodgingCarouselComponentLoadQuery.PresentedAnalytics presentedAnalytics;
        CollectionClickstreamAnalytics collectionClickstreamAnalytics;
        CollectionClickstreamAnalytics collectionClickstreamAnalytics2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (interaction instanceof AbstractC7318s.p) {
            CollectionLodgingCarouselComponentLoadQuery.PresentedAnalytics2 presentedAnalytics2 = data.getPresentedAnalytics();
            if (presentedAnalytics2 == null || (collectionClickstreamAnalytics2 = presentedAnalytics2.getCollectionClickstreamAnalytics()) == null) {
                fallback.invoke(interaction);
                return;
            } else {
                m197762c(new InterfaceC53526a.g(collectionClickstreamAnalytics2));
                return;
            }
        }
        if (interaction instanceof AbstractC7318s.l) {
            CollectionLodgingCarouselComponentLoadQuery.CardLink cardLinkM197761b = m197761b(data, ((AbstractC7318s.l) interaction).getIndex());
            if (cardLinkM197761b == null || (onIncentivesActionLink2 = cardLinkM197761b.getOnIncentivesActionLink()) == null || (presentedAnalytics = onIncentivesActionLink2.getPresentedAnalytics()) == null || (collectionClickstreamAnalytics = presentedAnalytics.getCollectionClickstreamAnalytics()) == null) {
                fallback.invoke(interaction);
                return;
            } else {
                m197762c(new InterfaceC53526a.e(collectionClickstreamAnalytics));
                return;
            }
        }
        if (interaction instanceof AbstractC7318s.j) {
            fallback.invoke(interaction);
            CollectionLodgingCarouselComponentLoadQuery.CardLink cardLinkM197761b2 = m197761b(data, ((AbstractC7318s.j) interaction).getIndex());
            m197762c(new InterfaceC53526a.f((cardLinkM197761b2 == null || (onIncentivesActionLink = cardLinkM197761b2.getOnIncentivesActionLink()) == null || (selectedAnalytics = onIncentivesActionLink.getSelectedAnalytics()) == null) ? null : selectedAnalytics.getCollectionClickstreamAnalytics()));
        } else {
            if (!(interaction instanceof AbstractC7318s.i)) {
                fallback.invoke(interaction);
                return;
            }
            fallback.invoke(interaction);
            CollectionClickstreamAnalytics collectionClickstreamAnalytics3 = ((AbstractC7318s.i) interaction).getCollectionClickstreamAnalytics();
            if (collectionClickstreamAnalytics3 != null) {
                m197762c(new InterfaceC53526a.h(collectionClickstreamAnalytics3));
            }
        }
    }

    /* renamed from: b */
    public final CollectionLodgingCarouselComponentLoadQuery.CardLink m197761b(CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, int i14) {
        CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody onCollectionCarouselMediaTilesBody;
        List<CollectionLodgingCarouselComponentLoadQuery.Tile> listM82291d;
        CollectionLodgingCarouselComponentLoadQuery.Tile tile;
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesMediaTile onIncentivesMediaTile;
        CollectionLodgingCarouselComponentLoadQuery.CollectionBody collectionBody = collectionLodgingCarousel.getCollectionBody();
        if (collectionBody == null || (onCollectionCarouselMediaTilesBody = collectionBody.getOnCollectionCarouselMediaTilesBody()) == null || (listM82291d = onCollectionCarouselMediaTilesBody.m82291d()) == null || (tile = (CollectionLodgingCarouselComponentLoadQuery.Tile) CollectionsKt.m123365x0(listM82291d, i14)) == null || (onIncentivesMediaTile = tile.getOnIncentivesMediaTile()) == null) {
            return null;
        }
        return onIncentivesMediaTile.getCardLink();
    }

    /* renamed from: c */
    public void m197762c(@NotNull InterfaceC53526a clickstreamEvent) {
        Intrinsics.checkNotNullParameter(clickstreamEvent, "clickstreamEvent");
        Event eventMo197764a = this.analyticsToEventMapper.mo197764a(clickstreamEvent, this.pageName);
        if (eventMo197764a == null) {
            return;
        }
        InterfaceC74590v.a.m234668b(this.tracking, eventMo197764a, null, 2, null);
    }
}
