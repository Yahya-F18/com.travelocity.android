package lm3;

import java.io.IOException;

/* compiled from: IOUtils.java */
/* renamed from: lm3.b */
/* loaded from: classes10.dex */
public class C44386b {
    /* renamed from: a */
    public static long m139747a(InterfaceC44388d interfaceC44388d) throws IOException {
        C44385a c44385a = new C44385a();
        try {
            interfaceC44388d.writeTo(c44385a);
            c44385a.close();
            return c44385a.f178149d;
        } catch (Throwable th4) {
            c44385a.close();
            throw th4;
        }
    }
}
