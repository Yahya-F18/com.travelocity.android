package nb3;

import androidx.compose.p019ui.Modifier;
import cc3.EnumC7843a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import java.time.YearMonth;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;
import zb3.EnumC87075k;

/* compiled from: Semantics.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0016\u0010\u000eR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000eR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001d\u0010\u000eR/\u0010\u000f\u001a\u00020\n*\u00020\u001f2\u0006\u0010 \u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\r\u0010!\"\u0004\b\u0011\u0010\"*\u0004\b#\u0010$R/\u0010)\u001a\u00020\u0010*\u00020\u001f2\u0006\u0010 \u001a\u00020\u00108@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b%\u0010&\"\u0004\b\u000b\u0010'*\u0004\b(\u0010$R/\u0010.\u001a\u00020\u0014*\u00020\u001f2\u0006\u0010 \u001a\u00020\u00148@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b*\u0010+\"\u0004\b\u001c\u0010,*\u0004\b-\u0010$R/\u00103\u001a\u00020\u0018*\u00020\u001f2\u0006\u0010 \u001a\u00020\u00188@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b/\u00100\"\u0004\b\u0015\u00101*\u0004\b2\u0010$R/\u0010\u0006\u001a\u00020\u0005*\u00020\u001f2\u0006\u0010 \u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b4\u00105\"\u0004\b\u0019\u00106*\u0004\b7\u0010$¨\u00068"}, m122960d2 = {"Lnb3/a;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "Lcc3/a;", "handleType", "b", "(Landroidx/compose/ui/Modifier;Lcc3/a;)Landroidx/compose/ui/Modifier;", "Lv1/v;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv1/v;", "getDaySelected", "()Lv1/v;", "daySelected", "Ljava/time/LocalDate;", "d", "getDayKey$core_travelocityRelease", "dayKey", "Ljava/time/YearMonth;", "e", "getMonthKey$core_travelocityRelease", "monthKey", "Lzb3/k;", PhoneLaunchActivity.TAG, "getSelectionHandleStyleKey$core_travelocityRelease", "selectionHandleStyleKey", "g", "getSelectionHandleTypeKey$core_travelocityRelease", "selectionHandleTypeKey", "Lv1/w;", "<set-?>", "(Lv1/w;)Z", "(Lv1/w;Z)V", "getDaySelected$delegate", "(Lnb3/a;Lv1/w;)Ljava/lang/Object;", "getDay$core_travelocityRelease", "(Lv1/w;)Ljava/time/LocalDate;", "(Lv1/w;Ljava/time/LocalDate;)V", "getDay$core_travelocityRelease$delegate", "day", "getMonth$core_travelocityRelease", "(Lv1/w;)Ljava/time/YearMonth;", "(Lv1/w;Ljava/time/YearMonth;)V", "getMonth$core_travelocityRelease$delegate", "month", "getHandleStyle$core_travelocityRelease", "(Lv1/w;)Lzb3/k;", "(Lv1/w;Lzb3/k;)V", "getHandleStyle$core_travelocityRelease$delegate", "handleStyle", "getHandleType", "(Lv1/w;)Lcc3/a;", "(Lv1/w;Lcc3/a;)V", "getHandleType$delegate", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nb3.a */
/* loaded from: classes7.dex */
public final class C53925a {

    /* renamed from: b */
    public static final /* synthetic */ KProperty<Object>[] f216177b = {Reflection.m123845i(new MutablePropertyReference2Impl(C53925a.class, "daySelected", "getDaySelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53925a.class, "day", "getDay$core_travelocityRelease(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/time/LocalDate;", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53925a.class, "month", "getMonth$core_travelocityRelease(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/time/YearMonth;", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53925a.class, "handleStyle", "getHandleStyle$core_travelocityRelease(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Lcom/expediagroup/egds/components/core/model/calendar/attributes/EGDSCalendarSelectionHandleRounding;", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C53925a.class, "handleType", "getHandleType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Lcom/expediagroup/egds/components/core/model/calendar/selection/SelectionHandleSemanticsType;", 0))};

    /* renamed from: a */
    @NotNull
    public static final C53925a f216176a = new C53925a();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Boolean> daySelected = new C77037v<>("DaySelected", null, 2, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<LocalDate> dayKey = new C77037v<>("Day", null, 2, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<YearMonth> monthKey = new C77037v<>("Month", null, 2, null);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<EnumC87075k> selectionHandleStyleKey = new C77037v<>("SelectionHandleStyle", null, 2, null);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<EnumC7843a> selectionHandleTypeKey = new C77037v<>("SelectionHandleType", null, 2, null);

    /* renamed from: h */
    public static final int f216183h = C77037v.f312934d;

    /* compiled from: Semantics.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: nb3.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC7843a f216184d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EnumC7843a enumC7843a) {
            super(1);
            this.f216184d = enumC7843a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53925a.f216176a.m168936f(semantics, this.f216184d);
        }
    }

    @NotNull
    /* renamed from: b */
    public final Modifier m168932b(@NotNull Modifier modifier, @NotNull EnumC7843a handleType) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(handleType, "handleType");
        return C77028m.m241498f(modifier, false, new a(handleType), 1, null);
    }

    /* renamed from: c */
    public final void m168933c(@NotNull InterfaceC77038w interfaceC77038w, @NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        Intrinsics.checkNotNullParameter(localDate, "<set-?>");
        dayKey.m241682d(interfaceC77038w, f216177b[1], localDate);
    }

    /* renamed from: d */
    public final void m168934d(@NotNull InterfaceC77038w interfaceC77038w, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        daySelected.m241682d(interfaceC77038w, f216177b[0], Boolean.valueOf(z14));
    }

    /* renamed from: e */
    public final void m168935e(@NotNull InterfaceC77038w interfaceC77038w, @NotNull EnumC87075k enumC87075k) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        Intrinsics.checkNotNullParameter(enumC87075k, "<set-?>");
        selectionHandleStyleKey.m241682d(interfaceC77038w, f216177b[3], enumC87075k);
    }

    /* renamed from: f */
    public final void m168936f(InterfaceC77038w interfaceC77038w, EnumC7843a enumC7843a) {
        selectionHandleTypeKey.m241682d(interfaceC77038w, f216177b[4], enumC7843a);
    }

    /* renamed from: g */
    public final void m168937g(@NotNull InterfaceC77038w interfaceC77038w, @NotNull YearMonth yearMonth) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        Intrinsics.checkNotNullParameter(yearMonth, "<set-?>");
        monthKey.m241682d(interfaceC77038w, f216177b[2], yearMonth);
    }
}
