package fa3;

import ac3.C0654b;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.lazy.grid.C2109h;
import androidx.compose.foundation.lazy.grid.C2112i0;
import androidx.compose.foundation.lazy.grid.InterfaceC2097b;
import androidx.compose.foundation.lazy.grid.InterfaceC2100c0;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bc3.C6361b;
import bc3.CalendarScrollRequest;
import com.appsflyer.attribution.RequestError;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.calendar.month.C18417a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ec3.InterfaceC24583d;
import java.time.YearMonth;
import java.util.List;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;

/* compiled from: EGDSCalendarGrid.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a9\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lec3/d;", "selectionState", "Lzb3/e;", "calendarAttributes", "Lzb3/g;", "dates", "Lbc3/b;", "scroller", "", "b", "(Landroidx/compose/ui/Modifier;Lec3/d;Lzb3/e;Lzb3/g;Lbc3/b;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "lazyGridState", "", "monthsAmount", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbc3/b;Landroidx/compose/foundation/lazy/grid/LazyGridState;ILandroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fa3.a */
/* loaded from: classes7.dex */
public final class C26703a {

    /* compiled from: EGDSCalendarGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.calendar.layouts.EGDSCalendarGridKt$ConsumeScrollRequests$1$1", m123675f = "EGDSCalendarGrid.kt", m123676l = {72}, m123677m = "invokeSuspend")
    /* renamed from: fa3.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97553d;

        /* renamed from: e */
        public final /* synthetic */ C6361b f97554e;

        /* renamed from: f */
        public final /* synthetic */ LazyGridState f97555f;

        /* renamed from: g */
        public final /* synthetic */ int f97556g;

        /* compiled from: EGDSCalendarGrid.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lbc3/a;", "scrollRequest", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbc3/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: fa3.a$a$a, reason: collision with other inner class name */
        public static final class C89683a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ LazyGridState f97557d;

            /* renamed from: e */
            public final /* synthetic */ int f97558e;

            public C89683a(LazyGridState lazyGridState, int i14) {
                this.f97557d = lazyGridState;
                this.f97558e = i14;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull CalendarScrollRequest calendarScrollRequest, @NotNull Continuation<? super Unit> continuation) {
                Integer numM123672d = Boxing.m123672d(calendarScrollRequest.getTargetIndex());
                int i14 = this.f97558e;
                int iIntValue = numM123672d.intValue();
                if (iIntValue < 0 || iIntValue >= i14) {
                    numM123672d = null;
                }
                if (numM123672d == null) {
                    return Unit.f159932a;
                }
                int iIntValue2 = numM123672d.intValue();
                int scrollOffset = calendarScrollRequest.getScrollOffset();
                if (calendarScrollRequest.getIsAnimated()) {
                    Object objM7783f = this.f97557d.m7783f(iIntValue2, scrollOffset, continuation);
                    return objM7783f == C23268a.m68194g() ? objM7783f : Unit.f159932a;
                }
                Object objM7780C = this.f97557d.m7780C(iIntValue2, scrollOffset, continuation);
                return objM7780C == C23268a.m68194g() ? objM7780C : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6361b c6361b, LazyGridState lazyGridState, int i14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f97554e = c6361b;
            this.f97555f = lazyGridState;
            this.f97556g = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f97554e, this.f97555f, this.f97556g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f97553d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C6361b c6361b = this.f97554e;
                C89683a c89683a = new C89683a(this.f97555f, this.f97556g);
                this.f97553d = 1;
                if (c6361b.m27723a(c89683a, this) == objM68194g) {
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

    /* compiled from: EGDSCalendarGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: fa3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C6361b f97559d;

        /* renamed from: e */
        public final /* synthetic */ LazyGridState f97560e;

        /* renamed from: f */
        public final /* synthetic */ int f97561f;

        /* renamed from: g */
        public final /* synthetic */ int f97562g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C6361b c6361b, LazyGridState lazyGridState, int i14, int i15) {
            super(2);
            this.f97559d = c6361b;
            this.f97560e = lazyGridState;
            this.f97561f = i14;
            this.f97562g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C26703a.m79185a(this.f97559d, this.f97560e, this.f97561f, interfaceC3048a, C53512x1.m167679a(this.f97562g | 1));
        }
    }

    /* compiled from: EGDSCalendarGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.calendar.layouts.EGDSCalendarGridKt$EGDSCalendarGrid$1$1", m123675f = "EGDSCalendarGrid.kt", m123676l = {RequestError.NO_DEV_KEY}, m123677m = "invokeSuspend")
    /* renamed from: fa3.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97563d;

        /* renamed from: e */
        public final /* synthetic */ LazyGridState f97564e;

        /* renamed from: f */
        public final /* synthetic */ C6361b f97565f;

        /* compiled from: EGDSCalendarGrid.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: fa3.a$c$a */
        public static final class a extends Lambda implements Function0<Integer> {

            /* renamed from: d */
            public final /* synthetic */ LazyGridState f97566d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyGridState lazyGridState) {
                super(0);
                this.f97566d = lazyGridState;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(this.f97566d.m7788l());
            }
        }

        /* compiled from: EGDSCalendarGrid.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: fa3.a$c$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C6361b f97567d;

            public b(C6361b c6361b) {
                this.f97567d = c6361b;
            }

            /* renamed from: a */
            public final Object m79189a(int i14, @NotNull Continuation<? super Unit> continuation) {
                this.f97567d.m27724b(i14);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m79189a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LazyGridState lazyGridState, C6361b c6361b, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f97564e = lazyGridState;
            this.f97565f = c6361b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f97564e, this.f97565f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f97563d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new a(this.f97564e)));
                b bVar = new b(this.f97565f);
                this.f97563d = 1;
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCalendarGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/c0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/c0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: fa3.a$d */
    public static final class d extends Lambda implements Function1<InterfaceC2100c0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarDates f97568d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f97569e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f97570f;

        /* compiled from: LazyGridDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: fa3.a$d$b */
        public static final class b extends Lambda implements Function1 {

            /* renamed from: d */
            public static final b f97572d = new b();

            public b() {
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
        /* renamed from: fa3.a$d$c */
        public static final class c extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f97573d;

            /* renamed from: e */
            public final /* synthetic */ List f97574e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Function1 function1, List list) {
                super(1);
                this.f97573d = function1;
                this.f97574e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            @NotNull
            public final Object invoke(int i14) {
                return this.f97573d.invoke(this.f97574e.get(i14));
            }
        }

        /* compiled from: LazyGridDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: fa3.a$d$d, reason: collision with other inner class name */
        public static final class C89684d extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f97575d;

            /* renamed from: e */
            public final /* synthetic */ List f97576e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89684d(Function1 function1, List list) {
                super(1);
                this.f97575d = function1;
                this.f97576e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f97575d.invoke(this.f97576e.get(i14));
            }
        }

        /* compiled from: LazyGridDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/grid/o;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/o;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: fa3.a$d$e */
        public static final class e extends Lambda implements Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f97577d;

            /* renamed from: e */
            public final /* synthetic */ EGDSCalendarAttributes f97578e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC24583d f97579f;

            /* renamed from: g */
            public final /* synthetic */ EGDSCalendarDates f97580g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(List list, EGDSCalendarAttributes eGDSCalendarAttributes, InterfaceC24583d interfaceC24583d, EGDSCalendarDates eGDSCalendarDates) {
                super(4);
                this.f97577d = list;
                this.f97578e = eGDSCalendarAttributes;
                this.f97579f = interfaceC24583d;
                this.f97580g = eGDSCalendarDates;
            }

            /* renamed from: a */
            public final void m79191a(@NotNull InterfaceC2119o interfaceC2119o, int i14, InterfaceC3048a interfaceC3048a, int i15) {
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
                YearMonth yearMonth = (YearMonth) this.f97577d.get(i14);
                interfaceC3048a.mo12271u(-954917483);
                C18417a.m45822a(yearMonth, this.f97578e, this.f97579f, this.f97580g, null, false, interfaceC3048a, 4104, 48);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m79191a(interfaceC2119o, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EGDSCalendarDates eGDSCalendarDates, EGDSCalendarAttributes eGDSCalendarAttributes, InterfaceC24583d interfaceC24583d) {
            super(1);
            this.f97568d = eGDSCalendarDates;
            this.f97569e = eGDSCalendarAttributes;
            this.f97570f = interfaceC24583d;
        }

        /* renamed from: a */
        public final void m79190a(@NotNull InterfaceC2100c0 LazyVerticalGrid) {
            Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
            List<YearMonth> listM273300a = this.f97568d.m273300a();
            a aVar = new PropertyReference1Impl() { // from class: fa3.a.d.a
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return C0654b.m2071a((YearMonth) obj);
                }
            };
            EGDSCalendarAttributes eGDSCalendarAttributes = this.f97569e;
            InterfaceC24583d interfaceC24583d = this.f97570f;
            EGDSCalendarDates eGDSCalendarDates = this.f97568d;
            LazyVerticalGrid.mo7827i(listM273300a.size(), aVar != null ? new c(aVar, listM273300a) : null, null, new C89684d(b.f97572d, listM273300a), C76975c.m241306c(699646206, true, new e(listM273300a, eGDSCalendarAttributes, interfaceC24583d, eGDSCalendarDates)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2100c0 interfaceC2100c0) {
            m79190a(interfaceC2100c0);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCalendarGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: fa3.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f97581d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f97582e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarAttributes f97583f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarDates f97584g;

        /* renamed from: h */
        public final /* synthetic */ C6361b f97585h;

        /* renamed from: i */
        public final /* synthetic */ int f97586i;

        /* renamed from: j */
        public final /* synthetic */ int f97587j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Modifier modifier, InterfaceC24583d interfaceC24583d, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarDates eGDSCalendarDates, C6361b c6361b, int i14, int i15) {
            super(2);
            this.f97581d = modifier;
            this.f97582e = interfaceC24583d;
            this.f97583f = eGDSCalendarAttributes;
            this.f97584g = eGDSCalendarDates;
            this.f97585h = c6361b;
            this.f97586i = i14;
            this.f97587j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C26703a.m79186b(this.f97581d, this.f97582e, this.f97583f, this.f97584g, this.f97585h, interfaceC3048a, C53512x1.m167679a(this.f97586i | 1), this.f97587j);
        }
    }

    /* renamed from: a */
    public static final void m79185a(@NotNull C6361b scroller, @NotNull LazyGridState lazyGridState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(scroller, "scroller");
        Intrinsics.checkNotNullParameter(lazyGridState, "lazyGridState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(296398462);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(scroller) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(lazyGridState) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(296398462, i16, -1, "com.expediagroup.egds.components.core.composables.calendar.layouts.ConsumeScrollRequests (EGDSCalendarGrid.kt:69)");
            }
            interfaceC3048aMo12172C.mo12271u(-108680612);
            int i17 = i16 & 14;
            boolean z14 = (i17 == 4) | ((i16 & 896) == 256);
            int i18 = i16 & 112;
            boolean z15 = z14 | (i18 == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(scroller, lazyGridState, i14, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167426f(scroller, lazyGridState, (Function2) objMo12199O, interfaceC3048aMo12172C, i17 | 512 | i18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(scroller, lazyGridState, i14, i15));
        }
    }

    /* renamed from: b */
    public static final void m79186b(Modifier modifier, @NotNull InterfaceC24583d selectionState, @NotNull EGDSCalendarAttributes calendarAttributes, @NotNull EGDSCalendarDates dates, @NotNull C6361b scroller, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(dates, "dates");
        Intrinsics.checkNotNullParameter(scroller, "scroller");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(200697712);
        Modifier modifier2 = (i15 & 1) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(200697712, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.layouts.EGDSCalendarGrid (EGDSCalendarGrid.kt:31)");
        }
        LazyGridState lazyGridStateM7875b = C2112i0.m7875b(C41123b.m123969g(calendarAttributes.getStartingMonthIndex(), 0), 0, interfaceC3048aMo12172C, 0, 2);
        m79185a(scroller, lazyGridStateM7875b, dates.m273300a().size(), interfaceC3048aMo12172C, (i14 >> 12) & 14);
        interfaceC3048aMo12172C.mo12271u(-23454935);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(lazyGridStateM7875b) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048aMo12172C.mo12268t(scroller)) || (i14 & 24576) == 16384);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new c(lazyGridStateM7875b, scroller, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        C90423g0.m167427g(lazyGridStateM7875b, (Function2) objMo12199O, interfaceC3048aMo12172C, 64);
        InterfaceC2097b interfaceC2097bMo2065b = calendarAttributes.getColumns().mo2065b();
        C2008g c2008g = C2008g.f10113a;
        C18518c c18518c = C18518c.f60317a;
        int i16 = C18518c.f60318b;
        C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48472u0(interfaceC3048aMo12172C, i16));
        C2008g.f fVarM7434o2 = c2008g.m7434o(c18518c.m48464t0(interfaceC3048aMo12172C, i16));
        Modifier modifier3 = modifier2;
        C2109h.m7850a(interfaceC2097bMo2065b, C3519q2.m15206a(modifier2, "CalendarComponent"), lazyGridStateM7875b, C1998d1.m7342e(0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 7, null), false, fVarM7434o, fVarM7434o2, null, false, new d(dates, calendarAttributes, selectionState), interfaceC3048aMo12172C, 0, 400);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(modifier3, selectionState, calendarAttributes, dates, scroller, i14, i15));
        }
    }
}
