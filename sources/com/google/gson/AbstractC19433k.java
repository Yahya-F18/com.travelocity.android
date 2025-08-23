package com.google.gson;

import java.io.IOException;
import java.io.StringWriter;
import op3.C58196m;
import up3.C76133c;

/* compiled from: JsonElement.java */
/* renamed from: com.google.gson.k */
/* loaded from: classes10.dex */
public abstract class AbstractC19433k {
    @Deprecated
    public AbstractC19433k() {
    }

    /* renamed from: b */
    public boolean mo53945b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: i */
    public int mo53946i() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: j */
    public C19430h m53955j() {
        if (m53958p()) {
            return (C19430h) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: k */
    public C19435m m53956k() {
        if (m53960s()) {
            return (C19435m) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: l */
    public C19437o m53957l() {
        if (m53961t()) {
            return (C19437o) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* renamed from: m */
    public long mo53947m() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: n */
    public Number mo53948n() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: o */
    public String mo53949o() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: p */
    public boolean m53958p() {
        return this instanceof C19430h;
    }

    /* renamed from: q */
    public boolean m53959q() {
        return this instanceof C19434l;
    }

    /* renamed from: s */
    public boolean m53960s() {
        return this instanceof C19435m;
    }

    /* renamed from: t */
    public boolean m53961t() {
        return this instanceof C19437o;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C76133c c76133c = new C76133c(stringWriter);
            c76133c.m238426Q(true);
            C58196m.m182077b(this, c76133c);
            return stringWriter.toString();
        } catch (IOException e14) {
            throw new AssertionError(e14);
        }
    }
}
