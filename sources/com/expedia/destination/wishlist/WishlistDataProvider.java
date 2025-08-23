package com.expedia.destination.wishlist;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.destination.navigation.ScreenKt;
import com.google.android.gms.maps.model.PinConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p709wm.AddDestinationToWishlistMutation;

/* compiled from: WishlistDataProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/destination/wishlist/WishlistDataProvider;", "", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lwm/a$c;", "mutate", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFlowEGResult", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class WishlistDataProvider {
    public static final int $stable = 8;

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    /* compiled from: WishlistDataProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lwm/a$c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.destination.wishlist.WishlistDataProvider$getFlowEGResult$2", m123675f = "WishlistDataProvider.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP, 27, PendingPointsDialogFragment.HOTEL_DAYS, 38, 43, 47}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.destination.wishlist.WishlistDataProvider$getFlowEGResult$2 */
    public static final class C144152 extends SuspendLambda implements Function2<InterfaceC5606j<? super EGResult<? extends AddDestinationToWishlistMutation.Data>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $placeId;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C144152(String str, Continuation<? super C144152> continuation) {
            super(2, continuation);
            this.$placeId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C144152 c144152 = WishlistDataProvider.this.new C144152(this.$placeId, continuation);
            c144152.L$0 = obj;
            return c144152;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<AddDestinationToWishlistMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C144152) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:54:0x0100, code lost:
        
            if (r3.emit(r11, r8) == r1) goto L55;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0093 A[Catch: Exception -> 0x00b4, PHI: r3 r8 r12
  0x0093: PHI (r3v8 aw3.j) = (r3v5 aw3.j), (r3v10 aw3.j) binds: [B:30:0x008f, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0093: PHI (r8v5 com.expedia.destination.wishlist.WishlistDataProvider$getFlowEGResult$2) = 
  (r8v4 com.expedia.destination.wishlist.WishlistDataProvider$getFlowEGResult$2)
  (r8v6 com.expedia.destination.wishlist.WishlistDataProvider$getFlowEGResult$2)
 binds: [B:30:0x008f, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0093: PHI (r12v14 java.lang.Object) = (r12v13 java.lang.Object), (r12v0 java.lang.Object) binds: [B:30:0x008f, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x00b4, blocks: (B:49:0x00ea, B:44:0x00d0, B:32:0x0093, B:34:0x009b, B:36:0x00a1, B:41:0x00b7, B:46:0x00d3, B:29:0x008b), top: B:60:0x008b }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x009b A[Catch: Exception -> 0x00b4, TryCatch #1 {Exception -> 0x00b4, blocks: (B:49:0x00ea, B:44:0x00d0, B:32:0x0093, B:34:0x009b, B:36:0x00a1, B:41:0x00b7, B:46:0x00d3, B:29:0x008b), top: B:60:0x008b }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00d3 A[Catch: Exception -> 0x00b4, TryCatch #1 {Exception -> 0x00b4, blocks: (B:49:0x00ea, B:44:0x00d0, B:32:0x0093, B:34:0x009b, B:36:0x00a1, B:41:0x00b7, B:46:0x00d3, B:29:0x008b), top: B:60:0x008b }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 280
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.wishlist.WishlistDataProvider.C144152.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends AddDestinationToWishlistMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<AddDestinationToWishlistMutation.Data>>) interfaceC5606j, continuation);
        }
    }

    public WishlistDataProvider(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
    }

    public final Object getFlowEGResult(@NotNull String str, @NotNull Continuation<? super InterfaceC5604i<? extends EGResult<AddDestinationToWishlistMutation.Data>>> continuation) {
        return C5608k.m25659J(new C144152(str, null));
    }

    public final Object mutate(@NotNull String str, @NotNull Continuation<? super InterfaceC5604i<? extends EGResult<AddDestinationToWishlistMutation.Data>>> continuation) {
        return getFlowEGResult(str, continuation);
    }
}
