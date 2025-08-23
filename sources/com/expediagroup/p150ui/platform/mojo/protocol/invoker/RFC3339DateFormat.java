package com.expediagroup.p150ui.platform.mojo.protocol.invoker;

import ak3.C1279x;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* loaded from: classes6.dex */
public class RFC3339DateFormat extends DateFormat {
    private static final TimeZone TIMEZONE_Z = TimeZone.getTimeZone("UTC");
    private static final long serialVersionUID = 1;
    private final C1279x fmt = new C1279x().m4040z(TIMEZONE_Z).m4037w(true);

    public RFC3339DateFormat() {
        ((DateFormat) this).calendar = new GregorianCalendar();
        ((DateFormat) this).numberFormat = new DecimalFormat();
    }

    @Override // java.text.DateFormat, java.text.Format
    public Object clone() {
        return super.clone();
    }

    @Override // java.text.DateFormat
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        return this.fmt.format(date, stringBuffer, fieldPosition);
    }

    @Override // java.text.DateFormat
    public Date parse(String str) {
        return parse(str, new ParsePosition(0));
    }

    @Override // java.text.DateFormat
    public Date parse(String str, ParsePosition parsePosition) {
        return this.fmt.parse(str, parsePosition);
    }
}
