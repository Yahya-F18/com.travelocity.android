package de2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import de2.C21693i;
import du3.C23268a;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import p307i2.C33519j;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qr1.C62963h;
import rc2.C64043d;
import rc2.FilterData;
import s72.C68031g;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: OverfilteredCard.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aY\u0010\f\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a \u0001\u0010\u0015\u001a\u00020\u00042\u001b\b\u0002\u0010\u0010\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u000f2\u001b\b\u0002\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u000f2\u001b\b\u0002\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u000f2\u001b\b\u0002\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u000f2\u001b\b\u0002\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lde2/f;", "data", "Lkotlin/Function1;", "Lde2/l;", "", "onButtonClick", "Lrc2/a;", "onFilterClick", "Lkotlin/Function0;", "onCardShown", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lde2/f;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "Lkotlin/ExtensionFunctionType;", IconElement.JSON_PROPERTY_ICON, "title", "description", "filters", "button", "e", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: de2.i */
/* loaded from: classes19.dex */
public final class C21693i {

    /* compiled from: OverfilteredCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.overfiltered.OverfilteredCardKt$OverfilteredCard$1$1", m123675f = "OverfilteredCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: de2.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f75071d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f75072e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f75072e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f75072e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f75071d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f75072e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OverfilteredCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de2.i$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OverfilteredCardData f75073d;

        /* renamed from: e */
        public final /* synthetic */ Function1<FilterData, Unit> f75074e;

        /* renamed from: f */
        public final /* synthetic */ Function1<RemoveAllButton, Unit> f75075f;

        /* compiled from: OverfilteredCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: de2.i$b$a */
        public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ OverfilteredCardData f75076d;

            public a(OverfilteredCardData overfilteredCardData) {
                this.f75076d = overfilteredCardData;
            }

            /* renamed from: a */
            public final void m63745a(InterfaceC2039q OverfilteredView, InterfaceC3048a interfaceC3048a, int i14) {
                EnumC59867a enumC59867aM213507b;
                Intrinsics.checkNotNullParameter(OverfilteredView, "$this$OverfilteredView");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(136159857, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.overfiltered.OverfilteredCard.<anonymous>.<anonymous> (OverfilteredCard.kt:59)");
                }
                OverfilteredCardData overfilteredCardData = this.f75076d;
                Icon icon = overfilteredCardData != null ? overfilteredCardData.getIcon() : null;
                if (icon != null) {
                    Integer numM195972m = C62963h.m195972m(icon.getId(), "icon__", interfaceC3048a, 48, 0);
                    int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__search;
                    uh1 size = icon.getSize();
                    if (size == null || (enumC59867aM213507b = C68031g.m213507b(size)) == null) {
                        enumC59867aM213507b = EnumC59867a.f237977h;
                    }
                    C18470y.m46500a(iIntValue, enumC59867aM213507b, null, null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048a, 0, 12);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                m63745a(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: OverfilteredCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: de2.i$b$b, reason: collision with other inner class name */
        public static final class C89632b implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ OverfilteredCardData f75077d;

            public C89632b(OverfilteredCardData overfilteredCardData) {
                this.f75077d = overfilteredCardData;
            }

            /* renamed from: a */
            public final void m63746a(InterfaceC2039q OverfilteredView, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(OverfilteredView, "$this$OverfilteredView");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-258243982, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.overfiltered.OverfilteredCard.<anonymous>.<anonymous> (OverfilteredCard.kt:68)");
                }
                OverfilteredCardData overfilteredCardData = this.f75077d;
                String title = overfilteredCardData != null ? overfilteredCardData.getTitle() : null;
                if (title != null) {
                    C33519j.Companion companion = C33519j.INSTANCE;
                    C18400a1.m45685a(C3519q2.m15206a(C2043r1.m7565I(Modifier.INSTANCE, null, false, 3, null), "title"), new EGDSTypographyAttributes(title, null, true, null, C33519j.m99518h(companion.m99525a()), companion.m99525a(), 10, null), AbstractC52077e.g.f208213b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.g.f208222k << 6), 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                m63746a(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: OverfilteredCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: de2.i$b$c */
        public static final class c implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ OverfilteredCardData f75078d;

            public c(OverfilteredCardData overfilteredCardData) {
                this.f75078d = overfilteredCardData;
            }

            /* renamed from: a */
            public final void m63747a(InterfaceC2039q OverfilteredView, InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC3048a interfaceC3048a2;
                Intrinsics.checkNotNullParameter(OverfilteredView, "$this$OverfilteredView");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-652647821, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.overfiltered.OverfilteredCard.<anonymous>.<anonymous> (OverfilteredCard.kt:84)");
                }
                OverfilteredCardData overfilteredCardData = this.f75078d;
                String description = overfilteredCardData != null ? overfilteredCardData.getDescription() : null;
                if (description != null) {
                    interfaceC3048a.mo12271u(284258562);
                    if (description.length() > 0) {
                        interfaceC3048a2 = interfaceC3048a;
                        C18465v0.m46468a(description, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), "description"), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                    } else {
                        interfaceC3048a2 = interfaceC3048a;
                    }
                    interfaceC3048a2.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                m63747a(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: OverfilteredCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: de2.i$b$d */
        public static final class d implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ OverfilteredCardData f75079d;

            /* renamed from: e */
            public final /* synthetic */ Function1<FilterData, Unit> f75080e;

            /* JADX WARN: Multi-variable type inference failed */
            public d(OverfilteredCardData overfilteredCardData, Function1<? super FilterData, Unit> function1) {
                this.f75079d = overfilteredCardData;
                this.f75080e = function1;
            }

            /* renamed from: a */
            public final void m63748a(InterfaceC2039q OverfilteredView, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(OverfilteredView, "$this$OverfilteredView");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1047051660, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.overfiltered.OverfilteredCard.<anonymous>.<anonymous> (OverfilteredCard.kt:96)");
                }
                OverfilteredCardData overfilteredCardData = this.f75079d;
                List<FilterData> listM63734c = overfilteredCardData != null ? overfilteredCardData.m63734c() : null;
                if (listM63734c != null) {
                    C64043d.m199178b(listM63734c, false, this.f75080e, interfaceC3048a, 0, 2);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                m63748a(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: OverfilteredCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: de2.i$b$e */
        public static final class e implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ OverfilteredCardData f75081d;

            /* renamed from: e */
            public final /* synthetic */ Function1<RemoveAllButton, Unit> f75082e;

            /* JADX WARN: Multi-variable type inference failed */
            public e(OverfilteredCardData overfilteredCardData, Function1<? super RemoveAllButton, Unit> function1) {
                this.f75081d = overfilteredCardData;
                this.f75082e = function1;
            }

            /* renamed from: h */
            public static final Unit m63750h(Function1 function1, RemoveAllButton removeAllButton) {
                function1.invoke(removeAllButton);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m63751g(InterfaceC2039q OverfilteredView, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(OverfilteredView, "$this$OverfilteredView");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1441455499, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.overfiltered.OverfilteredCard.<anonymous>.<anonymous> (OverfilteredCard.kt:104)");
                }
                OverfilteredCardData overfilteredCardData = this.f75081d;
                final RemoveAllButton removeAllButton = overfilteredCardData != null ? overfilteredCardData.getRemoveAllButton() : null;
                if (removeAllButton != null) {
                    final Function1<RemoveAllButton, Unit> function1 = this.f75082e;
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "removeAllButton");
                    AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                    String name = removeAllButton.getName();
                    if (name == null) {
                        name = "";
                    }
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(secondary, null, name, false, false, false, null, 122, null);
                    interfaceC3048a.mo12271u(856200399);
                    boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(removeAllButton);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: de2.j
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C21693i.b.e.m63750h(function1, removeAllButton);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 384, 8);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                m63751g(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(OverfilteredCardData overfilteredCardData, Function1<? super FilterData, Unit> function1, Function1<? super RemoveAllButton, Unit> function12) {
            this.f75073d = overfilteredCardData;
            this.f75074e = function1;
            this.f75075f = function12;
        }

        /* renamed from: a */
        public final void m63744a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-673213596, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.overfiltered.OverfilteredCard.<anonymous> (OverfilteredCard.kt:57)");
            }
            C21693i.m63742e(C76975c.m241308e(136159857, true, new a(this.f75073d), interfaceC3048a, 54), C76975c.m241308e(-258243982, true, new C89632b(this.f75073d), interfaceC3048a, 54), C76975c.m241308e(-652647821, true, new c(this.f75073d), interfaceC3048a, 54), C76975c.m241308e(-1047051660, true, new d(this.f75073d, this.f75074e), interfaceC3048a, 54), C76975c.m241308e(-1441455499, true, new e(this.f75073d, this.f75075f), interfaceC3048a, 54), interfaceC3048a, 28086, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m63744a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m63740c(final de2.OverfilteredCardData r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super de2.RemoveAllButton, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super rc2.FilterData, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: de2.C21693i.m63740c(de2.f, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m63741d(OverfilteredCardData overfilteredCardData, Function1 function1, Function1 function12, Function0 function0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m63740c(overfilteredCardData, function1, function12, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017d  */
    @android.annotation.SuppressLint({"UnrememberedMutableState"})
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m63742e(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r16, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r17, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r18, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r19, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: de2.C21693i.m63742e(kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m63743f(Function3 function3, Function3 function32, Function3 function33, Function3 function34, Function3 function35, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m63742e(function3, function32, function33, function34, function35, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
