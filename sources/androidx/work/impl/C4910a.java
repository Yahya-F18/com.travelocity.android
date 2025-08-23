package androidx.work.impl;

import android.content.Context;
import androidx.work.C4886R;
import androidx.work.C4894c;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.constraints.trackers.C4934m;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p011a9.C0346c;
import p011a9.InterfaceC0345b;
import p011a9.InterfaceExecutorC0344a;
import p567r8.C63846o0;
import p567r8.C63848p0;
import p567r8.C63857u;
import p567r8.C63864z;
import p567r8.InterfaceC63861w;
import p599s8.C68046b;

/* compiled from: WorkManagerImplExt.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aá\u0001\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0097\u0001\b\u0002\u0010\u0012\u001a\u0090\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\fj\u0002`\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aE\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017* \u0002\u0010\u0018\"\u008c\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\f2\u008c\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\f¨\u0006\u0019"}, m122960d2 = {"Landroid/content/Context;", "context", "Landroidx/work/c;", "configuration", "La9/b;", "workTaskExecutor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/impl/constraints/trackers/m;", "trackers", "Lr8/u;", "processor", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", "", "Lr8/w;", "Landroidx/work/impl/SchedulersCreator;", "schedulersCreator", "Lr8/p0;", "d", "(Landroid/content/Context;Landroidx/work/c;La9/b;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/m;Lr8/u;Lkotlin/jvm/functions/Function6;)Lr8/p0;", "b", "(Landroid/content/Context;Landroidx/work/c;La9/b;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/m;Lr8/u;)Ljava/util/List;", "SchedulersCreator", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.impl.a */
/* loaded from: classes12.dex */
public final class C4910a {

    /* compiled from: WorkManagerImplExt.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.work.impl.a$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function6<Context, C4894c, InterfaceC0345b, WorkDatabase, C4934m, C63857u, List<? extends InterfaceC63861w>> {

        /* renamed from: d */
        public static final a f26910d = new a();

        public a() {
            super(6, C4910a.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
        }

        @Override // kotlin.jvm.functions.Function6
        @NotNull
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final List<InterfaceC63861w> mo10115p(@NotNull Context p04, @NotNull C4894c p14, @NotNull InterfaceC0345b p24, @NotNull WorkDatabase p34, @NotNull C4934m p44, @NotNull C63857u p54) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            Intrinsics.checkNotNullParameter(p24, "p2");
            Intrinsics.checkNotNullParameter(p34, "p3");
            Intrinsics.checkNotNullParameter(p44, "p4");
            Intrinsics.checkNotNullParameter(p54, "p5");
            return C4910a.m23458b(p04, p14, p24, p34, p44, p54);
        }
    }

    /* renamed from: b */
    public static final List<InterfaceC63861w> m23458b(Context context, C4894c c4894c, InterfaceC0345b interfaceC0345b, WorkDatabase workDatabase, C4934m c4934m, C63857u c63857u) {
        InterfaceC63861w interfaceC63861wM198673c = C63864z.m198673c(context, workDatabase, c4894c);
        Intrinsics.checkNotNullExpressionValue(interfaceC63861wM198673c, "createBestAvailableBackg…kDatabase, configuration)");
        return C41063f.m123530q(interfaceC63861wM198673c, new C68046b(context, c4894c, c4934m, c63857u, new C63846o0(c63857u, interfaceC0345b), interfaceC0345b));
    }

    @JvmOverloads
    @JvmName
    @NotNull
    /* renamed from: c */
    public static final C63848p0 m23459c(@NotNull Context context, @NotNull C4894c configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return m23461e(context, configuration, null, null, null, null, null, 124, null);
    }

    @JvmOverloads
    @JvmName
    @NotNull
    /* renamed from: d */
    public static final C63848p0 m23460d(@NotNull Context context, @NotNull C4894c configuration, @NotNull InterfaceC0345b workTaskExecutor, @NotNull WorkDatabase workDatabase, @NotNull C4934m trackers, @NotNull C63857u processor, @NotNull Function6<? super Context, ? super C4894c, ? super InterfaceC0345b, ? super WorkDatabase, ? super C4934m, ? super C63857u, ? extends List<? extends InterfaceC63861w>> schedulersCreator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(workTaskExecutor, "workTaskExecutor");
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(schedulersCreator, "schedulersCreator");
        return new C63848p0(context.getApplicationContext(), configuration, workTaskExecutor, workDatabase, schedulersCreator.mo10115p(context, configuration, workTaskExecutor, workDatabase, trackers, processor), processor, trackers);
    }

    /* renamed from: e */
    public static /* synthetic */ C63848p0 m23461e(Context context, C4894c c4894c, InterfaceC0345b interfaceC0345b, WorkDatabase workDatabase, C4934m c4934m, C63857u c63857u, Function6 function6, int i14, Object obj) {
        C4934m c4934m2;
        if ((i14 & 4) != 0) {
            interfaceC0345b = new C0346c(c4894c.getTaskExecutor());
        }
        InterfaceC0345b interfaceC0345b2 = interfaceC0345b;
        if ((i14 & 8) != 0) {
            WorkDatabase.Companion companion = WorkDatabase.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            InterfaceExecutorC0344a interfaceExecutorC0344aMo955d = interfaceC0345b2.mo955d();
            Intrinsics.checkNotNullExpressionValue(interfaceExecutorC0344aMo955d, "workTaskExecutor.serialTaskExecutor");
            workDatabase = companion.m23445b(applicationContext, interfaceExecutorC0344aMo955d, c4894c.getClock(), context.getResources().getBoolean(C4886R.bool.workmanager_test_configuration));
        }
        if ((i14 & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "context.applicationContext");
            c4934m2 = new C4934m(applicationContext2, interfaceC0345b2, null, null, null, null, 60, null);
        } else {
            c4934m2 = c4934m;
        }
        return m23460d(context, c4894c, interfaceC0345b2, workDatabase, c4934m2, (i14 & 32) != 0 ? new C63857u(context.getApplicationContext(), c4894c, interfaceC0345b2, workDatabase) : c63857u, (i14 & 64) != 0 ? a.f26910d : function6);
    }
}
