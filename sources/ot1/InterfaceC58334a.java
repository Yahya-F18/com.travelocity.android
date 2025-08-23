package ot1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import ku1.InterfaceC42177a;
import org.jetbrains.annotations.NotNull;
import re.CreditCardApplicationFormMaskedNumberInputField;
import re.EgdsCreditCardApplicationNumberInputField;

/* compiled from: FormModuleInputFieldFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lot1/a;", "", "", "typename", "Lre/ml;", "maskedNumberInputField", "Lre/ys;", "numberInputField", "Lku1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lre/ml;Lre/ys;)Lku1/a;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ot1.a */
/* loaded from: classes18.dex */
public interface InterfaceC58334a {

    /* compiled from: FormModuleInputFieldFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ot1.a$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ InterfaceC42177a m182570a(InterfaceC58334a interfaceC58334a, String str, CreditCardApplicationFormMaskedNumberInputField creditCardApplicationFormMaskedNumberInputField, EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
            }
            if ((i14 & 2) != 0) {
                creditCardApplicationFormMaskedNumberInputField = null;
            }
            if ((i14 & 4) != 0) {
                egdsCreditCardApplicationNumberInputField = null;
            }
            return interfaceC58334a.mo166806a(str, creditCardApplicationFormMaskedNumberInputField, egdsCreditCardApplicationNumberInputField);
        }
    }

    /* renamed from: a */
    InterfaceC42177a mo166806a(@NotNull String typename, CreditCardApplicationFormMaskedNumberInputField maskedNumberInputField, EgdsCreditCardApplicationNumberInputField numberInputField);
}
