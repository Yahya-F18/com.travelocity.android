package yj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Calendar;
import jj3.InterfaceC37005a;

/* compiled from: CalendarSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.h */
/* loaded from: classes10.dex */
public class C85620h extends AbstractC85628l<Calendar> {

    /* renamed from: i */
    public static final C85620h f353199i = new C85620h();

    public C85620h() {
        this(null, null);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo74322f(Calendar calendar, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (m268999w(abstractC34812a0)) {
            abstractC6655f.mo4057L0(m268973z(calendar));
        } else {
            m269000x(calendar.getTime(), abstractC6655f, abstractC34812a0);
        }
    }

    @Override // yj3.AbstractC85628l
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public C85620h mo268972y(Boolean bool, DateFormat dateFormat) {
        return new C85620h(bool, dateFormat);
    }

    /* renamed from: z */
    public long m268973z(Calendar calendar) {
        if (calendar == null) {
            return 0L;
        }
        return calendar.getTimeInMillis();
    }

    public C85620h(Boolean bool, DateFormat dateFormat) {
        super(Calendar.class, bool, dateFormat);
    }
}
