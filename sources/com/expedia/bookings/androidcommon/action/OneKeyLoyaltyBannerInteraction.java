package com.expedia.bookings.androidcommon.action;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyBannerAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/OneKeyLoyaltyBannerInteraction;", "", "<init>", "()V", "OnButtonClick", "OnLinkClick", "Lcom/expedia/bookings/androidcommon/action/OneKeyLoyaltyBannerInteraction$OnButtonClick;", "Lcom/expedia/bookings/androidcommon/action/OneKeyLoyaltyBannerInteraction$OnLinkClick;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class OneKeyLoyaltyBannerInteraction {
    public static final int $stable = 0;

    /* compiled from: OneKeyLoyaltyBannerAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/OneKeyLoyaltyBannerInteraction$OnButtonClick;", "Lcom/expedia/bookings/androidcommon/action/OneKeyLoyaltyBannerInteraction;", "link", "", "<init>", "(Ljava/lang/String;)V", "getLink", "()Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnButtonClick extends OneKeyLoyaltyBannerInteraction {
        public static final int $stable = 0;
        private final String link;

        public OnButtonClick(String str) {
            super(null);
            this.link = str;
        }

        public final String getLink() {
            return this.link;
        }
    }

    /* compiled from: OneKeyLoyaltyBannerAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/OneKeyLoyaltyBannerInteraction$OnLinkClick;", "Lcom/expedia/bookings/androidcommon/action/OneKeyLoyaltyBannerInteraction;", "link", "", "<init>", "(Ljava/lang/String;)V", "getLink", "()Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnLinkClick extends OneKeyLoyaltyBannerInteraction {
        public static final int $stable = 0;

        @NotNull
        private final String link;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnLinkClick(@NotNull String link) {
            super(null);
            Intrinsics.checkNotNullParameter(link, "link");
            this.link = link;
        }

        @NotNull
        public final String getLink() {
            return this.link;
        }
    }

    public /* synthetic */ OneKeyLoyaltyBannerInteraction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OneKeyLoyaltyBannerInteraction() {
    }
}
