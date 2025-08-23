package com.p063eg.clickstream;

import android.content.Context;
import androidx.work.AbstractC4905h0;
import androidx.work.C4898e;
import androidx.work.C4902g;
import androidx.work.C4903g0;
import androidx.work.C4960y;
import androidx.work.EnumC4943k;
import androidx.work.EnumC4958w;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import com.p063eg.clickstream.RouterWorker;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: CachedWorkRequester.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/eg/clickstream/CachedWorkRequester;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "checkWorkRequested", "", "startWorkRequest", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes12.dex */
public final class CachedWorkRequester {

    @NotNull
    private final Context context;

    /* compiled from: CachedWorkRequester.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[C4903g0.c.values().length];
            try {
                iArr[C4903g0.c.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C4903g0.c.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CachedWorkRequester(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final boolean checkWorkRequested() throws ExecutionException, InterruptedException {
        AbstractC4905h0 abstractC4905h0M23405j = AbstractC4905h0.m23405j(this.context);
        Intrinsics.checkNotNullExpressionValue(abstractC4905h0M23405j, "getInstance(...)");
        InterfaceFutureC19207o<List<C4903g0>> interfaceFutureC19207oMo23418l = abstractC4905h0M23405j.mo23418l(Clickstream.CACHED_EVENT_WORKER);
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC19207oMo23418l, "getWorkInfosForUniqueWork(...)");
        List<C4903g0> list = interfaceFutureC19207oMo23418l.get();
        Intrinsics.checkNotNullExpressionValue(list, "get(...)");
        List<C4903g0> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            int i14 = WhenMappings.$EnumSwitchMapping$0[((C4903g0) it.next()).getState().ordinal()];
            if (i14 == 1 || i14 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void startWorkRequest() throws Throwable {
        if (checkWorkRequested()) {
            C78546a.m246632b("Event work already enqueued, will not need new work request.", new Object[0]);
            return;
        }
        AbstractC4905h0 abstractC4905h0M23405j = AbstractC4905h0.m23405j(this.context);
        Intrinsics.checkNotNullExpressionValue(abstractC4905h0M23405j, "getInstance(...)");
        C4898e c4898eM23377a = new C4898e.a().m23378b(EnumC4958w.CONNECTED).m23379c(true).m23377a();
        C4902g.a aVar = new C4902g.a();
        RouterWorker.Companion companion = RouterWorker.INSTANCE;
        C4902g c4902gM23396a = aVar.m23400e(companion.getWORKER_FACTORY_NAME(), companion.getOFFLINE_CACHE_EVENT_WORKER_NAME()).m23396a();
        Intrinsics.checkNotNullExpressionValue(c4902gM23396a, "build(...)");
        abstractC4905h0M23405j.m23415h(Clickstream.CACHED_EVENT_WORKER, EnumC4943k.REPLACE, new C4960y.a(RouterWorker.class).m23432j(c4898eM23377a).m23435m(c4902gM23396a).m23426b());
    }
}
