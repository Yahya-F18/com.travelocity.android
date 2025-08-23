package ab3;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import jd3.C36537t;
import jd3.CellTemplate;
import jd3.EGDSTableAttributes;
import jd3.EGDSTableCellAttributes;
import jd3.EGDSTableDataItem;
import jd3.EGDSTableHeaderItem;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import pc3.EnumC59867a;

/* compiled from: EGDSTableCellTemplates.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u000f\u001a\u00020\u000e2'\u0010\u000b\u001a#\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010Jh\u0010\u0018\u001a[\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0015\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lab3/c;", "", "<init>", "()V", "Lkotlin/Function1;", "Ljd3/j;", "Lkotlin/ParameterName;", "name", "dataItem", "Lkotlin/Function0;", "", "template", "Ljd3/h;", "cellAttributes", "Ljd3/c;", "h", "(Lkotlin/jvm/functions/Function1;Ljd3/h;Landroidx/compose/runtime/a;I)Ljd3/c;", "Lkotlin/Function3;", "Ljd3/l;", "headerItem", "Ljd3/t;", "stateHolder", "Lw1/a;", "selectionCallBack", "d", "()Lkotlin/jvm/functions/Function3;", "g", "(Ljd3/l;Ljd3/t;Landroidx/compose/runtime/a;I)V", "e", PhoneLaunchActivity.TAG, "(Ljd3/l;Landroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ab3.c */
/* loaded from: classes7.dex */
public final class C0432c {

    /* renamed from: a */
    @NotNull
    public static final C0432c f2072a = new C0432c();

    /* renamed from: b */
    public static final int f2073b = 0;

    /* compiled from: EGDSTableCellTemplates.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\n¢\u0006\u0004\b\t\u0010\n"}, m122960d2 = {"Ljd3/l;", "headerItem", "Ljd3/t;", "stateHolder", "Lkotlin/Function1;", "Lw1/a;", "", "<anonymous parameter 2>", "Lkotlin/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljd3/l;Ljd3/t;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.c$a */
    public static final class a extends Lambda implements Function3<EGDSTableHeaderItem, C36537t, Function1<? super EnumC78664a, ? extends Unit>, Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>> {

        /* renamed from: d */
        public static final a f2074d = new a();

        /* compiled from: EGDSTableCellTemplates.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ab3.c$a$a, reason: collision with other inner class name */
        public static final class C89037a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EGDSTableHeaderItem f2075d;

            /* renamed from: e */
            public final /* synthetic */ C36537t f2076e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89037a(EGDSTableHeaderItem eGDSTableHeaderItem, C36537t c36537t) {
                super(2);
                this.f2075d = eGDSTableHeaderItem;
                this.f2076e = c36537t;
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
                    C3049b.m12472S(283927269, i14, -1, "com.expediagroup.egds.components.core.composables.table.EGDSTableCellTemplates.headerCell.<anonymous>.<anonymous> (EGDSTableCellTemplates.kt:324)");
                }
                Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                EGDSTableHeaderItem eGDSTableHeaderItem = this.f2075d;
                C36537t c36537t = this.f2076e;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C0432c.f2072a.m1249g(eGDSTableHeaderItem, c36537t, interfaceC3048a, 448);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public a() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Function2<InterfaceC3048a, Integer, Unit> invoke(@NotNull EGDSTableHeaderItem headerItem, @NotNull C36537t stateHolder, Function1<? super EnumC78664a, Unit> function1) {
            Intrinsics.checkNotNullParameter(headerItem, "headerItem");
            Intrinsics.checkNotNullParameter(stateHolder, "stateHolder");
            return C76975c.m241306c(283927269, true, new C89037a(headerItem, stateHolder));
        }
    }

    /* compiled from: EGDSTableCellTemplates.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ EGDSTableHeaderItem f2078e;

        /* renamed from: f */
        public final /* synthetic */ C36537t f2079f;

        /* renamed from: g */
        public final /* synthetic */ int f2080g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EGDSTableHeaderItem eGDSTableHeaderItem, C36537t c36537t, int i14) {
            super(2);
            this.f2078e = eGDSTableHeaderItem;
            this.f2079f = c36537t;
            this.f2080g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0432c.this.m1247e(this.f2078e, this.f2079f, interfaceC3048a, C53512x1.m167679a(this.f2080g | 1));
        }
    }

    /* compiled from: EGDSTableCellTemplates.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.c$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f2081d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTableHeaderItem f2082e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, EGDSTableHeaderItem eGDSTableHeaderItem) {
            super(1);
            this.f2081d = context;
            this.f2082e = eGDSTableHeaderItem;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, C0437h.m1300c(this.f2081d, this.f2082e.getTitle(), this.f2082e.m109173a()));
        }
    }

    /* compiled from: EGDSTableCellTemplates.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.c$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ EGDSTableHeaderItem f2084e;

        /* renamed from: f */
        public final /* synthetic */ int f2085f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EGDSTableHeaderItem eGDSTableHeaderItem, int i14) {
            super(2);
            this.f2084e = eGDSTableHeaderItem;
            this.f2085f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0432c.this.m1248f(this.f2084e, interfaceC3048a, C53512x1.m167679a(this.f2085f | 1));
        }
    }

    /* compiled from: EGDSTableCellTemplates.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.c$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ EGDSTableHeaderItem f2087e;

        /* renamed from: f */
        public final /* synthetic */ C36537t f2088f;

        /* renamed from: g */
        public final /* synthetic */ int f2089g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EGDSTableHeaderItem eGDSTableHeaderItem, C36537t c36537t, int i14) {
            super(2);
            this.f2087e = eGDSTableHeaderItem;
            this.f2088f = c36537t;
            this.f2089g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0432c.this.m1249g(this.f2087e, this.f2088f, interfaceC3048a, C53512x1.m167679a(this.f2089g | 1));
        }
    }

    /* renamed from: d */
    public final Function3<EGDSTableHeaderItem, C36537t, Function1<? super EnumC78664a, Unit>, Function2<InterfaceC3048a, Integer, Unit>> m1246d() {
        return a.f2074d;
    }

    /* renamed from: e */
    public final void m1247e(EGDSTableHeaderItem eGDSTableHeaderItem, C36537t c36537t, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long jM1255d;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1902337994);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1902337994, i14, -1, "com.expediagroup.egds.components.core.composables.table.EGDSTableCellTemplates.headerCellIcon (EGDSTableCellTemplates.kt:456)");
        }
        m1248f(eGDSTableHeaderItem, interfaceC3048aMo12172C, (i14 & 14) | ((i14 >> 3) & 112));
        if (c36537t.getShowSortableIcon()) {
            interfaceC3048aMo12172C.mo12271u(184871740);
            i15 = C18376R.drawable.icon__swap_vert;
            jM1255d = C0433d.f2090a.m1256e(interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12262r();
        } else {
            interfaceC3048aMo12172C.mo12271u(184994500);
            i15 = c36537t.getSortTypeForHeader() == EGDSTableAttributes.c.f140098e ? C18376R.drawable.icon__sort_ascending : C18376R.drawable.icon__sort_descending;
            jM1255d = C0433d.f2090a.m1255d(interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12262r();
        }
        C18470y.m46503d(i15, EnumC59867a.f237976g, C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), null, jM1255d, interfaceC3048aMo12172C, 48, 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(eGDSTableHeaderItem, c36537t, i14));
        }
    }

    /* renamed from: f */
    public final void m1248f(EGDSTableHeaderItem eGDSTableHeaderItem, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1686857139);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSTableHeaderItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1686857139, i15, -1, "com.expediagroup.egds.components.core.composables.table.EGDSTableCellTemplates.headerCellText (EGDSTableCellTemplates.kt:484)");
            }
            C18465v0.m46468a(eGDSTableHeaderItem.getTitle(), new AbstractC52073a.c(EnumC52076d.f208150g, EnumC52075c.f208135f, C33519j.INSTANCE.m99525a(), null, 8, null), C77028m.m241498f(Modifier.INSTANCE, false, new c((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), eGDSTableHeaderItem), 1, null), 0, 0, null, interfaceC3048aMo12172C, 0, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(eGDSTableHeaderItem, i14));
        }
    }

    /* renamed from: g */
    public final void m1249g(EGDSTableHeaderItem eGDSTableHeaderItem, C36537t c36537t, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(193068285);
        if (C3049b.m12463J()) {
            C3049b.m12472S(193068285, i14, -1, "com.expediagroup.egds.components.core.composables.table.EGDSTableCellTemplates.headerRawCell (EGDSTableCellTemplates.kt:444)");
        }
        if (c36537t.getSortableCell()) {
            interfaceC3048aMo12172C.mo12271u(-1849450655);
            m1248f(eGDSTableHeaderItem, interfaceC3048aMo12172C, (i14 & 14) | ((i14 >> 3) & 112));
            interfaceC3048aMo12172C.mo12262r();
        } else {
            interfaceC3048aMo12172C.mo12271u(-1849394700);
            m1247e(eGDSTableHeaderItem, c36537t, interfaceC3048aMo12172C, (i14 & 14) | 64 | (i14 & 896));
            interfaceC3048aMo12172C.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(eGDSTableHeaderItem, c36537t, i14));
        }
    }

    @NotNull
    /* renamed from: h */
    public final CellTemplate m1250h(@NotNull Function1<? super EGDSTableDataItem, ? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> template, @NotNull EGDSTableCellAttributes cellAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(cellAttributes, "cellAttributes");
        interfaceC3048a.mo12271u(-1916892371);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1916892371, i14, -1, "com.expediagroup.egds.components.core.composables.table.EGDSTableCellTemplates.tableCell (EGDSTableCellTemplates.kt:56)");
        }
        CellTemplate cellTemplate = new CellTemplate(m1246d(), template, cellAttributes);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return cellTemplate;
    }
}
