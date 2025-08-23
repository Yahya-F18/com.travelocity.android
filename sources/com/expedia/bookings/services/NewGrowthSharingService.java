package com.expedia.bookings.services;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.data.ShareResponse;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.GrowthAppContext;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: GrowthSharingService.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJz\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0013H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/services/NewGrowthSharingService;", "Lcom/expedia/bookings/services/NewGrowthShareService;", "Lcom/expedia/bookings/services/NewGrowthShareApi;", "api", "Lcom/expedia/bookings/utils/GrowthAppContext;", "context", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/bookings/services/NewGrowthShareApi;Lcom/expedia/bookings/utils/GrowthAppContext;Lxv3/k0;)V", "", "lob", "screenType", "title", GrowthMobileProviderImpl.MESSAGE, "imageUrl", "urlParams", "mcicidParams", "evaluatedBucketId", "", "deeplinkParams", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/ShareResponse;", TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_VALUE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/NewGrowthShareApi;", "Lcom/expedia/bookings/utils/GrowthAppContext;", "Lxv3/k0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NewGrowthSharingService implements NewGrowthShareService {

    @NotNull
    private final NewGrowthShareApi api;

    @NotNull
    private final GrowthAppContext context;

    @NotNull
    private final AbstractC84087k0 dispatcher;

    /* compiled from: GrowthSharingService.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/ShareResponse;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.NewGrowthSharingService$share$2", m123675f = "GrowthSharingService.kt", m123676l = {121, 123, 143, 145}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.NewGrowthSharingService$share$2 */
    public static final class C125142 extends SuspendLambda implements Function2<InterfaceC5606j<? super EGResult<? extends ShareResponse>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $deeplinkParams;
        final /* synthetic */ String $evaluatedBucketId;
        final /* synthetic */ String $imageUrl;
        final /* synthetic */ String $lob;
        final /* synthetic */ String $mcicidParams;
        final /* synthetic */ String $message;
        final /* synthetic */ String $screenType;
        final /* synthetic */ String $title;
        final /* synthetic */ String $urlParams;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125142(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, Continuation<? super C125142> continuation) {
            super(2, continuation);
            this.$screenType = str;
            this.$title = str2;
            this.$message = str3;
            this.$imageUrl = str4;
            this.$urlParams = str5;
            this.$mcicidParams = str6;
            this.$lob = str7;
            this.$evaluatedBucketId = str8;
            this.$deeplinkParams = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125142 c125142 = NewGrowthSharingService.this.new C125142(this.$screenType, this.$title, this.$message, this.$imageUrl, this.$urlParams, this.$mcicidParams, this.$lob, this.$evaluatedBucketId, this.$deeplinkParams, continuation);
            c125142.L$0 = obj;
            return c125142;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<ShareResponse>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C125142) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|41|(1:(1:(1:(1:(3:8|38|39)(2:9|10))(5:11|12|40|38|39))(5:16|43|17|18|30))(1:21))(3:23|(0)|37)|22|45|26|(2:29|30)|37|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a3, code lost:
        
            if (r0 != r2) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
        
            r4 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00b7, code lost:
        
            if (r4.emit(r3, r20) == r2) goto L37;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v12 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v2, types: [aw3.j] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r4v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                r20 = this;
                r1 = r20
                java.lang.Object r2 = du3.C23268a.m68194g()
                int r0 = r1.label
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                r7 = 0
                if (r0 == 0) goto L49
                if (r0 == r6) goto L40
                if (r0 == r5) goto L31
                if (r0 == r4) goto L24
                if (r0 != r3) goto L1c
                kotlin.ResultKt.m122984b(r21)
                goto Lba
            L1c:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L24:
                java.lang.Object r0 = r1.L$0
                r4 = r0
                aw3.j r4 = (aw3.InterfaceC5606j) r4
                kotlin.ResultKt.m122984b(r21)     // Catch: java.lang.Exception -> L2e
                goto Lba
            L2e:
                r0 = move-exception
                goto La8
            L31:
                java.lang.Object r0 = r1.L$0
                r5 = r0
                aw3.j r5 = (aw3.InterfaceC5606j) r5
                kotlin.ResultKt.m122984b(r21)     // Catch: java.lang.Exception -> L3d
                r0 = r21
                r4 = r5
                goto L93
            L3d:
                r0 = move-exception
                r4 = r5
                goto La8
            L40:
                java.lang.Object r0 = r1.L$0
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r21)
            L47:
                r6 = r0
                goto L60
            L49:
                kotlin.ResultKt.m122984b(r21)
                java.lang.Object r0 = r1.L$0
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                com.expedia.bookings.platformfeatures.result.EGResult$Loading r8 = new com.expedia.bookings.platformfeatures.result.EGResult$Loading
                r8.<init>(r7)
                r1.L$0 = r0
                r1.label = r6
                java.lang.Object r6 = r0.emit(r8, r1)
                if (r6 != r2) goto L47
                goto Lb9
            L60:
                com.expedia.bookings.services.NewGrowthSharingService r0 = com.expedia.bookings.services.NewGrowthSharingService.this     // Catch: java.lang.Exception -> La6
                xv3.k0 r0 = com.expedia.bookings.services.NewGrowthSharingService.access$getDispatcher$p(r0)     // Catch: java.lang.Exception -> La6
                com.expedia.bookings.services.NewGrowthSharingService$share$2$response$1 r8 = new com.expedia.bookings.services.NewGrowthSharingService$share$2$response$1     // Catch: java.lang.Exception -> La6
                com.expedia.bookings.services.NewGrowthSharingService r9 = com.expedia.bookings.services.NewGrowthSharingService.this     // Catch: java.lang.Exception -> La6
                java.lang.String r10 = r1.$screenType     // Catch: java.lang.Exception -> La6
                java.lang.String r11 = r1.$title     // Catch: java.lang.Exception -> La6
                java.lang.String r12 = r1.$message     // Catch: java.lang.Exception -> La6
                java.lang.String r13 = r1.$imageUrl     // Catch: java.lang.Exception -> La6
                java.lang.String r14 = r1.$urlParams     // Catch: java.lang.Exception -> La6
                java.lang.String r15 = r1.$mcicidParams     // Catch: java.lang.Exception -> La6
                java.lang.String r3 = r1.$lob     // Catch: java.lang.Exception -> La6
                java.lang.String r7 = r1.$evaluatedBucketId     // Catch: java.lang.Exception -> La6
                java.util.Map<java.lang.String, java.lang.String> r4 = r1.$deeplinkParams     // Catch: java.lang.Exception -> La6
                r19 = 0
                r16 = r3
                r18 = r4
                r17 = r7
                r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Exception -> La6
                r1.L$0 = r6     // Catch: java.lang.Exception -> La6
                r1.label = r5     // Catch: java.lang.Exception -> La6
                java.lang.Object r0 = xv3.C84078i.m264606g(r0, r8, r1)     // Catch: java.lang.Exception -> La6
                if (r0 != r2) goto L92
                goto Lb9
            L92:
                r4 = r6
            L93:
                com.expedia.bookings.data.ShareResponse r0 = (com.expedia.bookings.data.ShareResponse) r0     // Catch: java.lang.Exception -> L2e
                com.expedia.bookings.platformfeatures.result.EGResult$Success r3 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Exception -> L2e
                r3.<init>(r0)     // Catch: java.lang.Exception -> L2e
                r1.L$0 = r4     // Catch: java.lang.Exception -> L2e
                r0 = 3
                r1.label = r0     // Catch: java.lang.Exception -> L2e
                java.lang.Object r0 = r4.emit(r3, r1)     // Catch: java.lang.Exception -> L2e
                if (r0 != r2) goto Lba
                goto Lb9
            La6:
                r0 = move-exception
                r4 = r6
            La8:
                com.expedia.bookings.platformfeatures.result.EGResult$Error r3 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                r5 = 0
                r3.<init>(r5, r0)
                r1.L$0 = r5
                r5 = 4
                r1.label = r5
                java.lang.Object r0 = r4.emit(r3, r1)
                if (r0 != r2) goto Lba
            Lb9:
                return r2
            Lba:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.NewGrowthSharingService.C125142.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends ShareResponse>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<ShareResponse>>) interfaceC5606j, continuation);
        }
    }

    public NewGrowthSharingService(@NotNull NewGrowthShareApi api, @NotNull GrowthAppContext context, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.api = api;
        this.context = context;
        this.dispatcher = dispatcher;
    }

    @Override // com.expedia.bookings.services.NewGrowthShareService
    public Object share(@NotNull String str, @NotNull String str2, String str3, String str4, @NotNull String str5, String str6, String str7, String str8, @NotNull Map<String, String> map, @NotNull Continuation<? super InterfaceC5604i<? extends EGResult<ShareResponse>>> continuation) {
        return C5608k.m25659J(new C125142(str2, str3, str4, str5, str6, str7, str, str8, map, null));
    }
}
