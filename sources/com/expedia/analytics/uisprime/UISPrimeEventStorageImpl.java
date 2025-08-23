package com.expedia.analytics.uisprime;

import com.expedia.analytics.tracking.uisPrime.UISPrimePayload;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.C19427e;
import du3.C23268a;
import java.io.File;
import java.io.FileOutputStream;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p385io.CloseableKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: UISPrimeEventStorageImpl.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/analytics/uisprime/UISPrimeEventStorageImpl;", "Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;", "Lcom/expedia/analytics/uisprime/UISPrimeStreamProvider;", "streamProvider", "Lcom/google/gson/e;", "gson", "Lxv3/k0;", "dispatcher", "Lcom/expedia/analytics/uisprime/UISPrimeWorkScheduler;", "workScheduler", "<init>", "(Lcom/expedia/analytics/uisprime/UISPrimeStreamProvider;Lcom/google/gson/e;Lxv3/k0;Lcom/expedia/analytics/uisprime/UISPrimeWorkScheduler;)V", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;", "data", "", "pageId", "viewId", "", PlaceTypes.STORE, "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;Ljava/lang/String;Ljava/lang/String;)V", "", "Ljava/io/File;", "getAllCachedFiles", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/analytics/uisprime/UISPrimeStreamProvider;", "Lcom/google/gson/e;", "Lxv3/k0;", "Lcom/expedia/analytics/uisprime/UISPrimeWorkScheduler;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UISPrimeEventStorageImpl implements UISPrimeEventStorage {

    @NotNull
    private final AbstractC84087k0 dispatcher;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final UISPrimeStreamProvider streamProvider;

    @NotNull
    private final UISPrimeWorkScheduler workScheduler;

    /* compiled from: UISPrimeEventStorageImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.analytics.uisprime.UISPrimeEventStorageImpl$store$1", m123675f = "UISPrimeEventStorageImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.analytics.uisprime.UISPrimeEventStorageImpl$store$1 */
    public static final class C96691 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UISPrimePayload $data;
        final /* synthetic */ String $pageId;
        final /* synthetic */ String $viewId;
        int label;
        final /* synthetic */ UISPrimeEventStorageImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C96691(UISPrimePayload uISPrimePayload, String str, String str2, UISPrimeEventStorageImpl uISPrimeEventStorageImpl, Continuation<? super C96691> continuation) {
            super(2, continuation);
            this.$data = uISPrimePayload;
            this.$pageId = str;
            this.$viewId = str2;
            this.this$0 = uISPrimeEventStorageImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C96691(this.$data, this.$pageId, this.$viewId, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            String strM53917x = this.this$0.gson.m53917x(new UISPrimeEventStorageModel(this.$data, this.$pageId, this.$viewId));
            try {
                UISPrimeStreamProvider uISPrimeStreamProvider = this.this$0.streamProvider;
                String traceIdOfTheView = this.$data.getTraceIdOfTheView();
                Instant instantNow = Instant.now();
                Intrinsics.checkNotNullExpressionValue(instantNow, "now(...)");
                FileOutputStream fileOutputStreamProvideStream = uISPrimeStreamProvider.provideStream(traceIdOfTheView, instantNow);
                try {
                    Intrinsics.m123812g(strM53917x);
                    byte[] bytes = strM53917x.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    fileOutputStreamProvideStream.write(bytes);
                    fileOutputStreamProvideStream.flush();
                    Unit unit = Unit.f159932a;
                    CloseableKt.m123703a(fileOutputStreamProvideStream, null);
                    this.this$0.workScheduler.schedule();
                } finally {
                }
            } catch (Exception unused) {
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C96691) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public UISPrimeEventStorageImpl(@NotNull UISPrimeStreamProvider streamProvider, @NotNull C19427e gson, @NotNull AbstractC84087k0 dispatcher, @NotNull UISPrimeWorkScheduler workScheduler) {
        Intrinsics.checkNotNullParameter(streamProvider, "streamProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(workScheduler, "workScheduler");
        this.streamProvider = streamProvider;
        this.gson = gson;
        this.dispatcher = dispatcher;
        this.workScheduler = workScheduler;
    }

    @Override // com.expedia.analytics.uisprime.UISPrimeEventStorage
    public Object getAllCachedFiles(@NotNull Continuation<? super List<? extends File>> continuation) {
        return ArraysKt___ArraysKt.m123250c1(this.streamProvider.cachedFiles());
    }

    @Override // com.expedia.analytics.uisprime.UISPrimeEventStorage
    public void store(@NotNull UISPrimePayload data, String pageId, String viewId) {
        Intrinsics.checkNotNullParameter(data, "data");
        C84086k.m264625d(C84107p0.m264714a(this.dispatcher), null, null, new C96691(data, pageId, viewId, this, null), 3, null);
    }
}
