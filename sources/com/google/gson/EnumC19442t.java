package com.google.gson;

import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;
import op3.C58190g;
import up3.C76131a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ToNumberPolicy.java */
/* renamed from: com.google.gson.t */
/* loaded from: classes10.dex */
public abstract class EnumC19442t implements InterfaceC19443u {

    /* renamed from: d */
    public static final EnumC19442t f64302d;

    /* renamed from: e */
    public static final EnumC19442t f64303e;

    /* renamed from: f */
    public static final EnumC19442t f64304f;

    /* renamed from: g */
    public static final EnumC19442t f64305g;

    /* renamed from: h */
    public static final /* synthetic */ EnumC19442t[] f64306h;

    /* compiled from: ToNumberPolicy.java */
    /* renamed from: com.google.gson.t$a */
    public enum a extends EnumC19442t {
        public a(String str, int i14) {
            super(str, i14, null);
        }

        @Override // com.google.gson.InterfaceC19443u
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double mo53986a(C76131a c76131a) throws IOException {
            return Double.valueOf(c76131a.nextDouble());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f64302d = aVar;
        EnumC19442t enumC19442t = new EnumC19442t("LAZILY_PARSED_NUMBER", 1) { // from class: com.google.gson.t.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC19443u
            /* renamed from: a */
            public Number mo53986a(C76131a c76131a) throws IOException {
                return new C58190g(c76131a.nextString());
            }
        };
        f64303e = enumC19442t;
        EnumC19442t enumC19442t2 = new EnumC19442t("LONG_OR_DOUBLE", 2) { // from class: com.google.gson.t.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC19443u
            /* renamed from: a */
            public Number mo53986a(C76131a c76131a) throws JsonParseException, IOException, NumberFormatException {
                String strNextString = c76131a.nextString();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strNextString));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strNextString);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!c76131a.m238416r()) {
                                throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c76131a.mo189861m());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e14) {
                    throw new JsonParseException("Cannot parse " + strNextString + "; at path " + c76131a.mo189861m(), e14);
                }
            }
        };
        f64304f = enumC19442t2;
        EnumC19442t enumC19442t3 = new EnumC19442t("BIG_DECIMAL", 3) { // from class: com.google.gson.t.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC19443u
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public BigDecimal mo53986a(C76131a c76131a) throws IOException {
                String strNextString = c76131a.nextString();
                try {
                    return new BigDecimal(strNextString);
                } catch (NumberFormatException e14) {
                    throw new JsonParseException("Cannot parse " + strNextString + "; at path " + c76131a.mo189861m(), e14);
                }
            }
        };
        f64305g = enumC19442t3;
        f64306h = new EnumC19442t[]{aVar, enumC19442t, enumC19442t2, enumC19442t3};
    }

    public EnumC19442t(String str, int i14) {
    }

    public static EnumC19442t valueOf(String str) {
        return (EnumC19442t) Enum.valueOf(EnumC19442t.class, str);
    }

    public static EnumC19442t[] values() {
        return (EnumC19442t[]) f64306h.clone();
    }

    public /* synthetic */ EnumC19442t(String str, int i14, a aVar) {
        this(str, i14);
    }
}
