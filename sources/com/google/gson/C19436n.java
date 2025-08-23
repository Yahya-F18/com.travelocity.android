package com.google.gson;

import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import op3.C58196m;
import up3.C76131a;
import up3.EnumC76132b;

/* compiled from: JsonParser.java */
/* renamed from: com.google.gson.n */
/* loaded from: classes10.dex */
public final class C19436n {
    @Deprecated
    public C19436n() {
    }

    /* renamed from: b */
    public static AbstractC19433k m53976b(Reader reader) throws JsonSyntaxException, JsonIOException {
        try {
            C76131a c76131a = new C76131a(reader);
            AbstractC19433k abstractC19433kM53977c = m53977c(c76131a);
            if (!abstractC19433kM53977c.m53959q() && c76131a.mo189855I() != EnumC76132b.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return abstractC19433kM53977c;
        } catch (MalformedJsonException e14) {
            throw new JsonSyntaxException(e14);
        } catch (IOException e15) {
            throw new JsonIOException(e15);
        } catch (NumberFormatException e16) {
            throw new JsonSyntaxException(e16);
        }
    }

    /* renamed from: c */
    public static AbstractC19433k m53977c(C76131a c76131a) throws JsonSyntaxException, JsonIOException {
        boolean zM238416r = c76131a.m238416r();
        c76131a.m238406Z(true);
        try {
            try {
                return C58196m.m182076a(c76131a);
            } catch (OutOfMemoryError e14) {
                throw new JsonParseException("Failed parsing JSON source: " + c76131a + " to Json", e14);
            } catch (StackOverflowError e15) {
                throw new JsonParseException("Failed parsing JSON source: " + c76131a + " to Json", e15);
            }
        } finally {
            c76131a.m238406Z(zM238416r);
        }
    }

    /* renamed from: d */
    public static AbstractC19433k m53978d(String str) throws JsonSyntaxException {
        return m53976b(new StringReader(str));
    }

    @Deprecated
    /* renamed from: a */
    public AbstractC19433k m53979a(String str) throws JsonSyntaxException {
        return m53978d(str);
    }
}
