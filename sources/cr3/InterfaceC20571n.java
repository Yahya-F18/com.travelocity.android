package cr3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* compiled from: Dns.java */
/* renamed from: cr3.n */
/* loaded from: classes11.dex */
public interface InterfaceC20571n {

    /* renamed from: a */
    public static final InterfaceC20571n f70813a = new a();

    /* compiled from: Dns.java */
    /* renamed from: cr3.n$a */
    public static class a implements InterfaceC20571n {
        @Override // cr3.InterfaceC20571n
        public List<InetAddress> lookup(String str) throws UnknownHostException {
            if (str != null) {
                return Arrays.asList(InetAddress.getAllByName(str));
            }
            throw new UnknownHostException("hostname == null");
        }
    }

    List<InetAddress> lookup(String str) throws UnknownHostException;
}
