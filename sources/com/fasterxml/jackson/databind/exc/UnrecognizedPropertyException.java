package com.fasterxml.jackson.databind.exc;

import bj3.AbstractC6657h;
import bj3.C6656g;
import java.util.Collection;

/* loaded from: classes10.dex */
public class UnrecognizedPropertyException extends PropertyBindingException {
    private static final long serialVersionUID = 1;

    public UnrecognizedPropertyException(AbstractC6657h abstractC6657h, String str, C6656g c6656g, Class<?> cls, String str2, Collection<Object> collection) {
        super(abstractC6657h, str, c6656g, cls, str2, collection);
    }

    /* renamed from: x */
    public static UnrecognizedPropertyException m49502x(AbstractC6657h abstractC6657h, Object obj, String str, Collection<Object> collection) {
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        UnrecognizedPropertyException unrecognizedPropertyException = new UnrecognizedPropertyException(abstractC6657h, String.format("Unrecognized field \"%s\" (class %s), not marked as ignorable", str, cls.getName()), abstractC6657h.mo4137x(), cls, str, collection);
        unrecognizedPropertyException.mo49472e(obj, str);
        return unrecognizedPropertyException;
    }
}
