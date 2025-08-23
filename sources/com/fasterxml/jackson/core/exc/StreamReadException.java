package com.fasterxml.jackson.core.exc;

import bj3.AbstractC6657h;
import com.fasterxml.jackson.core.JsonProcessingException;

/* loaded from: classes9.dex */
public abstract class StreamReadException extends JsonProcessingException {
    static final long serialVersionUID = 2;

    /* renamed from: e */
    public transient AbstractC6657h f61040e;

    public StreamReadException(AbstractC6657h abstractC6657h, String str) {
        super(str, abstractC6657h == null ? null : abstractC6657h.mo4137x());
        this.f61040e = abstractC6657h;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    /* renamed from: e */
    public AbstractC6657h mo49463c() {
        return this.f61040e;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }

    public StreamReadException(AbstractC6657h abstractC6657h, String str, Throwable th4) {
        super(str, abstractC6657h == null ? null : abstractC6657h.mo4137x(), th4);
        this.f61040e = abstractC6657h;
    }
}
