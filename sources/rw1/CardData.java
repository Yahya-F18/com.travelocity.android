package rw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tm.ProfileStandardMessagingCard;
import tm.UniversalProfileRedirectAction;

/* compiled from: SettingsCommon.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u000e¨\u0006\""}, m122960d2 = {"Lrw1/a;", "", "", "link", "Ltm/n;", "card", "Ltm/tb;", "action", "", "disabled", "input", "<init>", "(Ljava/lang/String;Ltm/n;Ltm/tb;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ltm/n;", "()Ltm/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltm/tb;", "()Ltm/tb;", "Z", "()Z", "e", "getInput", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String link;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProfileStandardMessagingCard card;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final UniversalProfileRedirectAction action;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String input;

    public CardData(@NotNull String link, @NotNull ProfileStandardMessagingCard card, UniversalProfileRedirectAction universalProfileRedirectAction, boolean z14, @NotNull String input) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(input, "input");
        this.link = link;
        this.card = card;
        this.action = universalProfileRedirectAction;
        this.disabled = z14;
        this.input = input;
    }

    /* renamed from: a, reason: from getter */
    public final UniversalProfileRedirectAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ProfileStandardMessagingCard getCard() {
        return this.card;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardData)) {
            return false;
        }
        CardData cardData = (CardData) other;
        return Intrinsics.m123810e(this.link, cardData.link) && Intrinsics.m123810e(this.card, cardData.card) && Intrinsics.m123810e(this.action, cardData.action) && this.disabled == cardData.disabled && Intrinsics.m123810e(this.input, cardData.input);
    }

    public int hashCode() {
        int iHashCode = ((this.link.hashCode() * 31) + this.card.hashCode()) * 31;
        UniversalProfileRedirectAction universalProfileRedirectAction = this.action;
        return ((((iHashCode + (universalProfileRedirectAction == null ? 0 : universalProfileRedirectAction.hashCode())) * 31) + Boolean.hashCode(this.disabled)) * 31) + this.input.hashCode();
    }

    @NotNull
    public String toString() {
        return "CardData(link=" + this.link + ", card=" + this.card + ", action=" + this.action + ", disabled=" + this.disabled + ", input=" + this.input + ")";
    }

    public /* synthetic */ CardData(String str, ProfileStandardMessagingCard profileStandardMessagingCard, UniversalProfileRedirectAction universalProfileRedirectAction, boolean z14, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, profileStandardMessagingCard, universalProfileRedirectAction, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? "" : str2);
    }
}
