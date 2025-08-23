package com.expedia.bookings.utils;

import aw3.InterfaceC5604i;
import bg.InlineNotification;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams;
import com.expedia.cars.utils.Navigation;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import re.ReferAFriendTile;

/* compiled from: IRAFGraphqlServiceRepo.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H&¢\u0006\u0004\b\b\u0010\u0006J%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;", "", "Law3/i;", "", "Lbg/a$j;", "getSurfaceReferralProgramParts", "()Law3/i;", "Lre/cc0;", "getReferralProgramParts", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", Navigation.CAR_SEARCH_PARAMS, "getSurfaceReferralProgramPartsWithParams", "(Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;)Law3/i;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IRAFGraphqlServiceRepo {
    @NotNull
    InterfaceC5604i<ReferAFriendTile> getReferralProgramParts();

    @NotNull
    InterfaceC5604i<List<InlineNotification.SubBody>> getSurfaceReferralProgramParts();

    @NotNull
    InterfaceC5604i<List<InlineNotification.SubBody>> getSurfaceReferralProgramPartsWithParams(@NotNull SDUIInlineNotificationQueryParams params);
}
