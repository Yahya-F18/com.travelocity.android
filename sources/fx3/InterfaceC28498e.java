package fx3;

import gx3.AbstractC31011a;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import jx3.C38425h;
import jx3.InterfaceC38423f;
import kx3.InterfaceC42354a;
import kx3.InterfaceC42359f;
import kx3.InterfaceC42361h;
import kx3.InterfaceC42362i;
import org.java_websocket.exceptions.InvalidDataException;

/* compiled from: WebSocketListener.java */
/* renamed from: fx3.e */
/* loaded from: classes11.dex */
public interface InterfaceC28498e {
    InetSocketAddress getLocalSocketAddress(InterfaceC28495b interfaceC28495b);

    InetSocketAddress getRemoteSocketAddress(InterfaceC28495b interfaceC28495b);

    C38425h onPreparePing(InterfaceC28495b interfaceC28495b);

    void onWebsocketClose(InterfaceC28495b interfaceC28495b, int i14, String str, boolean z14);

    void onWebsocketCloseInitiated(InterfaceC28495b interfaceC28495b, int i14, String str);

    void onWebsocketClosing(InterfaceC28495b interfaceC28495b, int i14, String str, boolean z14);

    void onWebsocketError(InterfaceC28495b interfaceC28495b, Exception exc);

    void onWebsocketHandshakeReceivedAsClient(InterfaceC28495b interfaceC28495b, InterfaceC42354a interfaceC42354a, InterfaceC42361h interfaceC42361h) throws InvalidDataException;

    InterfaceC42362i onWebsocketHandshakeReceivedAsServer(InterfaceC28495b interfaceC28495b, AbstractC31011a abstractC31011a, InterfaceC42354a interfaceC42354a) throws InvalidDataException;

    void onWebsocketHandshakeSentAsClient(InterfaceC28495b interfaceC28495b, InterfaceC42354a interfaceC42354a) throws InvalidDataException;

    void onWebsocketMessage(InterfaceC28495b interfaceC28495b, String str);

    void onWebsocketMessage(InterfaceC28495b interfaceC28495b, ByteBuffer byteBuffer);

    void onWebsocketOpen(InterfaceC28495b interfaceC28495b, InterfaceC42359f interfaceC42359f);

    void onWebsocketPing(InterfaceC28495b interfaceC28495b, InterfaceC38423f interfaceC38423f);

    void onWebsocketPong(InterfaceC28495b interfaceC28495b, InterfaceC38423f interfaceC38423f);

    void onWriteDemand(InterfaceC28495b interfaceC28495b);
}
