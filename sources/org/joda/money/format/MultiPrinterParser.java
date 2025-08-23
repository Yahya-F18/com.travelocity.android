package org.joda.money.format;

import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import org.joda.money.BigMoney;
import ox3.C58509b;
import ox3.InterfaceC58508a;
import ox3.InterfaceC58510c;

/* loaded from: classes11.dex */
final class MultiPrinterParser implements InterfaceC58510c, InterfaceC58508a, Serializable {
    private static final long serialVersionUID = 1;
    private final InterfaceC58508a[] parsers;
    private final InterfaceC58510c[] printers;

    public MultiPrinterParser(InterfaceC58510c[] interfaceC58510cArr, InterfaceC58508a[] interfaceC58508aArr) {
        this.printers = interfaceC58510cArr;
        this.parsers = interfaceC58508aArr;
    }

    @Override // ox3.InterfaceC58510c
    /* renamed from: a */
    public void mo182441a(C58509b c58509b, Appendable appendable, BigMoney bigMoney) throws IOException {
        for (InterfaceC58510c interfaceC58510c : this.printers) {
            interfaceC58510c.mo182441a(c58509b, appendable, bigMoney);
        }
    }

    /* renamed from: b */
    public boolean m182473b() {
        return !Arrays.asList(this.parsers).contains(null);
    }

    /* renamed from: c */
    public boolean m182474c() {
        return !Arrays.asList(this.printers).contains(null);
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        if (m182474c()) {
            for (InterfaceC58510c interfaceC58510c : this.printers) {
                sb4.append(interfaceC58510c.toString());
            }
        }
        StringBuilder sb5 = new StringBuilder();
        if (m182473b()) {
            for (InterfaceC58508a interfaceC58508a : this.parsers) {
                sb5.append(interfaceC58508a.toString());
            }
        }
        String string = sb4.toString();
        String string2 = sb5.toString();
        if (m182474c() && !m182473b()) {
            return string;
        }
        if (m182473b() && !m182474c()) {
            return string2;
        }
        if (string.equals(string2)) {
            return string;
        }
        return string + ":" + string2;
    }
}
