package com.fasterxml.jackson.core;

import bj3.AbstractC6657h;
import com.fasterxml.jackson.core.exc.StreamReadException;
import hj3.C32269m;

/* loaded from: classes9.dex */
public class JsonParseException extends StreamReadException {
    private static final long serialVersionUID = 2;

    public JsonParseException(AbstractC6657h abstractC6657h, String str) {
        super(abstractC6657h, str);
    }

    @Override // com.fasterxml.jackson.core.exc.StreamReadException, com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC6657h mo49463c() {
        return super.mo49463c();
    }

    @Override // com.fasterxml.jackson.core.exc.StreamReadException, com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }

    public JsonParseException(AbstractC6657h abstractC6657h, String str, Throwable th4) {
        super(abstractC6657h, str, th4);
    }

    /* renamed from: f */
    public JsonParseException m49466f(C32269m c32269m) {
        return this;
    }
}
