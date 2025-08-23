package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FieldNamingPolicy.java */
/* renamed from: com.google.gson.c */
/* loaded from: classes10.dex */
public abstract class EnumC19425c implements InterfaceC19426d {

    /* renamed from: d */
    public static final EnumC19425c f64228d;

    /* renamed from: e */
    public static final EnumC19425c f64229e;

    /* renamed from: f */
    public static final EnumC19425c f64230f;

    /* renamed from: g */
    public static final EnumC19425c f64231g;

    /* renamed from: h */
    public static final EnumC19425c f64232h;

    /* renamed from: i */
    public static final EnumC19425c f64233i;

    /* renamed from: j */
    public static final EnumC19425c f64234j;

    /* renamed from: k */
    public static final /* synthetic */ EnumC19425c[] f64235k;

    /* compiled from: FieldNamingPolicy.java */
    /* renamed from: com.google.gson.c$a */
    public enum a extends EnumC19425c {
        public a(String str, int i14) {
            super(str, i14, null);
        }

        @Override // com.google.gson.InterfaceC19426d
        /* renamed from: a */
        public String mo53888a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f64228d = aVar;
        EnumC19425c enumC19425c = new EnumC19425c("UPPER_CAMEL_CASE", 1) { // from class: com.google.gson.c.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC19426d
            /* renamed from: a */
            public String mo53888a(Field field) {
                return EnumC19425c.m53887i(field.getName());
            }
        };
        f64229e = enumC19425c;
        EnumC19425c enumC19425c2 = new EnumC19425c("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.google.gson.c.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC19426d
            /* renamed from: a */
            public String mo53888a(Field field) {
                return EnumC19425c.m53887i(EnumC19425c.m53886b(field.getName(), ' '));
            }
        };
        f64230f = enumC19425c2;
        EnumC19425c enumC19425c3 = new EnumC19425c("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: com.google.gson.c.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC19426d
            /* renamed from: a */
            public String mo53888a(Field field) {
                return EnumC19425c.m53886b(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        f64231g = enumC19425c3;
        EnumC19425c enumC19425c4 = new EnumC19425c("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: com.google.gson.c.e
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC19426d
            /* renamed from: a */
            public String mo53888a(Field field) {
                return EnumC19425c.m53886b(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        f64232h = enumC19425c4;
        EnumC19425c enumC19425c5 = new EnumC19425c("LOWER_CASE_WITH_DASHES", 5) { // from class: com.google.gson.c.f
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC19426d
            /* renamed from: a */
            public String mo53888a(Field field) {
                return EnumC19425c.m53886b(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        f64233i = enumC19425c5;
        EnumC19425c enumC19425c6 = new EnumC19425c("LOWER_CASE_WITH_DOTS", 6) { // from class: com.google.gson.c.g
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC19426d
            /* renamed from: a */
            public String mo53888a(Field field) {
                return EnumC19425c.m53886b(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        f64234j = enumC19425c6;
        f64235k = new EnumC19425c[]{aVar, enumC19425c, enumC19425c2, enumC19425c3, enumC19425c4, enumC19425c5, enumC19425c6};
    }

    public EnumC19425c(String str, int i14) {
    }

    /* renamed from: b */
    public static String m53886b(String str, char c14) {
        StringBuilder sb4 = new StringBuilder();
        int length = str.length();
        for (int i14 = 0; i14 < length; i14++) {
            char cCharAt = str.charAt(i14);
            if (Character.isUpperCase(cCharAt) && sb4.length() != 0) {
                sb4.append(c14);
            }
            sb4.append(cCharAt);
        }
        return sb4.toString();
    }

    /* renamed from: i */
    public static String m53887i(String str) {
        int length = str.length();
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                break;
            }
            char cCharAt = str.charAt(i14);
            if (!Character.isLetter(cCharAt)) {
                i14++;
            } else if (!Character.isUpperCase(cCharAt)) {
                char upperCase = Character.toUpperCase(cCharAt);
                if (i14 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i14) + upperCase + str.substring(i14 + 1);
            }
        }
        return str;
    }

    public static EnumC19425c valueOf(String str) {
        return (EnumC19425c) Enum.valueOf(EnumC19425c.class, str);
    }

    public static EnumC19425c[] values() {
        return (EnumC19425c[]) f64235k.clone();
    }

    public /* synthetic */ EnumC19425c(String str, int i14, a aVar) {
        this(str, i14);
    }
}
