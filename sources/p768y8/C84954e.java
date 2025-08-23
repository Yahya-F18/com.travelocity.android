package p768y8;

import androidx.work.AbstractC4907i0;
import androidx.work.C4894c;
import androidx.work.impl.WorkDatabase;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p567r8.C63822c0;
import p567r8.InterfaceC63861w;
import p731x8.C81815u;

/* compiled from: EnqueueUtils.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000e\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/c;", "configuration", "Lr8/c0;", "continuation", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Lr8/c0;)V", "", "Lr8/w;", "schedulers", "Lx8/u;", "workSpec", "b", "(Ljava/util/List;Lx8/u;)Lx8/u;", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y8.e */
/* loaded from: classes12.dex */
public final class C84954e {
    /* renamed from: a */
    public static final void m267209a(@NotNull WorkDatabase workDatabase, @NotNull C4894c configuration, @NotNull C63822c0 continuation) {
        int i14;
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        List listM123533t = C41063f.m123533t(continuation);
        int i15 = 0;
        while (!listM123533t.isEmpty()) {
            C63822c0 c63822c0 = (C63822c0) C41068k.m123554O(listM123533t);
            List<? extends AbstractC4907i0> listM198579f = c63822c0.m198579f();
            Intrinsics.checkNotNullExpressionValue(listM198579f, "current.work");
            List<? extends AbstractC4907i0> list = listM198579f;
            if ((list instanceof Collection) && list.isEmpty()) {
                i14 = 0;
            } else {
                Iterator<T> it = list.iterator();
                i14 = 0;
                while (it.hasNext()) {
                    if (((AbstractC4907i0) it.next()).getWorkSpec().constraints.m23372e() && (i14 = i14 + 1) < 0) {
                        C41063f.m123536w();
                    }
                }
            }
            i15 += i14;
            List<C63822c0> listM198578e = c63822c0.m198578e();
            if (listM198578e != null) {
                listM123533t.addAll(listM198578e);
            }
        }
        if (i15 == 0) {
            return;
        }
        int iMo259179p = workDatabase.mo23441f().mo259179p();
        int contentUriTriggerWorkersLimit = configuration.getContentUriTriggerWorkersLimit();
        if (iMo259179p + i15 <= contentUriTriggerWorkersLimit) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + contentUriTriggerWorkersLimit + ";\nalready enqueued count: " + iMo259179p + ";\ncurrent enqueue operation count: " + i15 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    @NotNull
    /* renamed from: b */
    public static final C81815u m267210b(@NotNull List<? extends InterfaceC63861w> schedulers, @NotNull C81815u workSpec) {
        Intrinsics.checkNotNullParameter(schedulers, "schedulers");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec;
    }
}
