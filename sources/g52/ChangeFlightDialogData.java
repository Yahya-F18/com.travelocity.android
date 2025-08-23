package g52;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.h31;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;

/* compiled from: ChangeFlightDialogData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\"\u001a\u0004\b\u001a\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b\u001f\u0010#¨\u0006%"}, m122960d2 = {"Lg52/a;", "", "", "title", GrowthMobileProviderImpl.MESSAGE, "Lmd0/h31;", DialogElement.JSON_PROPERTY_ANIMATION, "Llq/q2;", "displayAnalytics", "Llq/p1;", "changeFlightAction", "keepFlightAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/h31;Llq/q2;Llq/p1;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getTitle", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/h31;", "()Lmd0/h31;", "d", "Llq/q2;", "()Llq/q2;", "Llq/p1;", "()Llq/p1;", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g52.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ChangeFlightDialogData {

    /* renamed from: g */
    public static final int f107214g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final h31 animation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsAnalytics displayAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsAction changeFlightAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightsAction keepFlightAction;

    public ChangeFlightDialogData(String str, String str2, @NotNull h31 animation, FlightsAnalytics flightsAnalytics, FlightsAction flightsAction, FlightsAction flightsAction2) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.title = str;
        this.message = str2;
        this.animation = animation;
        this.displayAnalytics = flightsAnalytics;
        this.changeFlightAction = flightsAction;
        this.keepFlightAction = flightsAction2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final h31 getAnimation() {
        return this.animation;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsAction getChangeFlightAction() {
        return this.changeFlightAction;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsAnalytics getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsAction getKeepFlightAction() {
        return this.keepFlightAction;
    }

    /* renamed from: e, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangeFlightDialogData)) {
            return false;
        }
        ChangeFlightDialogData changeFlightDialogData = (ChangeFlightDialogData) other;
        return Intrinsics.m123810e(this.title, changeFlightDialogData.title) && Intrinsics.m123810e(this.message, changeFlightDialogData.message) && this.animation == changeFlightDialogData.animation && Intrinsics.m123810e(this.displayAnalytics, changeFlightDialogData.displayAnalytics) && Intrinsics.m123810e(this.changeFlightAction, changeFlightDialogData.changeFlightAction) && Intrinsics.m123810e(this.keepFlightAction, changeFlightDialogData.keepFlightAction);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.animation.hashCode()) * 31;
        FlightsAnalytics flightsAnalytics = this.displayAnalytics;
        int iHashCode3 = (iHashCode2 + (flightsAnalytics == null ? 0 : flightsAnalytics.hashCode())) * 31;
        FlightsAction flightsAction = this.changeFlightAction;
        int iHashCode4 = (iHashCode3 + (flightsAction == null ? 0 : flightsAction.hashCode())) * 31;
        FlightsAction flightsAction2 = this.keepFlightAction;
        return iHashCode4 + (flightsAction2 != null ? flightsAction2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ChangeFlightDialogData(title=" + this.title + ", message=" + this.message + ", animation=" + this.animation + ", displayAnalytics=" + this.displayAnalytics + ", changeFlightAction=" + this.changeFlightAction + ", keepFlightAction=" + this.keepFlightAction + ")";
    }
}
