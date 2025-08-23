package kotlin.reflect.jvm.internal.impl.types;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Variance.kt */
/* loaded from: classes11.dex */
public final class Variance {

    /* renamed from: h */
    public static final Variance f163859h = new Variance("INVARIANT", 0, "", true, true, 0);

    /* renamed from: i */
    public static final Variance f163860i = new Variance("IN_VARIANCE", 1, "in", true, false, -1);

    /* renamed from: j */
    public static final Variance f163861j = new Variance("OUT_VARIANCE", 2, "out", false, true, 1);

    /* renamed from: k */
    public static final /* synthetic */ Variance[] f163862k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f163863l;

    /* renamed from: d */
    @NotNull
    public final String f163864d;

    /* renamed from: e */
    public final boolean f163865e;

    /* renamed from: f */
    public final boolean f163866f;

    /* renamed from: g */
    public final int f163867g;

    static {
        Variance[] varianceArrM129728a = m129728a();
        f163862k = varianceArrM129728a;
        f163863l = EnumEntriesKt.m123683a(varianceArrM129728a);
    }

    public Variance(String str, int i14, String str2, boolean z14, boolean z15, int i15) {
        this.f163864d = str2;
        this.f163865e = z14;
        this.f163866f = z15;
        this.f163867g = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ Variance[] m129728a() {
        return new Variance[]{f163859h, f163860i, f163861j};
    }

    public static Variance valueOf(String str) {
        return (Variance) Enum.valueOf(Variance.class, str);
    }

    public static Variance[] values() {
        return (Variance[]) f163862k.clone();
    }

    /* renamed from: b */
    public final boolean m129729b() {
        return this.f163866f;
    }

    @NotNull
    /* renamed from: i */
    public final String m129730i() {
        return this.f163864d;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.f163864d;
    }
}
