package p400l6;

import androidx.media3.extractor.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* compiled from: EventMessageEncoder.java */
/* renamed from: l6.b */
/* loaded from: classes12.dex */
public final class C43069b {

    /* renamed from: a */
    public final ByteArrayOutputStream f171743a;

    /* renamed from: b */
    public final DataOutputStream f171744b;

    public C43069b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f171743a = byteArrayOutputStream;
        this.f171744b = new DataOutputStream(byteArrayOutputStream);
    }

    /* renamed from: b */
    public static void m135799b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* renamed from: a */
    public byte[] m135800a(EventMessage eventMessage) throws IOException {
        this.f171743a.reset();
        try {
            m135799b(this.f171744b, eventMessage.f25051d);
            String str = eventMessage.f25052e;
            if (str == null) {
                str = "";
            }
            m135799b(this.f171744b, str);
            this.f171744b.writeLong(eventMessage.f25053f);
            this.f171744b.writeLong(eventMessage.f25054g);
            this.f171744b.write(eventMessage.f25055h);
            this.f171744b.flush();
            return this.f171743a.toByteArray();
        } catch (IOException e14) {
            throw new RuntimeException(e14);
        }
    }
}
