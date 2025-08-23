package org.joda.money.format;

import java.io.IOException;
import java.io.Serializable;
import org.joda.money.BigMoney;
import ox3.C58509b;
import ox3.InterfaceC58508a;
import ox3.InterfaceC58510c;

/* loaded from: classes11.dex */
final class AmountPrinterParser implements InterfaceC58510c, InterfaceC58508a, Serializable {
    private static final long serialVersionUID = 1;
    private final MoneyAmountStyle style;

    public AmountPrinterParser(MoneyAmountStyle moneyAmountStyle) {
        this.style = moneyAmountStyle;
    }

    @Override // ox3.InterfaceC58510c
    /* renamed from: a */
    public void mo182441a(C58509b c58509b, Appendable appendable, BigMoney bigMoney) throws IOException {
        MoneyAmountStyle moneyAmountStyleM182456m = this.style.m182456m(c58509b.m182878a());
        if (bigMoney.m182420q()) {
            bigMoney = bigMoney.m182422s();
            if (!moneyAmountStyleM182456m.m182454j()) {
                appendable.append(moneyAmountStyleM182456m.m182451g().charValue());
            }
        }
        String plainString = bigMoney.m182417l().toPlainString();
        char cCharValue = moneyAmountStyleM182456m.m182453i().charValue();
        if (cCharValue != '0') {
            int i14 = cCharValue - '0';
            StringBuilder sb4 = new StringBuilder(plainString);
            for (int i15 = 0; i15 < plainString.length(); i15++) {
                char cCharAt = plainString.charAt(i15);
                if (cCharAt >= '0' && cCharAt <= '9') {
                    sb4.setCharAt(i15, (char) (cCharAt + i14));
                }
            }
            plainString = sb4.toString();
        }
        int iIndexOf = plainString.indexOf(46);
        int i16 = iIndexOf + 1;
        if (moneyAmountStyleM182456m.m182450e() == GroupingStyle.NONE) {
            if (iIndexOf >= 0) {
                appendable.append(plainString.subSequence(0, iIndexOf)).append(moneyAmountStyleM182456m.m182446a().charValue()).append(plainString.substring(i16));
                return;
            }
            appendable.append(plainString);
            if (moneyAmountStyleM182456m.m182455l()) {
                appendable.append(moneyAmountStyleM182456m.m182446a().charValue());
                return;
            }
            return;
        }
        int iIntValue = moneyAmountStyleM182456m.m182449d().intValue();
        int iIntValue2 = moneyAmountStyleM182456m.m182447b().intValue();
        if (iIntValue2 == 0) {
            iIntValue2 = iIntValue;
        }
        char cCharValue2 = moneyAmountStyleM182456m.m182448c().charValue();
        int length = iIndexOf < 0 ? plainString.length() : iIndexOf;
        int length2 = iIndexOf < 0 ? 0 : (plainString.length() - iIndexOf) - 1;
        appendable.append(plainString.charAt(0));
        for (int i17 = 1; i17 < length; i17++) {
            if (m182443c(length - i17, iIntValue, iIntValue2)) {
                appendable.append(cCharValue2);
            }
            appendable.append(plainString.charAt(i17));
        }
        if (iIndexOf >= 0 || moneyAmountStyleM182456m.m182455l()) {
            appendable.append(moneyAmountStyleM182456m.m182446a().charValue());
        }
        if (moneyAmountStyleM182456m.m182450e() == GroupingStyle.BEFORE_DECIMAL_POINT) {
            if (iIndexOf >= 0) {
                appendable.append(plainString.substring(i16));
            }
        } else {
            for (int i18 = 0; i18 < length2; i18++) {
                appendable.append(plainString.charAt(i18 + i16));
                if (m182442b(i18, length2, iIntValue, iIntValue2)) {
                    appendable.append(cCharValue2);
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m182442b(int i14, int i15, int i16, int i17) {
        boolean z14 = i14 + 1 >= i15;
        return i14 > i16 ? (i14 - i16) % i17 == i17 - 1 && !z14 : i14 % i16 == i16 - 1 && !z14;
    }

    /* renamed from: c */
    public final boolean m182443c(int i14, int i15, int i16) {
        return i14 >= i15 + i16 ? (i14 - i15) % i16 == 0 : i14 % i15 == 0;
    }

    public String toString() {
        return "${amount}";
    }
}
