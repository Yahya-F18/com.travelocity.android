package com.expedia.bookings.tripplanning.directword;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.launch.directword.DirectWordLauncher;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningDirectWordViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÂ\u0003J\t\u0010\u0017\u001a\u00020\tHÂ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/directword/TripPlanningDirectWordViewModel;", "Landroid/view/View$OnClickListener;", "title", "", "drawableRes", "", "directWordLauncher", "Lcom/expedia/bookings/launch/directword/DirectWordLauncher;", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "<init>", "(Ljava/lang/String;ILcom/expedia/bookings/launch/directword/DirectWordLauncher;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;)V", "getTitle", "()Ljava/lang/String;", "getDrawableRes", "()I", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningDirectWordViewModel implements View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final DirectWordLauncher directWordLauncher;
    private final int drawableRes;

    @NotNull
    private final String title;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    public TripPlanningDirectWordViewModel(@NotNull String title, int i14, @NotNull DirectWordLauncher directWordLauncher, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(directWordLauncher, "directWordLauncher");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        this.title = title;
        this.drawableRes = i14;
        this.directWordLauncher = directWordLauncher;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
    }

    /* renamed from: component3, reason: from getter */
    private final DirectWordLauncher getDirectWordLauncher() {
        return this.directWordLauncher;
    }

    /* renamed from: component4, reason: from getter */
    private final TripPlanningFoldersTracking getTripPlanningFoldersTracking() {
        return this.tripPlanningFoldersTracking;
    }

    public static /* synthetic */ TripPlanningDirectWordViewModel copy$default(TripPlanningDirectWordViewModel tripPlanningDirectWordViewModel, String str, int i14, DirectWordLauncher directWordLauncher, TripPlanningFoldersTracking tripPlanningFoldersTracking, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = tripPlanningDirectWordViewModel.title;
        }
        if ((i15 & 2) != 0) {
            i14 = tripPlanningDirectWordViewModel.drawableRes;
        }
        if ((i15 & 4) != 0) {
            directWordLauncher = tripPlanningDirectWordViewModel.directWordLauncher;
        }
        if ((i15 & 8) != 0) {
            tripPlanningFoldersTracking = tripPlanningDirectWordViewModel.tripPlanningFoldersTracking;
        }
        return tripPlanningDirectWordViewModel.copy(str, i14, directWordLauncher, tripPlanningFoldersTracking);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDrawableRes() {
        return this.drawableRes;
    }

    @NotNull
    public final TripPlanningDirectWordViewModel copy(@NotNull String title, int drawableRes, @NotNull DirectWordLauncher directWordLauncher, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(directWordLauncher, "directWordLauncher");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        return new TripPlanningDirectWordViewModel(title, drawableRes, directWordLauncher, tripPlanningFoldersTracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripPlanningDirectWordViewModel)) {
            return false;
        }
        TripPlanningDirectWordViewModel tripPlanningDirectWordViewModel = (TripPlanningDirectWordViewModel) other;
        return Intrinsics.m123810e(this.title, tripPlanningDirectWordViewModel.title) && this.drawableRes == tripPlanningDirectWordViewModel.drawableRes && Intrinsics.m123810e(this.directWordLauncher, tripPlanningDirectWordViewModel.directWordLauncher) && Intrinsics.m123810e(this.tripPlanningFoldersTracking, tripPlanningDirectWordViewModel.tripPlanningFoldersTracking);
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + Integer.hashCode(this.drawableRes)) * 31) + this.directWordLauncher.hashCode()) * 31) + this.tripPlanningFoldersTracking.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        this.tripPlanningFoldersTracking.trackDirectWordClicked();
        DirectWordLauncher directWordLauncher = this.directWordLauncher;
        Context context = v14.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        directWordLauncher.openWebView(context, this.title);
    }

    @NotNull
    public String toString() {
        return "TripPlanningDirectWordViewModel(title=" + this.title + ", drawableRes=" + this.drawableRes + ", directWordLauncher=" + this.directWordLauncher + ", tripPlanningFoldersTracking=" + this.tripPlanningFoldersTracking + ")";
    }
}
