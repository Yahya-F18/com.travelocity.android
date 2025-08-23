package com.expedia.bookings.storefront.recommendations;

import android.content.Context;
import ao2.AbstractC4997p;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.action.OffersRecommendationAction;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import ge.EgdsButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kw.RecommendationAttribution;
import kw.RecommendationMediaItem;
import org.jetbrains.annotations.NotNull;

/* compiled from: OffersInfoActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationInfoActionHandlerImpl;", "Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationInfoActionHandler;", "<init>", "()V", "handleOffersAction", "", "action", "Lcom/expedia/bookings/androidcommon/action/OffersRecommendationAction;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OffersRecommendationInfoActionHandlerImpl implements OffersRecommendationInfoActionHandler {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.storefront.recommendations.OffersRecommendationInfoActionHandler
    public void handleOffersAction(@NotNull OffersRecommendationAction action, @NotNull Context context) {
        String string;
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC4997p interaction = action.getInteraction();
        Intrinsics.m123813h(interaction, "null cannot be cast to non-null type com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationInteraction.PersonalizedOffersInfoClick");
        RecommendationMediaItem.Attribution item = ((AbstractC4997p.f) interaction).getItem();
        DialogFactory.Companion companion = DialogFactory.INSTANCE;
        String text = item.getRecommendationAttribution().getContent().getEgdsSpannableTextFragment().getText();
        if (text == null) {
            text = "";
        }
        String str = text;
        RecommendationAttribution.CloseContent closeContent = item.getRecommendationAttribution().getCloseContent();
        if (closeContent == null || (egdsButton = closeContent.getEgdsButton()) == null || (string = egdsButton.getPrimary()) == null) {
            string = context.getString(C10001R.string.close_dialog);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        companion.showRetryCancelDialog(context, "", str, "", string, null, new Function0() { // from class: com.expedia.bookings.storefront.recommendations.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        });
    }
}
