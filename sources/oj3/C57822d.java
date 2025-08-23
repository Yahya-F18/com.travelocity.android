package oj3;

import ij3.C34834w;
import java.beans.ConstructorProperties;
import java.beans.Transient;
import pj3.AbstractC60335b;
import pj3.AbstractC60357o;
import pj3.C60356n;

/* compiled from: Java7SupportImpl.java */
/* renamed from: oj3.d */
/* loaded from: classes10.dex */
public class C57822d extends AbstractC57821c {

    /* renamed from: b */
    public final Class<?> f229957b = ConstructorProperties.class;

    @Override // oj3.AbstractC57821c
    /* renamed from: a */
    public C34834w mo180901a(C60356n c60356n) {
        ConstructorProperties constructorPropertiesMo188294c;
        AbstractC60357o abstractC60357oM188523s = c60356n.m188523s();
        if (abstractC60357oM188523s == null || (constructorPropertiesMo188294c = abstractC60357oM188523s.mo188294c(ConstructorProperties.class)) == null) {
            return null;
        }
        String[] strArrValue = constructorPropertiesMo188294c.value();
        int iM188522r = c60356n.m188522r();
        if (iM188522r < strArrValue.length) {
            return C34834w.m104186a(strArrValue[iM188522r]);
        }
        return null;
    }

    @Override // oj3.AbstractC57821c
    /* renamed from: b */
    public Boolean mo180902b(AbstractC60335b abstractC60335b) {
        Transient transientMo188294c = abstractC60335b.mo188294c(Transient.class);
        if (transientMo188294c != null) {
            return Boolean.valueOf(transientMo188294c.value());
        }
        return null;
    }

    @Override // oj3.AbstractC57821c
    /* renamed from: c */
    public Boolean mo180903c(AbstractC60335b abstractC60335b) {
        if (abstractC60335b.mo188294c(ConstructorProperties.class) != null) {
            return Boolean.TRUE;
        }
        return null;
    }
}
