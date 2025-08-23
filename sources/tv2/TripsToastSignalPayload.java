package tv2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pt2.TripsUINavigationAction;
import t50.TripsUIToast;
import wt2.InterfaceC80868c;

/* compiled from: TripsToastSignalPayload.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u0015R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\u001c\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b \u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b)\u0010-R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001e\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b%\u00103¨\u00064"}, m122960d2 = {"Ltv2/s0;", "", "", "toastText", "actionLabel", "Lpt2/e;", "action", "Lwt2/c;", "navAction", "Lkotlin/Function0;", "", "buttonAction", "Lke/n;", "impressionAnalytics", "", "executeActionOnDismiss", "Lt50/r4$c;", "clickstreamAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lpt2/e;Lwt2/c;Lkotlin/jvm/functions/Function0;Lke/n;ZLt50/r4$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpt2/e;", "()Lpt2/e;", "getAction$annotations", "()V", "d", "Lwt2/c;", PhoneLaunchActivity.TAG, "()Lwt2/c;", "e", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "Lke/n;", "()Lke/n;", "Z", "getExecuteActionOnDismiss", "()Z", "h", "Lt50/r4$c;", "()Lt50/r4$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.s0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripsToastSignalPayload {

    /* renamed from: i */
    public static final int f300103i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String toastText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String actionLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TripsUINavigationAction action;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final InterfaceC80868c navAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Function0<Unit> buttonAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionEventAnalytics impressionAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean executeActionOnDismiss;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsUIToast.ClickstreamAnalytics clickstreamAnalytics;

    public TripsToastSignalPayload(@NotNull String toastText, String str, TripsUINavigationAction tripsUINavigationAction, InterfaceC80868c interfaceC80868c, Function0<Unit> function0, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, boolean z14, TripsUIToast.ClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        this.toastText = toastText;
        this.actionLabel = str;
        this.action = tripsUINavigationAction;
        this.navAction = interfaceC80868c;
        this.buttonAction = function0;
        this.impressionAnalytics = clientSideImpressionEventAnalytics;
        this.executeActionOnDismiss = z14;
        this.clickstreamAnalytics = clickstreamAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUINavigationAction getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final String getActionLabel() {
        return this.actionLabel;
    }

    /* renamed from: c */
    public final Function0<Unit> m234024c() {
        return this.buttonAction;
    }

    /* renamed from: d, reason: from getter */
    public final TripsUIToast.ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final ClientSideImpressionEventAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsToastSignalPayload)) {
            return false;
        }
        TripsToastSignalPayload tripsToastSignalPayload = (TripsToastSignalPayload) other;
        return Intrinsics.m123810e(this.toastText, tripsToastSignalPayload.toastText) && Intrinsics.m123810e(this.actionLabel, tripsToastSignalPayload.actionLabel) && Intrinsics.m123810e(this.action, tripsToastSignalPayload.action) && Intrinsics.m123810e(this.navAction, tripsToastSignalPayload.navAction) && Intrinsics.m123810e(this.buttonAction, tripsToastSignalPayload.buttonAction) && Intrinsics.m123810e(this.impressionAnalytics, tripsToastSignalPayload.impressionAnalytics) && this.executeActionOnDismiss == tripsToastSignalPayload.executeActionOnDismiss && Intrinsics.m123810e(this.clickstreamAnalytics, tripsToastSignalPayload.clickstreamAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final InterfaceC80868c getNavAction() {
        return this.navAction;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getToastText() {
        return this.toastText;
    }

    public int hashCode() {
        int iHashCode = this.toastText.hashCode() * 31;
        String str = this.actionLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TripsUINavigationAction tripsUINavigationAction = this.action;
        int iHashCode3 = (iHashCode2 + (tripsUINavigationAction == null ? 0 : tripsUINavigationAction.hashCode())) * 31;
        InterfaceC80868c interfaceC80868c = this.navAction;
        int iHashCode4 = (iHashCode3 + (interfaceC80868c == null ? 0 : interfaceC80868c.hashCode())) * 31;
        Function0<Unit> function0 = this.buttonAction;
        int iHashCode5 = (iHashCode4 + (function0 == null ? 0 : function0.hashCode())) * 31;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = this.impressionAnalytics;
        int iHashCode6 = (((iHashCode5 + (clientSideImpressionEventAnalytics == null ? 0 : clientSideImpressionEventAnalytics.hashCode())) * 31) + Boolean.hashCode(this.executeActionOnDismiss)) * 31;
        TripsUIToast.ClickstreamAnalytics clickstreamAnalytics = this.clickstreamAnalytics;
        return iHashCode6 + (clickstreamAnalytics != null ? clickstreamAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsToastSignalPayload(toastText=" + this.toastText + ", actionLabel=" + this.actionLabel + ", action=" + this.action + ", navAction=" + this.navAction + ", buttonAction=" + this.buttonAction + ", impressionAnalytics=" + this.impressionAnalytics + ", executeActionOnDismiss=" + this.executeActionOnDismiss + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }

    public /* synthetic */ TripsToastSignalPayload(String str, String str2, TripsUINavigationAction tripsUINavigationAction, InterfaceC80868c interfaceC80868c, Function0 function0, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, boolean z14, TripsUIToast.ClickstreamAnalytics clickstreamAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : tripsUINavigationAction, (i14 & 8) != 0 ? null : interfaceC80868c, (i14 & 16) != 0 ? null : function0, (i14 & 32) != 0 ? null : clientSideImpressionEventAnalytics, (i14 & 64) != 0 ? false : z14, (i14 & 128) != 0 ? null : clickstreamAnalytics);
    }
}
