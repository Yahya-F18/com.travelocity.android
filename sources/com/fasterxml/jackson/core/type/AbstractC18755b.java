package com.fasterxml.jackson.core.type;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* compiled from: TypeReference.java */
/* renamed from: com.fasterxml.jackson.core.type.b */
/* loaded from: classes9.dex */
public abstract class AbstractC18755b<T> implements Comparable<AbstractC18755b<T>> {
    protected final Type _type;

    public AbstractC18755b() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new IllegalArgumentException("Internal error: TypeReference constructed without actual type information");
        }
        this._type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }

    @Override // java.lang.Comparable
    public int compareTo(AbstractC18755b<T> abstractC18755b) {
        return 0;
    }

    public Type getType() {
        return this._type;
    }
}
