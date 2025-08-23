package p567r8;

import androidx.work.AbstractC4905h0;
import androidx.work.AbstractC4907i0;
import androidx.work.C4894c;
import androidx.work.C4903g0;
import androidx.work.EnumC4943k;
import androidx.work.InterfaceC4961z;
import androidx.work.impl.WorkDatabase;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p731x8.C81815u;
import p731x8.InterfaceC81816v;
import p731x8.InterfaceC81820z;
import p768y8.C84954e;
import p768y8.RunnableC84952d;

/* compiled from: WorkerUpdater.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0016\u001a\u00020\u0015*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lr8/u;", "processor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/c;", "configuration", "", "Lr8/w;", "schedulers", "Lx8/u;", "newWorkSpec", "", "", C20314k.a.f69535g, "Landroidx/work/h0$a;", PhoneLaunchActivity.TAG, "(Lr8/u;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Ljava/util/List;Lx8/u;Ljava/util/Set;)Landroidx/work/h0$a;", "Lr8/p0;", "name", "Landroidx/work/i0;", "workRequest", "Landroidx/work/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lr8/p0;Ljava/lang/String;Landroidx/work/i0;)Landroidx/work/z;", "Lr8/q;", GrowthMobileProviderImpl.MESSAGE, "", "e", "(Lr8/q;Ljava/lang/String;)V", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: r8.t0 */
/* loaded from: classes12.dex */
public final class C63856t0 {

    /* compiled from: WorkerUpdater.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: r8.t0$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4907i0 f254619d;

        /* renamed from: e */
        public final /* synthetic */ C63848p0 f254620e;

        /* renamed from: f */
        public final /* synthetic */ String f254621f;

        /* renamed from: g */
        public final /* synthetic */ C63849q f254622g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4907i0 abstractC4907i0, C63848p0 c63848p0, String str, C63849q c63849q) {
            super(0);
            this.f254619d = abstractC4907i0;
            this.f254620e = c63848p0;
            this.f254621f = str;
            this.f254622g = c63849q;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            new RunnableC84952d(new C63822c0(this.f254620e, this.f254621f, EnumC4943k.KEEP, C41062e.m123518e(this.f254619d)), this.f254622g).run();
        }
    }

    /* compiled from: WorkerUpdater.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx8/u;", "spec", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx8/u;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: r8.t0$b */
    public static final class b extends Lambda implements Function1<C81815u, String> {

        /* renamed from: d */
        public static final b f254623d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull C81815u spec) {
            Intrinsics.checkNotNullParameter(spec, "spec");
            return spec.m259149m() ? "Periodic" : "OneTime";
        }
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC4961z m198621c(@NotNull final C63848p0 c63848p0, @NotNull final String name, @NotNull final AbstractC4907i0 workRequest) {
        Intrinsics.checkNotNullParameter(c63848p0, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(workRequest, "workRequest");
        final C63849q c63849q = new C63849q();
        final a aVar = new a(workRequest, c63848p0, name, c63849q);
        c63848p0.m198615z().mo955d().execute(new Runnable() { // from class: r8.r0
            @Override // java.lang.Runnable
            public final void run() {
                C63856t0.m198622d(c63848p0, name, c63849q, aVar, workRequest);
            }
        });
        return c63849q;
    }

    /* renamed from: d */
    public static final void m198622d(C63848p0 this_enqueueUniquelyNamedPeriodic, String name, C63849q operation, Function0 enqueueNew, AbstractC4907i0 workRequest) {
        Intrinsics.checkNotNullParameter(this_enqueueUniquelyNamedPeriodic, "$this_enqueueUniquelyNamedPeriodic");
        Intrinsics.checkNotNullParameter(name, "$name");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        Intrinsics.checkNotNullParameter(enqueueNew, "$enqueueNew");
        Intrinsics.checkNotNullParameter(workRequest, "$workRequest");
        InterfaceC81816v interfaceC81816vMo23441f = this_enqueueUniquelyNamedPeriodic.m198614y().mo23441f();
        List<C81815u.IdAndState> listMo259187x = interfaceC81816vMo23441f.mo259187x(name);
        if (listMo259187x.size() > 1) {
            m198623e(operation, "Can't apply UPDATE policy to the chains of work.");
            return;
        }
        C81815u.IdAndState idAndState = (C81815u.IdAndState) CollectionsKt.firstOrNull(listMo259187x);
        if (idAndState == null) {
            enqueueNew.invoke();
            return;
        }
        C81815u c81815uMo259184u = interfaceC81816vMo23441f.mo259184u(idAndState.id);
        if (c81815uMo259184u == null) {
            operation.m198618a(new InterfaceC4961z.b.a(new IllegalStateException("WorkSpec with " + idAndState.id + ", that matches a name \"" + name + "\", wasn't found")));
            return;
        }
        if (!c81815uMo259184u.m259149m()) {
            m198623e(operation, "Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
            return;
        }
        if (idAndState.state == C4903g0.c.CANCELLED) {
            interfaceC81816vMo23441f.delete(idAndState.id);
            enqueueNew.invoke();
            return;
        }
        C81815u c81815uM259139e = C81815u.m259139e(workRequest.getWorkSpec(), idAndState.id, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, 8388606, null);
        try {
            C63857u processor = this_enqueueUniquelyNamedPeriodic.m198611v();
            Intrinsics.checkNotNullExpressionValue(processor, "processor");
            WorkDatabase workDatabase = this_enqueueUniquelyNamedPeriodic.m198614y();
            Intrinsics.checkNotNullExpressionValue(workDatabase, "workDatabase");
            C4894c configuration = this_enqueueUniquelyNamedPeriodic.m198609r();
            Intrinsics.checkNotNullExpressionValue(configuration, "configuration");
            List<InterfaceC63861w> schedulers = this_enqueueUniquelyNamedPeriodic.m198612w();
            Intrinsics.checkNotNullExpressionValue(schedulers, "schedulers");
            m198624f(processor, workDatabase, configuration, schedulers, c81815uM259139e, workRequest.m23423c());
            operation.m198618a(InterfaceC4961z.f27067a);
        } catch (Throwable th4) {
            operation.m198618a(new InterfaceC4961z.b.a(th4));
        }
    }

    /* renamed from: e */
    public static final void m198623e(C63849q c63849q, String str) {
        c63849q.m198618a(new InterfaceC4961z.b.a(new UnsupportedOperationException(str)));
    }

    /* renamed from: f */
    public static final AbstractC4905h0.a m198624f(C63857u c63857u, final WorkDatabase workDatabase, C4894c c4894c, final List<? extends InterfaceC63861w> list, final C81815u c81815u, final Set<String> set) {
        final String str = c81815u.id;
        final C81815u c81815uMo259184u = workDatabase.mo23441f().mo259184u(str);
        if (c81815uMo259184u == null) {
            throw new IllegalArgumentException("Worker with " + str + " doesn't exist");
        }
        if (c81815uMo259184u.state.m23404b()) {
            return AbstractC4905h0.a.NOT_APPLIED;
        }
        if (c81815uMo259184u.m259149m() ^ c81815u.m259149m()) {
            b bVar = b.f254623d;
            throw new UnsupportedOperationException("Can't update " + bVar.invoke(c81815uMo259184u) + " Worker to " + bVar.invoke(c81815u) + " Worker. Update operation must preserve worker's type.");
        }
        final boolean zM198637k = c63857u.m198637k(str);
        if (!zM198637k) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC63861w) it.next()).mo198670d(str);
            }
        }
        workDatabase.runInTransaction(new Runnable() { // from class: r8.s0
            @Override // java.lang.Runnable
            public final void run() {
                C63856t0.m198625g(workDatabase, c81815uMo259184u, c81815u, list, str, set, zM198637k);
            }
        });
        if (!zM198637k) {
            C63864z.m198676f(c4894c, workDatabase, list);
        }
        return zM198637k ? AbstractC4905h0.a.APPLIED_FOR_NEXT_RUN : AbstractC4905h0.a.APPLIED_IMMEDIATELY;
    }

    /* renamed from: g */
    public static final void m198625g(WorkDatabase workDatabase, C81815u oldWorkSpec, C81815u newWorkSpec, List schedulers, String workSpecId, Set tags, boolean z14) {
        Intrinsics.checkNotNullParameter(workDatabase, "$workDatabase");
        Intrinsics.checkNotNullParameter(oldWorkSpec, "$oldWorkSpec");
        Intrinsics.checkNotNullParameter(newWorkSpec, "$newWorkSpec");
        Intrinsics.checkNotNullParameter(schedulers, "$schedulers");
        Intrinsics.checkNotNullParameter(workSpecId, "$workSpecId");
        Intrinsics.checkNotNullParameter(tags, "$tags");
        InterfaceC81816v interfaceC81816vMo23441f = workDatabase.mo23441f();
        InterfaceC81820z interfaceC81820zMo23442g = workDatabase.mo23442g();
        C81815u c81815uM259139e = C81815u.m259139e(newWorkSpec, null, oldWorkSpec.state, null, null, null, null, 0L, 0L, 0L, null, oldWorkSpec.runAttemptCount, null, 0L, oldWorkSpec.lastEnqueueTime, 0L, 0L, false, null, oldWorkSpec.getPeriodCount(), oldWorkSpec.getGeneration() + 1, oldWorkSpec.getNextScheduleTimeOverride(), oldWorkSpec.getNextScheduleTimeOverrideGeneration(), 0, 4447229, null);
        if (newWorkSpec.getNextScheduleTimeOverrideGeneration() == 1) {
            c81815uM259139e.m259151o(newWorkSpec.getNextScheduleTimeOverride());
            c81815uM259139e.m259152p(c81815uM259139e.getNextScheduleTimeOverrideGeneration() + 1);
        }
        interfaceC81816vMo23441f.mo259162B(C84954e.m267210b(schedulers, c81815uM259139e));
        interfaceC81820zMo23442g.mo259080b(workSpecId);
        interfaceC81820zMo23442g.mo259081c(workSpecId, tags);
        if (z14) {
            return;
        }
        interfaceC81816vMo23441f.mo259186w(workSpecId, -1L);
        workDatabase.mo23440e().delete(workSpecId);
    }
}
