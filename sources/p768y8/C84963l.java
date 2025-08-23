package p768y8;

import androidx.work.impl.WorkDatabase;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdGenerator.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ly8/l;", "", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "<init>", "(Landroidx/work/impl/WorkDatabase;)V", "", "minInclusive", "maxInclusive", "e", "(II)I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y8.l */
/* loaded from: classes12.dex */
public final class C84963l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WorkDatabase workDatabase;

    public C84963l(@NotNull WorkDatabase workDatabase) {
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        this.workDatabase = workDatabase;
    }

    /* renamed from: d */
    public static final Integer m267219d(C84963l this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return Integer.valueOf(C84964m.m267226d(this$0.workDatabase, "next_alarm_manager_id"));
    }

    /* renamed from: f */
    public static final Integer m267220f(C84963l this$0, int i14, int i15) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int iM267226d = C84964m.m267226d(this$0.workDatabase, "next_job_scheduler_id");
        if (i14 > iM267226d || iM267226d > i15) {
            C84964m.m267227e(this$0.workDatabase, "next_job_scheduler_id", i14 + 1);
        } else {
            i14 = iM267226d;
        }
        return Integer.valueOf(i14);
    }

    /* renamed from: c */
    public final int m267221c() {
        Object objRunInTransaction = this.workDatabase.runInTransaction((Callable<Object>) new Callable() { // from class: y8.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C84963l.m267219d(this.f349905d);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objRunInTransaction, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        return ((Number) objRunInTransaction).intValue();
    }

    /* renamed from: e */
    public final int m267222e(final int minInclusive, final int maxInclusive) {
        Object objRunInTransaction = this.workDatabase.runInTransaction((Callable<Object>) new Callable() { // from class: y8.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C84963l.m267220f(this.f349906d, minInclusive, maxInclusive);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objRunInTransaction, "workDatabase.runInTransa…            id\n        })");
        return ((Number) objRunInTransaction).intValue();
    }
}
