package ec3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cc3.EnumC7844b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dc3.C21614a;
import dc3.InterfaceC21615b;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;

/* compiled from: SelectionState.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a»\u0001\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u000028\b\u0002\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t2>\b\u0002\u0010\u0014\u001a8\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00000\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"", "selectable", "Lec3/c;", "initialSelection", "Lcc3/b;", "selectionMode", "Ldc3/b;", "calculationStrategy", "isStartEndRangeSameDateEnabled", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "oldSelection", "newSelection", "", "onSelectionChanged", "Ljava/time/LocalDate;", "selectedDate", "", "newSelectedDates", "confirmSelectionChange", "Lec3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLec3/c;Lcc3/b;Ldc3/b;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)Lec3/d;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ec3.e */
/* loaded from: classes7.dex */
public final class C24584e {

    /* compiled from: SelectionState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ec3.e$a */
    public static final class a extends Lambda implements Function2<Selection, Selection, Unit> {

        /* renamed from: d */
        public static final a f87581d = new a();

        public a() {
            super(2);
        }

        /* renamed from: a */
        public final void m72625a(@NotNull Selection selection, @NotNull Selection selection2) {
            Intrinsics.checkNotNullParameter(selection, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(selection2, "<anonymous parameter 1>");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Selection selection, Selection selection2) {
            m72625a(selection, selection2);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ec3.e$b */
    public static final class b extends Lambda implements Function2<LocalDate, List<? extends LocalDate>, Boolean> {

        /* renamed from: d */
        public static final b f87582d = new b();

        public b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull LocalDate localDate, @NotNull List<LocalDate> list) {
            Intrinsics.checkNotNullParameter(localDate, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(list, "<anonymous parameter 1>");
            return Boolean.TRUE;
        }
    }

    /* compiled from: SelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lec3/a;", "g", "()Lec3/a;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ec3.e$c */
    public static final class c extends Lambda implements Function0<C24580a> {

        /* renamed from: d */
        public final /* synthetic */ Selection f87583d;

        /* renamed from: e */
        public final /* synthetic */ EnumC7844b f87584e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC21615b f87585f;

        /* renamed from: g */
        public final /* synthetic */ boolean f87586g;

        /* renamed from: h */
        public final /* synthetic */ Function2<Selection, Selection, Unit> f87587h;

        /* renamed from: i */
        public final /* synthetic */ Function2<LocalDate, List<LocalDate>, Boolean> f87588i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Selection selection, EnumC7844b enumC7844b, InterfaceC21615b interfaceC21615b, boolean z14, Function2<? super Selection, ? super Selection, Unit> function2, Function2<? super LocalDate, ? super List<LocalDate>, Boolean> function22) {
            super(0);
            this.f87583d = selection;
            this.f87584e = enumC7844b;
            this.f87585f = interfaceC21615b;
            this.f87586g = z14;
            this.f87587h = function2;
            this.f87588i = function22;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C24580a invoke() {
            return new C24580a(this.f87583d, this.f87584e, this.f87585f, this.f87586g, this.f87587h, this.f87588i);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC24583d m72624a(boolean z14, Selection selection, EnumC7844b enumC7844b, InterfaceC21615b interfaceC21615b, boolean z15, Function2<? super Selection, ? super Selection, Unit> function2, Function2<? super LocalDate, ? super List<LocalDate>, Boolean> function22, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC24583d interfaceC24583d;
        interfaceC3048a.mo12271u(-1310447909);
        boolean z16 = true;
        boolean z17 = (i15 & 1) != 0 ? true : z14;
        Selection selection2 = (i15 & 2) != 0 ? new Selection(null, false, 3, null) : selection;
        EnumC7844b enumC7844b2 = (i15 & 4) != 0 ? EnumC7844b.f40264f : enumC7844b;
        InterfaceC21615b interfaceC21615b2 = (i15 & 8) != 0 ? C21614a.f74754d : interfaceC21615b;
        boolean z18 = (i15 & 16) != 0 ? false : z15;
        Function2<? super Selection, ? super Selection, Unit> function23 = (i15 & 32) != 0 ? a.f87581d : function2;
        Function2<? super LocalDate, ? super List<LocalDate>, Boolean> function24 = (i15 & 64) != 0 ? b.f87582d : function22;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1310447909, i14, -1, "com.expediagroup.egds.components.core.model.calendar.selection.state.rememberSelectionState (SelectionState.kt:42)");
        }
        if (z17) {
            Object[] objArr = {selection2, enumC7844b2, Boolean.valueOf(z18), function24, interfaceC21615b2, function23};
            InterfaceC81233k<C24580a, Object> interfaceC81233kM72618a = C24580a.INSTANCE.m72618a(function24, function23);
            interfaceC3048a.mo12271u(1780497563);
            boolean z19 = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(selection2)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(enumC7844b2)) || (i14 & 384) == 256) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(interfaceC21615b2)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12274v(z18)) || (i14 & 24576) == 16384) | ((((458752 & i14) ^ 196608) > 131072 && interfaceC3048a.mo12268t(function23)) || (i14 & 196608) == 131072);
            if ((((3670016 & i14) ^ 1572864) <= 1048576 || !interfaceC3048a.mo12268t(function24)) && (i14 & 1572864) != 1048576) {
                z16 = false;
            }
            boolean z24 = z19 | z16;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z24 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(selection2, enumC7844b2, interfaceC21615b2, z18, function23, function24);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            interfaceC24583d = (InterfaceC24583d) C81225c.m256795d(objArr, interfaceC81233kM72618a, null, (Function0) objMo12199O, interfaceC3048a, 72, 4);
        } else {
            interfaceC24583d = C24581b.f87576a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC24583d;
    }
}
