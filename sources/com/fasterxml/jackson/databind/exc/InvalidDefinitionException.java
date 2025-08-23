package com.fasterxml.jackson.databind.exc;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import pj3.AbstractC60362t;

/* loaded from: classes10.dex */
public class InvalidDefinitionException extends JsonMappingException {

    /* renamed from: g */
    public final AbstractC34821j f61064g;

    /* renamed from: h */
    public transient AbstractC34814c f61065h;

    /* renamed from: i */
    public transient AbstractC60362t f61066i;

    public InvalidDefinitionException(AbstractC6657h abstractC6657h, String str, AbstractC34821j abstractC34821j) {
        super(abstractC6657h, str);
        this.f61064g = abstractC34821j;
        this.f61065h = null;
        this.f61066i = null;
    }

    /* renamed from: u */
    public static InvalidDefinitionException m49492u(AbstractC6655f abstractC6655f, String str, AbstractC34814c abstractC34814c, AbstractC60362t abstractC60362t) {
        return new InvalidDefinitionException(abstractC6655f, str, abstractC34814c, abstractC60362t);
    }

    /* renamed from: v */
    public static InvalidDefinitionException m49493v(AbstractC6655f abstractC6655f, String str, AbstractC34821j abstractC34821j) {
        return new InvalidDefinitionException(abstractC6655f, str, abstractC34821j);
    }

    /* renamed from: w */
    public static InvalidDefinitionException m49494w(AbstractC6657h abstractC6657h, String str, AbstractC34814c abstractC34814c, AbstractC60362t abstractC60362t) {
        return new InvalidDefinitionException(abstractC6657h, str, abstractC34814c, abstractC60362t);
    }

    /* renamed from: x */
    public static InvalidDefinitionException m49495x(AbstractC6657h abstractC6657h, String str, AbstractC34821j abstractC34821j) {
        return new InvalidDefinitionException(abstractC6657h, str, abstractC34821j);
    }

    public InvalidDefinitionException(AbstractC6655f abstractC6655f, String str, AbstractC34821j abstractC34821j) {
        super(abstractC6655f, str);
        this.f61064g = abstractC34821j;
        this.f61065h = null;
        this.f61066i = null;
    }

    public InvalidDefinitionException(AbstractC6657h abstractC6657h, String str, AbstractC34814c abstractC34814c, AbstractC60362t abstractC60362t) {
        super(abstractC6657h, str);
        this.f61064g = abstractC34814c == null ? null : abstractC34814c.m103892z();
        this.f61065h = abstractC34814c;
        this.f61066i = abstractC60362t;
    }

    public InvalidDefinitionException(AbstractC6655f abstractC6655f, String str, AbstractC34814c abstractC34814c, AbstractC60362t abstractC60362t) {
        super(abstractC6655f, str);
        this.f61064g = abstractC34814c == null ? null : abstractC34814c.m103892z();
        this.f61065h = abstractC34814c;
        this.f61066i = abstractC60362t;
    }
}
