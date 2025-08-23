package fx3;

import gx3.AbstractC31011a;
import jx3.C38425h;
import jx3.C38426i;
import jx3.InterfaceC38423f;
import kx3.C42358e;
import kx3.InterfaceC42354a;
import kx3.InterfaceC42361h;
import kx3.InterfaceC42362i;
import org.java_websocket.exceptions.InvalidDataException;

/* compiled from: WebSocketAdapter.java */
/* renamed from: fx3.c */
/* loaded from: classes11.dex */
public abstract class AbstractC28496c implements InterfaceC28498e {
    private C38425h pingFrame;

    @Override // fx3.InterfaceC28498e
    public C38425h onPreparePing(InterfaceC28495b interfaceC28495b) {
        if (this.pingFrame == null) {
            this.pingFrame = new C38425h();
        }
        return this.pingFrame;
    }

    @Override // fx3.InterfaceC28498e
    public InterfaceC42362i onWebsocketHandshakeReceivedAsServer(InterfaceC28495b interfaceC28495b, AbstractC31011a abstractC31011a, InterfaceC42354a interfaceC42354a) throws InvalidDataException {
        return new C42358e();
    }

    @Override // fx3.InterfaceC28498e
    public void onWebsocketPing(InterfaceC28495b interfaceC28495b, InterfaceC38423f interfaceC38423f) {
        interfaceC28495b.sendFrame(new C38426i((C38425h) interfaceC38423f));
    }

    @Override // fx3.InterfaceC28498e
    public void onWebsocketHandshakeSentAsClient(InterfaceC28495b interfaceC28495b, InterfaceC42354a interfaceC42354a) throws InvalidDataException {
    }

    @Override // fx3.InterfaceC28498e
    public void onWebsocketPong(InterfaceC28495b interfaceC28495b, InterfaceC38423f interfaceC38423f) {
    }

    @Override // fx3.InterfaceC28498e
    public void onWebsocketHandshakeReceivedAsClient(InterfaceC28495b interfaceC28495b, InterfaceC42354a interfaceC42354a, InterfaceC42361h interfaceC42361h) throws InvalidDataException {
    }
}
