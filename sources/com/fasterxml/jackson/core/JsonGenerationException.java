package com.fasterxml.jackson.core;

import bj3.AbstractC6655f;
import com.fasterxml.jackson.core.exc.StreamWriteException;

/* loaded from: classes9.dex */
public class JsonGenerationException extends StreamWriteException {
    private static final long serialVersionUID = 123;

    public JsonGenerationException(String str, AbstractC6655f abstractC6655f) {
        super(str, abstractC6655f);
        this.f61041e = abstractC6655f;
    }

    @Override // com.fasterxml.jackson.core.exc.StreamWriteException, com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC6655f mo49463c() {
        return this.f61041e;
    }
}
