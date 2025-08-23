package com.expedia.bookings.storefront.merch;

import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.launch.MojoCollection;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchSectionFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/storefront/merch/MerchSectionFactory;", "", "createMerchSection", "", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "campaigns", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "tnlTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "mojoCollection", "Lcom/expedia/bookings/launch/MojoCollection;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface MerchSectionFactory {
    @NotNull
    List<StorefrontItem> createMerchSection(@NotNull List<MerchandisingCampaign> campaigns, @NotNull TnLEvaluator tnlTestEvaluator, MojoCollection mojoCollection);
}
