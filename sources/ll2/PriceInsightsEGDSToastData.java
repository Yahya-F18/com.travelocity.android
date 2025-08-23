package ll2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.ActionFragment;

/* compiled from: PriceInsightsEGDSToastData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJp\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00052\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0012R'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001d\u0010$R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b\"\u0010&¨\u0006'"}, m122960d2 = {"Lll2/a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "buttonLabel", "Lkotlin/Pair;", "Lcom/eg/clickstream/schema_v5/Event;", "impressionAnalytics", "actionAnalytics", "Lwr/a;", "action", "", "autoDismissWithCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;Lkotlin/Pair;Lwr/a;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;Lkotlin/Pair;Lwr/a;Z)Lll2/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Pair;", "g", "()Lkotlin/Pair;", "d", "e", "Lwr/a;", "()Lwr/a;", "Z", "()Z", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceInsightsEGDSToastData {

    /* renamed from: g */
    public static final int f177880g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String buttonLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Pair<Event, String> impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Pair<Event, String> actionAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ActionFragment action;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean autoDismissWithCTA;

    /* JADX WARN: Multi-variable type inference failed */
    public PriceInsightsEGDSToastData(@NotNull String text, String str, Pair<? extends Event, String> pair, Pair<? extends Event, String> pair2, ActionFragment c80256a, boolean z14) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.buttonLabel = str;
        this.impressionAnalytics = pair;
        this.actionAnalytics = pair2;
        this.action = c80256a;
        this.autoDismissWithCTA = z14;
    }

    /* renamed from: b */
    public static /* synthetic */ PriceInsightsEGDSToastData m139652b(PriceInsightsEGDSToastData priceInsightsEGDSToastData, String str, String str2, Pair pair, Pair pair2, ActionFragment c80256a, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceInsightsEGDSToastData.text;
        }
        if ((i14 & 2) != 0) {
            str2 = priceInsightsEGDSToastData.buttonLabel;
        }
        if ((i14 & 4) != 0) {
            pair = priceInsightsEGDSToastData.impressionAnalytics;
        }
        if ((i14 & 8) != 0) {
            pair2 = priceInsightsEGDSToastData.actionAnalytics;
        }
        if ((i14 & 16) != 0) {
            c80256a = priceInsightsEGDSToastData.action;
        }
        if ((i14 & 32) != 0) {
            z14 = priceInsightsEGDSToastData.autoDismissWithCTA;
        }
        ActionFragment c80256a2 = c80256a;
        boolean z15 = z14;
        return priceInsightsEGDSToastData.m139653a(str, str2, pair, pair2, c80256a2, z15);
    }

    @NotNull
    /* renamed from: a */
    public final PriceInsightsEGDSToastData m139653a(@NotNull String text, String buttonLabel, Pair<? extends Event, String> impressionAnalytics, Pair<? extends Event, String> actionAnalytics, ActionFragment action, boolean autoDismissWithCTA) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new PriceInsightsEGDSToastData(text, buttonLabel, impressionAnalytics, actionAnalytics, action, autoDismissWithCTA);
    }

    /* renamed from: c, reason: from getter */
    public final ActionFragment getAction() {
        return this.action;
    }

    /* renamed from: d */
    public final Pair<Event, String> m139655d() {
        return this.actionAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getAutoDismissWithCTA() {
        return this.autoDismissWithCTA;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInsightsEGDSToastData)) {
            return false;
        }
        PriceInsightsEGDSToastData priceInsightsEGDSToastData = (PriceInsightsEGDSToastData) other;
        return Intrinsics.m123810e(this.text, priceInsightsEGDSToastData.text) && Intrinsics.m123810e(this.buttonLabel, priceInsightsEGDSToastData.buttonLabel) && Intrinsics.m123810e(this.impressionAnalytics, priceInsightsEGDSToastData.impressionAnalytics) && Intrinsics.m123810e(this.actionAnalytics, priceInsightsEGDSToastData.actionAnalytics) && Intrinsics.m123810e(this.action, priceInsightsEGDSToastData.action) && this.autoDismissWithCTA == priceInsightsEGDSToastData.autoDismissWithCTA;
    }

    /* renamed from: f, reason: from getter */
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    /* renamed from: g */
    public final Pair<Event, String> m139658g() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.buttonLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Pair<Event, String> pair = this.impressionAnalytics;
        int iHashCode3 = (iHashCode2 + (pair == null ? 0 : pair.hashCode())) * 31;
        Pair<Event, String> pair2 = this.actionAnalytics;
        int iHashCode4 = (iHashCode3 + (pair2 == null ? 0 : pair2.hashCode())) * 31;
        ActionFragment c80256a = this.action;
        return ((iHashCode4 + (c80256a != null ? c80256a.hashCode() : 0)) * 31) + Boolean.hashCode(this.autoDismissWithCTA);
    }

    @NotNull
    public String toString() {
        return "PriceInsightsEGDSToastData(text=" + this.text + ", buttonLabel=" + this.buttonLabel + ", impressionAnalytics=" + this.impressionAnalytics + ", actionAnalytics=" + this.actionAnalytics + ", action=" + this.action + ", autoDismissWithCTA=" + this.autoDismissWithCTA + ")";
    }

    public /* synthetic */ PriceInsightsEGDSToastData(String str, String str2, Pair pair, Pair pair2, ActionFragment c80256a, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : pair, (i14 & 8) != 0 ? null : pair2, (i14 & 16) != 0 ? null : c80256a, (i14 & 32) != 0 ? false : z14);
    }
}
