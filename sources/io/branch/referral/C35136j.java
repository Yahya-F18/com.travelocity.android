package io.branch.referral;

import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* compiled from: BranchPartnerParameters.java */
/* renamed from: io.branch.referral.j */
/* loaded from: classes11.dex */
public class C35136j {

    /* renamed from: b */
    public static final Pattern f133814b = Pattern.compile("\\p{XDigit}+");

    /* renamed from: a */
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, String>> f133815a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public ConcurrentHashMap<String, ConcurrentHashMap<String, String>> m105115a() {
        return this.f133815a;
    }

    /* renamed from: b */
    public void m105116b() {
        this.f133815a.clear();
    }
}
