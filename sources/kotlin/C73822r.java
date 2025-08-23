package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.C90407h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import n10.EgdsSearchFormLocationField;
import ro2.EnumC65778l;

/* compiled from: DestinationSwapper.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001as\u0010\u000f\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ln10/a;", "originLocationFragment", "destinationLocationFragment", "", "isSearchButtonClicked", "Lkotlin/Function0;", "", "onOriginClick", "onDestinationClick", "onSwapClick", "Lkotlin/Function1;", "Lro2/l;", "", "getErrorMessage", "swapperDescription", "b", "(Ln10/a;Ln10/a;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: to2.r */
/* loaded from: classes2.dex */
public final class C73822r {

    /* compiled from: DestinationSwapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: to2.r$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f298269d;

        /* renamed from: e */
        public final /* synthetic */ EgdsSearchFormLocationField f298270e;

        /* renamed from: f */
        public final /* synthetic */ boolean f298271f;

        /* renamed from: g */
        public final /* synthetic */ Function1<EnumC65778l, String> f298272g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<Unit> function0, EgdsSearchFormLocationField egdsSearchFormLocationField, boolean z14, Function1<? super EnumC65778l, String> function1) {
            this.f298269d = function0;
            this.f298270e = egdsSearchFormLocationField;
            this.f298271f = z14;
            this.f298272g = function1;
        }

        /* renamed from: a */
        public final void m232859a(Modifier it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1924033087, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.DestinationSwapper.<anonymous> (DestinationSwapper.kt:32)");
            }
            C90407h.m82683d(this.f298269d, this.f298270e, this.f298271f ? this.f298272g.invoke(EnumC65778l.f264226d) : "", C3519q2.m15206a(Modifier.INSTANCE, "LeavingFromButton"), false, false, interfaceC3048a, 3072, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m232859a(modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationSwapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: to2.r$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f298273d;

        /* renamed from: e */
        public final /* synthetic */ EgdsSearchFormLocationField f298274e;

        /* renamed from: f */
        public final /* synthetic */ boolean f298275f;

        /* renamed from: g */
        public final /* synthetic */ Function1<EnumC65778l, String> f298276g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<Unit> function0, EgdsSearchFormLocationField egdsSearchFormLocationField, boolean z14, Function1<? super EnumC65778l, String> function1) {
            this.f298273d = function0;
            this.f298274e = egdsSearchFormLocationField;
            this.f298275f = z14;
            this.f298276g = function1;
        }

        /* renamed from: a */
        public final void m232860a(Modifier it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1597892258, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.DestinationSwapper.<anonymous> (DestinationSwapper.kt:42)");
            }
            C90407h.m82683d(this.f298273d, this.f298274e, this.f298275f ? this.f298276g.invoke(EnumC65778l.f264227e) : "", C3519q2.m15206a(Modifier.INSTANCE, "GoingToButton"), false, false, interfaceC3048a, 3072, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m232860a(modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0148  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232857b(final n10.EgdsSearchFormLocationField r16, final n10.EgdsSearchFormLocationField r17, final boolean r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ro2.EnumC65778l, java.lang.String> r22, java.lang.String r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C73822r.m232857b(n10.a, n10.a, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m232858c(EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormLocationField egdsSearchFormLocationField2, boolean z14, Function0 function0, Function0 function02, Function0 function03, Function1 function1, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232857b(egdsSearchFormLocationField, egdsSearchFormLocationField2, z14, function0, function02, function03, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
