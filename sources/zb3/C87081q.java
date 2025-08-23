package zb3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.DayOfWeek;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pb3.C59848a;

/* compiled from: EGDSMonthHeaderAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lzb3/m;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzb3/m;Landroidx/compose/runtime/a;I)Ljava/util/List;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zb3.q */
/* loaded from: classes7.dex */
public final class C87081q {
    @NotNull
    /* renamed from: a */
    public static final List<String> m273324a(@NotNull EGDSCalendarWeekdaysAttributes eGDSCalendarWeekdaysAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(eGDSCalendarWeekdaysAttributes, "<this>");
        interfaceC3048a.mo12271u(1004065536);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1004065536, i14, -1, "com.expediagroup.egds.components.core.model.calendar.attributes.rememberWeekDays (EGDSMonthHeaderAttributes.kt:51)");
        }
        EnumC87076l weekDayFormat = eGDSCalendarWeekdaysAttributes.getWeekDayFormat();
        DayOfWeek firstDayOfTheWeek = eGDSCalendarWeekdaysAttributes.getFirstDayOfTheWeek();
        interfaceC3048a.mo12271u(-2027477844);
        boolean zMo12268t = interfaceC3048a.mo12268t(weekDayFormat) | interfaceC3048a.mo12268t(firstDayOfTheWeek);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C59848a.m187093a(eGDSCalendarWeekdaysAttributes.getWeekDayFormat(), eGDSCalendarWeekdaysAttributes.getFirstDayOfTheWeek());
            interfaceC3048a.mo12187I(objMo12199O);
        }
        List<String> list = (List) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return list;
    }
}
