package zt3;

import java.lang.reflect.ReflectPermission;
import yt3.AbstractC86107a;
import yt3.AbstractC86108b;

/* compiled from: RuntimeDelegate.java */
/* renamed from: zt3.b */
/* loaded from: classes11.dex */
public abstract class AbstractC88553b {

    /* renamed from: a */
    public static final Object f366462a = new Object();

    /* renamed from: b */
    public static ReflectPermission f366463b = new ReflectPermission("suppressAccessChecks");

    /* renamed from: c */
    public static volatile AbstractC88553b f366464c;

    /* renamed from: c */
    public static AbstractC88553b m278442c() throws Throwable {
        try {
            Object objM278438b = C88552a.m278438b("javax.ws.rs.ext.RuntimeDelegate", "org.glassfish.jersey.internal.RuntimeDelegateImpl");
            if (objM278438b instanceof AbstractC88553b) {
                return (AbstractC88553b) objM278438b;
            }
            String str = AbstractC88553b.class.getName().replace('.', '/') + ".class";
            ClassLoader classLoader = AbstractC88553b.class.getClassLoader();
            if (classLoader == null) {
                classLoader = ClassLoader.getSystemClassLoader();
            }
            throw new LinkageError("ClassCastException: attempting to cast" + objM278438b.getClass().getClassLoader().getResource(str) + " to " + classLoader.getResource(str));
        } catch (Exception e14) {
            throw new RuntimeException(e14);
        }
    }

    /* renamed from: d */
    public static AbstractC88553b m278443d() {
        AbstractC88553b abstractC88553bM278442c;
        AbstractC88553b abstractC88553b = f366464c;
        if (abstractC88553b != null) {
            return abstractC88553b;
        }
        synchronized (f366462a) {
            try {
                abstractC88553bM278442c = f366464c;
                if (abstractC88553bM278442c == null) {
                    abstractC88553bM278442c = m278442c();
                    f366464c = abstractC88553bM278442c;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return abstractC88553bM278442c;
    }

    /* renamed from: a */
    public abstract AbstractC86107a.a m278444a();

    /* renamed from: b */
    public abstract AbstractC86108b m278445b();
}
