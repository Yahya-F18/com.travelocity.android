package com.fasterxml.jackson.core.p153io;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.JsonParseException;

/* loaded from: classes9.dex */
public class JsonEOFException extends JsonParseException {
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final EnumC6659j f61042f;

    public JsonEOFException(AbstractC6657h abstractC6657h, EnumC6659j enumC6659j, String str) {
        super(abstractC6657h, str);
        this.f61042f = enumC6659j;
    }
}
