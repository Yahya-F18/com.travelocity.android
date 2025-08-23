package ga3;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import java.time.YearMonth;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zb3.EGDSCalendarMonthTitleAttributes;

/* compiled from: MonthTitleContainer.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a=\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ljava/time/YearMonth;", "currentMonth", "Lzb3/j;", "monthTitleAttributes", "Landroidx/compose/ui/Modifier;", "modifier", "", "wrapWidth", "showBottomSpacer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/YearMonth;Lzb3/j;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/a;II)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ga3.b */
/* loaded from: classes7.dex */
public final class C29210b {

    /* compiled from: MonthTitleContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ga3.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ YearMonth f108402d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarMonthTitleAttributes f108403e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f108404f;

        /* renamed from: g */
        public final /* synthetic */ boolean f108405g;

        /* renamed from: h */
        public final /* synthetic */ boolean f108406h;

        /* renamed from: i */
        public final /* synthetic */ int f108407i;

        /* renamed from: j */
        public final /* synthetic */ int f108408j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(YearMonth yearMonth, EGDSCalendarMonthTitleAttributes eGDSCalendarMonthTitleAttributes, Modifier modifier, boolean z14, boolean z15, int i14, int i15) {
            super(2);
            this.f108402d = yearMonth;
            this.f108403e = eGDSCalendarMonthTitleAttributes;
            this.f108404f = modifier;
            this.f108405g = z14;
            this.f108406h = z15;
            this.f108407i = i14;
            this.f108408j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29210b.m86911a(this.f108402d, this.f108403e, this.f108404f, this.f108405g, this.f108406h, interfaceC3048a, C53512x1.m167679a(this.f108407i | 1), this.f108408j);
        }
    }

    /* renamed from: a */
    public static final void m86911a(@NotNull YearMonth currentMonth, @NotNull EGDSCalendarMonthTitleAttributes monthTitleAttributes, Modifier modifier, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        int i17;
        Modifier modifierM7573h;
        Intrinsics.checkNotNullParameter(currentMonth, "currentMonth");
        Intrinsics.checkNotNullParameter(monthTitleAttributes, "monthTitleAttributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1210801946);
        Modifier modifier2 = (i15 & 4) != 0 ? Modifier.INSTANCE : modifier;
        boolean z16 = (i15 & 8) != 0 ? false : z14;
        boolean z17 = (i15 & 16) != 0 ? true : z15;
        if (C3049b.m12463J()) {
            i16 = i14;
            C3049b.m12472S(1210801946, i16, -1, "com.expediagroup.egds.components.core.composables.calendar.month.title.MonthTitleContainer (MonthTitleContainer.kt:22)");
        } else {
            i16 = i14;
        }
        Modifier modifierM7565I = z16 ? C2043r1.m7565I(modifier2, null, false, 3, null) : C2043r1.m7573h(modifier2, 0.0f, 1, null);
        C18518c c18518c = C18518c.f60317a;
        int i18 = C18518c.f60318b;
        Modifier modifierM7574i = C2043r1.m7574i(modifierM7565I, c18518c.m48480v0(interfaceC3048aMo12172C, i18));
        C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
        InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, companion.m12808k(), interfaceC3048aMo12172C, 6);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2044s c2044s = C2044s.f10280a;
        if (z16) {
            i17 = 0;
            modifierM7573h = C2043r1.m7565I(Modifier.INSTANCE, null, false, 3, null);
        } else {
            i17 = 0;
            modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
        }
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(monthTitleAttributes.getAlignment().m273305b(), companion.m12809l(), interfaceC3048aMo12172C, i17);
        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
        Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        C29209a.m86910a(currentMonth, monthTitleAttributes.getDisplayYearFirst(), interfaceC3048aMo12172C, 8, 0);
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12271u(-584845410);
        if (z17) {
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48488w0(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(currentMonth, monthTitleAttributes, modifier2, z16, z17, i16, i15));
        }
    }
}
