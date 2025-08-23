package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReportLevel.kt */
/* loaded from: classes11.dex */
public final class ReportLevel {

    /* renamed from: e */
    @NotNull
    public static final Companion f161624e;

    /* renamed from: f */
    public static final ReportLevel f161625f = new ReportLevel("IGNORE", 0, "ignore");

    /* renamed from: g */
    public static final ReportLevel f161626g = new ReportLevel("WARN", 1, "warn");

    /* renamed from: h */
    public static final ReportLevel f161627h = new ReportLevel("STRICT", 2, "strict");

    /* renamed from: i */
    public static final /* synthetic */ ReportLevel[] f161628i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f161629j;

    /* renamed from: d */
    @NotNull
    public final String f161630d;

    /* compiled from: ReportLevel.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        ReportLevel[] reportLevelArrM125625a = m125625a();
        f161628i = reportLevelArrM125625a;
        f161629j = EnumEntriesKt.m123683a(reportLevelArrM125625a);
        f161624e = new Companion(null);
    }

    public ReportLevel(String str, int i14, String str2) {
        this.f161630d = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ReportLevel[] m125625a() {
        return new ReportLevel[]{f161625f, f161626g, f161627h};
    }

    public static ReportLevel valueOf(String str) {
        return (ReportLevel) Enum.valueOf(ReportLevel.class, str);
    }

    public static ReportLevel[] values() {
        return (ReportLevel[]) f161628i.clone();
    }

    @NotNull
    /* renamed from: b */
    public final String m125626b() {
        return this.f161630d;
    }

    /* renamed from: i */
    public final boolean m125627i() {
        return this == f161625f;
    }

    /* renamed from: l */
    public final boolean m125628l() {
        return this == f161626g;
    }
}
