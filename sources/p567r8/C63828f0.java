package p567r8;

import android.content.Context;
import androidx.work.AbstractC4957v;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkDatabasePathHelper.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lr8/f0;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;)V", "", "Ljava/io/File;", "e", "(Landroid/content/Context;)Ljava/util/Map;", "b", "(Landroid/content/Context;)Ljava/io/File;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r8.f0 */
/* loaded from: classes12.dex */
public final class C63828f0 {

    /* renamed from: a */
    @NotNull
    public static final C63828f0 f254563a = new C63828f0();

    @JvmStatic
    /* renamed from: d */
    public static final void m198586d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C63828f0 c63828f0 = f254563a;
        if (c63828f0.m198588b(context).exists()) {
            AbstractC4957v.m23598e().mo23601a(C63830g0.f254565a, "Migrating WorkDatabase to the no-backup directory");
            for (Map.Entry<File, File> entry : c63828f0.m198590e(context).entrySet()) {
                File key = entry.getKey();
                File value = entry.getValue();
                if (key.exists()) {
                    if (value.exists()) {
                        AbstractC4957v.m23598e().mo23608k(C63830g0.f254565a, "Over-writing contents of " + value);
                    }
                    AbstractC4957v.m23598e().mo23601a(C63830g0.f254565a, key.renameTo(value) ? "Migrated " + key + "to " + value : "Renaming " + key + " to " + value + " failed");
                }
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public final File m198587a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m198589c(context);
    }

    @NotNull
    /* renamed from: b */
    public final File m198588b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        Intrinsics.checkNotNullExpressionValue(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    /* renamed from: c */
    public final File m198589c(Context context) {
        return new File(C63817a.f254545a.m198565a(context), "androidx.work.workdb");
    }

    @NotNull
    /* renamed from: e */
    public final Map<File, File> m198590e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileM198588b = m198588b(context);
        File fileM198587a = m198587a(context);
        String[] strArr = C63830g0.f254566b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(strArr.length), 16));
        for (String str : strArr) {
            Pair pairM122991a = TuplesKt.m122991a(new File(fileM198588b.getPath() + str), new File(fileM198587a.getPath() + str));
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, TuplesKt.m122991a(fileM198588b, fileM198587a));
    }
}
