package com.salesforce.marketingcloud.messages;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.internal.C20157f;
import com.salesforce.marketingcloud.storage.InterfaceC20336i;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.Date;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.messages.b */
/* loaded from: classes11.dex */
public final class C20211b {

    /* renamed from: a */
    private static final String f69025a = C20213d.f69028C;

    private C20211b() {
    }

    /* renamed from: a */
    public static boolean m58364a(Message message) {
        Date dateEndDateUtc = message.endDateUtc();
        return dateEndDateUtc == null || dateEndDateUtc.getTime() >= System.currentTimeMillis();
    }

    /* renamed from: b */
    private static int m58365b(Message message) {
        int iMessagesPerPeriod = message.messagesPerPeriod();
        if (iMessagesPerPeriod > 0 || message.numberOfPeriods() <= 0 || message.periodType() == 0) {
            return iMessagesPerPeriod;
        }
        return 1;
    }

    /* renamed from: c */
    public static boolean m58366c(Message message) {
        try {
            if (TextUtils.isEmpty(message.alert().trim())) {
                C20144g.m57923a(f69025a, "Message (%s) was tripped, but does not have an alert message", message.m58349id());
                return false;
            }
            Date date = new Date();
            if (message.endDateUtc() != null && message.endDateUtc().before(date)) {
                C20144g.m57923a(f69025a, "Message (%s) was tripped, but has expired.", message.m58349id());
                return false;
            }
            if (message.startDateUtc() != null && message.startDateUtc().after(date)) {
                C20144g.m57923a(f69025a, "Message (%s) was tripped, but has not started", message.m58349id());
                return false;
            }
            if (message.messageLimit() > -1 && C20157f.m58088e(message) >= message.messageLimit()) {
                C20144g.m57923a(f69025a, "Message (%s) was tripped, but has met its message limit.", message.m58349id());
                return false;
            }
            int iM58365b = m58365b(message);
            if (iM58365b > -1 && C20157f.m58087d(message) >= iM58365b && C20157f.m58082b(message) != null && date.before(C20157f.m58082b(message))) {
                C20144g.m57923a(f69025a, "Message (%s) was tripped, but has met its message per period limit", message.m58349id());
                return false;
            }
            if (C20157f.m58082b(message) == null || !date.before(C20157f.m58082b(message))) {
                return true;
            }
            C20144g.m57923a(f69025a, "Message (%s) was tripped, but was before its next allowed show time.", message.m58349id());
            return false;
        } catch (Exception e14) {
            C20144g.m57928b(f69025a, e14, "Failed to determine is message should be shown.", new Object[0]);
            return false;
        }
    }

    /* renamed from: a */
    public static void m58363a(Message message, InterfaceC20336i interfaceC20336i, Crypto crypto) {
        Message messageMo58864a = interfaceC20336i.mo58864a(message.m58349id(), crypto);
        if (messageMo58864a != null) {
            C20157f.m58081a(message, C20157f.m58079a(messageMo58864a));
            C20157f.m58086c(message, C20157f.m58088e(messageMo58864a));
            if (message.periodType() == messageMo58864a.periodType()) {
                C20157f.m58083b(message, C20157f.m58087d(messageMo58864a));
                C20157f.m58084b(message, C20157f.m58082b(messageMo58864a));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m58362a(com.salesforce.marketingcloud.messages.Message r18, com.salesforce.marketingcloud.storage.C20335h r19) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.messages.C20211b.m58362a(com.salesforce.marketingcloud.messages.Message, com.salesforce.marketingcloud.storage.h):void");
    }
}
