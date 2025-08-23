package mo1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextInputFieldFragment;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.C41407m;
import org.jetbrains.annotations.NotNull;
import p003a1.EnumC0101j;

/* compiled from: PaymentTextInputField.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lge/ca;", "Lmo1/t;", "d", "(Lge/ca;)Lmo1/t;", "", "oldText", "newText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "fieldName", "La1/j;", "b", "(Ljava/lang/String;)La1/j;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo1.u */
/* loaded from: classes18.dex */
public final class C52667u {
    /* renamed from: b */
    public static final EnumC0101j m165441b(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -2143818164) {
            if (iHashCode != -1466773707) {
                if (iHashCode == 222785285 && str.equals("payment_expiration_date")) {
                    return EnumC0101j.CreditCardExpirationDate;
                }
            } else if (str.equals("customer_address_postal_code")) {
                return EnumC0101j.PostalCode;
            }
        } else if (str.equals("customer_name")) {
            return EnumC0101j.PersonFullName;
        }
        return EnumC0101j.PersonFullName;
    }

    @NotNull
    /* renamed from: c */
    public static final String m165442c(@NotNull String oldText, @NotNull String newText) {
        Intrinsics.checkNotNullParameter(oldText, "oldText");
        Intrinsics.checkNotNullParameter(newText, "newText");
        if (newText.length() < oldText.length()) {
            return (!C41405k.m130421z(oldText, AgentHeaderCreator.AGENT_DIVIDER, false, 2, null) || C41405k.m130421z(newText, AgentHeaderCreator.AGENT_DIVIDER, false, 2, null)) ? C41407m.m130423B1(oldText, 1) : C41407m.m130423B1(oldText, 2);
        }
        if (!C41405k.m130413P(newText, "0", false, 2, null) && !C41405k.m130413P(newText, "1", false, 2, null) && newText.length() > 0) {
            return "0" + newText + AgentHeaderCreator.AGENT_DIVIDER;
        }
        if ((!C41405k.m130413P(newText, "0", false, 2, null) && !C41405k.m130413P(newText, "1", false, 2, null)) || newText.length() != 2) {
            return newText.length() > 5 ? oldText : newText;
        }
        return newText + AgentHeaderCreator.AGENT_DIVIDER;
    }

    @NotNull
    /* renamed from: d */
    public static final PaymentTextInputFieldData m165443d(@NotNull EgdsTextInputFieldFragment egdsTextInputFieldFragment) {
        Intrinsics.checkNotNullParameter(egdsTextInputFieldFragment, "<this>");
        return new PaymentTextInputFieldData(egdsTextInputFieldFragment, null, null, 6, null);
    }
}
