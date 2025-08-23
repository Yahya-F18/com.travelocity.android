package com.expedia.destination.utils;

import com.expedia.destination.model.PropertyRecommendationsQueryParams;
import com.expedia.destination.navigation.ScreenKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.DiscoveryDestinationContextInput;
import md0.DiscoveryLodgingContextInput;
import md0.DiscoveryPlaceIdInput;
import md0.DiscoveryRecommendationContextInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.ki0;
import md0.nh0;
import md0.si0;
import md0.ti0;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyRecommendationsHelper.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/destination/utils/PropertyRecommendationsHelperImpl;", "Lcom/expedia/destination/utils/PropertyRecommendationsHelper;", "<init>", "()V", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lmd0/ri0;", "generateRecommendationContext", "(Ljava/lang/String;)Lmd0/ri0;", "Lcom/expedia/destination/model/PropertyRecommendationsQueryParams;", "generatePropertyRecommendationsQueryParams", "(Ljava/lang/String;)Lcom/expedia/destination/model/PropertyRecommendationsQueryParams;", "Lmd0/nh0;", "contentSize", "Lmd0/nh0;", "", "Lmd0/si0;", "inputContext", "Ljava/util/List;", "Lmd0/ki0;", "offeringType", "Lmd0/ki0;", "Lmd0/xx1;", "outputLineOfBusiness", "Lmd0/xx1;", "Lmd0/ti0;", "strategy", "Lmd0/ti0;", "Lmd0/t93;", OTUXParamsKeys.OT_UX_FILTER_LIST, "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PropertyRecommendationsHelperImpl implements PropertyRecommendationsHelper {
    public static final int $stable = 8;

    @NotNull
    private final nh0 contentSize = nh0.f196381o;

    @NotNull
    private final List<si0> inputContext = C41062e.m123518e(si0.f200811g);

    @NotNull
    private final ki0 offeringType = ki0.f194350h;

    @NotNull
    private final xx1 outputLineOfBusiness = xx1.f206408l;

    @NotNull
    private final ti0 strategy = ti0.f201538o;

    @NotNull
    private final List<SelectedValueInput> filterList = C41063f.m123530q(new SelectedValueInput(ConstantsKt.STAR_RATING_4, ""), new SelectedValueInput(ConstantsKt.STAR_RATING_5, ""), new SelectedValueInput(ConstantsKt.GUEST_RATING_VERY_GOOD, ""));

    private final DiscoveryRecommendationContextInput generateRecommendationContext(String placeId) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        DefaultConstructorMarker defaultConstructorMarker = null;
        AbstractC46506w0 abstractC46506w0 = null;
        AbstractC46506w0 abstractC46506w02 = null;
        return new DiscoveryRecommendationContextInput(companion.m146518b(new DiscoveryDestinationContextInput(null, null, companion.m146518b(new DiscoveryPlaceIdInput(placeId, null, 2, null)), 3, null)), null, companion.m146518b(new DiscoveryLodgingContextInput(null, abstractC46506w0, abstractC46506w02, null, null, companion.m146518b(new ShoppingSearchCriteriaInput(null, null, null, null, companion.m146518b(this.filterList), 15, null)), 31, defaultConstructorMarker)), abstractC46506w0, abstractC46506w02, companion.m146518b(this.outputLineOfBusiness), companion.m146518b(ConstantsKt.PAGE_ID), null, 154, defaultConstructorMarker);
    }

    @Override // com.expedia.destination.utils.PropertyRecommendationsHelper
    @NotNull
    public PropertyRecommendationsQueryParams generatePropertyRecommendationsQueryParams(@NotNull String placeId) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        return new PropertyRecommendationsQueryParams(this.contentSize, this.inputContext, this.offeringType, ConstantsKt.PLACEMENT_ID, generateRecommendationContext(placeId), this.strategy, ConstantsKt.CONFIGURATION_ID);
    }
}
