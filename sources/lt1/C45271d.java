package lt1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsGraphicText;
import kotlin.Metadata;
import p415lq.UIGraphicFragment;
import re.CreditCardInactivityAndTimeout;

/* compiled from: IconExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lre/oo;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/oo;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt1.d */
/* loaded from: classes18.dex */
public final class C45271d {
    /* renamed from: a */
    public static final Icon m142986a(CreditCardInactivityAndTimeout creditCardInactivityAndTimeout) {
        CreditCardInactivityAndTimeout.InactivityWarningScreen inactivityWarningScreen;
        CreditCardInactivityAndTimeout.Counter counter;
        EgdsGraphicText egdsGraphicText;
        EgdsGraphicText.Graphic graphic;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        if (creditCardInactivityAndTimeout == null || (inactivityWarningScreen = creditCardInactivityAndTimeout.getInactivityWarningScreen()) == null || (counter = inactivityWarningScreen.getCounter()) == null || (egdsGraphicText = counter.getEgdsGraphicText()) == null || (graphic = egdsGraphicText.getGraphic()) == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIcon();
    }
}
