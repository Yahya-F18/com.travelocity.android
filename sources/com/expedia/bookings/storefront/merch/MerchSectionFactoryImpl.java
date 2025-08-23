package com.expedia.bookings.storefront.merch;

import com.expedia.bookings.androidcommon.extensions.CollectionsExtKt;
import com.expedia.bookings.androidcommon.merch.MerchItemFactory;
import com.expedia.bookings.androidcommon.merch.MerchStorefrontHelper;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.androidcommon.uilistitem.TypographyListItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.MojoCollection;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchSectionFactory.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/storefront/merch/MerchSectionFactoryImpl;", "Lcom/expedia/bookings/storefront/merch/MerchSectionFactory;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "featureConfiguration", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "helper", "Lcom/expedia/bookings/androidcommon/merch/MerchStorefrontHelper;", "merchItemFactory", "Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lcom/expedia/bookings/androidcommon/merch/MerchStorefrontHelper;Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;)V", "createMerchSection", "", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "campaigns", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "tnlTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "mojoCollection", "Lcom/expedia/bookings/launch/MojoCollection;", "shouldShowMerchandising", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MerchSectionFactoryImpl implements MerchSectionFactory {
    public static final int $stable = 8;

    @NotNull
    private final BaseFeatureConfigurationInterface featureConfiguration;

    @NotNull
    private final MerchStorefrontHelper helper;

    @NotNull
    private final MerchItemFactory merchItemFactory;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    public MerchSectionFactoryImpl(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull BaseFeatureConfigurationInterface featureConfiguration, @NotNull MerchStorefrontHelper helper, @NotNull MerchItemFactory merchItemFactory) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(merchItemFactory, "merchItemFactory");
        this.pointOfSaleSource = pointOfSaleSource;
        this.featureConfiguration = featureConfiguration;
        this.helper = helper;
        this.merchItemFactory = merchItemFactory;
    }

    private final boolean shouldShowMerchandising() {
        return (this.pointOfSaleSource.getPointOfSale().getPointOfSaleId() == PointOfSaleId.VIETNAM || this.featureConfiguration.shouldHandleForCarRentals()) ? false : true;
    }

    @Override // com.expedia.bookings.storefront.merch.MerchSectionFactory
    @NotNull
    public List<StorefrontItem> createMerchSection(@NotNull List<MerchandisingCampaign> campaigns, @NotNull TnLEvaluator tnlTestEvaluator, MojoCollection mojoCollection) {
        Intrinsics.checkNotNullParameter(campaigns, "campaigns");
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        ArrayList arrayList = new ArrayList();
        if (tnlTestEvaluator.isVariant(TnLMVTValue.MOJO_MERCH_TILES, true)) {
            CollectionsExtKt.addIfNonNull(arrayList, mojoCollection != null ? mojoCollection.getMojoMerchTiles() : null);
            return arrayList;
        }
        if (!campaigns.isEmpty() && shouldShowMerchandising()) {
            arrayList.add(new TypographyListItem("merch_header", this.helper.sectionTitle(), AbstractC52077e.g.f208213b));
            List<MerchandisingCampaign> list = campaigns;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                arrayList2.add(this.merchItemFactory.createMerchItem((MerchandisingCampaign) obj, false, i14));
                i14 = i15;
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        return arrayList;
    }
}
