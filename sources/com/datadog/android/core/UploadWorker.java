package com.datadog.android.core;

import af0.C0755b;
import android.content.Context;
import androidx.work.AbstractC4956u;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import cf0.DatadogContext;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21724d;
import ff0.RawBatchEvent;
import gg0.C29930h;
import hf0.InterfaceC32015a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import lf0.C43743l;
import lf0.C43745n;
import of0.AbstractC57461k;
import of0.InterfaceC57454d;
import org.jetbrains.annotations.NotNull;
import rf0.AbstractC65347g;
import uf0.BatchData;
import uf0.BatchId;
import uf0.InterfaceC75590o;

/* compiled from: UploadWorker.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0002\f\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e"}, m122960d2 = {"Lcom/datadog/android/core/UploadWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/u$a;", "doWork", "()Landroidx/work/u$a;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes17.dex */
public final class UploadWorker extends Worker {

    /* compiled from: UploadWorker.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/datadog/android/core/UploadWorker$b;", "Ljava/lang/Runnable;", "Ljava/util/Queue;", "taskQueue", "Lhf0/a;", "sdkCore", "Llf0/n;", "feature", "<init>", "(Ljava/util/Queue;Lhf0/a;Llf0/n;)V", "", "run", "()V", "Luf0/e;", "batchId", "Lcf0/a;", "context", "", "Lff0/f;", "batch", "", "batchMeta", "Lof0/d;", "uploader", "Lof0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luf0/e;Lcf0/a;Ljava/util/List;[BLof0/d;)Lof0/k;", "d", "Ljava/util/Queue;", "e", "Lhf0/a;", PhoneLaunchActivity.TAG, "Llf0/n;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: com.datadog.android.core.UploadWorker$b */
    public static final class RunnableC8846b implements Runnable {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Queue<RunnableC8846b> taskQueue;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC32015a sdkCore;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final C43745n feature;

        public RunnableC8846b(@NotNull Queue<RunnableC8846b> taskQueue, @NotNull InterfaceC32015a sdkCore, @NotNull C43745n feature) {
            Intrinsics.checkNotNullParameter(taskQueue, "taskQueue");
            Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
            Intrinsics.checkNotNullParameter(feature, "feature");
            this.taskQueue = taskQueue;
            this.sdkCore = sdkCore;
            this.feature = feature;
        }

        /* renamed from: a */
        public final AbstractC57461k m35477a(BatchId batchId, DatadogContext context, List<RawBatchEvent> batch, byte[] batchMeta, InterfaceC57454d uploader) {
            return uploader.mo179464a(context, batch, batchMeta, batchId);
        }

        @Override // java.lang.Runnable
        public void run() {
            DatadogContext datadogContextMo94800z = this.sdkCore.mo94800z();
            if (datadogContextMo94800z == null) {
                return;
            }
            InterfaceC75590o interfaceC75590oM137436k = this.feature.getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String();
            InterfaceC57454d interfaceC57454dM137437l = this.feature.getUploader();
            BatchData batchDataMo236842d = interfaceC75590oM137436k.mo236842d();
            if (batchDataMo236842d != null) {
                AbstractC57461k abstractC57461kM35477a = m35477a(batchDataMo236842d.getId(), datadogContextMo94800z, batchDataMo236842d.m236852a(), batchDataMo236842d.getMetadata(), interfaceC57454dM137437l);
                interfaceC75590oM137436k.mo236840b(batchDataMo236842d.getId(), new AbstractC65347g.a(abstractC57461kM35477a.getCom.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE java.lang.String()), !abstractC57461kM35477a.getShouldRetry());
                if (abstractC57461kM35477a instanceof AbstractC57461k.i) {
                    Queue<RunnableC8846b> queue = this.taskQueue;
                    queue.offer(new RunnableC8846b(queue, this.sdkCore, this.feature));
                }
            }
        }
    }

    /* compiled from: UploadWorker.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: com.datadog.android.core.UploadWorker$c */
    public static final class C8847c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final C8847c f44255d = new C8847c();

        public C8847c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Datadog has not been initialized.";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    @Override // androidx.work.Worker
    @NotNull
    public AbstractC4956u.a doWork() {
        InterfaceC6449b interfaceC6449bM2487a = C0755b.m2487a(getInputData().m23394j("_dd.sdk.instanceName"));
        InterfaceC32015a interfaceC32015a = interfaceC6449bM2487a instanceof InterfaceC32015a ? (InterfaceC32015a) interfaceC6449bM2487a : null;
        if (interfaceC32015a == null || (interfaceC32015a instanceof C43743l)) {
            InterfaceC6448a.b.m28025a(C29930h.m89303a(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, C8847c.f44255d, null, false, null, 56, null);
            AbstractC4956u.a aVarM23594c = AbstractC4956u.a.m23594c();
            Intrinsics.checkNotNullExpressionValue(aVarM23594c, "success()");
            return aVarM23594c;
        }
        List<InterfaceC21724d> listMo94791c = interfaceC32015a.mo94791c();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC21724d interfaceC21724d : listMo94791c) {
            C43745n c43745n = interfaceC21724d instanceof C43745n ? (C43745n) interfaceC21724d : null;
            if (c43745n != null) {
                arrayList.add(c43745n);
            }
        }
        List listM123519f = C41062e.m123519f(arrayList);
        LinkedList linkedList = new LinkedList();
        Iterator it = listM123519f.iterator();
        while (it.hasNext()) {
            linkedList.offer(new RunnableC8846b(linkedList, interfaceC32015a, (C43745n) it.next()));
        }
        while (!linkedList.isEmpty()) {
            RunnableC8846b runnableC8846b = (RunnableC8846b) linkedList.poll();
            if (runnableC8846b != null) {
                runnableC8846b.run();
            }
        }
        AbstractC4956u.a aVarM23594c2 = AbstractC4956u.a.m23594c();
        Intrinsics.checkNotNullExpressionValue(aVarM23594c2, "success()");
        return aVarM23594c2;
    }
}
