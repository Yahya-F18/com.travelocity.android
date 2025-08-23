package com.expedia.bookings.launch.megaHero;

import com.expedia.bookings.launch.merchandising.MerchandisingCardViewModel;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingCardViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/launch/megaHero/MerchandisingCardViewModelFactory;", "", "create", "Lcom/expedia/bookings/launch/merchandising/MerchandisingCardViewModel;", "campaign", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "isHero", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface MerchandisingCardViewModelFactory {
    @NotNull
    MerchandisingCardViewModel create(@NotNull MerchandisingCampaign campaign, boolean isHero);
}
