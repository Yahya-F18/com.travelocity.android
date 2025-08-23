package p596s5;

import androidx.media3.common.C4165a;
import p337j6.InterfaceC36162a;
import p372k6.C38739a;
import p400l6.C43068a;
import p426m6.C46324a;
import p441n6.C53725b;
import p506p6.C59498a;

/* compiled from: MetadataDecoderFactory.java */
/* renamed from: s5.a */
/* loaded from: classes.dex */
public interface InterfaceC67914a {

    /* renamed from: a */
    public static final InterfaceC67914a f271519a = new a();

    /* compiled from: MetadataDecoderFactory.java */
    /* renamed from: s5.a$a */
    public class a implements InterfaceC67914a {
        @Override // p596s5.InterfaceC67914a
        /* renamed from: a */
        public boolean mo213194a(C4165a c4165a) {
            String str = c4165a.f22776l;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // p596s5.InterfaceC67914a
        /* renamed from: b */
        public InterfaceC36162a mo213195b(C4165a c4165a) {
            String str = c4165a.f22776l;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new C38739a();
                    case "application/x-icy":
                        return new C46324a();
                    case "application/id3":
                        return new C53725b();
                    case "application/x-emsg":
                        return new C43068a();
                    case "application/x-scte35":
                        return new C59498a();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    /* renamed from: a */
    boolean mo213194a(C4165a c4165a);

    /* renamed from: b */
    InterfaceC36162a mo213195b(C4165a c4165a);
}
