package ud3;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.InterfaceC3676n;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.InterfaceC77038w;
import yd3.EnumC85292b;
import yd3.RadioButtonAttributes;
import zd3.C87139a;

/* compiled from: EGDSTeamRadioButtonCustom.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aO\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aQ\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014\u001a]\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001aR\u0010#\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00182\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020!H\u0003ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006(²\u0006\f\u0010%\u001a\u00020\u001e8\nX\u008a\u0084\u0002²\u0006\f\u0010'\u001a\u00020&8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lyd3/a;", C20314k.a.f69536h, "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Lkotlin/Function1;", "", "onClickRadio", "Lkotlin/Function0;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyd3/a;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/constraintlayout/compose/n;", "defaultConstraintSet", "b", "(Lyd3/a;Lkotlin/jvm/functions/Function1;IILandroidx/constraintlayout/compose/n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lyd3/b;", "radioButtonPosition", "", "l", "(Lyd3/b;)Ljava/lang/String;", "Landroidx/compose/ui/Modifier;", "modifier", "onClick", "", "enabled", "constraintSet", "buttonContent", "d", "(Landroidx/compose/ui/Modifier;IILkotlin/jvm/functions/Function1;ZLandroidx/constraintlayout/compose/n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "radioSizing", "selected", "La0/l;", "interactionSource", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLa0/l;Landroidx/compose/runtime/a;II)V", "dotRadius", "Landroidx/compose/ui/graphics/Color;", "radioColor", "flights-shopping_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ud3.a */
/* loaded from: classes8.dex */
public final class C75493a {

    /* compiled from: EGDSTeamRadioButtonCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ud3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RadioButtonAttributes f305706d;

        /* renamed from: e */
        public final /* synthetic */ int f305707e;

        /* renamed from: f */
        public final /* synthetic */ int f305708f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Integer, Unit> f305709g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f305710h;

        /* renamed from: i */
        public final /* synthetic */ int f305711i;

        /* renamed from: j */
        public final /* synthetic */ int f305712j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(RadioButtonAttributes radioButtonAttributes, int i14, int i15, Function1<? super Integer, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i16, int i17) {
            super(2);
            this.f305706d = radioButtonAttributes;
            this.f305707e = i14;
            this.f305708f = i15;
            this.f305709g = function1;
            this.f305710h = function2;
            this.f305711i = i16;
            this.f305712j = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75493a.m236679a(this.f305706d, this.f305707e, this.f305708f, this.f305709g, this.f305710h, interfaceC3048a, C53512x1.m167679a(this.f305711i | 1), this.f305712j);
        }
    }

    /* compiled from: EGDSTeamRadioButtonCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ud3.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RadioButtonAttributes f305713d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f305714e;

        /* renamed from: f */
        public final /* synthetic */ int f305715f;

        /* renamed from: g */
        public final /* synthetic */ int f305716g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(RadioButtonAttributes radioButtonAttributes, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f305713d = radioButtonAttributes;
            this.f305714e = function2;
            this.f305715f = i14;
            this.f305716g = i15;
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
                C3049b.m12472S(-1594201822, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.radio_button_custom.EGDSTeamRadioButtonCustom.<anonymous> (EGDSTeamRadioButtonCustom.kt:87)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C3352y.m14165b(companion, "contentRow"), "contentView");
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f305714e;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            Modifier modifierM15206a2 = C3519q2.m15206a(C3352y.m14165b(companion, "radioButtonRow"), C75493a.m236690l(this.f305713d.getRadioButtonPosition()));
            int i15 = this.f305715f;
            int i16 = this.f305716g;
            RadioButtonAttributes radioButtonAttributes = this.f305713d;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            float fM134762p = C42759h.m134762p(C18518c.f60317a.m48515z3(interfaceC3048a, C18518c.f60318b) * C87139a.m273454a(interfaceC3048a, 0));
            boolean z14 = i15 == i16;
            C75493a.m236681c(fM134762p, z14, C3519q2.m15206a(companion, "radioButton"), null, radioButtonAttributes.getIsEnabled(), null, interfaceC3048a, 384, 40);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamRadioButtonCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ud3.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RadioButtonAttributes f305717d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f305718e;

        /* renamed from: f */
        public final /* synthetic */ int f305719f;

        /* renamed from: g */
        public final /* synthetic */ int f305720g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3676n f305721h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f305722i;

        /* renamed from: j */
        public final /* synthetic */ int f305723j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(RadioButtonAttributes radioButtonAttributes, Function1<? super Integer, Unit> function1, int i14, int i15, InterfaceC3676n interfaceC3676n, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i16) {
            super(2);
            this.f305717d = radioButtonAttributes;
            this.f305718e = function1;
            this.f305719f = i14;
            this.f305720g = i15;
            this.f305721h = interfaceC3676n;
            this.f305722i = function2;
            this.f305723j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75493a.m236680b(this.f305717d, this.f305718e, this.f305719f, this.f305720g, this.f305721h, this.f305722i, interfaceC3048a, C53512x1.m167679a(this.f305723j | 1));
        }
    }

    /* compiled from: EGDSTeamRadioButtonCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ud3.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f305724d;

        /* renamed from: e */
        public final /* synthetic */ float f305725e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Color> f305726f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<C42759h> f305727g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14, float f14, InterfaceC53426d3<Color> interfaceC53426d3, InterfaceC53426d3<C42759h> interfaceC53426d32) {
            super(2);
            this.f305724d = z14;
            this.f305725e = f14;
            this.f305726f = interfaceC53426d3;
            this.f305727g = interfaceC53426d32;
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
                C3049b.m12472S(1920306786, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.radio_button_custom.RadioButton.<anonymous> (EGDSTeamRadioButtonCustom.kt:189)");
            }
            if (this.f305724d) {
                BoxKt.m7200a(C2043r1.m7580o(C1882e.m6777c(C1998d1.m7348k(Modifier.INSTANCE, C42759h.m134762p(this.f305725e * 2)), C75493a.m236684f(this.f305726f), C2329e.m8723g()), C75493a.m236683e(this.f305727g)), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamRadioButtonCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ud3.a$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f305728d;

        /* renamed from: e */
        public final /* synthetic */ boolean f305729e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f305730f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f305731g;

        /* renamed from: h */
        public final /* synthetic */ boolean f305732h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0016l f305733i;

        /* renamed from: j */
        public final /* synthetic */ int f305734j;

        /* renamed from: k */
        public final /* synthetic */ int f305735k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f14, boolean z14, Modifier modifier, Function0<Unit> function0, boolean z15, InterfaceC0016l interfaceC0016l, int i14, int i15) {
            super(2);
            this.f305728d = f14;
            this.f305729e = z14;
            this.f305730f = modifier;
            this.f305731g = function0;
            this.f305732h = z15;
            this.f305733i = interfaceC0016l;
            this.f305734j = i14;
            this.f305735k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75493a.m236681c(this.f305728d, this.f305729e, this.f305730f, this.f305731g, this.f305732h, this.f305733i, interfaceC3048a, C53512x1.m167679a(this.f305734j | 1), this.f305735k);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ud3.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f305736d;

        /* renamed from: e */
        public final /* synthetic */ C3673l0 f305737e;

        /* renamed from: f */
        public final /* synthetic */ Function2 f305738f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C3673l0 c3673l0, Function2 function2, int i14) {
            super(2);
            this.f305737e = c3673l0;
            this.f305738f = function2;
            this.f305736d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
            } else {
                this.f305737e.m15715g(interfaceC3048a, 8);
                this.f305738f.invoke(interfaceC3048a, Integer.valueOf((this.f305736d >> 18) & 14));
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ud3.a$h */
    public static final class h extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f305739d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C3673l0 c3673l0) {
            super(1);
            this.f305739d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f305739d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ud3.a$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f305740d;

        /* renamed from: e */
        public final /* synthetic */ C3673l0 f305741e;

        /* renamed from: f */
        public final /* synthetic */ Function2 f305742f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C3673l0 c3673l0, Function2 function2, int i14) {
            super(2);
            this.f305741e = c3673l0;
            this.f305742f = function2;
            this.f305740d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
            } else {
                this.f305741e.m15715g(interfaceC3048a, 8);
                this.f305742f.invoke(interfaceC3048a, Integer.valueOf((this.f305740d >> 18) & 14));
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ud3.a$j */
    public static final class j extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f305743d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C3673l0 c3673l0) {
            super(1);
            this.f305743d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f305743d);
        }
    }

    /* compiled from: EGDSTeamRadioButtonCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ud3.a$k */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f305744d;

        /* renamed from: e */
        public final /* synthetic */ int f305745e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super Integer, Unit> function1, int i14) {
            super(0);
            this.f305744d = function1;
            this.f305745e = i14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f305744d.invoke(Integer.valueOf(this.f305745e));
        }
    }

    /* compiled from: EGDSTeamRadioButtonCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ud3.a$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f305746d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f305746d = function2;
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
                C3049b.m12472S(1580594132, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.radio_button_custom.RadioButtonContainer.<anonymous> (EGDSTeamRadioButtonCustom.kt:145)");
            }
            this.f305746d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamRadioButtonCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ud3.a$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f305747d;

        /* renamed from: e */
        public final /* synthetic */ int f305748e;

        /* renamed from: f */
        public final /* synthetic */ int f305749f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Integer, Unit> f305750g;

        /* renamed from: h */
        public final /* synthetic */ boolean f305751h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3676n f305752i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f305753j;

        /* renamed from: k */
        public final /* synthetic */ int f305754k;

        /* renamed from: l */
        public final /* synthetic */ int f305755l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(Modifier modifier, int i14, int i15, Function1<? super Integer, Unit> function1, boolean z14, InterfaceC3676n interfaceC3676n, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i16, int i17) {
            super(2);
            this.f305747d = modifier;
            this.f305748e = i14;
            this.f305749f = i15;
            this.f305750g = function1;
            this.f305751h = z14;
            this.f305752i = interfaceC3676n;
            this.f305753j = function2;
            this.f305754k = i16;
            this.f305755l = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75493a.m236682d(this.f305747d, this.f305748e, this.f305749f, this.f305750g, this.f305751h, this.f305752i, this.f305753j, interfaceC3048a, C53512x1.m167679a(this.f305754k | 1), this.f305755l);
        }
    }

    /* compiled from: EGDSTeamRadioButtonCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ud3.a$n */
    public /* synthetic */ class n {

        /* renamed from: a */
        public static final /* synthetic */ int[] f305756a;

        static {
            int[] iArr = new int[EnumC85292b.values().length];
            try {
                iArr[EnumC85292b.f351966d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC85292b.f351967e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f305756a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236679a(@org.jetbrains.annotations.NotNull yd3.RadioButtonAttributes r14, int r15, int r16, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r17, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ud3.C75493a.m236679a(yd3.a, int, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m236680b(RadioButtonAttributes radioButtonAttributes, Function1<? super Integer, Unit> function1, int i14, int i15, InterfaceC3676n interfaceC3676n, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i16) {
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1591291785);
        if ((i16 & 14) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(radioButtonAttributes) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 896) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 2048 : 1024;
        }
        if ((57344 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(interfaceC3676n) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((458752 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 131072 : 65536;
        }
        if ((374491 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1591291785, i17, -1, "com.expediagroup.egds.components.flights_shopping.composables.radio_button_custom.EGDSTeamRadioButtonCustom (EGDSTeamRadioButtonCustom.kt:78)");
            }
            boolean isEnabled = radioButtonAttributes.getIsEnabled();
            Modifier buttonModifier = radioButtonAttributes.getButtonModifier();
            InterfaceC3676n constraintSet = radioButtonAttributes.getConstraintSet();
            if (constraintSet == null) {
                constraintSet = interfaceC3676n;
            }
            int i18 = i17 >> 3;
            m236682d(buttonModifier, i14, i15, function1, isEnabled, constraintSet, C76975c.m241308e(-1594201822, true, new c(radioButtonAttributes, function2, i14, i15), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i18 & 896) | (i18 & 112) | 1572864 | ((i17 << 6) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(radioButtonAttributes, function1, i14, i15, interfaceC3676n, function2, i16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024e  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236681c(float r36, boolean r37, androidx.compose.p019ui.Modifier r38, kotlin.jvm.functions.Function0<kotlin.Unit> r39, boolean r40, p002a0.InterfaceC0016l r41, androidx.compose.runtime.InterfaceC3048a r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ud3.C75493a.m236681c(float, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, boolean, a0.l, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236682d(androidx.compose.p019ui.Modifier r20, int r21, int r22, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r23, boolean r24, androidx.constraintlayout.compose.InterfaceC3676n r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ud3.C75493a.m236682d(androidx.compose.ui.Modifier, int, int, kotlin.jvm.functions.Function1, boolean, androidx.constraintlayout.compose.n, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final float m236683e(InterfaceC53426d3<C42759h> interfaceC53426d3) {
        return interfaceC53426d3.getValue().m134769v();
    }

    /* renamed from: f */
    public static final long m236684f(InterfaceC53426d3<Color> interfaceC53426d3) {
        return interfaceC53426d3.getValue().getValue();
    }

    @NotNull
    /* renamed from: l */
    public static final String m236690l(@NotNull EnumC85292b radioButtonPosition) {
        Intrinsics.checkNotNullParameter(radioButtonPosition, "radioButtonPosition");
        return radioButtonPosition == EnumC85292b.f351966d ? "leadingRadioButton" : "trailingRadioButton";
    }

    /* compiled from: EGDSTeamRadioButtonCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ud3.a$a */
    public static final class a extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final a f305705d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m236691a(num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m236691a(int i14) {
        }
    }
}
