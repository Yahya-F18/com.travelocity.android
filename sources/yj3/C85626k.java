package yj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import jj3.InterfaceC37005a;

/* compiled from: DateSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.k */
/* loaded from: classes10.dex */
public class C85626k extends AbstractC85628l<Date> {

    /* renamed from: i */
    public static final C85626k f353207i = new C85626k();

    public C85626k() {
        this(null, null);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo74322f(Date date, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (m268999w(abstractC34812a0)) {
            abstractC6655f.mo4057L0(m268998z(date));
        } else {
            m269000x(date, abstractC6655f, abstractC34812a0);
        }
    }

    @Override // yj3.AbstractC85628l
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public C85626k mo268972y(Boolean bool, DateFormat dateFormat) {
        return new C85626k(bool, dateFormat);
    }

    /* renamed from: z */
    public long m268998z(Date date) {
        if (date == null) {
            return 0L;
        }
        return date.getTime();
    }

    public C85626k(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }
}
