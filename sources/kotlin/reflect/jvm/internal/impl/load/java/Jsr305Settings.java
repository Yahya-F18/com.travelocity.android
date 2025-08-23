package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import wu3.C80956g;

/* compiled from: Jsr305Settings.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class Jsr305Settings {

    /* renamed from: a */
    @NotNull
    public final ReportLevel f161560a;

    /* renamed from: b */
    public final ReportLevel f161561b;

    /* renamed from: c */
    @NotNull
    public final Map<FqName, ReportLevel> f161562c;

    /* renamed from: d */
    @NotNull
    public final Lazy f161563d;

    /* renamed from: e */
    public final boolean f161564e;

    /* JADX WARN: Multi-variable type inference failed */
    public Jsr305Settings(@NotNull ReportLevel globalLevel, ReportLevel reportLevel, @NotNull Map<FqName, ? extends ReportLevel> userDefinedLevelForSpecificAnnotation) {
        Intrinsics.checkNotNullParameter(globalLevel, "globalLevel");
        Intrinsics.checkNotNullParameter(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f161560a = globalLevel;
        this.f161561b = reportLevel;
        this.f161562c = userDefinedLevelForSpecificAnnotation;
        this.f161563d = LazyKt__LazyJVMKt.m122956b(new C80956g(this));
        ReportLevel reportLevel2 = ReportLevel.f161625f;
        this.f161564e = globalLevel == reportLevel2 && reportLevel == reportLevel2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    /* renamed from: b */
    public static final String[] m125588b(Jsr305Settings jsr305Settings) {
        List listM123516c = C41062e.m123516c();
        listM123516c.add(jsr305Settings.f161560a.m125626b());
        ReportLevel reportLevel = jsr305Settings.f161561b;
        if (reportLevel != null) {
            listM123516c.add("under-migration:" + reportLevel.m125626b());
        }
        for (Map.Entry<FqName, ReportLevel> entry : jsr305Settings.f161562c.entrySet()) {
            listM123516c.add('@' + entry.getKey() + ':' + entry.getValue().m125626b());
        }
        return (String[]) C41062e.m123514a(listM123516c).toArray(new String[0]);
    }

    @NotNull
    /* renamed from: c */
    public final ReportLevel m125589c() {
        return this.f161560a;
    }

    /* renamed from: d */
    public final ReportLevel m125590d() {
        return this.f161561b;
    }

    @NotNull
    /* renamed from: e */
    public final Map<FqName, ReportLevel> m125591e() {
        return this.f161562c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jsr305Settings)) {
            return false;
        }
        Jsr305Settings jsr305Settings = (Jsr305Settings) obj;
        return this.f161560a == jsr305Settings.f161560a && this.f161561b == jsr305Settings.f161561b && Intrinsics.m123810e(this.f161562c, jsr305Settings.f161562c);
    }

    /* renamed from: f */
    public final boolean m125592f() {
        return this.f161564e;
    }

    public int hashCode() {
        int iHashCode = this.f161560a.hashCode() * 31;
        ReportLevel reportLevel = this.f161561b;
        return ((iHashCode + (reportLevel == null ? 0 : reportLevel.hashCode())) * 31) + this.f161562c.hashCode();
    }

    @NotNull
    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f161560a + ", migrationLevel=" + this.f161561b + ", userDefinedLevelForSpecificAnnotation=" + this.f161562c + ')';
    }

    public /* synthetic */ Jsr305Settings(ReportLevel reportLevel, ReportLevel reportLevel2, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i14 & 2) != 0 ? null : reportLevel2, (i14 & 4) != 0 ? C41077t.m123590j() : map);
    }
}
