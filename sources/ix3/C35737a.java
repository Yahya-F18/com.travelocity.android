package ix3;

import jx3.InterfaceC38423f;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;

/* compiled from: DefaultExtension.java */
/* renamed from: ix3.a */
/* loaded from: classes11.dex */
public class C35737a implements InterfaceC35738b {
    @Override // ix3.InterfaceC35738b
    /* renamed from: a */
    public InterfaceC35738b mo106916a() {
        return new C35737a();
    }

    @Override // ix3.InterfaceC35738b
    /* renamed from: d */
    public boolean mo106919d(String str) {
        return true;
    }

    @Override // ix3.InterfaceC35738b
    /* renamed from: e */
    public String mo106920e() {
        return "";
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && getClass() == obj.getClass();
        }
        return true;
    }

    @Override // ix3.InterfaceC35738b
    /* renamed from: f */
    public boolean mo106921f(String str) {
        return true;
    }

    @Override // ix3.InterfaceC35738b
    /* renamed from: g */
    public String mo106922g() {
        return "";
    }

    @Override // ix3.InterfaceC35738b
    /* renamed from: h */
    public void mo106923h(InterfaceC38423f interfaceC38423f) throws InvalidDataException {
        if (interfaceC38423f.mo114929b() || interfaceC38423f.mo114930c() || interfaceC38423f.mo114932e()) {
            throw new InvalidFrameException("bad rsv RSV1: " + interfaceC38423f.mo114929b() + " RSV2: " + interfaceC38423f.mo114930c() + " RSV3: " + interfaceC38423f.mo114932e());
        }
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    @Override // ix3.InterfaceC35738b
    public String toString() {
        return getClass().getSimpleName();
    }

    @Override // ix3.InterfaceC35738b
    public void reset() {
    }

    @Override // ix3.InterfaceC35738b
    /* renamed from: b */
    public void mo106917b(InterfaceC38423f interfaceC38423f) {
    }

    @Override // ix3.InterfaceC35738b
    /* renamed from: c */
    public void mo106918c(InterfaceC38423f interfaceC38423f) throws InvalidDataException {
    }
}
