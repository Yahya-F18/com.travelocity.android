package com.quantummetric.instrument.internal;

import io.ably.lib.util.AgentHeaderCreator;

/* renamed from: com.quantummetric.instrument.internal.dy */
/* loaded from: classes11.dex */
public final class C20013dy {

    /* renamed from: a */
    public String f67753a;

    /* renamed from: b */
    private final String f67754b;

    /* renamed from: c */
    private String f67755c;

    public C20013dy(String str, String str2, String str3) {
        this.f67754b = str;
        this.f67753a = str2;
        this.f67755c = str3;
    }

    /* renamed from: b */
    private String m57164b() {
        if (!C20020ed.m57232b(this.f67753a)) {
            return this.f67753a;
        }
        return "https://rl.quantummetric.com/" + this.f67754b + AgentHeaderCreator.AGENT_DIVIDER;
    }

    /* renamed from: a */
    public final String m57165a() {
        String strM57164b = m57164b();
        if (!C20020ed.m57220a(this.f67753a, this.f67755c)) {
            strM57164b = this.f67755c;
        }
        return strM57164b + "hash-check";
    }

    /* renamed from: a */
    public final String m57166a(Long l14) {
        return (l14 == null || l14.longValue() == 0) ? "" : m57164b() + l14;
    }
}
