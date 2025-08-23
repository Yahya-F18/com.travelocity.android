package j42;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68177b;

/* compiled from: SharedUIMessagingCardModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b!\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\"\u0010\u0010R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0018\u0010$¨\u0006%"}, m122960d2 = {"Lj42/e;", "", "", "heading", GrowthMobileProviderImpl.MESSAGE, "graphic", "externalImageUrl", "Lsb3/b;", "background", "linkText", "secondaryLinkText", "Lj42/c;", "actions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/b;Ljava/lang/String;Ljava/lang/String;Lj42/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lsb3/b;", "()Lsb3/b;", PhoneLaunchActivity.TAG, "h", "Lj42/c;", "()Lj42/c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j42.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SharedUIMessagingCardModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String graphic;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String externalImageUrl;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC68177b background;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String linkText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String secondaryLinkText;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final MessagingCardAction actions;

    public SharedUIMessagingCardModel(String str, @NotNull String message, String str2, String str3, @NotNull EnumC68177b background, String str4, String str5, @NotNull MessagingCardAction actions) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.heading = str;
        this.message = message;
        this.graphic = str2;
        this.externalImageUrl = str3;
        this.background = background;
        this.linkText = str4;
        this.secondaryLinkText = str5;
        this.actions = actions;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final MessagingCardAction getActions() {
        return this.actions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC68177b getBackground() {
        return this.background;
    }

    /* renamed from: c, reason: from getter */
    public final String getExternalImageUrl() {
        return this.externalImageUrl;
    }

    /* renamed from: d, reason: from getter */
    public final String getGraphic() {
        return this.graphic;
    }

    /* renamed from: e, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIMessagingCardModel)) {
            return false;
        }
        SharedUIMessagingCardModel sharedUIMessagingCardModel = (SharedUIMessagingCardModel) other;
        return Intrinsics.m123810e(this.heading, sharedUIMessagingCardModel.heading) && Intrinsics.m123810e(this.message, sharedUIMessagingCardModel.message) && Intrinsics.m123810e(this.graphic, sharedUIMessagingCardModel.graphic) && Intrinsics.m123810e(this.externalImageUrl, sharedUIMessagingCardModel.externalImageUrl) && this.background == sharedUIMessagingCardModel.background && Intrinsics.m123810e(this.linkText, sharedUIMessagingCardModel.linkText) && Intrinsics.m123810e(this.secondaryLinkText, sharedUIMessagingCardModel.secondaryLinkText) && Intrinsics.m123810e(this.actions, sharedUIMessagingCardModel.actions);
    }

    /* renamed from: f, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: h, reason: from getter */
    public final String getSecondaryLinkText() {
        return this.secondaryLinkText;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.message.hashCode()) * 31;
        String str2 = this.graphic;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.externalImageUrl;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.background.hashCode()) * 31;
        String str4 = this.linkText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondaryLinkText;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.actions.hashCode();
    }

    @NotNull
    public String toString() {
        return "SharedUIMessagingCardModel(heading=" + this.heading + ", message=" + this.message + ", graphic=" + this.graphic + ", externalImageUrl=" + this.externalImageUrl + ", background=" + this.background + ", linkText=" + this.linkText + ", secondaryLinkText=" + this.secondaryLinkText + ", actions=" + this.actions + ")";
    }

    public /* synthetic */ SharedUIMessagingCardModel(String str, String str2, String str3, String str4, EnumC68177b enumC68177b, String str5, String str6, MessagingCardAction c36126c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, enumC68177b, (i14 & 32) != 0 ? null : str5, (i14 & 64) != 0 ? null : str6, c36126c);
    }
}
