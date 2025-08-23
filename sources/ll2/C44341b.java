package ll2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.C73846c;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import p587rx.PriceInsightsEGDSToast;
import p587rx.PriceInsightsTrackingToast;
import p714wr.ActionFragment;

/* compiled from: PriceInsightsEGDSToastData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lrx/pb;", "Lll2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrx/pb;)Lll2/a;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll2.b */
/* loaded from: classes2.dex */
public final class C44341b {
    @NotNull
    /* renamed from: a */
    public static final PriceInsightsEGDSToastData m139660a(PriceInsightsTrackingToast priceInsightsTrackingToast) {
        String str;
        PriceInsightsEGDSToast.Button button;
        PriceInsightsEGDSToast.OnUIPrimaryButton onUIPrimaryButton;
        PriceInsightsEGDSToast.Action action;
        PriceInsightsTrackingToast.Toast toast;
        PriceInsightsEGDSToast priceInsightsEGDSToast = (priceInsightsTrackingToast == null || (toast = priceInsightsTrackingToast.getToast()) == null) ? null : toast.getPriceInsightsEGDSToast();
        Pair<Event, String> pairM232937d = priceInsightsTrackingToast != null ? C73846c.m232937d(priceInsightsTrackingToast) : null;
        Pair<Event, String> pairM232934a = priceInsightsTrackingToast != null ? C73846c.m232934a(priceInsightsTrackingToast) : null;
        ActionFragment actionFragment = (priceInsightsEGDSToast == null || (action = priceInsightsEGDSToast.getAction()) == null) ? null : action.getActionFragment();
        if (priceInsightsEGDSToast != null && (primary = priceInsightsEGDSToast.getActionText()) != null) {
            str = primary;
        } else if (priceInsightsEGDSToast == null || (button = priceInsightsEGDSToast.getButton()) == null || (onUIPrimaryButton = button.getOnUIPrimaryButton()) == null) {
            str = null;
        } else {
            String primary = onUIPrimaryButton.getPrimary();
            str = primary;
        }
        String text = priceInsightsEGDSToast != null ? priceInsightsEGDSToast.getText() : null;
        if (text == null) {
            text = "";
        }
        return new PriceInsightsEGDSToastData(text, str, pairM232937d, pairM232934a, actionFragment, false, 32, null);
    }
}
