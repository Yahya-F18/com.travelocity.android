package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CollectionPaginationContextInput;
import md0.PageContextInput;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryHeroCarouselProperties;

/* compiled from: DiscoveryCollectionCarouselItem.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u00016BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJf\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b+\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b,\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b-\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b\u000b\u0010\u0019R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b\f\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u0010\u001cR\u001a\u00102\u001a\u0002018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/TemplateComponentItem;", "", "collectionId", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;", "style", "id", "templateComponentId", TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, "", "isLoading", "isFnFVersion", "Lmd0/s73;", "lob", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLmd0/s73;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;", "component3", "component4", "component5", "component6", "()Z", "component7", "component8", "()Lmd0/s73;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLmd0/s73;)Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCollectionId", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;", "getStyle", "getId", "getTemplateComponentId", "getPayloadId", "Z", "Lmd0/s73;", "getLob", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "CollectionCarouselItemStyle", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DiscoveryCollectionCarouselItem extends TemplateComponentItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String collectionId;

    @NotNull
    private final String id;
    private final boolean isFnFVersion;
    private final boolean isLoading;
    private final s73 lob;
    private final String payloadId;

    @NotNull
    private final CollectionCarouselItemStyle style;
    private final String templateComponentId;

    /* compiled from: DiscoveryCollectionCarouselItem.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0002\u001a\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;", "", "<init>", "()V", "Lma/w0;", "", "getHideHeaderTitle", "()Lma/w0;", "hideHeaderTitle", "getHideHeaderSubtitle", "hideHeaderSubtitle", "getHideHeaderDescription", "hideHeaderDescription", "getHideSummary", "hideSummary", "getHideTermsAndConditions", "hideTermsAndConditions", "Lmd0/wl2;", "getPageContext", "pageContext", "Lmd0/u10;", "getPaginationContext", "()Lmd0/u10;", "paginationContext", "Discovery", "Hero", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle$Discovery;", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle$Hero;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static abstract class CollectionCarouselItemStyle {
        public static final int $stable = 0;

        /* compiled from: DiscoveryCollectionCarouselItem.kt */
        @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0018\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0018\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0086\u0001\u0010\u0018\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010\u0010R\"\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b&\u0010\u0010R\"\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b'\u0010\u0010R\"\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b(\u0010\u0010R\"\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b)\u0010\u0010R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0016R\"\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b,\u0010\u0010¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle$Discovery;", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;", "Lma/w0;", "", "hideHeaderTitle", "hideHeaderSubtitle", "hideHeaderDescription", "hideSummary", "hideTermsAndConditions", "Lmd0/u10;", "paginationContext", "Lmd0/wl2;", "pageContext", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/u10;Lma/w0;)V", "component1", "()Lma/w0;", "component2", "component3", "component4", "component5", "component6", "()Lmd0/u10;", "component7", "copy", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/u10;Lma/w0;)Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle$Discovery;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getHideHeaderTitle", "getHideHeaderSubtitle", "getHideHeaderDescription", "getHideSummary", "getHideTermsAndConditions", "Lmd0/u10;", "getPaginationContext", "getPageContext", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class Discovery extends CollectionCarouselItemStyle {
            public static final int $stable = 8;

            @NotNull
            private final AbstractC46506w0<Boolean> hideHeaderDescription;

            @NotNull
            private final AbstractC46506w0<Boolean> hideHeaderSubtitle;

            @NotNull
            private final AbstractC46506w0<Boolean> hideHeaderTitle;

            @NotNull
            private final AbstractC46506w0<Boolean> hideSummary;

            @NotNull
            private final AbstractC46506w0<Boolean> hideTermsAndConditions;

            @NotNull
            private final AbstractC46506w0<PageContextInput> pageContext;

            @NotNull
            private final CollectionPaginationContextInput paginationContext;

            public Discovery() {
                this(null, null, null, null, null, null, null, 127, null);
            }

            public static /* synthetic */ Discovery copy$default(Discovery discovery, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, CollectionPaginationContextInput collectionPaginationContextInput, AbstractC46506w0 abstractC46506w06, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    abstractC46506w0 = discovery.hideHeaderTitle;
                }
                if ((i14 & 2) != 0) {
                    abstractC46506w02 = discovery.hideHeaderSubtitle;
                }
                if ((i14 & 4) != 0) {
                    abstractC46506w03 = discovery.hideHeaderDescription;
                }
                if ((i14 & 8) != 0) {
                    abstractC46506w04 = discovery.hideSummary;
                }
                if ((i14 & 16) != 0) {
                    abstractC46506w05 = discovery.hideTermsAndConditions;
                }
                if ((i14 & 32) != 0) {
                    collectionPaginationContextInput = discovery.paginationContext;
                }
                if ((i14 & 64) != 0) {
                    abstractC46506w06 = discovery.pageContext;
                }
                CollectionPaginationContextInput collectionPaginationContextInput2 = collectionPaginationContextInput;
                AbstractC46506w0 abstractC46506w07 = abstractC46506w06;
                AbstractC46506w0 abstractC46506w08 = abstractC46506w05;
                AbstractC46506w0 abstractC46506w09 = abstractC46506w03;
                return discovery.copy(abstractC46506w0, abstractC46506w02, abstractC46506w09, abstractC46506w04, abstractC46506w08, collectionPaginationContextInput2, abstractC46506w07);
            }

            @NotNull
            public final AbstractC46506w0<Boolean> component1() {
                return this.hideHeaderTitle;
            }

            @NotNull
            public final AbstractC46506w0<Boolean> component2() {
                return this.hideHeaderSubtitle;
            }

            @NotNull
            public final AbstractC46506w0<Boolean> component3() {
                return this.hideHeaderDescription;
            }

            @NotNull
            public final AbstractC46506w0<Boolean> component4() {
                return this.hideSummary;
            }

            @NotNull
            public final AbstractC46506w0<Boolean> component5() {
                return this.hideTermsAndConditions;
            }

            @NotNull
            /* renamed from: component6, reason: from getter */
            public final CollectionPaginationContextInput getPaginationContext() {
                return this.paginationContext;
            }

            @NotNull
            public final AbstractC46506w0<PageContextInput> component7() {
                return this.pageContext;
            }

            @NotNull
            public final Discovery copy(@NotNull AbstractC46506w0<Boolean> hideHeaderTitle, @NotNull AbstractC46506w0<Boolean> hideHeaderSubtitle, @NotNull AbstractC46506w0<Boolean> hideHeaderDescription, @NotNull AbstractC46506w0<Boolean> hideSummary, @NotNull AbstractC46506w0<Boolean> hideTermsAndConditions, @NotNull CollectionPaginationContextInput paginationContext, @NotNull AbstractC46506w0<PageContextInput> pageContext) {
                Intrinsics.checkNotNullParameter(hideHeaderTitle, "hideHeaderTitle");
                Intrinsics.checkNotNullParameter(hideHeaderSubtitle, "hideHeaderSubtitle");
                Intrinsics.checkNotNullParameter(hideHeaderDescription, "hideHeaderDescription");
                Intrinsics.checkNotNullParameter(hideSummary, "hideSummary");
                Intrinsics.checkNotNullParameter(hideTermsAndConditions, "hideTermsAndConditions");
                Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
                Intrinsics.checkNotNullParameter(pageContext, "pageContext");
                return new Discovery(hideHeaderTitle, hideHeaderSubtitle, hideHeaderDescription, hideSummary, hideTermsAndConditions, paginationContext, pageContext);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Discovery)) {
                    return false;
                }
                Discovery discovery = (Discovery) other;
                return Intrinsics.m123810e(this.hideHeaderTitle, discovery.hideHeaderTitle) && Intrinsics.m123810e(this.hideHeaderSubtitle, discovery.hideHeaderSubtitle) && Intrinsics.m123810e(this.hideHeaderDescription, discovery.hideHeaderDescription) && Intrinsics.m123810e(this.hideSummary, discovery.hideSummary) && Intrinsics.m123810e(this.hideTermsAndConditions, discovery.hideTermsAndConditions) && Intrinsics.m123810e(this.paginationContext, discovery.paginationContext) && Intrinsics.m123810e(this.pageContext, discovery.pageContext);
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<Boolean> getHideHeaderDescription() {
                return this.hideHeaderDescription;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<Boolean> getHideHeaderSubtitle() {
                return this.hideHeaderSubtitle;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<Boolean> getHideHeaderTitle() {
                return this.hideHeaderTitle;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<Boolean> getHideSummary() {
                return this.hideSummary;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<Boolean> getHideTermsAndConditions() {
                return this.hideTermsAndConditions;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<PageContextInput> getPageContext() {
                return this.pageContext;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public CollectionPaginationContextInput getPaginationContext() {
                return this.paginationContext;
            }

            public int hashCode() {
                return (((((((((((this.hideHeaderTitle.hashCode() * 31) + this.hideHeaderSubtitle.hashCode()) * 31) + this.hideHeaderDescription.hashCode()) * 31) + this.hideSummary.hashCode()) * 31) + this.hideTermsAndConditions.hashCode()) * 31) + this.paginationContext.hashCode()) * 31) + this.pageContext.hashCode();
            }

            @NotNull
            public String toString() {
                return "Discovery(hideHeaderTitle=" + this.hideHeaderTitle + ", hideHeaderSubtitle=" + this.hideHeaderSubtitle + ", hideHeaderDescription=" + this.hideHeaderDescription + ", hideSummary=" + this.hideSummary + ", hideTermsAndConditions=" + this.hideTermsAndConditions + ", paginationContext=" + this.paginationContext + ", pageContext=" + this.pageContext + ")";
            }

            public /* synthetic */ Discovery(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, CollectionPaginationContextInput collectionPaginationContextInput, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
                this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? new CollectionPaginationContextInput(null, null, null, 7, null) : collectionPaginationContextInput, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Discovery(@NotNull AbstractC46506w0<Boolean> hideHeaderTitle, @NotNull AbstractC46506w0<Boolean> hideHeaderSubtitle, @NotNull AbstractC46506w0<Boolean> hideHeaderDescription, @NotNull AbstractC46506w0<Boolean> hideSummary, @NotNull AbstractC46506w0<Boolean> hideTermsAndConditions, @NotNull CollectionPaginationContextInput paginationContext, @NotNull AbstractC46506w0<PageContextInput> pageContext) {
                super(null);
                Intrinsics.checkNotNullParameter(hideHeaderTitle, "hideHeaderTitle");
                Intrinsics.checkNotNullParameter(hideHeaderSubtitle, "hideHeaderSubtitle");
                Intrinsics.checkNotNullParameter(hideHeaderDescription, "hideHeaderDescription");
                Intrinsics.checkNotNullParameter(hideSummary, "hideSummary");
                Intrinsics.checkNotNullParameter(hideTermsAndConditions, "hideTermsAndConditions");
                Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
                Intrinsics.checkNotNullParameter(pageContext, "pageContext");
                this.hideHeaderTitle = hideHeaderTitle;
                this.hideHeaderSubtitle = hideHeaderSubtitle;
                this.hideHeaderDescription = hideHeaderDescription;
                this.hideSummary = hideSummary;
                this.hideTermsAndConditions = hideTermsAndConditions;
                this.paginationContext = paginationContext;
                this.pageContext = pageContext;
            }
        }

        public /* synthetic */ CollectionCarouselItemStyle(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public abstract AbstractC46506w0<Boolean> getHideHeaderDescription();

        @NotNull
        public abstract AbstractC46506w0<Boolean> getHideHeaderSubtitle();

        @NotNull
        public abstract AbstractC46506w0<Boolean> getHideHeaderTitle();

        @NotNull
        public abstract AbstractC46506w0<Boolean> getHideSummary();

        @NotNull
        public abstract AbstractC46506w0<Boolean> getHideTermsAndConditions();

        @NotNull
        public abstract AbstractC46506w0<PageContextInput> getPageContext();

        @NotNull
        public abstract CollectionPaginationContextInput getPaginationContext();

        private CollectionCarouselItemStyle() {
        }

        /* compiled from: DiscoveryCollectionCarouselItem.kt */
        @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0018\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0018\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0090\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012R\"\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0014R\"\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b,\u0010\u0014R\"\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b-\u0010\u0014R\"\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b.\u0010\u0014R\"\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b/\u0010\u0014R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b1\u0010\u001aR\"\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b2\u0010\u0014¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle$Hero;", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;", "Lp02/b;", "heroCarouselProperties", "Lma/w0;", "", "hideHeaderTitle", "hideHeaderSubtitle", "hideHeaderDescription", "hideSummary", "hideTermsAndConditions", "Lmd0/u10;", "paginationContext", "Lmd0/wl2;", "pageContext", "<init>", "(Lp02/b;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/u10;Lma/w0;)V", "component1", "()Lp02/b;", "component2", "()Lma/w0;", "component3", "component4", "component5", "component6", "component7", "()Lmd0/u10;", "component8", "copy", "(Lp02/b;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/u10;Lma/w0;)Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle$Hero;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lp02/b;", "getHeroCarouselProperties", "Lma/w0;", "getHideHeaderTitle", "getHideHeaderSubtitle", "getHideHeaderDescription", "getHideSummary", "getHideTermsAndConditions", "Lmd0/u10;", "getPaginationContext", "getPageContext", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class Hero extends CollectionCarouselItemStyle {
            public static final int $stable = 8;

            @NotNull
            private final DiscoveryHeroCarouselProperties heroCarouselProperties;

            @NotNull
            private final AbstractC46506w0<Boolean> hideHeaderDescription;

            @NotNull
            private final AbstractC46506w0<Boolean> hideHeaderSubtitle;

            @NotNull
            private final AbstractC46506w0<Boolean> hideHeaderTitle;

            @NotNull
            private final AbstractC46506w0<Boolean> hideSummary;

            @NotNull
            private final AbstractC46506w0<Boolean> hideTermsAndConditions;

            @NotNull
            private final AbstractC46506w0<PageContextInput> pageContext;

            @NotNull
            private final CollectionPaginationContextInput paginationContext;

            public /* synthetic */ Hero(DiscoveryHeroCarouselProperties discoveryHeroCarouselProperties, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, CollectionPaginationContextInput collectionPaginationContextInput, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
                this(discoveryHeroCarouselProperties, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 64) != 0 ? new CollectionPaginationContextInput(null, null, null, 7, null) : collectionPaginationContextInput, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
            }

            public static /* synthetic */ Hero copy$default(Hero hero, DiscoveryHeroCarouselProperties discoveryHeroCarouselProperties, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, CollectionPaginationContextInput collectionPaginationContextInput, AbstractC46506w0 abstractC46506w06, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    discoveryHeroCarouselProperties = hero.heroCarouselProperties;
                }
                if ((i14 & 2) != 0) {
                    abstractC46506w0 = hero.hideHeaderTitle;
                }
                if ((i14 & 4) != 0) {
                    abstractC46506w02 = hero.hideHeaderSubtitle;
                }
                if ((i14 & 8) != 0) {
                    abstractC46506w03 = hero.hideHeaderDescription;
                }
                if ((i14 & 16) != 0) {
                    abstractC46506w04 = hero.hideSummary;
                }
                if ((i14 & 32) != 0) {
                    abstractC46506w05 = hero.hideTermsAndConditions;
                }
                if ((i14 & 64) != 0) {
                    collectionPaginationContextInput = hero.paginationContext;
                }
                if ((i14 & 128) != 0) {
                    abstractC46506w06 = hero.pageContext;
                }
                CollectionPaginationContextInput collectionPaginationContextInput2 = collectionPaginationContextInput;
                AbstractC46506w0 abstractC46506w07 = abstractC46506w06;
                AbstractC46506w0 abstractC46506w08 = abstractC46506w04;
                AbstractC46506w0 abstractC46506w09 = abstractC46506w05;
                return hero.copy(discoveryHeroCarouselProperties, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w08, abstractC46506w09, collectionPaginationContextInput2, abstractC46506w07);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final DiscoveryHeroCarouselProperties getHeroCarouselProperties() {
                return this.heroCarouselProperties;
            }

            @NotNull
            public final AbstractC46506w0<Boolean> component2() {
                return this.hideHeaderTitle;
            }

            @NotNull
            public final AbstractC46506w0<Boolean> component3() {
                return this.hideHeaderSubtitle;
            }

            @NotNull
            public final AbstractC46506w0<Boolean> component4() {
                return this.hideHeaderDescription;
            }

            @NotNull
            public final AbstractC46506w0<Boolean> component5() {
                return this.hideSummary;
            }

            @NotNull
            public final AbstractC46506w0<Boolean> component6() {
                return this.hideTermsAndConditions;
            }

            @NotNull
            /* renamed from: component7, reason: from getter */
            public final CollectionPaginationContextInput getPaginationContext() {
                return this.paginationContext;
            }

            @NotNull
            public final AbstractC46506w0<PageContextInput> component8() {
                return this.pageContext;
            }

            @NotNull
            public final Hero copy(@NotNull DiscoveryHeroCarouselProperties heroCarouselProperties, @NotNull AbstractC46506w0<Boolean> hideHeaderTitle, @NotNull AbstractC46506w0<Boolean> hideHeaderSubtitle, @NotNull AbstractC46506w0<Boolean> hideHeaderDescription, @NotNull AbstractC46506w0<Boolean> hideSummary, @NotNull AbstractC46506w0<Boolean> hideTermsAndConditions, @NotNull CollectionPaginationContextInput paginationContext, @NotNull AbstractC46506w0<PageContextInput> pageContext) {
                Intrinsics.checkNotNullParameter(heroCarouselProperties, "heroCarouselProperties");
                Intrinsics.checkNotNullParameter(hideHeaderTitle, "hideHeaderTitle");
                Intrinsics.checkNotNullParameter(hideHeaderSubtitle, "hideHeaderSubtitle");
                Intrinsics.checkNotNullParameter(hideHeaderDescription, "hideHeaderDescription");
                Intrinsics.checkNotNullParameter(hideSummary, "hideSummary");
                Intrinsics.checkNotNullParameter(hideTermsAndConditions, "hideTermsAndConditions");
                Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
                Intrinsics.checkNotNullParameter(pageContext, "pageContext");
                return new Hero(heroCarouselProperties, hideHeaderTitle, hideHeaderSubtitle, hideHeaderDescription, hideSummary, hideTermsAndConditions, paginationContext, pageContext);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Hero)) {
                    return false;
                }
                Hero hero = (Hero) other;
                return Intrinsics.m123810e(this.heroCarouselProperties, hero.heroCarouselProperties) && Intrinsics.m123810e(this.hideHeaderTitle, hero.hideHeaderTitle) && Intrinsics.m123810e(this.hideHeaderSubtitle, hero.hideHeaderSubtitle) && Intrinsics.m123810e(this.hideHeaderDescription, hero.hideHeaderDescription) && Intrinsics.m123810e(this.hideSummary, hero.hideSummary) && Intrinsics.m123810e(this.hideTermsAndConditions, hero.hideTermsAndConditions) && Intrinsics.m123810e(this.paginationContext, hero.paginationContext) && Intrinsics.m123810e(this.pageContext, hero.pageContext);
            }

            @NotNull
            public final DiscoveryHeroCarouselProperties getHeroCarouselProperties() {
                return this.heroCarouselProperties;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<Boolean> getHideHeaderDescription() {
                return this.hideHeaderDescription;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<Boolean> getHideHeaderSubtitle() {
                return this.hideHeaderSubtitle;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<Boolean> getHideHeaderTitle() {
                return this.hideHeaderTitle;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<Boolean> getHideSummary() {
                return this.hideSummary;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<Boolean> getHideTermsAndConditions() {
                return this.hideTermsAndConditions;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public AbstractC46506w0<PageContextInput> getPageContext() {
                return this.pageContext;
            }

            @Override // com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle
            @NotNull
            public CollectionPaginationContextInput getPaginationContext() {
                return this.paginationContext;
            }

            public int hashCode() {
                return (((((((((((((this.heroCarouselProperties.hashCode() * 31) + this.hideHeaderTitle.hashCode()) * 31) + this.hideHeaderSubtitle.hashCode()) * 31) + this.hideHeaderDescription.hashCode()) * 31) + this.hideSummary.hashCode()) * 31) + this.hideTermsAndConditions.hashCode()) * 31) + this.paginationContext.hashCode()) * 31) + this.pageContext.hashCode();
            }

            @NotNull
            public String toString() {
                return "Hero(heroCarouselProperties=" + this.heroCarouselProperties + ", hideHeaderTitle=" + this.hideHeaderTitle + ", hideHeaderSubtitle=" + this.hideHeaderSubtitle + ", hideHeaderDescription=" + this.hideHeaderDescription + ", hideSummary=" + this.hideSummary + ", hideTermsAndConditions=" + this.hideTermsAndConditions + ", paginationContext=" + this.paginationContext + ", pageContext=" + this.pageContext + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Hero(@NotNull DiscoveryHeroCarouselProperties heroCarouselProperties, @NotNull AbstractC46506w0<Boolean> hideHeaderTitle, @NotNull AbstractC46506w0<Boolean> hideHeaderSubtitle, @NotNull AbstractC46506w0<Boolean> hideHeaderDescription, @NotNull AbstractC46506w0<Boolean> hideSummary, @NotNull AbstractC46506w0<Boolean> hideTermsAndConditions, @NotNull CollectionPaginationContextInput paginationContext, @NotNull AbstractC46506w0<PageContextInput> pageContext) {
                super(null);
                Intrinsics.checkNotNullParameter(heroCarouselProperties, "heroCarouselProperties");
                Intrinsics.checkNotNullParameter(hideHeaderTitle, "hideHeaderTitle");
                Intrinsics.checkNotNullParameter(hideHeaderSubtitle, "hideHeaderSubtitle");
                Intrinsics.checkNotNullParameter(hideHeaderDescription, "hideHeaderDescription");
                Intrinsics.checkNotNullParameter(hideSummary, "hideSummary");
                Intrinsics.checkNotNullParameter(hideTermsAndConditions, "hideTermsAndConditions");
                Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
                Intrinsics.checkNotNullParameter(pageContext, "pageContext");
                this.heroCarouselProperties = heroCarouselProperties;
                this.hideHeaderTitle = hideHeaderTitle;
                this.hideHeaderSubtitle = hideHeaderSubtitle;
                this.hideHeaderDescription = hideHeaderDescription;
                this.hideSummary = hideSummary;
                this.hideTermsAndConditions = hideTermsAndConditions;
                this.paginationContext = paginationContext;
                this.pageContext = pageContext;
            }
        }
    }

    public /* synthetic */ DiscoveryCollectionCarouselItem(String str, CollectionCarouselItemStyle collectionCarouselItemStyle, String str2, String str3, String str4, boolean z14, boolean z15, s73 s73Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, collectionCarouselItemStyle, str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? false : z14, (i14 & 64) != 0 ? false : z15, (i14 & 128) != 0 ? null : s73Var);
    }

    public static /* synthetic */ DiscoveryCollectionCarouselItem copy$default(DiscoveryCollectionCarouselItem discoveryCollectionCarouselItem, String str, CollectionCarouselItemStyle collectionCarouselItemStyle, String str2, String str3, String str4, boolean z14, boolean z15, s73 s73Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = discoveryCollectionCarouselItem.collectionId;
        }
        if ((i14 & 2) != 0) {
            collectionCarouselItemStyle = discoveryCollectionCarouselItem.style;
        }
        if ((i14 & 4) != 0) {
            str2 = discoveryCollectionCarouselItem.id;
        }
        if ((i14 & 8) != 0) {
            str3 = discoveryCollectionCarouselItem.templateComponentId;
        }
        if ((i14 & 16) != 0) {
            str4 = discoveryCollectionCarouselItem.payloadId;
        }
        if ((i14 & 32) != 0) {
            z14 = discoveryCollectionCarouselItem.isLoading;
        }
        if ((i14 & 64) != 0) {
            z15 = discoveryCollectionCarouselItem.isFnFVersion;
        }
        if ((i14 & 128) != 0) {
            s73Var = discoveryCollectionCarouselItem.lob;
        }
        boolean z16 = z15;
        s73 s73Var2 = s73Var;
        String str5 = str4;
        boolean z17 = z14;
        return discoveryCollectionCarouselItem.copy(str, collectionCarouselItemStyle, str2, str3, str5, z17, z16, s73Var2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CollectionCarouselItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTemplateComponentId() {
        return this.templateComponentId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPayloadId() {
        return this.payloadId;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsFnFVersion() {
        return this.isFnFVersion;
    }

    /* renamed from: component8, reason: from getter */
    public final s73 getLob() {
        return this.lob;
    }

    @NotNull
    public final DiscoveryCollectionCarouselItem copy(@NotNull String collectionId, @NotNull CollectionCarouselItemStyle style, @NotNull String id4, String templateComponentId, String payloadId, boolean isLoading, boolean isFnFVersion, s73 lob) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new DiscoveryCollectionCarouselItem(collectionId, style, id4, templateComponentId, payloadId, isLoading, isFnFVersion, lob);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryCollectionCarouselItem)) {
            return false;
        }
        DiscoveryCollectionCarouselItem discoveryCollectionCarouselItem = (DiscoveryCollectionCarouselItem) other;
        return Intrinsics.m123810e(this.collectionId, discoveryCollectionCarouselItem.collectionId) && Intrinsics.m123810e(this.style, discoveryCollectionCarouselItem.style) && Intrinsics.m123810e(this.id, discoveryCollectionCarouselItem.id) && Intrinsics.m123810e(this.templateComponentId, discoveryCollectionCarouselItem.templateComponentId) && Intrinsics.m123810e(this.payloadId, discoveryCollectionCarouselItem.payloadId) && this.isLoading == discoveryCollectionCarouselItem.isLoading && this.isFnFVersion == discoveryCollectionCarouselItem.isFnFVersion && this.lob == discoveryCollectionCarouselItem.lob;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final s73 getLob() {
        return this.lob;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    public String getPayloadId() {
        return this.payloadId;
    }

    @NotNull
    public final CollectionCarouselItemStyle getStyle() {
        return this.style;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    public String getTemplateComponentId() {
        return this.templateComponentId;
    }

    public int hashCode() {
        int iHashCode = ((((this.collectionId.hashCode() * 31) + this.style.hashCode()) * 31) + this.id.hashCode()) * 31;
        String str = this.templateComponentId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payloadId;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isFnFVersion)) * 31;
        s73 s73Var = this.lob;
        return iHashCode3 + (s73Var != null ? s73Var.hashCode() : 0);
    }

    public final boolean isFnFVersion() {
        return this.isFnFVersion;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    /* renamed from: isLoading */
    public boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "DiscoveryCollectionCarouselItem(collectionId=" + this.collectionId + ", style=" + this.style + ", id=" + this.id + ", templateComponentId=" + this.templateComponentId + ", payloadId=" + this.payloadId + ", isLoading=" + this.isLoading + ", isFnFVersion=" + this.isFnFVersion + ", lob=" + this.lob + ")";
    }

    public DiscoveryCollectionCarouselItem(@NotNull String collectionId, @NotNull CollectionCarouselItemStyle style, @NotNull String id4, String str, String str2, boolean z14, boolean z15, s73 s73Var) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.collectionId = collectionId;
        this.style = style;
        this.id = id4;
        this.templateComponentId = str;
        this.payloadId = str2;
        this.isLoading = z14;
        this.isFnFVersion = z15;
        this.lob = s73Var;
        this.blockViewType = BlockViewType.DISCOVERY_COLLECTION_CAROUSEL;
    }
}
