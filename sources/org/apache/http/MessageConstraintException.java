package org.apache.http;

import java.nio.charset.CharacterCodingException;

/* loaded from: classes11.dex */
public class MessageConstraintException extends CharacterCodingException {
    private static final long serialVersionUID = 6077207720446368695L;

    /* renamed from: d */
    public final String f231917d;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f231917d;
    }
}
