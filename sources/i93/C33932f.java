package i93;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import j93.EGDSTeamPillAttributes;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamPillCarousel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a[\u0010\u000e\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0013\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"", "Lj93/c;", "pillAttributes", "Landroidx/compose/ui/Modifier;", "modifier", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "", "contentDescription", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Lkotlin/Function1;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/ui/Modifier;ILjava/lang/String;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "isSelected", "onPillSelected", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b", "(ZLj93/c;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/a;I)V", "air-app-excellence_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i93.f */
/* loaded from: classes7.dex */
public final class C33932f {

    /* compiled from: EGDSTeamPillCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i93.f$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f128652d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.f128652d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f128652d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSTeamPillCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: i93.f$b */
    public static final class b extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamPillAttributes> f128653d;

        /* renamed from: e */
        public final /* synthetic */ int f128654e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f128655f;

        /* compiled from: EGDSTeamPillCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: i93.f$b$a */
        public static final class a extends Lambda implements Function1<Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f128656d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1) {
                super(1);
                this.f128656d = function1;
            }

            /* renamed from: a */
            public final void m100923a(int i14) {
                this.f128656d.invoke(Integer.valueOf(i14));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                m100923a(num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: i93.f$b$b, reason: collision with other inner class name */
        public static final class C89793b extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ List f128657d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89793b(List list) {
                super(1);
                this.f128657d = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                this.f128657d.get(i14);
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: i93.f$b$c */
        public static final class c extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f128658d;

            /* renamed from: e */
            public final /* synthetic */ int f128659e;

            /* renamed from: f */
            public final /* synthetic */ Function1 f128660f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list, int i14, Function1 function1) {
                super(4);
                this.f128658d = list;
                this.f128659e = i14;
                this.f128660f = function1;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                Object obj = this.f128658d.get(i14);
                int i17 = i16 & WebSocketProtocol.PAYLOAD_SHORT;
                EGDSTeamPillAttributes eGDSTeamPillAttributes = (EGDSTeamPillAttributes) obj;
                interfaceC3048a.mo12271u(-1306193676);
                boolean z14 = i14 == this.f128659e;
                interfaceC3048a.mo12271u(-1150507503);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f128660f);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(this.f128660f);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C33932f.m100921b(z14, eGDSTeamPillAttributes, (Function1) objMo12199O, i14, interfaceC3048a, (i17 << 6) & 7168);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EGDSTeamPillAttributes> list, int i14, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f128653d = list;
            this.f128654e = i14;
            this.f128655f = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            List<EGDSTeamPillAttributes> list = this.f128653d;
            LazyRow.mo7967j(list.size(), null, new C89793b(list), C76975c.m241306c(-1091073711, true, new c(list, this.f128654e, this.f128655f)));
        }
    }

    /* compiled from: EGDSTeamPillCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.air_app_excellence.composables.EGDSTeamPillCarouselKt$EGDSTeamPillCarousel$3$1", m123675f = "EGDSTeamPillCarousel.kt", m123676l = {68}, m123677m = "invokeSuspend")
    /* renamed from: i93.f$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f128661d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f128662e;

        /* renamed from: f */
        public final /* synthetic */ int f128663f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LazyListState lazyListState, int i14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f128662e = lazyListState;
            this.f128663f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f128662e, this.f128663f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f128661d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListState = this.f128662e;
                int i15 = this.f128663f;
                this.f128661d = 1;
                if (C33930d.m100911n(lazyListState, i15, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamPillCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.f$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamPillAttributes> f128664d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f128665e;

        /* renamed from: f */
        public final /* synthetic */ int f128666f;

        /* renamed from: g */
        public final /* synthetic */ String f128667g;

        /* renamed from: h */
        public final /* synthetic */ LazyListState f128668h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Integer, Unit> f128669i;

        /* renamed from: j */
        public final /* synthetic */ int f128670j;

        /* renamed from: k */
        public final /* synthetic */ int f128671k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(List<EGDSTeamPillAttributes> list, Modifier modifier, int i14, String str, LazyListState lazyListState, Function1<? super Integer, Unit> function1, int i15, int i16) {
            super(2);
            this.f128664d = list;
            this.f128665e = modifier;
            this.f128666f = i14;
            this.f128667g = str;
            this.f128668h = lazyListState;
            this.f128669i = function1;
            this.f128670j = i15;
            this.f128671k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33932f.m100920a(this.f128664d, this.f128665e, this.f128666f, this.f128667g, this.f128668h, this.f128669i, interfaceC3048a, C53512x1.m167679a(this.f128670j | 1), this.f128671k);
        }
    }

    /* compiled from: EGDSTeamPillCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i93.f$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f128672d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14) {
            super(1);
            this.f128672d = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241656p0(semantics, this.f128672d);
        }
    }

    /* compiled from: EGDSTeamPillCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.f$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f128673d;

        /* renamed from: e */
        public final /* synthetic */ int f128674e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super Integer, Unit> function1, int i14) {
            super(0);
            this.f128673d = function1;
            this.f128674e = i14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f128673d.invoke(Integer.valueOf(this.f128674e));
        }
    }

    /* compiled from: EGDSTeamPillCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.f$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f128675d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamPillAttributes f128676e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f128677f;

        /* renamed from: g */
        public final /* synthetic */ int f128678g;

        /* renamed from: h */
        public final /* synthetic */ int f128679h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(boolean z14, EGDSTeamPillAttributes eGDSTeamPillAttributes, Function1<? super Integer, Unit> function1, int i14, int i15) {
            super(2);
            this.f128675d = z14;
            this.f128676e = eGDSTeamPillAttributes;
            this.f128677f = function1;
            this.f128678g = i14;
            this.f128679h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C33932f.m100921b(this.f128675d, this.f128676e, this.f128677f, this.f128678g, interfaceC3048a, C53512x1.m167679a(this.f128679h | 1));
        }
    }

    /* renamed from: a */
    public static final void m100920a(@NotNull List<EGDSTeamPillAttributes> pillAttributes, Modifier modifier, int i14, String str, LazyListState lazyListState, @NotNull Function1<? super Integer, Unit> onClick, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        LazyListState lazyListStateM7737c;
        int i17;
        Intrinsics.checkNotNullParameter(pillAttributes, "pillAttributes");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1623446269);
        Modifier modifier2 = (i16 & 2) != 0 ? Modifier.INSTANCE : modifier;
        int i18 = (i16 & 4) != 0 ? 0 : i14;
        String str2 = (i16 & 8) != 0 ? null : str;
        if ((i16 & 16) != 0) {
            lazyListStateM7737c = C2079a0.m7737c(i18, 0, interfaceC3048aMo12172C, (i15 >> 6) & 14, 2);
            i17 = (-57345) & i15;
        } else {
            lazyListStateM7737c = lazyListState;
            i17 = i15;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1623446269, i17, -1, "com.expediagroup.egds.components.air_app_excellence.composables.EGDSTeamPillCarousel (EGDSTeamPillCarousel.kt:39)");
        }
        Modifier modifierM7573h = C2043r1.m7573h(modifier2, 0.0f, 1, null);
        interfaceC3048aMo12172C.mo12271u(1225308789);
        boolean z14 = (((i15 & 7168) ^ 3072) > 2048 && interfaceC3048aMo12172C.mo12268t(str2)) || (i15 & 3072) == 2048;
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(str2);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
        C2008g c2008g = C2008g.f10113a;
        C18518c c18518c = C18518c.f60317a;
        int i19 = C18518c.f60318b;
        int i24 = i17;
        String str3 = str2;
        LazyListState lazyListState2 = lazyListStateM7737c;
        C2080b.m7740b(modifierM241498f, lazyListState2, C1998d1.m7340c(c18518c.m48144E5(interfaceC3048aMo12172C, i19), 0.0f, 2, null), false, c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i19)), null, null, false, new b(pillAttributes, i18, onClick), interfaceC3048aMo12172C, (i17 >> 9) & 112, 232);
        if (!pillAttributes.isEmpty()) {
            Integer numValueOf = Integer.valueOf(i18);
            interfaceC3048aMo12172C.mo12271u(1225332872);
            boolean z15 = ((((i15 & 896) ^ 384) > 256 && interfaceC3048aMo12172C.mo12283y(i18)) || (i15 & 384) == 256) | ((((57344 & i15) ^ 24576) > 16384 && interfaceC3048aMo12172C.mo12268t(lazyListState2)) || (i15 & 24576) == 16384);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new c(lazyListState2, i18, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, ((i24 >> 6) & 14) | 64);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(pillAttributes, modifier2, i18, str3, lazyListState2, onClick, i15, i16));
        }
    }

    /* renamed from: b */
    public static final void m100921b(boolean z14, EGDSTeamPillAttributes eGDSTeamPillAttributes, Function1<? super Integer, Unit> function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        int i16;
        EGDSTeamPillAttributes eGDSTeamPillAttributes2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-754030808);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            eGDSTeamPillAttributes2 = eGDSTeamPillAttributes;
            i16 |= interfaceC3048aMo12172C.mo12268t(eGDSTeamPillAttributes2) ? 32 : 16;
        } else {
            eGDSTeamPillAttributes2 = eGDSTeamPillAttributes;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-754030808, i16, -1, "com.expediagroup.egds.components.air_app_excellence.composables.Pill (EGDSTeamPillCarousel.kt:78)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7559C(eGDSTeamPillAttributes2.getModifier(), 0.0f, C18518c.f60317a.m48207M4(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "Pill" + i14);
            interfaceC3048aMo12172C.mo12271u(440342788);
            boolean z15 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(z14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            String label = eGDSTeamPillAttributes2.getLabel();
            String url = eGDSTeamPillAttributes2.getUrl();
            String contentDescription = eGDSTeamPillAttributes2.getContentDescription();
            interfaceC3048aMo12172C.mo12271u(440349599);
            boolean z16 = ((i16 & 896) == 256) | ((i16 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new f(function1, i14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C33933g.m100925b(label, z14, modifierM241498f, null, url, null, null, false, contentDescription, false, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i16 << 3) & 112, 0, 1768);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(z14, eGDSTeamPillAttributes, function1, i14, i15));
        }
    }
}
