package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cf3.AbstractC8147c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.accompanist.flowlayout.EnumC18766c;
import com.google.accompanist.flowlayout.FlowKt;
import du3.C23268a;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;
import zc3.EGDSPillAttributes;

/* compiled from: EGDSTeamSingleSelectPill.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001aZ\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\\\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001aA\u0010\u0015\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0019\u001a\u00020\u00028CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "startScrollPadding", "Lcf3/c;", "style", "", "Lzc3/a;", "pills", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Lkotlin/Function1;", "", "onPillSelected", "b", "(Landroidx/compose/ui/Modifier;FLcf3/c;Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "currentSelectedIndex", "pill", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/i1;Lzc3/a;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)F", "PillHorizontalPadding", "search-experience_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bf3.e */
/* loaded from: classes9.dex */
public final class C6473e {

    /* compiled from: EGDSTeamSingleSelectPill.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.search_experience.composables.EGDSTeamSingleSelectPillKt$Content$1$1", m123675f = "EGDSTeamSingleSelectPill.kt", m123676l = {100}, m123677m = "invokeSuspend")
    /* renamed from: bf3.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f33782d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f33783e;

        /* renamed from: f */
        public final /* synthetic */ int f33784f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LazyListState lazyListState, int i14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f33783e = lazyListState;
            this.f33784f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f33783e, this.f33784f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f33782d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListState = this.f33783e;
                int i15 = this.f33784f;
                this.f33782d = 1;
                if (LazyListState.m7693h(lazyListState, i15, 0, this, 2, null) == objM68194g) {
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

    /* compiled from: EGDSTeamSingleSelectPill.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.e$b */
    public static final class b extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSPillAttributes> f33785d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f33786e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f33787f;

        /* compiled from: EGDSTeamSingleSelectPill.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.e$b$a */
        public static final class a extends Lambda implements Function1<Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Integer> f33788d;

            /* renamed from: e */
            public final /* synthetic */ int f33789e;

            /* renamed from: f */
            public final /* synthetic */ Function1<Integer, Unit> f33790f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53449i1<Integer> interfaceC53449i1, int i14, Function1<? super Integer, Unit> function1) {
                super(1);
                this.f33788d = interfaceC53449i1;
                this.f33789e = i14;
                this.f33790f = function1;
            }

            /* renamed from: a */
            public final void m28134a(int i14) {
                this.f33788d.setValue(Integer.valueOf(this.f33789e));
                this.f33790f.invoke(Integer.valueOf(i14));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                m28134a(num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: bf3.e$b$b, reason: collision with other inner class name */
        public static final class C89324b extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ List f33791d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89324b(List list) {
                super(1);
                this.f33791d = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                this.f33791d.get(i14);
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: bf3.e$b$c */
        public static final class c extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f33792d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1 f33793e;

            /* renamed from: f */
            public final /* synthetic */ Function1 f33794f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list, InterfaceC53449i1 interfaceC53449i1, Function1 function1) {
                super(4);
                this.f33792d = list;
                this.f33793e = interfaceC53449i1;
                this.f33794f = function1;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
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
                Object obj = this.f33792d.get(i14);
                int i17 = i16 & WebSocketProtocol.PAYLOAD_SHORT;
                EGDSPillAttributes eGDSPillAttributes = (EGDSPillAttributes) obj;
                interfaceC3048a.mo12271u(-580538215);
                InterfaceC53449i1 interfaceC53449i1 = this.f33793e;
                interfaceC3048a.mo12271u(1366752309);
                boolean zMo12268t = ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i16 & 48) == 32) | interfaceC3048a.mo12268t(this.f33793e) | interfaceC3048a.mo12268t(this.f33794f);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(this.f33793e, i14, this.f33794f);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C6473e.m28130c(interfaceC53449i1, eGDSPillAttributes, i14, (Function1) objMo12199O, interfaceC3048a, (i17 << 3) & 896);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EGDSPillAttributes> list, InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f33785d = list;
            this.f33786e = interfaceC53449i1;
            this.f33787f = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            List<EGDSPillAttributes> list = this.f33785d;
            LazyRow.mo7967j(list.size(), null, new C89324b(list), C76975c.m241306c(-1091073711, true, new c(list, this.f33786e, this.f33787f)));
        }
    }

    /* compiled from: EGDSTeamSingleSelectPill.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.e$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSPillAttributes> f33795d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f33796e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f33797f;

        /* compiled from: EGDSTeamSingleSelectPill.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.e$c$a */
        public static final class a extends Lambda implements Function1<Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Integer> f33798d;

            /* renamed from: e */
            public final /* synthetic */ int f33799e;

            /* renamed from: f */
            public final /* synthetic */ Function1<Integer, Unit> f33800f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53449i1<Integer> interfaceC53449i1, int i14, Function1<? super Integer, Unit> function1) {
                super(1);
                this.f33798d = interfaceC53449i1;
                this.f33799e = i14;
                this.f33800f = function1;
            }

            /* renamed from: a */
            public final void m28135a(int i14) {
                this.f33798d.setValue(Integer.valueOf(this.f33799e));
                this.f33800f.invoke(Integer.valueOf(i14));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                m28135a(num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<EGDSPillAttributes> list, InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1) {
            super(2);
            this.f33795d = list;
            this.f33796e = interfaceC53449i1;
            this.f33797f = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(124837528, i14, -1, "com.expediagroup.egds.components.search_experience.composables.Content.<anonymous> (EGDSTeamSingleSelectPill.kt:143)");
            }
            List<EGDSPillAttributes> list = this.f33795d;
            InterfaceC53449i1<Integer> interfaceC53449i1 = this.f33796e;
            Function1<Integer, Unit> function1 = this.f33797f;
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                EGDSPillAttributes eGDSPillAttributes = (EGDSPillAttributes) obj;
                interfaceC3048a.mo12271u(1366781685);
                boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53449i1) | interfaceC3048a.mo12283y(i15) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(interfaceC53449i1, i15, function1);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C6473e.m28130c(interfaceC53449i1, eGDSPillAttributes, i15, (Function1) objMo12199O, interfaceC3048a, 0);
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamSingleSelectPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.e$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f33801d;

        /* renamed from: e */
        public final /* synthetic */ float f33802e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC8147c f33803f;

        /* renamed from: g */
        public final /* synthetic */ List<EGDSPillAttributes> f33804g;

        /* renamed from: h */
        public final /* synthetic */ int f33805h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Integer, Unit> f33806i;

        /* renamed from: j */
        public final /* synthetic */ int f33807j;

        /* renamed from: k */
        public final /* synthetic */ int f33808k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Modifier modifier, float f14, AbstractC8147c abstractC8147c, List<EGDSPillAttributes> list, int i14, Function1<? super Integer, Unit> function1, int i15, int i16) {
            super(2);
            this.f33801d = modifier;
            this.f33802e = f14;
            this.f33803f = abstractC8147c;
            this.f33804g = list;
            this.f33805h = i14;
            this.f33806i = function1;
            this.f33807j = i15;
            this.f33808k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6473e.m28128a(this.f33801d, this.f33802e, this.f33803f, this.f33804g, this.f33805h, this.f33806i, interfaceC3048a, C53512x1.m167679a(this.f33807j | 1), this.f33808k);
        }
    }

    /* compiled from: EGDSTeamSingleSelectPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.e$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f33809d;

        /* renamed from: e */
        public final /* synthetic */ float f33810e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC8147c f33811f;

        /* renamed from: g */
        public final /* synthetic */ List<EGDSPillAttributes> f33812g;

        /* renamed from: h */
        public final /* synthetic */ int f33813h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Integer, Unit> f33814i;

        /* renamed from: j */
        public final /* synthetic */ int f33815j;

        /* renamed from: k */
        public final /* synthetic */ int f33816k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Modifier modifier, float f14, AbstractC8147c abstractC8147c, List<EGDSPillAttributes> list, int i14, Function1<? super Integer, Unit> function1, int i15, int i16) {
            super(2);
            this.f33809d = modifier;
            this.f33810e = f14;
            this.f33811f = abstractC8147c;
            this.f33812g = list;
            this.f33813h = i14;
            this.f33814i = function1;
            this.f33815j = i15;
            this.f33816k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6473e.m28129b(this.f33809d, this.f33810e, this.f33811f, this.f33812g, this.f33813h, this.f33814i, interfaceC3048a, C53512x1.m167679a(this.f33815j | 1), this.f33816k);
        }
    }

    /* compiled from: EGDSTeamSingleSelectPill.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.search_experience.composables.EGDSTeamSingleSelectPillKt$SingleSelectPillContent$1$1", m123675f = "EGDSTeamSingleSelectPill.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: bf3.e$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f33817d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f33818e;

        /* renamed from: f */
        public final /* synthetic */ int f33819f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Integer> f33820g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<Boolean> interfaceC53449i1, int i14, InterfaceC53449i1<Integer> interfaceC53449i12, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f33818e = interfaceC53449i1;
            this.f33819f = i14;
            this.f33820g = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new f(this.f33818e, this.f33819f, this.f33820g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f33817d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f33818e.setValue(Boxing.m123669a(this.f33819f == this.f33820g.getValue().intValue()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamSingleSelectPill.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.e$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f33821d;

        /* renamed from: e */
        public final /* synthetic */ int f33822e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Integer> f33823f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Integer, Unit> f33824g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC53449i1<Boolean> interfaceC53449i1, int i14, InterfaceC53449i1<Integer> interfaceC53449i12, Function1<? super Integer, Unit> function1) {
            super(0);
            this.f33821d = interfaceC53449i1;
            this.f33822e = i14;
            this.f33823f = interfaceC53449i12;
            this.f33824g = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (!this.f33821d.getValue().booleanValue() && this.f33822e == this.f33823f.getValue().intValue()) {
                this.f33821d.setValue(Boolean.TRUE);
            } else if (this.f33821d.getValue().booleanValue()) {
                this.f33824g.invoke(Integer.valueOf(this.f33822e));
            }
        }
    }

    /* compiled from: EGDSTeamSingleSelectPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.e$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f33825d;

        /* renamed from: e */
        public final /* synthetic */ EGDSPillAttributes f33826e;

        /* renamed from: f */
        public final /* synthetic */ int f33827f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Integer, Unit> f33828g;

        /* renamed from: h */
        public final /* synthetic */ int f33829h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(InterfaceC53449i1<Integer> interfaceC53449i1, EGDSPillAttributes eGDSPillAttributes, int i14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f33825d = interfaceC53449i1;
            this.f33826e = eGDSPillAttributes;
            this.f33827f = i14;
            this.f33828g = function1;
            this.f33829h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6473e.m28130c(this.f33825d, this.f33826e, this.f33827f, this.f33828g, interfaceC3048a, C53512x1.m167679a(this.f33829h | 1));
        }
    }

    /* renamed from: a */
    public static final void m28128a(Modifier modifier, float f14, AbstractC8147c abstractC8147c, List<EGDSPillAttributes> list, int i14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        float f15;
        int i17;
        Object obj;
        int i18;
        float f16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1474217539);
        Modifier modifier2 = (i16 & 1) != 0 ? Modifier.INSTANCE : modifier;
        float fM134762p = (i16 & 2) != 0 ? C42759h.m134762p(0) : f14;
        AbstractC8147c abstractC8147c2 = (i16 & 4) != 0 ? AbstractC8147c.a.f41816d : abstractC8147c;
        int i19 = (i16 & 16) != 0 ? 0 : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1474217539, i15, -1, "com.expediagroup.egds.components.search_experience.composables.Content (EGDSTeamSingleSelectPill.kt:88)");
        }
        interfaceC3048aMo12172C.mo12271u(836044236);
        int i24 = (57344 & i15) ^ 24576;
        boolean z14 = (i24 > 16384 && interfaceC3048aMo12172C.mo12283y(i19)) || (i15 & 24576) == 16384;
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(Integer.valueOf(i19), null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(836046276);
        if (abstractC8147c2.getBordersEnabled()) {
            C18452r.m46347a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
        }
        interfaceC3048aMo12172C.mo12262r();
        if (abstractC8147c2.getScrollable()) {
            interfaceC3048aMo12172C.mo12271u(147776730);
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(836052343);
            boolean zMo12268t = ((i24 > 16384 && interfaceC3048aMo12172C.mo12283y(i19)) || (i15 & 24576) == 16384) | interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(lazyListStateM7737c, i19, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048aMo12172C, 70);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(C1998d1.m7350m(modifier2, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), 0.0f, 1, null), null, false, 3, null), "singleSelectPill");
            interfaceC3048aMo12172C.mo12271u(836065703);
            float fM134762p2 = C42759h.m134761m(fM134762p, m28133f(interfaceC3048aMo12172C, 0)) > 0 ? C42759h.m134762p(fM134762p - m28133f(interfaceC3048aMo12172C, 0)) : C42759h.m134762p(0);
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(fM134762p2, 0.0f, 0.0f, 0.0f, 14, null);
            obj = null;
            i17 = i19;
            f16 = 0.0f;
            f15 = fM134762p;
            i18 = 1;
            C2080b.m7740b(modifierM15206a, lazyListStateM7737c, interfaceC2006f1M7342e, false, abstractC8147c2.getCentered() ? C2008g.f10113a.m7421b() : C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), null, false, new b(list, interfaceC53449i1, function1), interfaceC3048aMo12172C, 196608, 200);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
        } else {
            f15 = fM134762p;
            i17 = i19;
            obj = null;
            i18 = 1;
            f16 = 0.0f;
            interfaceC3048aMo12172C.mo12271u(149061215);
            C18518c c18518c = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            FlowKt.m49506c(C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(C1998d1.m7350m(modifier2, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i25), 1, null), 0.0f, 1, null), null, false, 3, null), "singleSelectPill"), null, abstractC8147c2.getCentered() ? EnumC18766c.f61134e : EnumC18766c.f61135f, c18518c.m48112A5(interfaceC3048aMo12172C, i25), null, c18518c.m48112A5(interfaceC3048aMo12172C, i25), null, C76975c.m241308e(124837528, true, new c(list, interfaceC53449i1, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582912, 82);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
        }
        if (abstractC8147c2.getBordersEnabled()) {
            C18452r.m46347a(C2043r1.m7573h(Modifier.INSTANCE, f16, i18, obj), interfaceC3048a2, 6);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(modifier2, f15, abstractC8147c2, list, i17, function1, i15, i16));
        }
    }

    /* renamed from: b */
    public static final void m28129b(Modifier modifier, float f14, AbstractC8147c abstractC8147c, @NotNull List<EGDSPillAttributes> pills, int i14, @NotNull Function1<? super Integer, Unit> onPillSelected, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Intrinsics.checkNotNullParameter(pills, "pills");
        Intrinsics.checkNotNullParameter(onPillSelected, "onPillSelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-62752815);
        Modifier modifier2 = (i16 & 1) != 0 ? Modifier.INSTANCE : modifier;
        AbstractC8147c abstractC8147c2 = (i16 & 4) != 0 ? AbstractC8147c.a.f41816d : abstractC8147c;
        int i17 = (i16 & 16) != 0 ? 0 : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-62752815, i15, -1, "com.expediagroup.egds.components.search_experience.composables.EGDSTeamSingleSelectPill (EGDSTeamSingleSelectPill.kt:52)");
        }
        m28128a(modifier2, f14, abstractC8147c2, pills, i17, onPillSelected, interfaceC3048aMo12172C, (i15 & 14) | 4096 | (i15 & 112) | (i15 & 896) | (57344 & i15) | (458752 & i15), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(modifier2, f14, abstractC8147c2, pills, i17, onPillSelected, i15, i16));
        }
    }

    /* renamed from: c */
    public static final void m28130c(InterfaceC53449i1<Integer> interfaceC53449i1, EGDSPillAttributes eGDSPillAttributes, int i14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1528589639);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(eGDSPillAttributes) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1528589639, i16, -1, "com.expediagroup.egds.components.search_experience.composables.SingleSelectPillContent (EGDSTeamSingleSelectPill.kt:167)");
            }
            interfaceC3048aMo12172C.mo12271u(-959376700);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Integer value = interfaceC53449i1.getValue();
            interfaceC3048aMo12172C.mo12271u(-959373412);
            int i17 = i16 & 896;
            int i18 = i16 & 14;
            boolean z14 = (i17 == 256) | (i18 == 4);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new f(interfaceC53449i12, i14, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(value, (Function2) objMo12199O2, interfaceC3048aMo12172C, 64);
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, m28133f(interfaceC3048aMo12172C, 0), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12271u(-959365728);
            boolean z15 = (i17 == 256) | (i18 == 4) | ((i16 & 7168) == 2048);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new g(interfaceC53449i12, i14, interfaceC53449i1, function1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18439k0.m46045d(eGDSPillAttributes, modifierM7350m, (Function0) objMo12199O3, interfaceC53449i12, false, null, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 3072, 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(interfaceC53449i1, eGDSPillAttributes, i14, function1, i15));
        }
    }

    @JvmName
    /* renamed from: f */
    public static final float m28133f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1779057852);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1779057852, i14, -1, "com.expediagroup.egds.components.search_experience.composables.<get-PillHorizontalPadding> (EGDSTeamSingleSelectPill.kt:42)");
        }
        float fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48517z5;
    }
}
