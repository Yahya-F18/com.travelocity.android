package com.expedia.bookings.launch.trip;

import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.bookings.itin.tripstore.data.TripFolderLOB;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;

/* compiled from: TripLaunchViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\bR\"\u0010\r\u001a\r\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b\f0\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\r\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b\f0\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\"\u0010\u0013\u001a\r\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b\f0\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u000b0\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010R%\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00180\u00180\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\u0010R \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/launch/trip/TripLaunchViewModel;", "", "Lcom/expedia/bookings/launch/trip/TripCardModel;", "model", "<init>", "(Lcom/expedia/bookings/launch/trip/TripCardModel;)V", "", "updateViews", "()V", "handleClick", "Lvt3/a;", "", "Lkotlin/jvm/internal/EnhancedNullability;", "titleSubject", "Lvt3/a;", "getTitleSubject", "()Lvt3/a;", "subtitleSubject", "getSubtitleSubject", "subtitleContDescSubject", "getSubtitleContDescSubject", "kotlin.jvm.PlatformType", "secondSubtitleSubject", "getSecondSubtitleSubject", "Lcom/expedia/bookings/launch/trip/BadgeData;", "badgeDataSubject", "getBadgeDataSubject", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "backgroundImageMediaSubject", "getBackgroundImageMediaSubject", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "sortedLobs", "Ljava/util/List;", "getSortedLobs", "()Ljava/util/List;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class TripLaunchViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<IMedia> backgroundImageMediaSubject;

    @NotNull
    private final C78331a<BadgeData> badgeDataSubject;

    @NotNull
    private final C78331a<String> secondSubtitleSubject;

    @NotNull
    private final List<TripFolderLOB> sortedLobs;

    @NotNull
    private final C78331a<String> subtitleContDescSubject;

    @NotNull
    private final C78331a<String> subtitleSubject;

    @NotNull
    private final C78331a<String> titleSubject;

    public TripLaunchViewModel(@NotNull TripCardModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C78331a<String> c78331aM246047d = C78331a.m246047d(model.getTripTitle());
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.titleSubject = c78331aM246047d;
        C78331a<String> c78331aM246047d2 = C78331a.m246047d(model.getSubtitle());
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d2, "createDefault(...)");
        this.subtitleSubject = c78331aM246047d2;
        C78331a<String> c78331aM246047d3 = C78331a.m246047d(model.getSubtitleContentDescription());
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d3, "createDefault(...)");
        this.subtitleContDescSubject = c78331aM246047d3;
        C78331a<String> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.secondSubtitleSubject = c78331aM246046c;
        C78331a<BadgeData> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.badgeDataSubject = c78331aM246046c2;
        this.backgroundImageMediaSubject = model.getBackgroundImageMediaStream();
        this.sortedLobs = model.getSortedLobInfos();
    }

    @NotNull
    public final C78331a<IMedia> getBackgroundImageMediaSubject() {
        return this.backgroundImageMediaSubject;
    }

    @NotNull
    public final C78331a<BadgeData> getBadgeDataSubject() {
        return this.badgeDataSubject;
    }

    @NotNull
    public final C78331a<String> getSecondSubtitleSubject() {
        return this.secondSubtitleSubject;
    }

    @NotNull
    public List<TripFolderLOB> getSortedLobs() {
        return this.sortedLobs;
    }

    @NotNull
    public final C78331a<String> getSubtitleContDescSubject() {
        return this.subtitleContDescSubject;
    }

    @NotNull
    public final C78331a<String> getSubtitleSubject() {
        return this.subtitleSubject;
    }

    @NotNull
    public final C78331a<String> getTitleSubject() {
        return this.titleSubject;
    }

    public abstract void handleClick();

    public void updateViews() {
    }
}
