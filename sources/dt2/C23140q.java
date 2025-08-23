package dt2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.UUID;
import k40.SharedUIAndroid_TripsMultiItemPurchaseQuery;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66892f0;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsHotMipView.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aY\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a?\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lmd0/u40;", "context", "", "tripId", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "viewModelKey", "launchedEffectKey", "La03/n;", "Lk40/a$b;", "d", "(Lmd0/u40;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)La03/n;", "h", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "Lk40/a;", "g", "(Lmd0/u40;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lk40/a;", "", "e", "(Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "Landroidx/compose/ui/Modifier;", "modifier", "viewModel", "query", "b", "(Landroidx/compose/ui/Modifier;La03/n;Lk40/a;Lwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dt2.q */
/* loaded from: classes2.dex */
public final class C23140q {

    /* compiled from: TripsHotMipView.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"dt2/q$a", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dt2.q$a */
    public static final class a implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> f80657a;

        /* renamed from: b */
        public final /* synthetic */ SharedUIAndroid_TripsMultiItemPurchaseQuery f80658b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f80659c;

        /* renamed from: d */
        public final /* synthetic */ EnumC76865f f80660d;

        public a(InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> interfaceC0087n, SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f80657a = interfaceC0087n;
            this.f80658b = sharedUIAndroid_TripsMultiItemPurchaseQuery;
            this.f80659c = enumC81214a;
            this.f80660d = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f80657a.mo241L2(this.f80658b, this.f80659c, fetchStrategy, true);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f80657a.mo241L2(this.f80658b, this.f80659c, this.f80660d, true);
        }
    }

    /* compiled from: TripsHotMipView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.attach.TripsHotMipViewKt$fetchTripHotMipView$1$1", m123675f = "TripsHotMipView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dt2.q$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f80661d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> f80662e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripsMultiItemPurchaseQuery f80663f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f80664g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f80665h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> interfaceC0087n, SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f80662e = interfaceC0087n;
            this.f80663f = sharedUIAndroid_TripsMultiItemPurchaseQuery;
            this.f80664g = enumC81214a;
            this.f80665h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f80662e, this.f80663f, this.f80664g, this.f80665h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f80661d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f80662e.mo241L2(this.f80663f, this.f80664g, this.f80665h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final void m67804b(Modifier modifier, @NotNull final InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> viewModel, @NotNull final SharedUIAndroid_TripsMultiItemPurchaseQuery query, @NotNull final EnumC81214a cacheStrategy, @NotNull final EnumC76865f fetchStrategy, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2007057092);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(query) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(cacheStrategy) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(fetchStrategy) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2007057092, i16, -1, "com.eg.shareduicomponents.trips.attach.TripHotMipView (TripsHotMipView.kt:85)");
            }
            a aVar = new a(viewModel, query, cacheStrategy, fetchStrategy);
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.getState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C23127d0.m67753y(interfaceC53426d3M242495c, aVar, null, interfaceC3048aMo12172C, 0, 4);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dt2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23140q.m67805c(modifier3, viewModel, query, cacheStrategy, fetchStrategy, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m67805c(Modifier modifier, InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67804b(modifier, interfaceC0087n, sharedUIAndroid_TripsMultiItemPurchaseQuery, enumC81214a, enumC76865f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> m67806d(ContextInput contextInput, @NotNull String tripId, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, String str, String str2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        interfaceC3048a.mo12271u(-1457274401);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if ((i15 & 4) != 0) {
            enumC81214a = EnumC81214a.f335354d;
        }
        EnumC81214a enumC81214a2 = enumC81214a;
        EnumC76865f enumC76865f2 = (i15 & 8) != 0 ? EnumC76865f.f311913e : enumC76865f;
        AbstractC78634e abstractC78634e2 = (i15 & 16) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        String string = (i15 & 32) != 0 ? UUID.randomUUID().toString() : str;
        String str3 = (i15 & 64) != 0 ? "" : str2;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1457274401, i14, -1, "com.eg.shareduicomponents.trips.attach.fetchTripHotMipView (TripsHotMipView.kt:30)");
        }
        SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQueryM67809g = m67809g(contextInput, tripId, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> interfaceC0087nM67810h = m67810h(string, abstractC78634e2, interfaceC3048a, ((i14 >> 15) & 14) | (AbstractC78634e.f322198a << 3) | ((i14 >> 9) & 112), 0);
        String str4 = str3 + sharedUIAndroid_TripsMultiItemPurchaseQueryM67809g;
        interfaceC3048a.mo12271u(-15825746);
        boolean z14 = true;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM67810h) | interfaceC3048a.mo12203Q(sharedUIAndroid_TripsMultiItemPurchaseQueryM67809g) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(enumC81214a2)) || (i14 & 384) == 256);
        if ((((i14 & 7168) ^ 3072) <= 2048 || !interfaceC3048a.mo12268t(enumC76865f2)) && (i14 & 3072) != 2048) {
            z14 = false;
        }
        boolean z15 = zMo12203Q | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Object bVar = new b(interfaceC0087nM67810h, sharedUIAndroid_TripsMultiItemPurchaseQueryM67809g, enumC81214a2, enumC76865f2, null);
            interfaceC3048a.mo12187I(bVar);
            objMo12199O = bVar;
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(str4, (Function2) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM67810h;
    }

    /* renamed from: e */
    public static final void m67807e(@NotNull String tripId, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripsMultiItemPurchaseQuery(C66892f0.m209689n().contextInput(), tripId), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: f */
    public static /* synthetic */ void m67808f(String str, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 4) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 8) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m67807e(str, enumC81214a, enumC76865f, abstractC78634e);
    }

    @NotNull
    /* renamed from: g */
    public static final SharedUIAndroid_TripsMultiItemPurchaseQuery m67809g(ContextInput contextInput, @NotNull String tripId, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        interfaceC3048a.mo12271u(261245743);
        boolean z14 = true;
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(261245743, i14, -1, "com.eg.shareduicomponents.trips.attach.getTripHotMipQuery (TripsHotMipView.kt:58)");
        }
        interfaceC3048a.mo12271u(-1641522091);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInput);
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(tripId)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean z15 = zMo12268t | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new SharedUIAndroid_TripsMultiItemPurchaseQuery(contextInput, tripId);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQuery = (SharedUIAndroid_TripsMultiItemPurchaseQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_TripsMultiItemPurchaseQuery;
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> m67810h(@NotNull String viewModelKey, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(-604784517);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-604784517, i14, -1, "com.eg.shareduicomponents.trips.attach.getTripHotMipSharedUIModel (TripsHotMipView.kt:50)");
        }
        InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }
}
