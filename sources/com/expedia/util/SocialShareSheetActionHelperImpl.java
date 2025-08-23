package com.expedia.util;

import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialShareSheetActionHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/util/SocialShareSheetActionHelperImpl;", "Lcom/expedia/util/SocialShareSheetActionHelper;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "shouldUseShareSheetAction", "", "screenState", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareScreenState;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SocialShareSheetActionHelperImpl implements SocialShareSheetActionHelper {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public SocialShareSheetActionHelperImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.util.SocialShareSheetActionHelper
    public boolean shouldUseShareSheetAction(@NotNull ShareScreenState screenState) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return screenState == ShareScreenState.HOTEL_INFO && this.tnLEvaluator.isVariant(TnLMVTValue.SOCIAL_SHARE_ACTION_ON_HOTEL_PDP, true);
    }
}
