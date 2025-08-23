package kotlin.reflect.jvm.internal.impl.incremental.components;

import com.expedia.packages.data.PackagesConstants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LookupTracker.kt */
/* loaded from: classes11.dex */
public final class ScopeKind {

    /* renamed from: d */
    public static final ScopeKind f161492d = new ScopeKind(PackagesConstants.UDP_LOB, 0);

    /* renamed from: e */
    public static final ScopeKind f161493e = new ScopeKind("CLASSIFIER", 1);

    /* renamed from: f */
    public static final /* synthetic */ ScopeKind[] f161494f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f161495g;

    static {
        ScopeKind[] scopeKindArrM125471a = m125471a();
        f161494f = scopeKindArrM125471a;
        f161495g = EnumEntriesKt.m123683a(scopeKindArrM125471a);
    }

    public ScopeKind(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ ScopeKind[] m125471a() {
        return new ScopeKind[]{f161492d, f161493e};
    }

    public static ScopeKind valueOf(String str) {
        return (ScopeKind) Enum.valueOf(ScopeKind.class, str);
    }

    public static ScopeKind[] values() {
        return (ScopeKind[]) f161494f.clone();
    }
}
