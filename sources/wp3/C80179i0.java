package wp3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.PinConfig;
import com.google.maps.android.compose.MapApplier;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53427e;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: MapEffect.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aH\u0010\t\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002-\u0010\b\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0002¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "key1", "Lkotlin/Function3;", "Lxv3/o0;", "Lcom/google/android/gms/maps/GoogleMap;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "maps-compose_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.i0 */
/* loaded from: classes10.dex */
public final class C80179i0 {

    /* compiled from: MapEffect.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.google.maps.android.compose.MapEffectKt$MapEffect$1", m123675f = "MapEffect.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP}, m123677m = "invokeSuspend")
    /* renamed from: wp3.i0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f331300d;

        /* renamed from: e */
        public /* synthetic */ Object f331301e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC84103o0, GoogleMap, Continuation<? super Unit>, Object> f331302f;

        /* renamed from: g */
        public final /* synthetic */ GoogleMap f331303g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super InterfaceC84103o0, ? super GoogleMap, ? super Continuation<? super Unit>, ? extends Object> function3, GoogleMap googleMap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f331302f = function3;
            this.f331303g = googleMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f331302f, this.f331303g, continuation);
            aVar.f331301e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f331300d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f331301e;
                Function3<InterfaceC84103o0, GoogleMap, Continuation<? super Unit>, Object> function3 = this.f331302f;
                GoogleMap googleMap = this.f331303g;
                this.f331300d = 1;
                if (function3.invoke(interfaceC84103o0, googleMap, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MapEffect.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.i0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object f331304d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC84103o0, GoogleMap, Continuation<? super Unit>, Object> f331305e;

        /* renamed from: f */
        public final /* synthetic */ int f331306f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Object obj, Function3<? super InterfaceC84103o0, ? super GoogleMap, ? super Continuation<? super Unit>, ? extends Object> function3, int i14) {
            super(2);
            this.f331304d = obj;
            this.f331305e = function3;
            this.f331306f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80179i0.m253371a(this.f331304d, this.f331305e, interfaceC3048a, C53512x1.m167679a(this.f331306f | 1));
        }
    }

    /* renamed from: a */
    public static final void m253371a(Object obj, @NotNull Function3<? super InterfaceC84103o0, ? super GoogleMap, ? super Continuation<? super Unit>, ? extends Object> block, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-357282938);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-357282938, i14, -1, "com.google.maps.android.compose.MapEffect (MapEffect.kt:22)");
        }
        InterfaceC53427e<?> interfaceC53427eMo12178E = interfaceC3048aMo12172C.mo12178E();
        Intrinsics.m123813h(interfaceC53427eMo12178E, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
        C90423g0.m167427g(obj, new a(block, ((MapApplier) interfaceC53427eMo12178E).getMap(), null), interfaceC3048aMo12172C, 72);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(obj, block, i14));
        }
    }
}
