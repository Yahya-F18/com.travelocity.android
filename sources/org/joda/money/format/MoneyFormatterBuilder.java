package org.joda.money.format;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.joda.money.BigMoney;
import ox3.C58509b;
import ox3.InterfaceC58508a;
import ox3.InterfaceC58510c;

/* loaded from: classes11.dex */
public final class MoneyFormatterBuilder {

    /* renamed from: a */
    public final List<InterfaceC58510c> f231950a = new ArrayList();

    /* renamed from: b */
    public final List<InterfaceC58508a> f231951b = new ArrayList();

    public enum SingletonPrinters implements InterfaceC58510c {
        LOCALIZED_SYMBOL;

        @Override // ox3.InterfaceC58510c
        /* renamed from: a */
        public void mo182441a(C58509b c58509b, Appendable appendable, BigMoney bigMoney) throws IOException {
            appendable.append(bigMoney.m182418m().m182430p(c58509b.m182878a()));
        }

        @Override // java.lang.Enum
        public String toString() {
            return "${symbolLocalized}";
        }
    }

    /* renamed from: a */
    public MoneyFormatterBuilder m182469a() {
        AmountPrinterParser amountPrinterParser = new AmountPrinterParser(MoneyAmountStyle.f231947j);
        return m182471c(amountPrinterParser, amountPrinterParser);
    }

    /* renamed from: b */
    public MoneyFormatterBuilder m182470b() {
        return m182471c(SingletonPrinters.LOCALIZED_SYMBOL, null);
    }

    /* renamed from: c */
    public final MoneyFormatterBuilder m182471c(InterfaceC58510c interfaceC58510c, InterfaceC58508a interfaceC58508a) {
        this.f231950a.add(interfaceC58510c);
        this.f231951b.add(interfaceC58508a);
        return this;
    }

    /* renamed from: d */
    public MoneyFormatter m182472d(Locale locale) {
        MoneyFormatter.m182464a(locale, "Locale must not be null");
        List<InterfaceC58510c> list = this.f231950a;
        InterfaceC58510c[] interfaceC58510cArr = (InterfaceC58510c[]) list.toArray(new InterfaceC58510c[list.size()]);
        List<InterfaceC58508a> list2 = this.f231951b;
        return new MoneyFormatter(locale, interfaceC58510cArr, (InterfaceC58508a[]) list2.toArray(new InterfaceC58508a[list2.size()]));
    }
}
