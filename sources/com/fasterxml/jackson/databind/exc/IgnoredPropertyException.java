package com.fasterxml.jackson.databind.exc;

import bj3.AbstractC6657h;
import bj3.C6656g;
import java.util.Collection;

/* loaded from: classes10.dex */
public class IgnoredPropertyException extends PropertyBindingException {
    private static final long serialVersionUID = 1;

    public IgnoredPropertyException(AbstractC6657h abstractC6657h, String str, C6656g c6656g, Class<?> cls, String str2, Collection<Object> collection) {
        super(abstractC6657h, str, c6656g, cls, str2, collection);
    }

    /* renamed from: x */
    public static IgnoredPropertyException m49491x(AbstractC6657h abstractC6657h, Object obj, String str, Collection<Object> collection) {
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        IgnoredPropertyException ignoredPropertyException = new IgnoredPropertyException(abstractC6657h, String.format("Ignored field \"%s\" (class %s) encountered; mapper configured not to allow this", str, cls.getName()), abstractC6657h.mo4137x(), cls, str, collection);
        ignoredPropertyException.mo49472e(obj, str);
        return ignoredPropertyException;
    }
}
