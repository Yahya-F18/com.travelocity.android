package kotlin;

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
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.p063eg.universal_login.p068ui.C9492R;
import f23.InterfaceC26302c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C53513x2;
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
import o03.CheckBox;
import o03.PlainText;
import o03.SpannableText;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p689w1.EnumC78664a;
import v13.InputModel;
import x03.EnumC81339p;
import z13.C86529g;

/* compiled from: Checkbox.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\u000f*\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u0007*\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lo03/i;", "Lf23/c;", "viewModel", "", "b", "(Lo03/i;Lf23/c;Landroidx/compose/runtime/a;I)V", "Lx03/p;", "Lw1/a;", "g", "(Lx03/p;Landroidx/compose/runtime/a;I)Lw1/a;", "Lo03/i$b;", "egdsTextLabel", "state", "", "isEnabled", "", "elementID", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/i$b;Lw1/a;ZLf23/c;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "e", "(Lw1/a;)Ljava/lang/String;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Lw1/a;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.e */
/* loaded from: classes3.dex */
public final class C45953e {

    /* compiled from: Checkbox.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: m13.e$a */
    public static final class a extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184540d;

        /* renamed from: e */
        public final /* synthetic */ String f184541e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC26302c interfaceC26302c, String str) {
            super(1);
            this.f184540d = interfaceC26302c;
            this.f184541e = str;
        }

        /* renamed from: a */
        public final void m144724a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f184540d.mo78150R2(this.f184541e, C45953e.m144721e(it));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m144724a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: Checkbox.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: m13.e$b */
    public static final class b extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184542d;

        /* renamed from: e */
        public final /* synthetic */ String f184543e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC26302c interfaceC26302c, String str) {
            super(1);
            this.f184542d = interfaceC26302c;
            this.f184543e = str;
        }

        /* renamed from: a */
        public final void m144725a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f184542d.mo78150R2(this.f184543e, C45953e.m144721e(it));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m144725a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: Checkbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.e$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckBox.EgdsTextLabel f184544d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f184545e;

        /* renamed from: f */
        public final /* synthetic */ boolean f184546f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC26302c f184547g;

        /* renamed from: h */
        public final /* synthetic */ String f184548h;

        /* renamed from: i */
        public final /* synthetic */ int f184549i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CheckBox.EgdsTextLabel egdsTextLabel, EnumC78664a enumC78664a, boolean z14, InterfaceC26302c interfaceC26302c, String str, int i14) {
            super(2);
            this.f184544d = egdsTextLabel;
            this.f184545e = enumC78664a;
            this.f184546f = z14;
            this.f184547g = interfaceC26302c;
            this.f184548h = str;
            this.f184549i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45953e.m144717a(this.f184544d, this.f184545e, this.f184546f, this.f184547g, this.f184548h, interfaceC3048a, C53512x1.m167679a(this.f184549i | 1));
        }
    }

    /* compiled from: Checkbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.e$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckBox f184550d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184551e;

        /* renamed from: f */
        public final /* synthetic */ int f184552f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(CheckBox checkBox, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f184550d = checkBox;
            this.f184551e = interfaceC26302c;
            this.f184552f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45953e.m144718b(this.f184550d, this.f184551e, interfaceC3048a, C53512x1.m167679a(this.f184552f | 1));
        }
    }

    /* compiled from: Checkbox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.e$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f184553a;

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
            f184553a = iArr;
        }
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: a */
    public static final void m144717a(CheckBox.EgdsTextLabel egdsTextLabel, EnumC78664a enumC78664a, boolean z14, InterfaceC26302c interfaceC26302c, String str, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1610886267);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1610886267, i14, -1, "com.eg.universal_login.ui.common.component.creation.CheckboxWithCorrectLabel (Checkbox.kt:63)");
        }
        PlainText plainText = egdsTextLabel.getPlainText();
        SpannableText spannableText = egdsTextLabel.getSpannableText();
        if (plainText != null) {
            interfaceC3048aMo12172C.mo12197N(-448196549);
            C18448p.m46205g(plainText.getText(), null, C53513x2.m167685f(enumC78664a, null, 2, null), z14, false, null, null, null, new a(interfaceC26302c, str), null, interfaceC3048aMo12172C, (i14 << 3) & 7168, 754);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
        } else {
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (spannableText != null) {
                interfaceC3048a2.mo12197N(-448196210);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3070c.c cVarM12809l = companion.m12809l();
                interfaceC3048a2.mo12197N(693286680);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C2008g c2008g = C2008g.f10113a;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048a2, 48);
                interfaceC3048a2.mo12197N(-1323940314);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(companion2);
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a2)), interfaceC3048a2, 0);
                interfaceC3048a2.mo12197N(2058660585);
                C2038p1 c2038p1 = C2038p1.f10238a;
                Modifier modifierM7557A = C2043r1.m7557A(companion2, C71327f.m223050a(C9492R.dimen.spacing__6x, interfaceC3048a2, 0));
                interfaceC3048a2.mo12197N(-483455358);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a2, 0);
                interfaceC3048a2.mo12197N(-1323940314);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(modifierM7557A);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a2)), interfaceC3048a2, 0);
                interfaceC3048a2.mo12197N(2058660585);
                C2044s c2044s = C2044s.f10280a;
                C18448p.m46205g("", null, C53513x2.m167685f(enumC78664a, null, 2, null), z14, false, null, null, null, new b(interfaceC26302c, str), null, interfaceC3048a2, ((i14 << 3) & 7168) | 6, 754);
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12221Z();
                Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, C71327f.m223050a(C9492R.dimen.spacing__2x, interfaceC3048a2, 0), 0.0f, 0.0f, 13, null);
                interfaceC3048a2.mo12197N(-483455358);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a2, 0);
                interfaceC3048a2.mo12197N(-1323940314);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d3 = C3297c0.m13981d(modifierM7352o);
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
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                function3M13981d3.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a2)), interfaceC3048a2, 0);
                interfaceC3048a2.mo12197N(2058660585);
                SpannableText spannableText2 = egdsTextLabel.getSpannableText();
                interfaceC3048a2.mo12197N(889312464);
                if (spannableText2 == null) {
                    interfaceC3048a2 = interfaceC3048a2;
                } else {
                    interfaceC3048a2 = interfaceC3048a2;
                    C45960l.m144746b(spannableText2, interfaceC26302c, null, interfaceC3048a2, ((i14 >> 6) & 112) | 8, 2);
                }
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12221Z();
            } else {
                interfaceC3048a2.mo12197N(-448195474);
                interfaceC3048a2.mo12221Z();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(egdsTextLabel, enumC78664a, z14, interfaceC26302c, str, i14));
        }
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: b */
    public static final void m144718b(@NotNull CheckBox checkBox, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        EnumC78664a enumC78664aM144722f;
        String value;
        Intrinsics.checkNotNullParameter(checkBox, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-391453362);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-391453362, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSCheckbox (Checkbox.kt:25)");
        }
        String egdsElementId = checkBox.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        String str = egdsElementId;
        boolean z14 = false;
        viewModel.mo78174c2(str, m144721e(m144723g(checkBox.getState(), interfaceC3048aMo12172C, 0)), null);
        if (checkBox.getEnabled() && !C86529g.m271551a(viewModel)) {
            z14 = true;
        }
        boolean z15 = z14;
        InputModel inputModelMo78157W = viewModel.mo78157W(str);
        if (inputModelMo78157W == null || (value = inputModelMo78157W.getValue()) == null || (enumC78664aM144722f = m144722f(value)) == null) {
            enumC78664aM144722f = EnumC78664a.Off;
        }
        m144717a(checkBox.getEgdsTextLabel(), enumC78664aM144722f, z15, viewModel, str, interfaceC3048aMo12172C, ((i14 << 6) & 7168) | 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(checkBox, viewModel, i14));
        }
    }

    /* renamed from: e */
    public static final String m144721e(EnumC78664a enumC78664a) {
        return enumC78664a == EnumC78664a.On ? "CHECKED" : "UNCHECKED";
    }

    /* renamed from: f */
    public static final EnumC78664a m144722f(String str) {
        return Intrinsics.m123810e(str, "CHECKED") ? EnumC78664a.On : EnumC78664a.Off;
    }

    /* renamed from: g */
    public static final EnumC78664a m144723g(EnumC81339p enumC81339p, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1277037768);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1277037768, i14, -1, "com.eg.universal_login.ui.common.component.creation.toToggleableState (Checkbox.kt:47)");
        }
        int i15 = enumC81339p != null ? e.f184553a[enumC81339p.ordinal()] : -1;
        EnumC78664a enumC78664a = i15 != 1 ? i15 != 2 ? EnumC78664a.Indeterminate : EnumC78664a.Off : EnumC78664a.On;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return enumC78664a;
    }
}
