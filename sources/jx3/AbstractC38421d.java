package jx3;

import hx3.EnumC33278c;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;

/* compiled from: ControlFrame.java */
/* renamed from: jx3.d */
/* loaded from: classes11.dex */
public abstract class AbstractC38421d extends AbstractC38424g {
    public AbstractC38421d(EnumC33278c enumC33278c) {
        super(enumC33278c);
    }

    @Override // jx3.AbstractC38424g
    /* renamed from: h */
    public void mo114921h() throws InvalidDataException {
        if (!mo114933f()) {
            throw new InvalidFrameException("Control frame can't have fin==false set");
        }
        if (mo114929b()) {
            throw new InvalidFrameException("Control frame can't have rsv1==true set");
        }
        if (mo114930c()) {
            throw new InvalidFrameException("Control frame can't have rsv2==true set");
        }
        if (mo114932e()) {
            throw new InvalidFrameException("Control frame can't have rsv3==true set");
        }
    }
}
