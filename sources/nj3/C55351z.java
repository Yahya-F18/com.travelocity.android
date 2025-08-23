package nj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.EnumC34819h;
import java.io.IOException;

/* compiled from: StackTraceElementDeserializer.java */
/* renamed from: nj3.z */
/* loaded from: classes10.dex */
public class C55351z extends AbstractC55323f0<StackTraceElement> {
    private static final long serialVersionUID = 1;

    public C55351z() {
        super((Class<?>) StackTraceElement.class);
    }

    /* renamed from: t0 */
    public StackTraceElement m172420t0(AbstractC34818g abstractC34818g, String str, String str2, String str3, int i14, String str4, String str5, String str6) {
        return new StackTraceElement(str, str2, str3, i14);
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public StackTraceElement deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g != EnumC6659j.START_OBJECT) {
            if (enumC6659jMo28929g != EnumC6659j.START_ARRAY || !abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                return (StackTraceElement) abstractC34818g.m103990i0(this.f219015d, abstractC6657h);
            }
            abstractC6657h.mo4128l1();
            StackTraceElement stackTraceElementDeserialize = deserialize(abstractC6657h, abstractC34818g);
            if (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY) {
                m172170p0(abstractC6657h, abstractC34818g);
            }
            return stackTraceElementDeserialize;
        }
        String strMo4132q0 = null;
        String strMo4132q02 = null;
        String strMo4132q03 = null;
        String strMo4132q04 = "";
        String strMo4132q05 = strMo4132q04;
        String strMo4132q06 = strMo4132q05;
        int iMo4111Y = -1;
        while (true) {
            EnumC6659j enumC6659jMo28936m1 = abstractC6657h.mo28936m1();
            if (enumC6659jMo28936m1 == EnumC6659j.END_OBJECT) {
                return m172420t0(abstractC34818g, strMo4132q04, strMo4132q05, strMo4132q06, iMo4111Y, strMo4132q0, strMo4132q02, strMo4132q03);
            }
            String strMo4122f = abstractC6657h.mo4122f();
            if ("className".equals(strMo4122f)) {
                strMo4132q04 = abstractC6657h.mo4132q0();
            } else if ("classLoaderName".equals(strMo4122f)) {
                strMo4132q03 = abstractC6657h.mo4132q0();
            } else if ("fileName".equals(strMo4122f)) {
                strMo4132q06 = abstractC6657h.mo4132q0();
            } else if ("lineNumber".equals(strMo4122f)) {
                iMo4111Y = enumC6659jMo28936m1.m28960l() ? abstractC6657h.mo4111Y() : m172137S(abstractC6657h, abstractC34818g);
            } else if ("methodName".equals(strMo4122f)) {
                strMo4132q05 = abstractC6657h.mo4132q0();
            } else if (!"nativeMethod".equals(strMo4122f)) {
                if ("moduleName".equals(strMo4122f)) {
                    strMo4132q0 = abstractC6657h.mo4132q0();
                } else if ("moduleVersion".equals(strMo4122f)) {
                    strMo4132q02 = abstractC6657h.mo4132q0();
                } else if (!"declaringClass".equals(strMo4122f) && !"format".equals(strMo4122f)) {
                    mo138792q0(abstractC6657h, abstractC34818g, this.f219015d, strMo4122f);
                }
            }
            abstractC6657h.mo28945u1();
        }
    }
}
