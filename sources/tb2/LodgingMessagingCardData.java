package tb2;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.fl0;
import org.jetbrains.annotations.NotNull;
import p519pv.LodgingEgdsStandardMessagingCard;
import sb3.EnumC68177b;

/* compiled from: LodgingMessagingCardData.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010,\u001a\u0004\b/\u0010.R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b&\u0010.R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\"\u001a\u0004\b+\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b'\u00101\u001a\u0004\b0\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b-\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b/\u00106\u001a\u0004\b!\u00107R\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b4\u00108\u001a\u0004\b$\u00109¨\u0006:"}, m122960d2 = {"Ltb2/b;", "", "", "egdsElementId", "heading", GrowthMobileProviderImpl.MESSAGE, "Lpv/c$h;", "graphic", "Ltb2/c;", "primaryAction", "secondaryAction", "dismissAction", "externalImageUrl", "Lke/l;", "impressionAnalytics", "Lpv/c$o;", "themeProvider", "Lsb3/b;", "background", "", "Lmd0/fl0;", "cardThemes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lpv/c$h;Ltb2/c;Ltb2/c;Ltb2/c;Ljava/lang/String;Lke/l;Lpv/c$o;Lsb3/b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "Lpv/c$h;", PhoneLaunchActivity.TAG, "()Lpv/c$h;", "e", "Ltb2/c;", "j", "()Ltb2/c;", "k", "h", "Lke/l;", "()Lke/l;", "Lpv/c$o;", "l", "()Lpv/c$o;", "Lsb3/b;", "()Lsb3/b;", "Ljava/util/List;", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tb2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingMessagingCardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final LodgingEgdsStandardMessagingCard.CardGraphic graphic;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final LodgingMessagingLinkAction primaryAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LodgingMessagingLinkAction secondaryAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final LodgingMessagingLinkAction dismissAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String externalImageUrl;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics impressionAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final LodgingEgdsStandardMessagingCard.ThemeProvider themeProvider;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC68177b background;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<fl0> cardThemes;

    /* JADX WARN: Multi-variable type inference failed */
    public LodgingMessagingCardData(String str, String str2, @NotNull String message, LodgingEgdsStandardMessagingCard.CardGraphic cardGraphic, LodgingMessagingLinkAction lodgingMessagingLinkAction, LodgingMessagingLinkAction lodgingMessagingLinkAction2, LodgingMessagingLinkAction lodgingMessagingLinkAction3, String str3, ClientSideAnalytics clientSideAnalytics, LodgingEgdsStandardMessagingCard.ThemeProvider themeProvider, @NotNull EnumC68177b background, List<? extends fl0> list) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(background, "background");
        this.egdsElementId = str;
        this.heading = str2;
        this.message = message;
        this.graphic = cardGraphic;
        this.primaryAction = lodgingMessagingLinkAction;
        this.secondaryAction = lodgingMessagingLinkAction2;
        this.dismissAction = lodgingMessagingLinkAction3;
        this.externalImageUrl = str3;
        this.impressionAnalytics = clientSideAnalytics;
        this.themeProvider = themeProvider;
        this.background = background;
        this.cardThemes = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC68177b getBackground() {
        return this.background;
    }

    /* renamed from: b */
    public final List<fl0> m224861b() {
        return this.cardThemes;
    }

    /* renamed from: c, reason: from getter */
    public final LodgingMessagingLinkAction getDismissAction() {
        return this.dismissAction;
    }

    /* renamed from: d, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: e, reason: from getter */
    public final String getExternalImageUrl() {
        return this.externalImageUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingMessagingCardData)) {
            return false;
        }
        LodgingMessagingCardData lodgingMessagingCardData = (LodgingMessagingCardData) other;
        return Intrinsics.m123810e(this.egdsElementId, lodgingMessagingCardData.egdsElementId) && Intrinsics.m123810e(this.heading, lodgingMessagingCardData.heading) && Intrinsics.m123810e(this.message, lodgingMessagingCardData.message) && Intrinsics.m123810e(this.graphic, lodgingMessagingCardData.graphic) && Intrinsics.m123810e(this.primaryAction, lodgingMessagingCardData.primaryAction) && Intrinsics.m123810e(this.secondaryAction, lodgingMessagingCardData.secondaryAction) && Intrinsics.m123810e(this.dismissAction, lodgingMessagingCardData.dismissAction) && Intrinsics.m123810e(this.externalImageUrl, lodgingMessagingCardData.externalImageUrl) && Intrinsics.m123810e(this.impressionAnalytics, lodgingMessagingCardData.impressionAnalytics) && Intrinsics.m123810e(this.themeProvider, lodgingMessagingCardData.themeProvider) && this.background == lodgingMessagingCardData.background && Intrinsics.m123810e(this.cardThemes, lodgingMessagingCardData.cardThemes);
    }

    /* renamed from: f, reason: from getter */
    public final LodgingEgdsStandardMessagingCard.CardGraphic getGraphic() {
        return this.graphic;
    }

    /* renamed from: g, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: h, reason: from getter */
    public final ClientSideAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public int hashCode() {
        String str = this.egdsElementId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.heading;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.message.hashCode()) * 31;
        LodgingEgdsStandardMessagingCard.CardGraphic cardGraphic = this.graphic;
        int iHashCode3 = (iHashCode2 + (cardGraphic == null ? 0 : cardGraphic.hashCode())) * 31;
        LodgingMessagingLinkAction lodgingMessagingLinkAction = this.primaryAction;
        int iHashCode4 = (iHashCode3 + (lodgingMessagingLinkAction == null ? 0 : lodgingMessagingLinkAction.hashCode())) * 31;
        LodgingMessagingLinkAction lodgingMessagingLinkAction2 = this.secondaryAction;
        int iHashCode5 = (iHashCode4 + (lodgingMessagingLinkAction2 == null ? 0 : lodgingMessagingLinkAction2.hashCode())) * 31;
        LodgingMessagingLinkAction lodgingMessagingLinkAction3 = this.dismissAction;
        int iHashCode6 = (iHashCode5 + (lodgingMessagingLinkAction3 == null ? 0 : lodgingMessagingLinkAction3.hashCode())) * 31;
        String str3 = this.externalImageUrl;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.impressionAnalytics;
        int iHashCode8 = (iHashCode7 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        LodgingEgdsStandardMessagingCard.ThemeProvider themeProvider = this.themeProvider;
        int iHashCode9 = (((iHashCode8 + (themeProvider == null ? 0 : themeProvider.hashCode())) * 31) + this.background.hashCode()) * 31;
        List<fl0> list = this.cardThemes;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: j, reason: from getter */
    public final LodgingMessagingLinkAction getPrimaryAction() {
        return this.primaryAction;
    }

    /* renamed from: k, reason: from getter */
    public final LodgingMessagingLinkAction getSecondaryAction() {
        return this.secondaryAction;
    }

    /* renamed from: l, reason: from getter */
    public final LodgingEgdsStandardMessagingCard.ThemeProvider getThemeProvider() {
        return this.themeProvider;
    }

    @NotNull
    public String toString() {
        return "LodgingMessagingCardData(egdsElementId=" + this.egdsElementId + ", heading=" + this.heading + ", message=" + this.message + ", graphic=" + this.graphic + ", primaryAction=" + this.primaryAction + ", secondaryAction=" + this.secondaryAction + ", dismissAction=" + this.dismissAction + ", externalImageUrl=" + this.externalImageUrl + ", impressionAnalytics=" + this.impressionAnalytics + ", themeProvider=" + this.themeProvider + ", background=" + this.background + ", cardThemes=" + this.cardThemes + ")";
    }
}
