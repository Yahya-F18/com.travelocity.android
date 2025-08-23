package fa3;

import ac3.C0654b;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.lazy.grid.C2109h;
import androidx.compose.foundation.lazy.grid.C2112i0;
import androidx.compose.foundation.lazy.grid.InterfaceC2097b;
import androidx.compose.foundation.lazy.grid.InterfaceC2100c0;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bc3.C6361b;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.calendar.month.EGDSStretchyMonthKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ec3.InterfaceC24583d;
import java.time.YearMonth;
import java.util.List;
import ju3.C38171b;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;

/* compiled from: EGDSCalendarStretchyGrid.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a2\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lec3/d;", "selectionState", "Lzb3/e;", "calendarAttributes", "Lzb3/g;", "dates", "Lbc3/b;", "scroller", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lec3/d;Lzb3/e;Lzb3/g;Lbc3/b;Landroidx/compose/runtime/a;II)V", "Ll2/b;", "constraints", "Ll2/h;", "bottomPadding", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLzb3/e;Lzb3/g;FLandroidx/compose/runtime/a;I)F", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fa3.b */
/* loaded from: classes7.dex */
public final class C26704b {

    /* compiled from: EGDSCalendarStretchyGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.calendar.layouts.EGDSCalendarStretchyGridKt$EGDSCalendarStretchyGrid$1$1", m123675f = "EGDSCalendarStretchyGrid.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
    /* renamed from: fa3.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97588d;

        /* renamed from: e */
        public final /* synthetic */ LazyGridState f97589e;

        /* renamed from: f */
        public final /* synthetic */ C6361b f97590f;

        /* compiled from: EGDSCalendarStretchyGrid.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: fa3.b$a$a, reason: collision with other inner class name */
        public static final class C89685a extends Lambda implements Function0<Integer> {

            /* renamed from: d */
            public final /* synthetic */ LazyGridState f97591d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89685a(LazyGridState lazyGridState) {
                super(0);
                this.f97591d = lazyGridState;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(this.f97591d.m7788l());
            }
        }

        /* compiled from: EGDSCalendarStretchyGrid.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: fa3.b$a$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C6361b f97592d;

            public b(C6361b c6361b) {
                this.f97592d = c6361b;
            }

            /* renamed from: a */
            public final Object m79196a(int i14, @NotNull Continuation<? super Unit> continuation) {
                this.f97592d.m27724b(i14);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m79196a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LazyGridState lazyGridState, C6361b c6361b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f97589e = lazyGridState;
            this.f97590f = c6361b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f97589e, this.f97590f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f97588d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new C89685a(this.f97589e)));
                b bVar = new b(this.f97590f);
                this.f97588d = 1;
                if (interfaceC5604iM25707t.collect(bVar, this) == objM68194g) {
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

    /* compiled from: EGDSCalendarStretchyGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: fa3.b$b */
    public static final class b extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f97593d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarDates f97594e;

        /* renamed from: f */
        public final /* synthetic */ LazyGridState f97595f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC24583d f97596g;

        /* compiled from: EGDSCalendarStretchyGrid.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/c0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/c0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: fa3.b$b$a */
        public static final class a extends Lambda implements Function1<InterfaceC2100c0, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EGDSCalendarDates f97597d;

            /* renamed from: e */
            public final /* synthetic */ float f97598e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC24583d f97599f;

            /* renamed from: g */
            public final /* synthetic */ EGDSCalendarAttributes f97600g;

            /* compiled from: LazyGridDsl.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: fa3.b$b$a$b, reason: collision with other inner class name */
            public static final class C89687b extends Lambda implements Function1 {

                /* renamed from: d */
                public static final C89687b f97602d = new C89687b();

                public C89687b() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((YearMonth) obj);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(YearMonth yearMonth) {
                    return null;
                }
            }

            /* compiled from: LazyGridDsl.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: fa3.b$b$a$c */
            public static final class c extends Lambda implements Function1<Integer, Object> {

                /* renamed from: d */
                public final /* synthetic */ Function1 f97603d;

                /* renamed from: e */
                public final /* synthetic */ List f97604e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Function1 function1, List list) {
                    super(1);
                    this.f97603d = function1;
                    this.f97604e = list;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                @NotNull
                public final Object invoke(int i14) {
                    return this.f97603d.invoke(this.f97604e.get(i14));
                }
            }

            /* compiled from: LazyGridDsl.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: fa3.b$b$a$d */
            public static final class d extends Lambda implements Function1<Integer, Object> {

                /* renamed from: d */
                public final /* synthetic */ Function1 f97605d;

                /* renamed from: e */
                public final /* synthetic */ List f97606e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(Function1 function1, List list) {
                    super(1);
                    this.f97605d = function1;
                    this.f97606e = list;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i14) {
                    return this.f97605d.invoke(this.f97606e.get(i14));
                }
            }

            /* compiled from: LazyGridDsl.kt */
            @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/grid/o;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/o;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: fa3.b$b$a$e */
            public static final class e extends Lambda implements Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List f97607d;

                /* renamed from: e */
                public final /* synthetic */ float f97608e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC24583d f97609f;

                /* renamed from: g */
                public final /* synthetic */ EGDSCalendarAttributes f97610g;

                /* renamed from: h */
                public final /* synthetic */ EGDSCalendarDates f97611h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(List list, float f14, InterfaceC24583d interfaceC24583d, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarDates eGDSCalendarDates) {
                    super(4);
                    this.f97607d = list;
                    this.f97608e = f14;
                    this.f97609f = interfaceC24583d;
                    this.f97610g = eGDSCalendarAttributes;
                    this.f97611h = eGDSCalendarDates;
                }

                /* renamed from: a */
                public final void m79199a(@NotNull InterfaceC2119o interfaceC2119o, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                    int i16;
                    if ((i15 & 6) == 0) {
                        i16 = (interfaceC3048a.mo12268t(interfaceC2119o) ? 4 : 2) | i15;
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
                        C3049b.m12472S(699646206, i16, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:464)");
                    }
                    YearMonth yearMonth = (YearMonth) this.f97607d.get(i14);
                    interfaceC3048a.mo12271u(1774595332);
                    EGDSStretchyMonthKt.m45818a(yearMonth, this.f97609f, this.f97610g, this.f97611h, C2043r1.m7576k(Modifier.INSTANCE, this.f97608e, 0.0f, 2, null), false, interfaceC3048a, 4104, 32);
                    interfaceC3048a.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                    m79199a(interfaceC2119o, num.intValue(), interfaceC3048a, num2.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EGDSCalendarDates eGDSCalendarDates, float f14, InterfaceC24583d interfaceC24583d, EGDSCalendarAttributes eGDSCalendarAttributes) {
                super(1);
                this.f97597d = eGDSCalendarDates;
                this.f97598e = f14;
                this.f97599f = interfaceC24583d;
                this.f97600g = eGDSCalendarAttributes;
            }

            /* renamed from: a */
            public final void m79198a(@NotNull InterfaceC2100c0 LazyVerticalGrid) {
                Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
                List<YearMonth> listM273300a = this.f97597d.m273300a();
                C89686a c89686a = new PropertyReference1Impl() { // from class: fa3.b.b.a.a
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return C0654b.m2071a((YearMonth) obj);
                    }
                };
                float f14 = this.f97598e;
                InterfaceC24583d interfaceC24583d = this.f97599f;
                EGDSCalendarAttributes eGDSCalendarAttributes = this.f97600g;
                EGDSCalendarDates eGDSCalendarDates = this.f97597d;
                LazyVerticalGrid.mo7827i(listM273300a.size(), c89686a != null ? new c(c89686a, listM273300a) : null, null, new d(C89687b.f97602d, listM273300a), C76975c.m241306c(699646206, true, new e(listM273300a, f14, interfaceC24583d, eGDSCalendarAttributes, eGDSCalendarDates)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2100c0 interfaceC2100c0) {
                m79198a(interfaceC2100c0);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarDates eGDSCalendarDates, LazyGridState lazyGridState, InterfaceC24583d interfaceC24583d) {
            super(3);
            this.f97593d = eGDSCalendarAttributes;
            this.f97594e = eGDSCalendarDates;
            this.f97595f = lazyGridState;
            this.f97596g = interfaceC24583d;
        }

        /* renamed from: a */
        public final void m79197a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1173587234, i15, -1, "com.expediagroup.egds.components.core.composables.calendar.layouts.EGDSCalendarStretchyGrid.<anonymous> (EGDSCalendarStretchyGrid.kt:50)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48517z5 = c18518c.m48517z5(interfaceC3048a, i16);
            float fM79194c = C26704b.m79194c(BoxWithConstraints.getConstraints(), this.f97593d, this.f97594e, fM48517z5, interfaceC3048a, 512);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "CalendarComponent");
            InterfaceC2097b interfaceC2097bMo2065b = this.f97593d.getColumns().mo2065b();
            C2008g c2008g = C2008g.f10113a;
            C2109h.m7850a(interfaceC2097bMo2065b, modifierM15206a, this.f97595f, C1998d1.m7342e(0.0f, 0.0f, 0.0f, fM48517z5, 7, null), false, c2008g.m7434o(c18518c.m48472u0(interfaceC3048a, i16)), c2008g.m7434o(c18518c.m48464t0(interfaceC3048a, i16)), null, false, new a(this.f97594e, fM79194c, this.f97596g, this.f97593d), interfaceC3048a, 48, 400);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m79197a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCalendarStretchyGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: fa3.b$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f97612d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f97613e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarAttributes f97614f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarDates f97615g;

        /* renamed from: h */
        public final /* synthetic */ C6361b f97616h;

        /* renamed from: i */
        public final /* synthetic */ int f97617i;

        /* renamed from: j */
        public final /* synthetic */ int f97618j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Modifier modifier, InterfaceC24583d interfaceC24583d, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarDates eGDSCalendarDates, C6361b c6361b, int i14, int i15) {
            super(2);
            this.f97612d = modifier;
            this.f97613e = interfaceC24583d;
            this.f97614f = eGDSCalendarAttributes;
            this.f97615g = eGDSCalendarDates;
            this.f97616h = c6361b;
            this.f97617i = i14;
            this.f97618j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C26704b.m79192a(this.f97612d, this.f97613e, this.f97614f, this.f97615g, this.f97616h, interfaceC3048a, C53512x1.m167679a(this.f97617i | 1), this.f97618j);
        }
    }

    /* renamed from: a */
    public static final void m79192a(Modifier modifier, @NotNull InterfaceC24583d selectionState, @NotNull EGDSCalendarAttributes calendarAttributes, @NotNull EGDSCalendarDates dates, @NotNull C6361b scroller, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(dates, "dates");
        Intrinsics.checkNotNullParameter(scroller, "scroller");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(710206472);
        if ((i15 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        Modifier modifier2 = modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(710206472, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.layouts.EGDSCalendarStretchyGrid (EGDSCalendarStretchyGrid.kt:37)");
        }
        LazyGridState lazyGridStateM7875b = C2112i0.m7875b(0, 0, interfaceC3048aMo12172C, 0, 3);
        C26703a.m79185a(scroller, lazyGridStateM7875b, dates.m273300a().size(), interfaceC3048aMo12172C, (i14 >> 12) & 14);
        interfaceC3048aMo12172C.mo12271u(791304797);
        boolean zMo12268t = ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048aMo12172C.mo12268t(scroller)) || (i14 & 24576) == 16384) | interfaceC3048aMo12172C.mo12268t(lazyGridStateM7875b);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(lazyGridStateM7875b, scroller, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        C90423g0.m167427g(lazyGridStateM7875b, (Function2) objMo12199O, interfaceC3048aMo12172C, 64);
        C2027m.m7517a(C2043r1.m7571f(modifier2, 0.0f, 1, null), null, false, C76975c.m241308e(-1173587234, true, new b(calendarAttributes, dates, lazyGridStateM7875b, selectionState), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(modifier2, selectionState, calendarAttributes, dates, scroller, i14, i15));
        }
    }

    /* renamed from: c */
    public static final float m79194c(long j14, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarDates eGDSCalendarDates, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1236371849);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1236371849, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.layouts.calculateMonthMinHeight (EGDSCalendarStretchyGrid.kt:82)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        interfaceC3048a.mo12271u(692964628);
        List<Integer> listMo2064a = eGDSCalendarAttributes.getColumns().mo2064a(interfaceC42755d, C42753b.m134727l(j14), interfaceC42755d.mo6757S0(C18518c.f60317a.m48464t0(interfaceC3048a, C18518c.f60318b)), eGDSCalendarDates.m273300a().size());
        interfaceC3048a.mo12262r();
        float fMo6764w = interfaceC42755d.mo6764w(C41123b.m123969g(C38171b.m114355d(((C42753b.m134728m(j14) - (interfaceC42755d.mo6757S0(r1.m48472u0(interfaceC3048a, r2)) * (r7 - 1))) - interfaceC42755d.mo6757S0(f14)) / CollectionsKt.m123335i0(eGDSCalendarDates.m273300a(), listMo2064a.size()).size()), 0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo6764w;
    }
}
