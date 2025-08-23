package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesCoachMark;
import p378kc.AffiliatesStripeSuccessResponse;

/* compiled from: AffiliatesStripeDataExt.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkc/iq;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkc/iq;)Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "b", "(Lkc/iq;)J", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.j4 */
/* loaded from: classes18.dex */
public final class C36819j4 {
    /* renamed from: a */
    public static final String m110308a(@NotNull AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse) {
        AffiliatesButton affiliatesButton;
        AffiliatesButton.Button button;
        UiPrimaryButton uiPrimaryButton;
        Intrinsics.checkNotNullParameter(affiliatesStripeSuccessResponse, "<this>");
        AffiliatesCoachMark.DismissButton dismissButton = affiliatesStripeSuccessResponse.getStatsCoachMark().getAffiliatesCoachMark().getDismissButton();
        if (dismissButton == null || (affiliatesButton = dismissButton.getAffiliatesButton()) == null || (button = affiliatesButton.getButton()) == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null) {
            return null;
        }
        return uiPrimaryButton.getPrimary();
    }

    /* renamed from: b */
    public static final long m110309b(@NotNull AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse) {
        Intrinsics.checkNotNullParameter(affiliatesStripeSuccessResponse, "<this>");
        return affiliatesStripeSuccessResponse.getStatsCoachMark().getAffiliatesCoachMark().getAutoDismissAfterSecs() * 1000;
    }

    @NotNull
    /* renamed from: c */
    public static final String m110310c(@NotNull AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse) {
        Intrinsics.checkNotNullParameter(affiliatesStripeSuccessResponse, "<this>");
        return affiliatesStripeSuccessResponse.getStatsCoachMark().getAffiliatesCoachMark().getHeading();
    }

    /* renamed from: d */
    public static final String m110311d(@NotNull AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse) {
        AffiliatesCoachMark.OnAffiliatesSpannableText onAffiliatesSpannableText;
        List<AffiliatesCoachMark.InlineContent> listM118112a;
        AffiliatesCoachMark.InlineContent inlineContent;
        AffiliatesCoachMark.OnAffiliatesSpannableTextItem onAffiliatesSpannableTextItem;
        Intrinsics.checkNotNullParameter(affiliatesStripeSuccessResponse, "<this>");
        AffiliatesCoachMark.Instruction instruction = (AffiliatesCoachMark.Instruction) CollectionsKt.firstOrNull(affiliatesStripeSuccessResponse.getStatsCoachMark().getAffiliatesCoachMark().m118105d());
        if (instruction == null || (onAffiliatesSpannableText = instruction.getOnAffiliatesSpannableText()) == null || (listM118112a = onAffiliatesSpannableText.m118112a()) == null || (inlineContent = (AffiliatesCoachMark.InlineContent) CollectionsKt.firstOrNull(listM118112a)) == null || (onAffiliatesSpannableTextItem = inlineContent.getOnAffiliatesSpannableTextItem()) == null) {
            return null;
        }
        return onAffiliatesSpannableTextItem.getText();
    }
}
