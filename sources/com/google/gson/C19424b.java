package com.google.gson;

import java.lang.reflect.Field;
import java.util.Objects;

/* compiled from: FieldAttributes.java */
/* renamed from: com.google.gson.b */
/* loaded from: classes10.dex */
public final class C19424b {

    /* renamed from: a */
    public final Field f64227a;

    public C19424b(Field field) {
        Objects.requireNonNull(field);
        this.f64227a = field;
    }

    /* renamed from: a */
    public Class<?> m53884a() {
        return this.f64227a.getType();
    }

    /* renamed from: b */
    public Class<?> m53885b() {
        return this.f64227a.getDeclaringClass();
    }

    public String toString() {
        return this.f64227a.toString();
    }
}
