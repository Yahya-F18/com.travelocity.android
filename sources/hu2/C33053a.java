package hu2;

import androidx.compose.foundation.text.C2376e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p658v0.C76975c;
import p724x1.C81400d;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;

/* compiled from: ExternalRecommendationCarousel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hu2.a */
/* loaded from: classes2.dex */
public final class C33053a {

    /* renamed from: a */
    @NotNull
    public static final C33053a f124590a = new C33053a();

    /* renamed from: b */
    @NotNull
    public static Function4<C81400d, Function1<? super Integer, Unit>, InterfaceC3048a, Integer, Unit> f124591b = C76975c.m241306c(236907579, false, a.f124592d);

    /* compiled from: ExternalRecommendationCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hu2.a$a */
    public static final class a implements Function4<C81400d, Function1<? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f124592d = new a();

        /* renamed from: a */
        public final void m97995a(C81400d annotatedString, Function1<? super Integer, Unit> clickHandler, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(annotatedString, "annotatedString");
            Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(annotatedString) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048a.mo12203Q(clickHandler) ? 32 : 16;
            }
            if ((i15 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(236907579, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ComposableSingletons$ExternalRecommendationCarouselKt.lambda-1.<anonymous> (ExternalRecommendationCarousel.kt:605)");
            }
            C2376e.m8965a(annotatedString, C3519q2.m15206a(Modifier.INSTANCE, "More Info Description"), new TextStyle(0L, 0L, (FontWeight) null, (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, 0, 0, new AbstractC52073a.d(null, null, 0, null, 15, null).mo163778c(interfaceC3048a, AbstractC52073a.d.f208128f), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16646143, (DefaultConstructorMarker) null), false, 0, 0, null, clickHandler, interfaceC3048a, (i15 & 14) | 48 | ((i15 << 18) & 29360128), Constants.SWIPE_MIN_DISTANCE);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(C81400d c81400d, Function1<? super Integer, ? extends Unit> function1, InterfaceC3048a interfaceC3048a, Integer num) {
            m97995a(c81400d, function1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<C81400d, Function1<? super Integer, Unit>, InterfaceC3048a, Integer, Unit> m97994a() {
        return f124591b;
    }
}
