package com.expedia.bookings.androidcommon.action;

import kotlin.EnumC77065h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesCarouselAction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/StoriesCarouselAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "", "videoId", "", "videoIndex", "Lv12/h;", "actionType", "<init>", "(Ljava/lang/String;ILv12/h;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Lv12/h;", "copy", "(Ljava/lang/String;ILv12/h;)Lcom/expedia/bookings/androidcommon/action/StoriesCarouselAction;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVideoId", "I", "getVideoIndex", "Lv12/h;", "getActionType", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StoriesCarouselAction implements NavigateFromStorefrontAction {
    public static final int $stable = 0;

    @NotNull
    private final EnumC77065h actionType;

    @NotNull
    private final String videoId;
    private final int videoIndex;

    public StoriesCarouselAction(@NotNull String videoId, int i14, @NotNull EnumC77065h actionType) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.videoId = videoId;
        this.videoIndex = i14;
        this.actionType = actionType;
    }

    public static /* synthetic */ StoriesCarouselAction copy$default(StoriesCarouselAction storiesCarouselAction, String str, int i14, EnumC77065h enumC77065h, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = storiesCarouselAction.videoId;
        }
        if ((i15 & 2) != 0) {
            i14 = storiesCarouselAction.videoIndex;
        }
        if ((i15 & 4) != 0) {
            enumC77065h = storiesCarouselAction.actionType;
        }
        return storiesCarouselAction.copy(str, i14, enumC77065h);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getVideoId() {
        return this.videoId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getVideoIndex() {
        return this.videoIndex;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final EnumC77065h getActionType() {
        return this.actionType;
    }

    @NotNull
    public final StoriesCarouselAction copy(@NotNull String videoId, int videoIndex, @NotNull EnumC77065h actionType) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new StoriesCarouselAction(videoId, videoIndex, actionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoriesCarouselAction)) {
            return false;
        }
        StoriesCarouselAction storiesCarouselAction = (StoriesCarouselAction) other;
        return Intrinsics.m123810e(this.videoId, storiesCarouselAction.videoId) && this.videoIndex == storiesCarouselAction.videoIndex && this.actionType == storiesCarouselAction.actionType;
    }

    @NotNull
    public final EnumC77065h getActionType() {
        return this.actionType;
    }

    @NotNull
    public final String getVideoId() {
        return this.videoId;
    }

    public final int getVideoIndex() {
        return this.videoIndex;
    }

    public int hashCode() {
        return (((this.videoId.hashCode() * 31) + Integer.hashCode(this.videoIndex)) * 31) + this.actionType.hashCode();
    }

    @NotNull
    public String toString() {
        return "StoriesCarouselAction(videoId=" + this.videoId + ", videoIndex=" + this.videoIndex + ", actionType=" + this.actionType + ")";
    }
}
