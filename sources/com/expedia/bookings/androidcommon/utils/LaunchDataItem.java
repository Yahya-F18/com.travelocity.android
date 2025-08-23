package com.expedia.bookings.androidcommon.utils;

import androidx.recyclerview.widget.RecyclerView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchDataItem.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "", "", Element.JSON_PROPERTY_KEY, "<init>", "(I)V", "getKey", "()I", "Landroidx/recyclerview/widget/RecyclerView$e0;", "viewHolder", "", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "I", "LaunchDataKeys", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class LaunchDataItem {
    public static final int $stable = 0;

    @JvmField
    public static final int BRAND_HEADER = 0;
    private final int key;

    @JvmField
    public static final int LOB_VIEW = 1;

    @JvmField
    public static final int SIGN_IN_VIEW = 2;

    @JvmField
    public static final int ITIN_VIEW = 3;

    @JvmField
    public static final int ATTACH_CARD = 4;

    @JvmField
    public static final int SECTION_HEADER_VIEW = 6;

    @JvmField
    public static final int REWARD_CARD_VIEW = 8;

    @JvmField
    public static final int JOIN_REWARDS_CARD_VIEW = 10;

    @JvmField
    public static final int MERCHANDISING = 11;

    @JvmField
    public static final int TRIP_PLANNING = 24;

    @JvmField
    public static final int TRIPS_SEE_ALL_BUTTON = 26;

    @JvmField
    public static final int FRIEND_REFERRAL_CARD_VIEW = 27;

    @JvmField
    public static final int TVLY_CFG_CARD_VIEW = 28;

    @JvmField
    public static final int INAPP_NOTIFICATION_CARD = 33;

    @JvmField
    public static final int COLLAPSED_LOB_VIEW = 36;

    @JvmField
    public static final int COUPON_CARD = 39;

    @JvmField
    public static final int REWARD_CARD_REDESIGN_VIEW = 40;

    @JvmField
    public static final int PULL_REFRESH_MESSAGE = 41;

    @JvmField
    public static final int SECTION_SUBHEADER_VIEW = 44;

    @JvmField
    public static final int MEGA_HERO_VIEW = 46;

    @JvmField
    public static final int SIMPLIFIED_LOB_VIEW = 47;

    public LaunchDataItem(int i14) {
        this.key = i14;
    }

    public void bindData(@NotNull RecyclerView.AbstractC4667e0 viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public final int getKey() {
        return this.key;
    }
}
