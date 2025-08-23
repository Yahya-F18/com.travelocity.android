package com.fasterxml.jackson.databind;

import bj3.C6656g;
import com.fasterxml.jackson.core.JsonProcessingException;

/* loaded from: classes10.dex */
public abstract class DatabindException extends JsonProcessingException {
    private static final long serialVersionUID = 3;

    public DatabindException(String str, C6656g c6656g, Throwable th4) {
        super(str, c6656g, th4);
    }

    /* renamed from: e */
    public abstract void mo49472e(Object obj, String str);

    public DatabindException(String str) {
        super(str);
    }

    public DatabindException(String str, C6656g c6656g) {
        this(str, c6656g, null);
    }

    public DatabindException(String str, Throwable th4) {
        this(str, null, th4);
    }
}
