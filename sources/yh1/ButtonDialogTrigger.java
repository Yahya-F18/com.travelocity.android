package yh1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.EgdsButtonFragment;

/* compiled from: LXGalleryDataModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lyh1/a;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "analytics", "Lre/os;", "button", "<init>", "(Ljava/lang/String;Lke/l;Lre/os;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lre/os;", "()Lre/os;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ButtonDialogTrigger {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsButtonFragment button;

    public ButtonDialogTrigger(@NotNull String accessibility, @NotNull ClientSideAnalytics analytics, EgdsButtonFragment egdsButtonFragment) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.accessibility = accessibility;
        this.analytics = analytics;
        this.button = egdsButtonFragment;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsButtonFragment getButton() {
        return this.button;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonDialogTrigger)) {
            return false;
        }
        ButtonDialogTrigger buttonDialogTrigger = (ButtonDialogTrigger) other;
        return Intrinsics.m123810e(this.accessibility, buttonDialogTrigger.accessibility) && Intrinsics.m123810e(this.analytics, buttonDialogTrigger.analytics) && Intrinsics.m123810e(this.button, buttonDialogTrigger.button);
    }

    public int hashCode() {
        int iHashCode = ((this.accessibility.hashCode() * 31) + this.analytics.hashCode()) * 31;
        EgdsButtonFragment egdsButtonFragment = this.button;
        return iHashCode + (egdsButtonFragment == null ? 0 : egdsButtonFragment.hashCode());
    }

    @NotNull
    public String toString() {
        return "ButtonDialogTrigger(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", button=" + this.button + ")";
    }
}
