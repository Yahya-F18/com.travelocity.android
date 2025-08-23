package com.expedia.bookings.egTrueValue;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.p125lx.common.MapConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTrueValueService.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/egTrueValue/EGTrueValueService;", "", "egTrueValueApi", "Lcom/expedia/bookings/egTrueValue/EGTrueValueApi;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/egTrueValue/EGTrueValueApi;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getEstimatedGrossProfit", "Lcom/expedia/bookings/egTrueValue/EGTrueValueResponse$Data;", "tripNumber", "", "siteId", "", "email", "grossBookingValue", "", "currency", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;DLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EGTrueValueService {

    @Deprecated
    public static final double GLOBAL_FALLBACK = 0.0563d;

    @NotNull
    private final EGTrueValueApi egTrueValueApi;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: EGTrueValueService.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/egTrueValue/EGTrueValueService$Companion;", "", "<init>", "()V", "GLOBAL_FALLBACK", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: EGTrueValueService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.egTrueValue.EGTrueValueService", m123675f = "EGTrueValueService.kt", m123676l = {25}, m123677m = "getEstimatedGrossProfit")
    /* renamed from: com.expedia.bookings.egTrueValue.EGTrueValueService$getEstimatedGrossProfit$1 */
    public static final class C111771 extends ContinuationImpl {
        double D$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C111771(Continuation<? super C111771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EGTrueValueService.this.getEstimatedGrossProfit(null, null, null, MapConstants.DEFAULT_COORDINATE, null, this);
        }
    }

    public EGTrueValueService(@NotNull EGTrueValueApi egTrueValueApi, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(egTrueValueApi, "egTrueValueApi");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.egTrueValueApi = egTrueValueApi;
        this.tnLEvaluator = tnLEvaluator;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getEstimatedGrossProfit(@org.jetbrains.annotations.NotNull java.lang.String r8, java.lang.Integer r9, java.lang.String r10, double r11, @org.jetbrains.annotations.NotNull java.lang.String r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.egTrueValue.EGTrueValueResponse.Data> r14) {
        /*
            r7 = this;
            boolean r0 = r14 instanceof com.expedia.bookings.egTrueValue.EGTrueValueService.C111771
            if (r0 == 0) goto L13
            r0 = r14
            com.expedia.bookings.egTrueValue.EGTrueValueService$getEstimatedGrossProfit$1 r0 = (com.expedia.bookings.egTrueValue.EGTrueValueService.C111771) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.egTrueValue.EGTrueValueService$getEstimatedGrossProfit$1 r0 = new com.expedia.bookings.egTrueValue.EGTrueValueService$getEstimatedGrossProfit$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            double r11 = r0.D$0
            java.lang.Object r7 = r0.L$0
            r13 = r7
            java.lang.String r13 = (java.lang.String) r13
            kotlin.ResultKt.m122984b(r14)     // Catch: java.lang.Exception -> L30
            goto L64
        L30:
            r7 = move-exception
            goto L6b
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            kotlin.ResultKt.m122984b(r14)
            com.expedia.bookings.tnl.TnLEvaluator r14 = r7.tnLEvaluator
            com.expedia.bookings.data.tnl.TnLMVTValue r2 = com.expedia.bookings.data.tnl.TnLMVTValue.GP_SIGNAL_FOR_BRANCH_PAYLOAD
            r4 = 2
            r5 = 0
            r6 = 0
            boolean r14 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isControl$default(r14, r2, r6, r4, r5)
            if (r14 == 0) goto L50
            com.expedia.bookings.egTrueValue.EGTrueValueResponse$Data r7 = new com.expedia.bookings.egTrueValue.EGTrueValueResponse$Data
            r7.<init>(r11, r13)
            return r7
        L50:
            com.expedia.bookings.egTrueValue.EGTrueValueRequest r14 = new com.expedia.bookings.egTrueValue.EGTrueValueRequest     // Catch: java.lang.Exception -> L30
            r14.<init>(r8, r9, r10)     // Catch: java.lang.Exception -> L30
            com.expedia.bookings.egTrueValue.EGTrueValueApi r7 = r7.egTrueValueApi     // Catch: java.lang.Exception -> L30
            r0.L$0 = r13     // Catch: java.lang.Exception -> L30
            r0.D$0 = r11     // Catch: java.lang.Exception -> L30
            r0.label = r3     // Catch: java.lang.Exception -> L30
            java.lang.Object r14 = r7.getEstimatedGrossProfit(r14, r0)     // Catch: java.lang.Exception -> L30
            if (r14 != r1) goto L64
            return r1
        L64:
            com.expedia.bookings.egTrueValue.EGTrueValueResponse r14 = (com.expedia.bookings.egTrueValue.EGTrueValueResponse) r14     // Catch: java.lang.Exception -> L30
            com.expedia.bookings.egTrueValue.EGTrueValueResponse$Data r7 = r14.getData()     // Catch: java.lang.Exception -> L30
            return r7
        L6b:
            java.lang.String r7 = au3.C5427b.m25158c(r7)
            com.activeandroid.util.Log.m34664d(r7)
            com.expedia.bookings.egTrueValue.EGTrueValueResponse$Data r7 = new com.expedia.bookings.egTrueValue.EGTrueValueResponse$Data
            r8 = 4588274506124465118(0x3facd35a858793de, double:0.0563)
            double r11 = r11 * r8
            r7.<init>(r11, r13)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.egTrueValue.EGTrueValueService.getEstimatedGrossProfit(java.lang.String, java.lang.Integer, java.lang.String, double, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
