package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.AbstractC4956u;
import androidx.work.AbstractC4957v;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p040b9.C6236e;
import p567r8.C63848p0;
import p731x8.C81815u;
import p731x8.InterfaceC81804j;
import p731x8.InterfaceC81809o;
import p731x8.InterfaceC81816v;
import p731x8.InterfaceC81820z;

/* compiled from: DiagnosticsWorker.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/u$a;", "doWork", "()Landroidx/work/u$a;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    @NotNull
    public AbstractC4956u.a doWork() {
        C63848p0 c63848p0M198601t = C63848p0.m198601t(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(c63848p0M198601t, "getInstance(applicationContext)");
        WorkDatabase workDatabaseM198614y = c63848p0M198601t.m198614y();
        Intrinsics.checkNotNullExpressionValue(workDatabaseM198614y, "workManager.workDatabase");
        InterfaceC81816v interfaceC81816vMo23441f = workDatabaseM198614y.mo23441f();
        InterfaceC81809o interfaceC81809oMo23439d = workDatabaseM198614y.mo23439d();
        InterfaceC81820z interfaceC81820zMo23442g = workDatabaseM198614y.mo23442g();
        InterfaceC81804j interfaceC81804jMo23438c = workDatabaseM198614y.mo23438c();
        List<C81815u> listMo259182s = interfaceC81816vMo23441f.mo259182s(c63848p0M198601t.m198609r().getClock().currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<C81815u> listMo259161A = interfaceC81816vMo23441f.mo259161A();
        List<C81815u> listMo259171h = interfaceC81816vMo23441f.mo259171h(200);
        if (!listMo259182s.isEmpty()) {
            AbstractC4957v.m23598e().mo23605f(C6236e.f32457a, "Recently completed work:\n\n");
            AbstractC4957v.m23598e().mo23605f(C6236e.f32457a, C6236e.m27470d(interfaceC81809oMo23439d, interfaceC81820zMo23442g, interfaceC81804jMo23438c, listMo259182s));
        }
        if (!listMo259161A.isEmpty()) {
            AbstractC4957v.m23598e().mo23605f(C6236e.f32457a, "Running work:\n\n");
            AbstractC4957v.m23598e().mo23605f(C6236e.f32457a, C6236e.m27470d(interfaceC81809oMo23439d, interfaceC81820zMo23442g, interfaceC81804jMo23438c, listMo259161A));
        }
        if (!listMo259171h.isEmpty()) {
            AbstractC4957v.m23598e().mo23605f(C6236e.f32457a, "Enqueued work:\n\n");
            AbstractC4957v.m23598e().mo23605f(C6236e.f32457a, C6236e.m27470d(interfaceC81809oMo23439d, interfaceC81820zMo23442g, interfaceC81804jMo23438c, listMo259171h));
        }
        AbstractC4956u.a aVarM23594c = AbstractC4956u.a.m23594c();
        Intrinsics.checkNotNullExpressionValue(aVarM23594c, "success()");
        return aVarM23594c;
    }
}
