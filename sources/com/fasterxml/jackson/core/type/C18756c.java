package com.fasterxml.jackson.core.type;

import bj3.EnumC6659j;

/* compiled from: WritableTypeId.java */
/* renamed from: com.fasterxml.jackson.core.type.c */
/* loaded from: classes9.dex */
public class C18756c {

    /* renamed from: a */
    public Object f61043a;

    /* renamed from: b */
    public Class<?> f61044b;

    /* renamed from: c */
    public Object f61045c;

    /* renamed from: d */
    public String f61046d;

    /* renamed from: e */
    public a f61047e;

    /* renamed from: f */
    public EnumC6659j f61048f;

    /* renamed from: g */
    public boolean f61049g;

    /* compiled from: WritableTypeId.java */
    /* renamed from: com.fasterxml.jackson.core.type.c$a */
    public enum a {
        WRAPPER_ARRAY,
        WRAPPER_OBJECT,
        METADATA_PROPERTY,
        PAYLOAD_PROPERTY,
        PARENT_PROPERTY;

        /* renamed from: a */
        public boolean m49471a() {
            return this == METADATA_PROPERTY || this == PAYLOAD_PROPERTY;
        }
    }

    public C18756c(Object obj, EnumC6659j enumC6659j) {
        this(obj, enumC6659j, null);
    }

    public C18756c(Object obj, EnumC6659j enumC6659j, Object obj2) {
        this.f61043a = obj;
        this.f61045c = obj2;
        this.f61048f = enumC6659j;
    }
}
