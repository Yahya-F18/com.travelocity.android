package kotlin;

import android.content.res.Resources;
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
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c23.C7437d;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.p063eg.universal_login.p068ui.C9492R;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71327f;
import p607t1.C71330i;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ErrorPage.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aC\u0010\b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lkotlin/Function0;", "", "onButtonClick", "", "isRetry", "Lc23/d;", "navigationViewModel", "onCloseToolbarClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;ZLc23/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.h, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C90421h {

    /* compiled from: ErrorPage.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.h$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f184563d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(0);
            this.f184563d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f184563d.invoke();
        }
    }

    /* compiled from: ErrorPage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.h$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f184564d;

        /* renamed from: e */
        public final /* synthetic */ boolean f184565e;

        /* renamed from: f */
        public final /* synthetic */ C7437d f184566f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f184567g;

        /* renamed from: h */
        public final /* synthetic */ int f184568h;

        /* renamed from: i */
        public final /* synthetic */ int f184569i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, boolean z14, C7437d c7437d, Function0<Unit> function02, int i14, int i15) {
            super(2);
            this.f184564d = function0;
            this.f184565e = z14;
            this.f184566f = c7437d;
            this.f184567g = function02;
            this.f184568h = i14;
            this.f184569i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C90421h.m144728a(this.f184564d, this.f184565e, this.f184566f, this.f184567g, interfaceC3048a, C53512x1.m167679a(this.f184568h | 1), this.f184569i);
        }
    }

    /* renamed from: a */
    public static final void m144728a(@NotNull Function0<Unit> onButtonClick, boolean z14, C7437d c7437d, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) throws Resources.NotFoundException {
        String strM223057b;
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1239571381);
        boolean z15 = (i15 & 2) != 0 ? true : z14;
        Function0<Unit> function02 = (i15 & 8) != 0 ? null : function0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1239571381, i14, -1, "com.eg.universal_login.ui.common.component.creation.ErrorPage (ErrorPage.kt:32)");
        }
        C45970v.m144826d(c7437d, function02, interfaceC3048aMo12172C, ((i14 >> 6) & 112) | 8, 0);
        InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
        C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "ERROR_PAGE_COLUMN");
        interfaceC3048aMo12172C.mo12197N(-483455358);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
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
        String strM223057b2 = C71330i.m223057b(C9492R.string.ul_error_page_title, interfaceC3048aMo12172C, 0);
        C33519j.Companion companion3 = C33519j.INSTANCE;
        EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(strM223057b2, null, false, null, C33519j.m99518h(companion3.m99525a()), 0, 46, null);
        AbstractC52077e.f fVar = AbstractC52077e.f.f208203b;
        Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
        int i16 = EGDSTypographyAttributes.f58720g;
        boolean z16 = true;
        C18400a1.m45685a(modifierM7573h, eGDSTypographyAttributes, fVar, interfaceC3048aMo12172C, (AbstractC52077e.f.f208212k << 6) | (i16 << 3) | 6, 0);
        C18400a1.m45685a(C1998d1.m7352o(companion, C71327f.m223050a(C9492R.dimen.spacing__10x, interfaceC3048aMo12172C, 0), C71327f.m223050a(C9492R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), C71327f.m223050a(C9492R.dimen.spacing__10x, interfaceC3048aMo12172C, 0), 0.0f, 8, null), new EGDSTypographyAttributes(C71330i.m223057b(C9492R.string.ul_error_page_subtitle, interfaceC3048aMo12172C, 0), null, false, null, null, companion3.m99525a(), 30, null), AbstractC52077e.o.f208290b, interfaceC3048aMo12172C, (i16 << 3) | (AbstractC52077e.o.f208299k << 6), 0);
        if (z15) {
            interfaceC3048aMo12172C.mo12197N(1141221256);
            strM223057b = C71330i.m223057b(C9492R.string.ul_error_page_retry, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
        } else {
            interfaceC3048aMo12172C.mo12197N(1141221318);
            strM223057b = C71330i.m223057b(C9492R.string.ul_error_page_ok, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
        }
        EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), AbstractC82436f.d.f340245d, strM223057b, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
        interfaceC3048aMo12172C.mo12197N(1141221623);
        if ((((i14 & 14) ^ 6) <= 4 || !interfaceC3048aMo12172C.mo12203Q(onButtonClick)) && (i14 & 6) != 4) {
            z16 = false;
        }
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(onButtonClick);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C9492R.dimen.spacing__8x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), null, interfaceC3048aMo12172C, 0, 8);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(onButtonClick, z15, c7437d, function02, i14, i15));
        }
    }
}
