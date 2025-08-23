package pp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19439q;
import com.google.gson.InterfaceC19445w;
import np3.InterfaceC55850b;
import op3.C58186c;
import tp3.C73923a;

/* compiled from: JsonAdapterAnnotationTypeAdapterFactory.java */
/* renamed from: pp3.e */
/* loaded from: classes10.dex */
public final class C60789e implements InterfaceC19445w {

    /* renamed from: d */
    public final C58186c f241892d;

    public C60789e(C58186c c58186c) {
        this.f241892d = c58186c;
    }

    /* renamed from: a */
    public AbstractC19444v<?> m189853a(C58186c c58186c, C19427e c19427e, C73923a<?> c73923a, InterfaceC55850b interfaceC55850b) {
        AbstractC19444v<?> abstractC19444vCreate;
        Object objMo182033a = c58186c.m182031b(C73923a.get((Class) interfaceC55850b.value())).mo182033a();
        boolean zNullSafe = interfaceC55850b.nullSafe();
        if (objMo182033a instanceof AbstractC19444v) {
            abstractC19444vCreate = (AbstractC19444v) objMo182033a;
        } else if (objMo182033a instanceof InterfaceC19445w) {
            abstractC19444vCreate = ((InterfaceC19445w) objMo182033a).create(c19427e, c73923a);
        } else {
            boolean z14 = objMo182033a instanceof InterfaceC19439q;
            if (!z14 && !(objMo182033a instanceof InterfaceC19432j)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objMo182033a.getClass().getName() + " as a @JsonAdapter for " + c73923a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            C60797m c60797m = new C60797m(z14 ? (InterfaceC19439q) objMo182033a : null, objMo182033a instanceof InterfaceC19432j ? (InterfaceC19432j) objMo182033a : null, c19427e, c73923a, null, zNullSafe);
            zNullSafe = false;
            abstractC19444vCreate = c60797m;
        }
        return (abstractC19444vCreate == null || !zNullSafe) ? abstractC19444vCreate : abstractC19444vCreate.nullSafe();
    }

    @Override // com.google.gson.InterfaceC19445w
    public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
        InterfaceC55850b interfaceC55850b = (InterfaceC55850b) c73923a.getRawType().getAnnotation(InterfaceC55850b.class);
        if (interfaceC55850b == null) {
            return null;
        }
        return (AbstractC19444v<T>) m189853a(this.f241892d, c19427e, c73923a, interfaceC55850b);
    }
}
