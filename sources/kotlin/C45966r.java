package kotlin;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b23.AbstractC5920q0;
import b23.C5899g;
import b23.C5914n0;
import b23.C5916o0;
import com.expedia.android.maps.api.configuration.DefaultTileServerConfiguration;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.p063eg.universal_login.p068ui.C9492R;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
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
import md3.AbstractC52077e;
import o03.Icon;
import o03.IdentitySuccessComponentLayout;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p307i2.C33519j;
import p607t1.C71327f;
import pc3.EnumC59867a;
import z13.C86525c;

/* compiled from: SuccessPage.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a)\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a?\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0003¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lo03/b6;", "Lkotlin/Function1;", "Lb23/q0;", "", "actionHandler", PhoneLaunchActivity.TAG, "(Lo03/b6;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lo03/b1;", IconElement.JSON_PROPERTY_ICON, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lo03/b1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "i", "(Lkotlin/jvm/functions/Function1;)V", "b", "(Lo03/b1;Landroidx/compose/runtime/a;I)V", "e", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "subTitle", "d", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.r */
/* loaded from: classes3.dex */
public final class C45966r {

    /* compiled from: SuccessPage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.r$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Icon f184720d;

        /* renamed from: e */
        public final /* synthetic */ int f184721e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Icon icon, int i14) {
            super(2);
            this.f184720d = icon;
            this.f184721e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45966r.m144800b(this.f184720d, interfaceC3048a, C53512x1.m167679a(this.f184721e | 1));
        }
    }

    /* compiled from: SuccessPage.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.r$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f184722d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC5920q0, Unit> function1) {
            super(0);
            this.f184722d = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Function1<AbstractC5920q0, Unit> function1 = this.f184722d;
            if (function1 != null) {
                function1.invoke(C5899g.f31077a);
            }
        }
    }

    /* compiled from: SuccessPage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.r$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f184723d;

        /* renamed from: e */
        public final /* synthetic */ String f184724e;

        /* renamed from: f */
        public final /* synthetic */ Icon f184725f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f184726g;

        /* renamed from: h */
        public final /* synthetic */ int f184727h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, String str2, Icon icon, Function1<? super AbstractC5920q0, Unit> function1, int i14) {
            super(2);
            this.f184723d = str;
            this.f184724e = str2;
            this.f184725f = icon;
            this.f184726g = function1;
            this.f184727h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45966r.m144801c(this.f184723d, this.f184724e, this.f184725f, this.f184726g, interfaceC3048a, C53512x1.m167679a(this.f184727h | 1));
        }
    }

    /* compiled from: SuccessPage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.r$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f184728d;

        /* renamed from: e */
        public final /* synthetic */ int f184729e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, int i14) {
            super(2);
            this.f184728d = str;
            this.f184729e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45966r.m144802d(this.f184728d, interfaceC3048a, C53512x1.m167679a(this.f184729e | 1));
        }
    }

    /* compiled from: SuccessPage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.r$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f184730d;

        /* renamed from: e */
        public final /* synthetic */ int f184731e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, int i14) {
            super(2);
            this.f184730d = str;
            this.f184731e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45966r.m144803e(this.f184730d, interfaceC3048a, C53512x1.m167679a(this.f184731e | 1));
        }
    }

    /* compiled from: SuccessPage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.r$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentitySuccessComponentLayout f184732d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f184733e;

        /* renamed from: f */
        public final /* synthetic */ int f184734f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(IdentitySuccessComponentLayout identitySuccessComponentLayout, Function1<? super AbstractC5920q0, Unit> function1, int i14) {
            super(2);
            this.f184732d = identitySuccessComponentLayout;
            this.f184733e = function1;
            this.f184734f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45966r.m144804f(this.f184732d, this.f184733e, interfaceC3048a, C53512x1.m167679a(this.f184734f | 1));
        }
    }

    /* renamed from: b */
    public static final void m144800b(Icon icon, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1475248098);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1475248098, i14, -1, "com.eg.universal_login.ui.common.component.creation.SuccessIcon (SuccessPage.kt:80)");
        }
        if (icon != null) {
            Integer numM271540a = C86525c.m271540a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), icon.getToken());
            interfaceC3048aMo12172C.mo12197N(-1057903027);
            if (numM271540a != null) {
                int iIntValue = numM271540a.intValue();
                EnumC59867a enumC59867a = EnumC59867a.f237978i;
                int i15 = C9492R.color.fill_emphasis;
                C18470y.m46500a(iIntValue, enumC59867a, C3519q2.m15206a(Modifier.INSTANCE, "SUCCESS_PAGE_ICON"), icon.getDescription(), Integer.valueOf(i15), interfaceC3048aMo12172C, 48, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(icon, i14));
        }
    }

    /* renamed from: c */
    public static final void m144801c(String str, String str2, Icon icon, Function1<? super AbstractC5920q0, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1175370795);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1175370795, i14, -1, "com.eg.universal_login.ui.common.component.creation.SuccessPage (SuccessPage.kt:49)");
        }
        if (function1 != null) {
            function1.invoke(C5916o0.f31079a);
        }
        InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
        C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "SUCCESS_PAGE");
        interfaceC3048aMo12172C.mo12197N(-483455358);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2044s c2044s = C2044s.f10280a;
        m144800b(icon, interfaceC3048aMo12172C, 8);
        m144803e(str, interfaceC3048aMo12172C, i14 & 14);
        interfaceC3048aMo12172C.mo12197N(-1051506533);
        if (str2 != null) {
            m144802d(str2, interfaceC3048aMo12172C, 0);
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12197N(-1051506451);
        boolean z14 = (((i14 & 7168) ^ 3072) > 2048 && interfaceC3048aMo12172C.mo12203Q(function1)) || (i14 & 3072) == 2048;
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new b(function1);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C21020d.m61607a(false, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 1);
        m144807i(function1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(str, str2, icon, function1, i14));
        }
    }

    /* renamed from: d */
    public static final void m144802d(@NotNull String subTitle, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1513450039);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(subTitle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = subTitle;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1513450039, i15, -1, "com.eg.universal_login.ui.common.component.creation.SuccessSubTitle (SuccessPage.kt:112)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(subTitle, null, false, null, null, C33519j.INSTANCE.m99525a(), 30, null);
            str = subTitle;
            AbstractC52077e.u uVar = AbstractC52077e.u.f208350b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C71327f.m223050a(C9492R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), eGDSTypographyAttributes, uVar, interfaceC3048a2, (AbstractC52077e.u.f208359k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(str, i14));
        }
    }

    /* renamed from: e */
    public static final void m144803e(@NotNull String title, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1355916065);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(title) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = title;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1355916065, i15, -1, "com.eg.universal_login.ui.common.component.creation.SuccessTitle (SuccessPage.kt:96)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(title, null, false, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0, 46, null);
            str = title;
            AbstractC52077e.f fVar = AbstractC52077e.f.f208203b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C71327f.m223050a(C9492R.dimen.spacing__5x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), eGDSTypographyAttributes, fVar, interfaceC3048a2, (AbstractC52077e.f.f208212k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(str, i14));
        }
    }

    /* renamed from: f */
    public static final void m144804f(@NotNull IdentitySuccessComponentLayout identitySuccessComponentLayout, Function1<? super AbstractC5920q0, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(identitySuccessComponentLayout, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(865608459);
        if (C3049b.m12463J()) {
            C3049b.m12472S(865608459, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToSuccessPage (SuccessPage.kt:34)");
        }
        m144801c(identitySuccessComponentLayout.getPrimary(), identitySuccessComponentLayout.getSecondary(), identitySuccessComponentLayout.getIcon().getIcon(), function1, interfaceC3048aMo12172C, ((i14 << 6) & 7168) | 512);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(identitySuccessComponentLayout, function1, i14));
        }
    }

    /* renamed from: i */
    public static final void m144807i(final Function1<? super AbstractC5920q0, Unit> function1) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: m13.q
            @Override // java.lang.Runnable
            public final void run() {
                C45966r.m144808j(function1);
            }
        }, DefaultTileServerConfiguration.timeout);
    }

    /* renamed from: j */
    public static final void m144808j(Function1 function1) {
        if (function1 != null) {
            function1.invoke(C5914n0.f31078a);
        }
    }
}
