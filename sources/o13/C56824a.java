package o13;

import android.annotation.SuppressLint;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.universal_login.p068ui.C9492R;
import f23.InterfaceC26302c;
import kotlin.C45960l;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import o03.CheckBox;
import o03.ConsentNestedCheckBox;
import o03.PlainText;
import o03.SpannableText;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p689w1.EnumC78664a;
import x03.EnumC81339p;

/* compiled from: ConsentNestedCheckBox.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0012\u001a\u00020\u000b*\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, m122960d2 = {"Lo03/w;", "Lf23/c;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/w;Lf23/c;Landroidx/compose/runtime/a;I)V", "Lo13/c;", "b", "(Lo13/c;Landroidx/compose/runtime/a;I)V", "Lo03/l9;", "spannableText", "Lw1/a;", "state", "Lo03/i;", "checkBox", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/l9;Lw1/a;Lo03/i;Lo13/c;Landroidx/compose/runtime/a;I)V", "Lx03/p;", PhoneLaunchActivity.TAG, "(Lx03/p;Landroidx/compose/runtime/a;I)Lw1/a;", "Lo13/b;", "vm", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o13.a */
/* loaded from: classes3.dex */
public final class C56824a {

    /* compiled from: ConsentNestedCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: o13.a$a */
    public static final class a extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ NestedCheckboxViewModel f225085d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f225086e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(NestedCheckboxViewModel nestedCheckboxViewModel, EnumC78664a enumC78664a) {
            super(1);
            this.f225085d = nestedCheckboxViewModel;
            this.f225086e = enumC78664a;
        }

        /* renamed from: a */
        public final void m177204a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f225085d.m177220n(this.f225086e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m177204a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConsentNestedCheckBox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o13.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SpannableText f225087d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f225088e;

        /* renamed from: f */
        public final /* synthetic */ CheckBox f225089f;

        /* renamed from: g */
        public final /* synthetic */ NestedCheckboxViewModel f225090g;

        /* renamed from: h */
        public final /* synthetic */ int f225091h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SpannableText spannableText, EnumC78664a enumC78664a, CheckBox checkBox, NestedCheckboxViewModel nestedCheckboxViewModel, int i14) {
            super(2);
            this.f225087d = spannableText;
            this.f225088e = enumC78664a;
            this.f225089f = checkBox;
            this.f225090g = nestedCheckboxViewModel;
            this.f225091h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C56824a.m177198a(this.f225087d, this.f225088e, this.f225089f, this.f225090g, interfaceC3048a, C53512x1.m167679a(this.f225091h | 1));
        }
    }

    /* compiled from: ConsentNestedCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: o13.a$c */
    public static final class c extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ NestedCheckboxViewModel f225092d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f225093e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(NestedCheckboxViewModel nestedCheckboxViewModel, EnumC78664a enumC78664a) {
            super(1);
            this.f225092d = nestedCheckboxViewModel;
            this.f225093e = enumC78664a;
        }

        /* renamed from: a */
        public final void m177205a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f225092d.m177220n(this.f225093e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m177205a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConsentNestedCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: o13.a$d */
    public static final class d extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ NestedCheckboxViewModel f225094d;

        /* renamed from: e */
        public final /* synthetic */ int f225095e;

        /* renamed from: f */
        public final /* synthetic */ EnumC78664a f225096f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(NestedCheckboxViewModel nestedCheckboxViewModel, int i14, EnumC78664a enumC78664a) {
            super(1);
            this.f225094d = nestedCheckboxViewModel;
            this.f225095e = i14;
            this.f225096f = enumC78664a;
        }

        /* renamed from: a */
        public final void m177206a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f225094d.m177219m(this.f225095e, this.f225096f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m177206a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConsentNestedCheckBox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o13.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ NestedCheckboxViewModel f225097d;

        /* renamed from: e */
        public final /* synthetic */ int f225098e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(NestedCheckboxViewModel nestedCheckboxViewModel, int i14) {
            super(2);
            this.f225097d = nestedCheckboxViewModel;
            this.f225098e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C56824a.m177199b(this.f225097d, interfaceC3048a, C53512x1.m167679a(this.f225098e | 1));
        }
    }

    /* compiled from: ConsentNestedCheckBox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o13.a$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConsentNestedCheckBox f225099d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f225100e;

        /* renamed from: f */
        public final /* synthetic */ int f225101f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ConsentNestedCheckBox consentNestedCheckBox, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f225099d = consentNestedCheckBox;
            this.f225100e = interfaceC26302c;
            this.f225101f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C56824a.m177200c(this.f225099d, this.f225100e, interfaceC3048a, C53512x1.m167679a(this.f225101f | 1));
        }
    }

    /* compiled from: ConsentNestedCheckBox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o13.a$g */
    public /* synthetic */ class g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f225102a;

        static {
            int[] iArr = new int[EnumC81339p.values().length];
            try {
                iArr[EnumC81339p.f335981g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC81339p.f335983i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f225102a = iArr;
        }
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: a */
    public static final void m177198a(SpannableText spannableText, EnumC78664a enumC78664a, CheckBox checkBox, NestedCheckboxViewModel nestedCheckboxViewModel, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1180225551);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1180225551, i14, -1, "com.eg.universal_login.ui.common.component.creation.nested_checkbox_component.CheckboxWithSpannableText (ConsentNestedCheckBox.kt:107)");
        }
        interfaceC3048aMo12172C.mo12197N(693286680);
        Modifier.Companion companion = Modifier.INSTANCE;
        C2008g c2008g = C2008g.f10113a;
        C2008g.e eVarM7426g = c2008g.m7426g();
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2038p1 c2038p1 = C2038p1.f10238a;
        C18448p.m46205g("", C2043r1.m7557A(companion, C71327f.m223050a(C9492R.dimen.spacing__6x, interfaceC3048aMo12172C, 0)), C53513x2.m167685f(enumC78664a, null, 2, null), checkBox.getEnabled(), false, null, null, null, new a(nestedCheckboxViewModel, enumC78664a), null, interfaceC3048aMo12172C, 6, 752);
        Modifier modifierM7352o = C1998d1.m7352o(companion, C71327f.m223050a(C9492R.dimen.spacing__half, interfaceC3048aMo12172C, 0), C71327f.m223050a(C9492R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 12, null);
        interfaceC3048aMo12172C.mo12197N(-483455358);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
        Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(modifierM7352o);
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a2);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2044s c2044s = C2044s.f10280a;
        C45960l.m144746b(spannableText, nestedCheckboxViewModel.getIdentityViewModel(), null, interfaceC3048aMo12172C, 8, 2);
        interfaceC3048aMo12172C.mo12197N(2045555212);
        if (nestedCheckboxViewModel.m177208b().getValue().length() > 0) {
            C18465v0.m46468a(nestedCheckboxViewModel.m177208b().getValue(), new AbstractC52073a.b(null, EnumC52075c.f208137h, 0, null, 13, null), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7565I(companion, companion2.m12808k(), false, 2, null), 0.0f, C18518c.f60317a.m48275V0(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "checkboxError"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(spannableText, enumC78664a, checkBox, nestedCheckboxViewModel, i14));
        }
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: b */
    public static final void m177199b(@NotNull NestedCheckboxViewModel viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        InterfaceC3048a interfaceC3048a3;
        int i17 = 0;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-809309116);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-809309116, i14, -1, "com.eg.universal_login.ui.common.component.creation.nested_checkbox_component.NestedCheckBox (ConsentNestedCheckBox.kt:49)");
        }
        InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
        interfaceC3048aMo12172C.mo12197N(-483455358);
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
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
        interfaceC3048aMo12172C.mo12197N(-57180722);
        CheckBox checkBox = viewModel.getSelectAllCheckbox().getCheckBox();
        PlainText plainText = checkBox.getEgdsTextLabel().getPlainText();
        SpannableText spannableText = checkBox.getEgdsTextLabel().getSpannableText();
        EnumC78664a enumC78664aM177203f = m177203f(viewModel.m177211e().getValue(), interfaceC3048aMo12172C, 0);
        if (plainText != null) {
            interfaceC3048aMo12172C.mo12197N(-1535921828);
            C18448p.m46205g(plainText.getText(), null, C53513x2.m167685f(enumC78664aM177203f, null, 2, null), checkBox.getEnabled(), false, null, null, viewModel.m177208b().getValue(), new c(viewModel, enumC78664aM177203f), null, interfaceC3048aMo12172C, 0, 626);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            i15 = 48;
            i16 = -1323940314;
        } else {
            i15 = 48;
            if (spannableText != null) {
                interfaceC3048aMo12172C.mo12197N(-1535921396);
                i16 = -1323940314;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                m177198a(spannableText, enumC78664aM177203f, checkBox, viewModel, interfaceC3048a2, 4616);
                interfaceC3048a2.mo12221Z();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = -1323940314;
                interfaceC3048a2.mo12197N(-1535921302);
                interfaceC3048a2.mo12221Z();
            }
        }
        Unit unit = Unit.f159932a;
        interfaceC3048a2.mo12221Z();
        interfaceC3048a2.mo12197N(-957012779);
        int i18 = 0;
        for (Object obj : viewModel.m177213g()) {
            int i19 = i18 + 1;
            if (i18 < 0) {
                C41063f.m123537x();
            }
            ConsentNestedCheckBox.SubCheckbox subCheckbox = (ConsentNestedCheckBox.SubCheckbox) obj;
            SpannableText spannableText2 = subCheckbox.getCheckBox().getEgdsTextLabel().getSpannableText();
            EnumC78664a enumC78664aM177203f2 = m177203f(viewModel.m177214h().get(Integer.valueOf(i18)), interfaceC3048a2, i17);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion3, C71327f.m223050a(C9492R.dimen.spacing__8x, interfaceC3048a2, i17), C71327f.m223050a(C9492R.dimen.spacing__3x, interfaceC3048a2, i17), 0.0f, 0.0f, 12, null);
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion4.m12809l();
            interfaceC3048a2.mo12197N(693286680);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048a2, i15);
            interfaceC3048a2.mo12197N(i16);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, i17);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(modifierM7352o);
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a2)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12197N(2058660585);
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7557A = C2043r1.m7557A(companion3, C71327f.m223050a(C9492R.dimen.spacing__6x, interfaceC3048a2, 0));
            interfaceC3048a2.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048a2, 0);
            interfaceC3048a2.mo12197N(-1323940314);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d3 = C3297c0.m13981d(modifierM7557A);
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            function3M13981d3.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a2)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12197N(2058660585);
            C2044s c2044s2 = C2044s.f10280a;
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            C18448p.m46205g("", null, C53513x2.m167685f(enumC78664aM177203f2, null, 2, null), subCheckbox.getCheckBox().getEnabled(), subCheckbox.getCheckBox().getRequired(), null, null, null, new d(viewModel, i18, enumC78664aM177203f2), null, interfaceC3048a4, 6, 738);
            interfaceC3048a4.mo12221Z();
            interfaceC3048a4.mo12244l();
            interfaceC3048a4.mo12221Z();
            interfaceC3048a4.mo12221Z();
            Modifier modifierM7352o2 = C1998d1.m7352o(companion3, 0.0f, C71327f.m223050a(C9492R.dimen.spacing__2x, interfaceC3048a4, 0), 0.0f, 0.0f, 13, null);
            interfaceC3048a4.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048a4, 0);
            interfaceC3048a4.mo12197N(-1323940314);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a4, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a4.mo12239i();
            Function0<InterfaceC3377c> function0M14357a4 = companion5.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d4 = C3297c0.m13981d(modifierM7352o2);
            if (interfaceC3048a4.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a4.mo12250n();
            if (interfaceC3048a4.getInserting()) {
                interfaceC3048a4.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a4.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a4);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a3, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion5.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            function3M13981d4.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a4)), interfaceC3048a4, 0);
            interfaceC3048a4.mo12197N(2058660585);
            interfaceC3048a4.mo12197N(-100925073);
            if (spannableText2 == null) {
                interfaceC3048a3 = interfaceC3048a4;
            } else {
                C45960l.m144746b(spannableText2, viewModel.getIdentityViewModel(), null, interfaceC3048a4, 8, 2);
                interfaceC3048a3 = interfaceC3048a4;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a3.mo12221Z();
            interfaceC3048a3.mo12221Z();
            interfaceC3048a3.mo12244l();
            interfaceC3048a3.mo12221Z();
            interfaceC3048a3.mo12221Z();
            interfaceC3048a3.mo12221Z();
            interfaceC3048a3.mo12244l();
            interfaceC3048a3.mo12221Z();
            interfaceC3048a3.mo12221Z();
            i16 = -1323940314;
            i18 = i19;
            i17 = 0;
            interfaceC3048a2 = interfaceC3048a3;
            i15 = 48;
        }
        InterfaceC3048a interfaceC3048a5 = interfaceC3048a2;
        interfaceC3048a5.mo12221Z();
        interfaceC3048a5.mo12221Z();
        interfaceC3048a5.mo12244l();
        interfaceC3048a5.mo12221Z();
        interfaceC3048a5.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a5.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(viewModel, i14));
        }
    }

    /* renamed from: c */
    public static final void m177200c(@NotNull ConsentNestedCheckBox consentNestedCheckBox, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(consentNestedCheckBox, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1585988909);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1585988909, i14, -1, "com.eg.universal_login.ui.common.component.creation.nested_checkbox_component.ToNestedCheckBox (ConsentNestedCheckBox.kt:32)");
        }
        NestedCheckboxViewModel nestedCheckboxViewModel = new NestedCheckboxViewModel(consentNestedCheckBox.getSelectAllCheckbox(), consentNestedCheckBox.m177014b(), consentNestedCheckBox.m177015c(), viewModel);
        interfaceC3048aMo12172C.mo12197N(-1435657914);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(nestedCheckboxViewModel, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048aMo12172C.mo12221Z();
        viewModel.mo78084o0(m177201d(interfaceC53449i1));
        InterfaceC56825b interfaceC56825bM177201d = m177201d(interfaceC53449i1);
        Intrinsics.m123813h(interfaceC56825bM177201d, "null cannot be cast to non-null type com.eg.universal_login.ui.common.component.creation.nested_checkbox_component.NestedCheckboxViewModel");
        m177199b((NestedCheckboxViewModel) interfaceC56825bM177201d, interfaceC3048aMo12172C, 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(consentNestedCheckBox, viewModel, i14));
        }
    }

    /* renamed from: d */
    public static final InterfaceC56825b m177201d(InterfaceC53449i1<InterfaceC56825b> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: f */
    public static final EnumC78664a m177203f(EnumC81339p enumC81339p, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(507415930);
        if (C3049b.m12463J()) {
            C3049b.m12472S(507415930, i14, -1, "com.eg.universal_login.ui.common.component.creation.nested_checkbox_component.toToggleableState (ConsentNestedCheckBox.kt:142)");
        }
        int i15 = enumC81339p != null ? g.f225102a[enumC81339p.ordinal()] : -1;
        EnumC78664a enumC78664a = i15 != 1 ? i15 != 2 ? EnumC78664a.Indeterminate : EnumC78664a.Off : EnumC78664a.On;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return enumC78664a;
    }
}
