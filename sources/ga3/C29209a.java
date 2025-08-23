package ga3;

import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Locale;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import zb3.C87070f;

/* compiled from: DefaultMonthTitle.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ljava/time/YearMonth;", "month", "", "displayYearFirst", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/YearMonth;ZLandroidx/compose/runtime/a;II)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ga3.a */
/* loaded from: classes7.dex */
public final class C29209a {

    /* compiled from: DefaultMonthTitle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ga3.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f108397d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241667v(semantics);
        }
    }

    /* compiled from: DefaultMonthTitle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ga3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ YearMonth f108398d;

        /* renamed from: e */
        public final /* synthetic */ boolean f108399e;

        /* renamed from: f */
        public final /* synthetic */ int f108400f;

        /* renamed from: g */
        public final /* synthetic */ int f108401g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(YearMonth yearMonth, boolean z14, int i14, int i15) {
            super(2);
            this.f108398d = yearMonth;
            this.f108399e = z14;
            this.f108400f = i14;
            this.f108401g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29209a.m86910a(this.f108398d, this.f108399e, interfaceC3048a, C53512x1.m167679a(this.f108400f | 1), this.f108401g);
        }
    }

    /* renamed from: a */
    public static final void m86910a(@NotNull YearMonth month, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        String str;
        Intrinsics.checkNotNullParameter(month, "month");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(691998373);
        boolean z15 = (i15 & 2) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(691998373, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.month.title.DefaultMonthTitle (DefaultMonthTitle.kt:16)");
        }
        interfaceC3048aMo12172C.mo12271u(-1926109828);
        boolean zMo12268t = ((((i14 & 112) ^ 48) > 32 && interfaceC3048aMo12172C.mo12274v(z15)) || (i14 & 48) == 32) | interfaceC3048aMo12172C.mo12268t(month);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            String displayName = month.getMonth().getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
            int year = month.getYear();
            if (z15) {
                str = year + " " + displayName;
            } else {
                str = displayName + " " + year;
            }
            objMo12199O = str;
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        boolean z16 = z15;
        C2711a4.m10603b((String) objMo12199O, C77028m.m241498f(Modifier.INSTANCE, false, a.f108397d, 1, null), C87070f.f359992a.m273295d(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228514p(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 0, 0, 65528);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(month, z16, i14, i15));
        }
    }
}
