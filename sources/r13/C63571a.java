package r13;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.universal_login.p068ui.C9492R;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import o03.PasswordStrengthInput;
import o03.Validations;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p607t1.C71323b;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListItemView;
import w13.AbstractC78679h;
import z13.C86531i;

/* compiled from: IdentityIncludedValidations.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0013\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a.\u0010 \u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u001e\u0010\"\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0011\u0010%\u001a\u00020\u0000*\u00020$¢\u0006\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, m122960d2 = {"Lr13/b;", "viewModel", "", "sortList", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lr13/b;ZLandroidx/compose/runtime/a;I)V", "", "iconRes", "", TextNodeElement.JSON_PROPERTY_TEXT, "foregroundColor", "contentDescription", "b", "(ILjava/lang/String;ILjava/lang/String;Landroidx/compose/runtime/a;I)V", "styleTestTag", "Lc2/n;", "fontFamily", "contentDesc", "h", "(Ljava/lang/String;ILjava/lang/String;Lc2/n;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "tag", "param", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "Ll2/v;", "labelLineHeight", "Ll2/h;", "iconSizing", "Ll2/d;", "density", "d", "(Landroidx/compose/ui/Modifier;JFLl2/d;)Landroidx/compose/ui/Modifier;", "e", "(JLl2/d;)F", "Lo03/y7$b;", "g", "(Lo03/y7$b;)Lr13/b;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r13.a */
/* loaded from: classes3.dex */
public final class C63571a {

    /* compiled from: IdentityIncludedValidations.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: r13.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f253572d;

        /* renamed from: e */
        public final /* synthetic */ int f253573e;

        /* renamed from: f */
        public final /* synthetic */ Validations f253574f;

        /* renamed from: g */
        public final /* synthetic */ int f253575g;

        /* renamed from: h */
        public final /* synthetic */ String f253576h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, int i15, Validations validations, int i16, String str) {
            super(2);
            this.f253572d = i14;
            this.f253573e = i15;
            this.f253574f = validations;
            this.f253575g = i16;
            this.f253576h = str;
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
                C3049b.m12472S(-514670360, i14, -1, "com.eg.universal_login.ui.common.component.creation.password_strength.included_validations.IdentityIncludedPasswordValidations.<anonymous>.<anonymous>.<anonymous> (IdentityIncludedValidations.kt:99)");
            }
            interfaceC3048a.mo12197N(-817139225);
            if (this.f253572d > 0) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48165H2(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12221Z();
            C63571a.m197940b(this.f253573e, C86531i.m271557c(this.f253574f), this.f253575g, this.f253576h, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: IdentityIncludedValidations.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: r13.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ValidationsListViewModel f253577d;

        /* renamed from: e */
        public final /* synthetic */ boolean f253578e;

        /* renamed from: f */
        public final /* synthetic */ int f253579f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ValidationsListViewModel validationsListViewModel, boolean z14, int i14) {
            super(2);
            this.f253577d = validationsListViewModel;
            this.f253578e = z14;
            this.f253579f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C63571a.m197939a(this.f253577d, this.f253578e, interfaceC3048a, C53512x1.m167679a(this.f253579f | 1));
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: r13.a$c */
    public static final class c<T> implements Comparator {

        /* renamed from: d */
        public final /* synthetic */ boolean f253580d;

        /* renamed from: e */
        public final /* synthetic */ ValidationsListViewModel f253581e;

        public c(boolean z14, ValidationsListViewModel validationsListViewModel) {
            this.f253580d = z14;
            this.f253581e = validationsListViewModel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(this.f253580d ? Boolean.valueOf(Intrinsics.m123810e(this.f253581e.m197948b().getValue().get((Validations) t14), AbstractC78679h.b.f322605a)) : Boolean.TRUE, this.f253580d ? Boolean.valueOf(Intrinsics.m123810e(this.f253581e.m197948b().getValue().get((Validations) t15), AbstractC78679h.b.f322605a)) : Boolean.TRUE);
        }
    }

    /* compiled from: IdentityIncludedValidations.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: r13.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f253582d;

        /* renamed from: e */
        public final /* synthetic */ String f253583e;

        /* renamed from: f */
        public final /* synthetic */ int f253584f;

        /* renamed from: g */
        public final /* synthetic */ String f253585g;

        /* renamed from: h */
        public final /* synthetic */ int f253586h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i14, String str, int i15, String str2, int i16) {
            super(2);
            this.f253582d = i14;
            this.f253583e = str;
            this.f253584f = i15;
            this.f253585g = str2;
            this.f253586h = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C63571a.m197940b(this.f253582d, this.f253583e, this.f253584f, this.f253585g, interfaceC3048a, C53512x1.m167679a(this.f253586h | 1));
        }
    }

    /* compiled from: IdentityIncludedValidations.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: r13.a$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f253587d;

        /* renamed from: e */
        public final /* synthetic */ String f253588e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, String str2) {
            super(1);
            this.f253587d = str;
            this.f253588e = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            String str;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (Intrinsics.m123810e(this.f253587d, "")) {
                str = this.f253588e;
            } else {
                str = this.f253588e + FlightsConstants.MINUS_OPERATOR + this.f253587d;
            }
            C77035t.m241666u0(semantics, str);
        }
    }

    /* compiled from: IdentityIncludedValidations.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: r13.a$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f253589d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(1);
            this.f253589d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f253589d);
        }
    }

    /* compiled from: IdentityIncludedValidations.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: r13.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f253590d;

        /* renamed from: e */
        public final /* synthetic */ int f253591e;

        /* renamed from: f */
        public final /* synthetic */ String f253592f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7402n f253593g;

        /* renamed from: h */
        public final /* synthetic */ String f253594h;

        /* renamed from: i */
        public final /* synthetic */ int f253595i;

        /* renamed from: j */
        public final /* synthetic */ int f253596j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, int i14, String str2, AbstractC7402n abstractC7402n, String str3, int i15, int i16) {
            super(2);
            this.f253590d = str;
            this.f253591e = i14;
            this.f253592f = str2;
            this.f253593g = abstractC7402n;
            this.f253594h = str3;
            this.f253595i = i15;
            this.f253596j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C63571a.m197946h(this.f253590d, this.f253591e, this.f253592f, this.f253593g, this.f253594h, interfaceC3048a, C53512x1.m167679a(this.f253595i | 1), this.f253596j);
        }
    }

    /* renamed from: a */
    public static final void m197939a(@NotNull ValidationsListViewModel viewModel, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2128667854);
        int i15 = (i14 & 14) == 0 ? (interfaceC3048aMo12172C.mo12268t(viewModel) ? 4 : 2) | i14 : i14;
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2128667854, i15, -1, "com.eg.universal_login.ui.common.component.creation.password_strength.included_validations.IdentityIncludedPasswordValidations (IdentityIncludedValidations.kt:54)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "INCLUDED_VALIDATION_LIST");
            interfaceC3048aMo12172C.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            List listF1 = CollectionsKt.m123330f1(CollectionsKt.m123352q1(viewModel.m197948b().getValue().keySet()), new c(z14, viewModel));
            C18400a1.m45685a(null, new EGDSTypographyAttributes(viewModel.m197947a().getValue(), null, true, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0, 42, null), AbstractC52077e.q.f208310b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.q.f208319k << 6), 1);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            AbstractC75457i.List3 list3 = new AbstractC75457i.List3(false, 1, null);
            List list = listF1;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                Validations validations = (Validations) obj;
                AbstractC78679h abstractC78679h = viewModel.m197948b().getValue().get(validations);
                AbstractC78679h.b bVar = AbstractC78679h.b.f322605a;
                arrayList.add(new EGDSListItemView(false, C76975c.m241305b(interfaceC3048aMo12172C, -514670360, true, new a(i16, Intrinsics.m123810e(viewModel.m197948b().getValue().get(validations), bVar) ? C9492R.drawable.icon__check_circle : C9492R.drawable.icon__circle_outlined, validations, Intrinsics.m123810e(abstractC78679h, bVar) ? C9492R.color.list__icon_list__positive__text_color : C9492R.color.list__icon_list__default__text_color, Intrinsics.m123810e(viewModel.m197948b().getValue().get(validations), bVar) ? C86531i.m271555a(validations) : C86531i.m271557c(validations))), 1, null));
                i16 = i17;
            }
            C18412c0.m45799e(list3, new AbstractC75458j.d(arrayList), null, interfaceC3048aMo12172C, 0, 4);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(viewModel, z14, i14));
        }
    }

    /* renamed from: b */
    public static final void m197940b(int i14, @NotNull String text, int i15, @NotNull String contentDescription, InterfaceC3048a interfaceC3048a, int i16) {
        int i17;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2080719851);
        if ((i16 & 14) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(text) ? 32 : 16;
        }
        if ((i16 & 896) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(contentDescription) ? 2048 : 1024;
        }
        int i18 = i17;
        if ((i18 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2080719851, i18, -1, "com.eg.universal_login.ui.common.component.creation.password_strength.included_validations.ValidationListItem (IdentityIncludedValidations.kt:122)");
            }
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            interfaceC3048aMo12172C.mo12197N(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(i14, interfaceC3048aMo12172C, i18 & 14);
            long jM223039a = C71323b.m223039a(i15, interfaceC3048aMo12172C, (i18 >> 6) & 14);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            C2801r1.m11139a(abstractC31158cM223049c, null, FocusableKt.m6657c(C3519q2.m15206a(C2043r1.m7587v(m197942d(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48133D2(interfaceC3048aMo12172C, i19), 0.0f, 11, null), C72522f.f292892a.m228499h0(interfaceC3048aMo12172C, C72522f.f292893b).m257827s(), c18518c.m48149F2(interfaceC3048aMo12172C, i19), (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())), c18518c.m48149F2(interfaceC3048aMo12172C, i19)), "iconImage"), false, null, 2, null), jM223039a, interfaceC3048aMo12172C, 56, 0);
            m197946h(text, i15, null, null, contentDescription, interfaceC3048aMo12172C, ((i18 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & (i18 << 3)), 12);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(i14, text, i15, contentDescription, i16));
        }
    }

    /* renamed from: d */
    public static final Modifier m197942d(Modifier modifier, long j14, float f14, InterfaceC42755d interfaceC42755d) {
        return C2066z0.m7644e(modifier, 0.0f, C42759h.m134762p(m197943e(j14, interfaceC42755d) - C42759h.m134762p(f14 / 2.0f)), 1, null);
    }

    /* renamed from: e */
    public static final float m197943e(long j14, InterfaceC42755d interfaceC42755d) {
        return interfaceC42755d.mo6766x(interfaceC42755d.mo6758X0(j14) / 2.0f);
    }

    @NotNull
    /* renamed from: f */
    public static final Modifier m197944f(@NotNull Modifier modifier, @NotNull String tag, @NotNull String param) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(param, "param");
        return C77028m.m241498f(modifier, false, new e(param, tag), 1, null);
    }

    @NotNull
    /* renamed from: g */
    public static final ValidationsListViewModel m197945g(@NotNull PasswordStrengthInput.IncludeValidationsList includeValidationsList) {
        Intrinsics.checkNotNullParameter(includeValidationsList, "<this>");
        return new ValidationsListViewModel(includeValidationsList.getValidationsListItems().getIcon(), C53513x2.m167685f(includeValidationsList.getValidationsListItems().getTitle(), null, 2, null), C53513x2.m167685f(C86531i.m271558d(includeValidationsList.getValidationsListItems().m176216c()), null, 2, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d5  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m197946h(java.lang.String r33, int r34, java.lang.String r35, kotlin.AbstractC7402n r36, java.lang.String r37, androidx.compose.runtime.InterfaceC3048a r38, int r39, int r40) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r13.C63571a.m197946h(java.lang.String, int, java.lang.String, c2.n, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }
}
