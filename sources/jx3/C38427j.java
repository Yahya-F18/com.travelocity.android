package jx3;

import hx3.EnumC33278c;
import mx3.C53339c;
import org.java_websocket.exceptions.InvalidDataException;

/* compiled from: TextFrame.java */
/* renamed from: jx3.j */
/* loaded from: classes11.dex */
public class C38427j extends AbstractC38422e {
    public C38427j() {
        super(EnumC33278c.TEXT);
    }

    @Override // jx3.AbstractC38422e, jx3.AbstractC38424g
    /* renamed from: h */
    public void mo114921h() throws InvalidDataException {
        super.mo114921h();
        if (!C53339c.m167184b(mo114920a())) {
            throw new InvalidDataException(1007, "Received text is no valid utf8 string!");
        }
    }
}
