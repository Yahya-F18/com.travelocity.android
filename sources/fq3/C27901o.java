package fq3;

import bq3.C6900b;
import com.google.zxing.WriterException;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;
import yp3.InterfaceC85887e;

/* compiled from: UPCAWriter.java */
/* renamed from: fq3.o */
/* loaded from: classes11.dex */
public final class C27901o implements InterfaceC85887e {

    /* renamed from: a */
    public final C27896j f103277a = new C27896j();

    @Override // yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws WriterException {
        if (enumC85883a == EnumC85883a.UPC_A) {
            return this.f103277a.mo67327a("0".concat(String.valueOf(str)), EnumC85883a.EAN_13, i14, i15, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(enumC85883a)));
    }
}
