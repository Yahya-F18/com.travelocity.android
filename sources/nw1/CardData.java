package nw1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mw1.SheetData;
import org.jetbrains.annotations.NotNull;
import p551qt.UniversalProfileCallPhoneNumberActionFragment;
import p551qt.UniversalProfileShowSheetActionFragment;
import tm.ProfileStandardMessagingCard;
import tm.UniversalProfileRedirectAction;

/* compiled from: HelpAndFeedbackCards.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001d\b\u0081\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u001c\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010)\u001a\u0004\b\u001f\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\u0015R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b'\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b%\u0010\u0015R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b+\u00102¨\u00063"}, m122960d2 = {"Lnw1/a;", "", "", "link", "Ltm/n;", "card", "Ltm/tb;", "action", "Lqt/h0;", "showSheetAction", "Lqt/f;", "callPhoneAction", "type", "", "disabled", "input", "Lmw1/y;", "sheetData", "<init>", "(Ljava/lang/String;Ltm/n;Ltm/tb;Lqt/h0;Lqt/f;Ljava/lang/String;ZLjava/lang/String;Lmw1/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Ltm/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltm/n;", "Ltm/tb;", "()Ltm/tb;", "d", "Lqt/h0;", "g", "()Lqt/h0;", "Lqt/f;", "()Lqt/f;", PhoneLaunchActivity.TAG, "h", "Z", "getDisabled", "()Z", "i", "Lmw1/y;", "()Lmw1/y;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nw1.a, reason: from toString */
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
    public final UniversalProfileShowSheetActionFragment showSheetAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final UniversalProfileCallPhoneNumberActionFragment callPhoneAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String type;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String input;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final SheetData sheetData;

    public CardData(@NotNull String link, @NotNull ProfileStandardMessagingCard card, UniversalProfileRedirectAction universalProfileRedirectAction, UniversalProfileShowSheetActionFragment universalProfileShowSheetActionFragment, UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment, String str, boolean z14, @NotNull String input, SheetData sheetData) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(input, "input");
        this.link = link;
        this.card = card;
        this.action = universalProfileRedirectAction;
        this.showSheetAction = universalProfileShowSheetActionFragment;
        this.callPhoneAction = universalProfileCallPhoneNumberActionFragment;
        this.type = str;
        this.disabled = z14;
        this.input = input;
        this.sheetData = sheetData;
    }

    /* renamed from: a, reason: from getter */
    public final UniversalProfileRedirectAction getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final UniversalProfileCallPhoneNumberActionFragment getCallPhoneAction() {
        return this.callPhoneAction;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ProfileStandardMessagingCard getCard() {
        return this.card;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getInput() {
        return this.input;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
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
        return Intrinsics.m123810e(this.link, cardData.link) && Intrinsics.m123810e(this.card, cardData.card) && Intrinsics.m123810e(this.action, cardData.action) && Intrinsics.m123810e(this.showSheetAction, cardData.showSheetAction) && Intrinsics.m123810e(this.callPhoneAction, cardData.callPhoneAction) && Intrinsics.m123810e(this.type, cardData.type) && this.disabled == cardData.disabled && Intrinsics.m123810e(this.input, cardData.input) && Intrinsics.m123810e(this.sheetData, cardData.sheetData);
    }

    /* renamed from: f, reason: from getter */
    public final SheetData getSheetData() {
        return this.sheetData;
    }

    /* renamed from: g, reason: from getter */
    public final UniversalProfileShowSheetActionFragment getShowSheetAction() {
        return this.showSheetAction;
    }

    /* renamed from: h, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.link.hashCode() * 31) + this.card.hashCode()) * 31;
        UniversalProfileRedirectAction universalProfileRedirectAction = this.action;
        int iHashCode2 = (iHashCode + (universalProfileRedirectAction == null ? 0 : universalProfileRedirectAction.hashCode())) * 31;
        UniversalProfileShowSheetActionFragment universalProfileShowSheetActionFragment = this.showSheetAction;
        int iHashCode3 = (iHashCode2 + (universalProfileShowSheetActionFragment == null ? 0 : universalProfileShowSheetActionFragment.hashCode())) * 31;
        UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment = this.callPhoneAction;
        int iHashCode4 = (iHashCode3 + (universalProfileCallPhoneNumberActionFragment == null ? 0 : universalProfileCallPhoneNumberActionFragment.hashCode())) * 31;
        String str = this.type;
        int iHashCode5 = (((((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.disabled)) * 31) + this.input.hashCode()) * 31;
        SheetData sheetData = this.sheetData;
        return iHashCode5 + (sheetData != null ? sheetData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CardData(link=" + this.link + ", card=" + this.card + ", action=" + this.action + ", showSheetAction=" + this.showSheetAction + ", callPhoneAction=" + this.callPhoneAction + ", type=" + this.type + ", disabled=" + this.disabled + ", input=" + this.input + ", sheetData=" + this.sheetData + ")";
    }

    public /* synthetic */ CardData(String str, ProfileStandardMessagingCard profileStandardMessagingCard, UniversalProfileRedirectAction universalProfileRedirectAction, UniversalProfileShowSheetActionFragment universalProfileShowSheetActionFragment, UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment, String str2, boolean z14, String str3, SheetData sheetData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, profileStandardMessagingCard, universalProfileRedirectAction, universalProfileShowSheetActionFragment, universalProfileCallPhoneNumberActionFragment, str2, (i14 & 64) != 0 ? false : z14, (i14 & 128) != 0 ? "" : str3, (i14 & 256) != 0 ? null : sheetData);
    }
}
