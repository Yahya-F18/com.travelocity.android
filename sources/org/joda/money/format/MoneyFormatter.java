package org.joda.money.format;

import java.io.IOException;
import java.io.Serializable;
import java.util.Locale;
import nx3.InterfaceC56393a;
import org.joda.money.BigMoney;
import ox3.C58509b;
import ox3.InterfaceC58508a;
import ox3.InterfaceC58510c;

/* loaded from: classes11.dex */
public final class MoneyFormatter implements Serializable {
    private static final long serialVersionUID = 2385346258L;
    private final Locale locale;
    private final MultiPrinterParser printerParser;

    public MoneyFormatter(Locale locale, InterfaceC58510c[] interfaceC58510cArr, InterfaceC58508a[] interfaceC58508aArr) {
        this.locale = locale;
        this.printerParser = new MultiPrinterParser(interfaceC58510cArr, interfaceC58508aArr);
    }

    /* renamed from: a */
    public static void m182464a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: b */
    public boolean m182465b() {
        return this.printerParser.m182474c();
    }

    /* renamed from: c */
    public String m182466c(InterfaceC56393a interfaceC56393a) {
        StringBuilder sb4 = new StringBuilder();
        m182467d(sb4, interfaceC56393a);
        return sb4.toString();
    }

    /* renamed from: d */
    public void m182467d(Appendable appendable, InterfaceC56393a interfaceC56393a) {
        try {
            m182468e(appendable, interfaceC56393a);
        } catch (IOException e14) {
            throw new MoneyFormatException(e14.getMessage(), e14);
        }
    }

    /* renamed from: e */
    public void m182468e(Appendable appendable, InterfaceC56393a interfaceC56393a) throws IOException {
        m182464a(interfaceC56393a, "BigMoneyProvider must not be null");
        if (!m182465b()) {
            throw new UnsupportedOperationException("MoneyFomatter has not been configured to be able to print");
        }
        BigMoney bigMoneyM182412t = BigMoney.m182412t(interfaceC56393a);
        this.printerParser.mo182441a(new C58509b(this.locale), appendable, bigMoneyM182412t);
    }

    public String toString() {
        return this.printerParser.toString();
    }
}
