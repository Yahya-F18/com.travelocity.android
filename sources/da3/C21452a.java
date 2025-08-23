package da3;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bc3.C6361b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ec3.InterfaceC24583d;
import fa3.C26703a;
import fa3.C26704b;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;
import zb3.InterfaceC87072h;

/* compiled from: EGDSCalendar.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aA\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lzb3/g;", "dates", "Lzb3/e;", "calendarAttributes", "Lec3/d;", "selectionState", "Lbc3/b;", "scroller", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lzb3/g;Lzb3/e;Lec3/d;Lbc3/b;Landroidx/compose/runtime/a;II)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: da3.a */
/* loaded from: classes7.dex */
public final class C21452a {

    /* compiled from: EGDSCalendar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: da3.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f74034d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarDates f74035e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarAttributes f74036f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC24583d f74037g;

        /* renamed from: h */
        public final /* synthetic */ C6361b f74038h;

        /* renamed from: i */
        public final /* synthetic */ int f74039i;

        /* renamed from: j */
        public final /* synthetic */ int f74040j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, EGDSCalendarDates eGDSCalendarDates, EGDSCalendarAttributes eGDSCalendarAttributes, InterfaceC24583d interfaceC24583d, C6361b c6361b, int i14, int i15) {
            super(2);
            this.f74034d = modifier;
            this.f74035e = eGDSCalendarDates;
            this.f74036f = eGDSCalendarAttributes;
            this.f74037g = interfaceC24583d;
            this.f74038h = c6361b;
            this.f74039i = i14;
            this.f74040j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C21452a.m63001a(this.f74034d, this.f74035e, this.f74036f, this.f74037g, this.f74038h, interfaceC3048a, C53512x1.m167679a(this.f74039i | 1), this.f74040j);
        }
    }

    /* compiled from: EGDSCalendar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: da3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f74041d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f74042e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f74043f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarDates f74044g;

        /* renamed from: h */
        public final /* synthetic */ C6361b f74045h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EGDSCalendarAttributes eGDSCalendarAttributes, Modifier modifier, InterfaceC24583d interfaceC24583d, EGDSCalendarDates eGDSCalendarDates, C6361b c6361b) {
            super(2);
            this.f74041d = eGDSCalendarAttributes;
            this.f74042e = modifier;
            this.f74043f = interfaceC24583d;
            this.f74044g = eGDSCalendarDates;
            this.f74045h = c6361b;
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
                C3049b.m12472S(-688886315, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.EGDSCalendar.<anonymous> (EGDSCalendar.kt:49)");
            }
            if (this.f74041d.getDayCell().getAspectRatio() instanceof InterfaceC87072h.b) {
                interfaceC3048a.mo12271u(-541180399);
                C26704b.m79192a(this.f74042e, this.f74043f, this.f74041d, this.f74044g, this.f74045h, interfaceC3048a, 4096, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-540895943);
                C26703a.m79186b(this.f74042e, this.f74043f, this.f74041d, this.f74044g, this.f74045h, interfaceC3048a, 4096, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCalendar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: da3.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f74046d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarDates f74047e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarAttributes f74048f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC24583d f74049g;

        /* renamed from: h */
        public final /* synthetic */ C6361b f74050h;

        /* renamed from: i */
        public final /* synthetic */ int f74051i;

        /* renamed from: j */
        public final /* synthetic */ int f74052j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Modifier modifier, EGDSCalendarDates eGDSCalendarDates, EGDSCalendarAttributes eGDSCalendarAttributes, InterfaceC24583d interfaceC24583d, C6361b c6361b, int i14, int i15) {
            super(2);
            this.f74046d = modifier;
            this.f74047e = eGDSCalendarDates;
            this.f74048f = eGDSCalendarAttributes;
            this.f74049g = interfaceC24583d;
            this.f74050h = c6361b;
            this.f74051i = i14;
            this.f74052j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C21452a.m63001a(this.f74046d, this.f74047e, this.f74048f, this.f74049g, this.f74050h, interfaceC3048a, C53512x1.m167679a(this.f74051i | 1), this.f74052j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0150  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m63001a(androidx.compose.p019ui.Modifier r30, zb3.EGDSCalendarDates r31, zb3.EGDSCalendarAttributes r32, ec3.InterfaceC24583d r33, bc3.C6361b r34, androidx.compose.runtime.InterfaceC3048a r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: da3.C21452a.m63001a(androidx.compose.ui.Modifier, zb3.g, zb3.e, ec3.d, bc3.b, androidx.compose.runtime.a, int, int):void");
    }
}
