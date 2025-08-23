package mv1;

import kotlin.Metadata;
import p699wb.CreditCardApplicationBonusEligibilityCheckMutation;
import re.CreditCardApplicationFormModuleInput;
import re.CreditCardInfoBox;

/* compiled from: ApplicationFormViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwb/p$d;", "Lre/vl$a;", "b", "(Lwb/p$d;)Lre/vl$a;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mv1.b */
/* loaded from: classes18.dex */
public final class C53244b {
    /* renamed from: b */
    public static final CreditCardApplicationFormModuleInput.InfoBox m167034b(CreditCardApplicationBonusEligibilityCheckMutation.InfoBox infoBox) {
        return new CreditCardApplicationFormModuleInput.InfoBox(infoBox.get__typename(), new CreditCardInfoBox(infoBox.getCreditCardInfoBox().getText(), infoBox.getCreditCardInfoBox().getIcon()));
    }
}
