package com.fasterxml.jackson.core.exc;

import bj3.AbstractC6655f;
import com.fasterxml.jackson.core.JsonProcessingException;

/* loaded from: classes9.dex */
public abstract class StreamWriteException extends JsonProcessingException {
    private static final long serialVersionUID = 2;

    /* renamed from: e */
    public transient AbstractC6655f f61041e;

    public StreamWriteException(String str, AbstractC6655f abstractC6655f) {
        super(str, null);
        this.f61041e = abstractC6655f;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    /* renamed from: e */
    public AbstractC6655f mo49463c() {
        return this.f61041e;
    }
}
