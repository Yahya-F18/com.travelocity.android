package androidx.work;

import androidx.work.AbstractC4907i0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p768y8.C84950c;

/* compiled from: PeriodicWorkRequest.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0002\u0007\bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, m122960d2 = {"Landroidx/work/b0;", "Landroidx/work/i0;", "Landroidx/work/b0$a;", "builder", "<init>", "(Landroidx/work/b0$a;)V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.b0 */
/* loaded from: classes12.dex */
public final class C4893b0 extends AbstractC4907i0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4893b0(@NotNull a builder) {
        super(builder.getId(), builder.getWorkSpec(), builder.m23429f());
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    /* compiled from: PeriodicWorkRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00008PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Landroidx/work/b0$a;", "Landroidx/work/i0$a;", "Landroidx/work/b0;", "Ljava/lang/Class;", "Landroidx/work/u;", "workerClass", "Ljava/time/Duration;", "repeatInterval", "<init>", "(Ljava/lang/Class;Ljava/time/Duration;)V", "n", "()Landroidx/work/b0;", "o", "()Landroidx/work/b0$a;", "thisObject", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.work.b0$a */
    public static final class a extends AbstractC4907i0.a<a, C4893b0> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Class<? extends AbstractC4956u> workerClass, @NotNull Duration repeatInterval) {
            super(workerClass);
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            Intrinsics.checkNotNullParameter(repeatInterval, "repeatInterval");
            getWorkSpec().m259153q(C84950c.m267200a(repeatInterval));
        }

        @Override // androidx.work.AbstractC4907i0.a
        @NotNull
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public C4893b0 mo23328c() {
            if (getBackoffCriteriaSet() && getWorkSpec().constraints.getRequiresDeviceIdle()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (getWorkSpec().expedited) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new C4893b0(this);
        }

        @Override // androidx.work.AbstractC4907i0.a
        @NotNull
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public a mo23329g() {
            return this;
        }
    }
}
