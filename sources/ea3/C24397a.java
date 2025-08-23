package ea3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cc3.EnumC7844b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import ec3.InterfaceC24583d;
import fc3.DayState;
import fc3.InterfaceC26980a;
import ha3.C31662a;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;
import jb3.C36375d;
import jr3.C37921a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53925a;
import org.jetbrains.annotations.NotNull;
import p002a0.C0009e;
import p002a0.C0015k;
import p002a0.C0019o;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p396l2.C42759h;
import p607t1.C71330i;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import zb3.C87070f;
import zb3.DatesAccessibilityLabels;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSDayCellAttributes;
import zb3.EnumC87075k;

/* compiled from: DayContainer.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u001a7\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a6\u0010\u0014\u001a\u00020\n*\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a6\u0010\u0019\u001a\u00020\n*\u00020\u00112\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a+\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010%\u001a\u00020$2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b%\u0010&\u001a'\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b(\u0010)\u001a?\u00100\u001a\u00020'2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020'2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u001bH\u0003¢\u0006\u0004\b0\u00101\u001a/\u00102\u001a\u00020'2\u0006\u0010+\u001a\u00020*2\u0006\u0010/\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020'2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b2\u00103\u001a?\u00107\u001a\u00020\n2\u0006\u0010+\u001a\u00020*2\u0006\u00105\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u001bH\u0002¢\u0006\u0004\b7\u00108\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006<²\u0006\f\u00109\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010:\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010;\u001a\u00020$8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lfc3/a;", "day", "", "weekdayIndex", "Lec3/d;", "selectionState", "Lzb3/e;", "calendarAttributes", "Ljava/time/LocalDate;", "firstDayOfMonthCard", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfc3/a;ILec3/d;Lzb3/e;Ljava/time/LocalDate;Landroidx/compose/runtime/a;I)V", "Lfc3/b;", "dayState", PhoneLaunchActivity.TAG, "(Lzb3/e;Lfc3/b;Landroidx/compose/runtime/a;I)V", "Lf1/c;", "Landroidx/compose/ui/graphics/Color;", "gridLineColor", "p", "(Lf1/c;Lfc3/b;Ljava/time/LocalDate;IJ)V", "firstDayOfDaysGrid", "dayIndex", "color", "o", "(Lf1/c;Ljava/time/LocalDate;Lfc3/a;IJ)V", "", "isPressed", "Lzb3/k;", "selectionHandleRounding", "Lkotlin/Pair;", "Landroidx/compose/foundation/j;", "Landroidx/compose/ui/graphics/f2;", "q", "(ZLzb3/k;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "", "r", "(Lfc3/a;Lec3/d;)F", "", "m", "(Lzb3/e;Lfc3/b;Lec3/d;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "Landroid/content/Context;", "context", "dateFormattedDescription", "Lzb3/d;", "datesAccessibilityLabels", "isDateEnabled", "n", "(Landroid/content/Context;Ljava/lang/String;Lzb3/d;Lec3/d;Lfc3/b;ZLandroidx/compose/runtime/a;I)Ljava/lang/String;", "k", "(Landroid/content/Context;ZLjava/lang/String;Lzb3/d;)Ljava/lang/String;", "Landroid/view/View;", "view", "autoSubmitEnabled", "l", "(Landroid/content/Context;Landroid/view/View;Lec3/d;Lfc3/b;Lzb3/e;Z)V", "isSelected", "isFocused", "dayZIndex", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ea3.a */
/* loaded from: classes7.dex */
public final class C24397a {

    /* compiled from: DayContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ea3.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26980a f86762d;

        /* renamed from: e */
        public final /* synthetic */ boolean f86763e;

        /* renamed from: f */
        public final /* synthetic */ String f86764f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f86765g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC26980a interfaceC26980a, boolean z14, String str, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            super(1);
            this.f86762d = interfaceC26980a;
            this.f86763e = z14;
            this.f86764f = str;
            this.f86765g = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "Day");
            C53925a c53925a = C53925a.f216176a;
            c53925a.m168933c(semantics, this.f86762d.getDate());
            c53925a.m168934d(semantics, C24397a.m72113b(this.f86765g));
            if (!this.f86763e) {
                C77035t.m241647l(semantics);
            }
            C77035t.m241632d0(semantics, this.f86764f);
        }
    }

    /* compiled from: DayContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ea3.a$b */
    public static final class b extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f86766d;

        /* renamed from: e */
        public final /* synthetic */ DayState f86767e;

        /* renamed from: f */
        public final /* synthetic */ LocalDate f86768f;

        /* renamed from: g */
        public final /* synthetic */ int f86769g;

        /* renamed from: h */
        public final /* synthetic */ long f86770h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EGDSCalendarAttributes eGDSCalendarAttributes, DayState dayState, LocalDate localDate, int i14, long j14) {
            super(1);
            this.f86766d = eGDSCalendarAttributes;
            this.f86767e = dayState;
            this.f86768f = localDate;
            this.f86769g = i14;
            this.f86770h = j14;
        }

        /* renamed from: a */
        public final void m72130a(@NotNull InterfaceC26241c drawWithContent) {
            Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
            if (this.f86766d.getShowGridlines()) {
                C24397a.m72127p(drawWithContent, this.f86767e, this.f86768f, this.f86769g, this.f86770h);
            } else {
                drawWithContent.mo77875z0();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m72130a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* compiled from: DayContainer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ea3.a$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f86771d;

        /* renamed from: e */
        public final /* synthetic */ DayState f86772e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f86773f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC26980a f86774g;

        /* renamed from: h */
        public final /* synthetic */ Context f86775h;

        /* renamed from: i */
        public final /* synthetic */ View f86776i;

        /* renamed from: j */
        public final /* synthetic */ boolean f86777j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(EGDSCalendarAttributes eGDSCalendarAttributes, DayState dayState, InterfaceC24583d interfaceC24583d, InterfaceC26980a interfaceC26980a, Context context, View view, boolean z14) {
            super(0);
            this.f86771d = eGDSCalendarAttributes;
            this.f86772e = dayState;
            this.f86773f = interfaceC24583d;
            this.f86774g = interfaceC26980a;
            this.f86775h = context;
            this.f86776i = view;
            this.f86777j = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Resources.NotFoundException {
            EGDSDayCellAttributes dayCell = this.f86771d.getDayCell();
            DayState dayState = this.f86772e;
            InterfaceC24583d interfaceC24583d = this.f86773f;
            InterfaceC26980a interfaceC26980a = this.f86774g;
            Context context = this.f86775h;
            View view = this.f86776i;
            EGDSCalendarAttributes eGDSCalendarAttributes = this.f86771d;
            boolean z14 = this.f86777j;
            if (!dayCell.m273315b().invoke(dayState).booleanValue()) {
                dayCell.m273318e().invoke(dayState);
                return;
            }
            dayCell.m273317d().invoke(dayState);
            interfaceC24583d.mo72603e(interfaceC26980a.getDate());
            C24397a.m72123l(context, view, interfaceC24583d, dayState, eGDSCalendarAttributes, z14);
        }
    }

    /* compiled from: DayContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ea3.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26980a f86778d;

        /* renamed from: e */
        public final /* synthetic */ int f86779e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f86780f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarAttributes f86781g;

        /* renamed from: h */
        public final /* synthetic */ LocalDate f86782h;

        /* renamed from: i */
        public final /* synthetic */ int f86783i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC26980a interfaceC26980a, int i14, InterfaceC24583d interfaceC24583d, EGDSCalendarAttributes eGDSCalendarAttributes, LocalDate localDate, int i15) {
            super(2);
            this.f86778d = interfaceC26980a;
            this.f86779e = i14;
            this.f86780f = interfaceC24583d;
            this.f86781g = eGDSCalendarAttributes;
            this.f86782h = localDate;
            this.f86783i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C24397a.m72112a(this.f86778d, this.f86779e, this.f86780f, this.f86781g, this.f86782h, interfaceC3048a, C53512x1.m167679a(this.f86783i | 1));
        }
    }

    /* compiled from: DayContainer.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ea3.a$e */
    public static final class e extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26980a f86784d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f86785e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC26980a interfaceC26980a, InterfaceC24583d interfaceC24583d) {
            super(0);
            this.f86784d = interfaceC26980a;
            this.f86785e = interfaceC24583d;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(C24397a.m72129r(this.f86784d, this.f86785e));
        }
    }

    /* compiled from: DayContainer.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ea3.a$f */
    public static final class f extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public final /* synthetic */ DayState f86786d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(DayState dayState) {
            super(0);
            this.f86786d = dayState;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f86786d.m80093e());
        }
    }

    /* compiled from: DayContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ea3.a$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f86787d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(EGDSCalendarAttributes eGDSCalendarAttributes) {
            super(1);
            this.f86787d = eGDSCalendarAttributes;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53925a.f216176a.m168935e(semantics, this.f86787d.getSelectionHandleRounding());
        }
    }

    /* compiled from: DayContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ea3.a$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f86788d;

        /* renamed from: e */
        public final /* synthetic */ DayState f86789e;

        /* renamed from: f */
        public final /* synthetic */ int f86790f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(EGDSCalendarAttributes eGDSCalendarAttributes, DayState dayState, int i14) {
            super(2);
            this.f86788d = eGDSCalendarAttributes;
            this.f86789e = dayState;
            this.f86790f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C24397a.m72117f(this.f86788d, this.f86789e, interfaceC3048a, C53512x1.m167679a(this.f86790f | 1));
        }
    }

    /* renamed from: a */
    public static final void m72112a(@NotNull InterfaceC26980a day, int i14, @NotNull InterfaceC24583d selectionState, @NotNull EGDSCalendarAttributes calendarAttributes, @NotNull LocalDate firstDayOfMonthCard, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(day, "day");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(firstDayOfMonthCard, "firstDayOfMonthCard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-350442653);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-350442653, i15, -1, "com.expediagroup.egds.components.core.composables.calendar.day.DayContainer (DayContainer.kt:70)");
        }
        interfaceC3048aMo12172C.mo12271u(-1783009184);
        int i16 = (i15 & 14) ^ 6;
        int i17 = i15 & 896;
        int i18 = i17 ^ 384;
        boolean z14 = ((i16 > 4 && interfaceC3048aMo12172C.mo12268t(day)) || (i15 & 6) == 4) | ((i18 > 256 && interfaceC3048aMo12172C.mo12268t(selectionState)) || (i15 & 384) == 256);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new DayState(day, selectionState);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        DayState dayState = (DayState) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(-1783006422);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(dayState);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = C53493s2.m167617d(new f(dayState));
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O2;
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(-1783003163);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = C0015k.m16a();
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O3;
        interfaceC3048aMo12172C.mo12262r();
        InterfaceC53426d3<Boolean> interfaceC53426d3M10a = C0009e.m10a(interfaceC0016l, interfaceC3048aMo12172C, 6);
        Pair<BorderStroke, InterfaceC3172f2> pairM72128q = m72128q(m72115d(C0019o.m23a(interfaceC0016l, interfaceC3048aMo12172C, 6)), calendarAttributes.getSelectionHandleRounding(), interfaceC3048aMo12172C, 0);
        BorderStroke borderStrokeM122967a = pairM72128q.m122967a();
        InterfaceC3172f2 interfaceC3172f2M122968b = pairM72128q.m122968b();
        interfaceC3048aMo12172C.mo12271u(-1782992986);
        boolean z15 = ((i18 > 256 && interfaceC3048aMo12172C.mo12268t(selectionState)) || (i15 & 384) == 256) | ((i16 > 4 && interfaceC3048aMo12172C.mo12268t(day)) || (i15 & 6) == 4);
        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
        if (z15 || objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = C53493s2.m167617d(new e(day, selectionState));
            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
        }
        InterfaceC53426d3 interfaceC53426d32 = (InterfaceC53426d3) objMo12199O4;
        interfaceC3048aMo12172C.mo12262r();
        long jM273293b = C87070f.f359992a.m273293b(interfaceC3048aMo12172C, 6);
        boolean zBooleanValue = calendarAttributes.getDayCell().m273315b().invoke(dayState).booleanValue();
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        int i19 = (i15 >> 9) & 14;
        String strM72124m = m72124m(calendarAttributes, dayState, selectionState, interfaceC3048aMo12172C, i17 | i19);
        View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        boolean zBooleanValue2 = ((Boolean) interfaceC3048aMo12172C.mo12231e(C21585p.m63422c())).booleanValue();
        Modifier.Companion companion2 = Modifier.INSTANCE;
        interfaceC3048aMo12172C.mo12271u(-1782972050);
        boolean zMo12268t2 = ((i16 > 4 && interfaceC3048aMo12172C.mo12268t(day)) || (i15 & 6) == 4) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) | interfaceC3048aMo12172C.mo12274v(zBooleanValue) | interfaceC3048aMo12172C.mo12268t(strM72124m);
        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t2 || objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = new a(day, zBooleanValue, strM72124m, interfaceC53426d3);
            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM8469b = C2258n.m8469b(C36375d.m108757d(FocusableKt.m6657c(C3082j.m12849d(BorderKt.m6643e(C3274k.m13892a(C2043r1.m7569d(C2043r1.m7572g(C77028m.m241497e(companion2, true, (Function1) objMo12199O5), 1.0f / (7 - i14)), 0.0f, 1, null), m72116e(interfaceC53426d32)), borderStrokeM122967a, interfaceC3172f2M122968b), new b(calendarAttributes, dayState, firstDayOfMonthCard, i14, jM273293b)), false, interfaceC0016l, 1, null), m72114c(interfaceC53426d3M10a)), interfaceC0016l, null, false, null, C77024i.m241438h(C77024i.INSTANCE.m241445a()), new c(calendarAttributes, dayState, selectionState, day, context, view, zBooleanValue2), 12, null);
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8469b);
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
        C2024l c2024l = C2024l.f10204a;
        interfaceC3048aMo12172C.mo12271u(495738492);
        if (m72113b(interfaceC53426d3)) {
            m72117f(calendarAttributes, dayState, interfaceC3048aMo12172C, i19);
        }
        interfaceC3048aMo12172C.mo12262r();
        calendarAttributes.getDayCell().m273316c().invoke(c2024l, dayState, interfaceC3048aMo12172C, 6);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(day, i14, selectionState, calendarAttributes, firstDayOfMonthCard, i15));
        }
    }

    /* renamed from: b */
    public static final boolean m72113b(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: c */
    public static final boolean m72114c(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: d */
    public static final boolean m72115d(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final float m72116e(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: f */
    public static final void m72117f(EGDSCalendarAttributes eGDSCalendarAttributes, DayState dayState, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        EGDSCalendarAttributes eGDSCalendarAttributes2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1118650957);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSCalendarAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dayState) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            eGDSCalendarAttributes2 = eGDSCalendarAttributes;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1118650957, i15, -1, "com.expediagroup.egds.components.core.composables.calendar.day.DrawSelectionIndicator (DayContainer.kt:160)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-434739909);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(eGDSCalendarAttributes);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            eGDSCalendarAttributes2 = eGDSCalendarAttributes;
            C31662a.m94063c(dayState.getDate(), dayState.getSelectionState(), C77028m.m241498f(modifierM7571f, false, (Function1) objMo12199O, 1, null), eGDSCalendarAttributes2, interfaceC3048aMo12172C, ((i15 << 9) & 7168) | 8, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(eGDSCalendarAttributes2, dayState, i14));
        }
    }

    /* renamed from: k */
    public static final String m72122k(Context context, boolean z14, String str, DatesAccessibilityLabels datesAccessibilityLabels) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        if (z14) {
            C37921a c37921aM113662l = C37921a.m113651c(context, C18376R.string.accessibility_calendar_date_available).m113662l("date_description", str);
            String selectableAccessibilityLabel = datesAccessibilityLabels.getDateSelectionAccessibilityLabels().getSelectableAccessibilityLabel();
            if (selectableAccessibilityLabel == null) {
                selectableAccessibilityLabel = resources.getString(C18376R.string.accessibility_calendar_default_selectable_label);
                Intrinsics.checkNotNullExpressionValue(selectableAccessibilityLabel, "getString(...)");
            }
            return c37921aM113662l.m113662l("selectable_label", selectableAccessibilityLabel).m113657b().toString();
        }
        C37921a c37921aM113662l2 = C37921a.m113651c(context, C18376R.string.accessibility_calendar_date_unavailable).m113662l("date_description", str);
        String unselectableAccessibilityLabel = datesAccessibilityLabels.getDateSelectionAccessibilityLabels().getUnselectableAccessibilityLabel();
        if (unselectableAccessibilityLabel == null) {
            unselectableAccessibilityLabel = resources.getString(C18376R.string.accessibility_calendar_default_unselectable_label);
            Intrinsics.checkNotNullExpressionValue(unselectableAccessibilityLabel, "getString(...)");
        }
        return c37921aM113662l2.m113662l("unselectable_label", unselectableAccessibilityLabel).m113657b().toString();
    }

    /* renamed from: l */
    public static final void m72123l(Context context, View view, InterfaceC24583d interfaceC24583d, DayState dayState, EGDSCalendarAttributes eGDSCalendarAttributes, boolean z14) throws Resources.NotFoundException {
        String str = DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).format(dayState.getDate());
        DatesAccessibilityLabels datesAccessibilityLabels = eGDSCalendarAttributes.getDatesAccessibilityLabels();
        Resources resources = context.getResources();
        List<LocalDate> listM72622b = interfaceC24583d.getSelection().m72622b();
        boolean zIsEmpty = listM72622b.isEmpty();
        LocalDate localDate = (LocalDate) CollectionsKt.firstOrNull(listM72622b);
        LocalDate localDate2 = (LocalDate) CollectionsKt.m123306I0(listM72622b);
        LocalDate date = dayState.getDate();
        String string = null;
        if (!zIsEmpty) {
            String string2 = "";
            if (interfaceC24583d.getSelectionMode() == EnumC7844b.f40263e) {
                string = !z14 ? resources.getString(C18376R.string.f55982xe8750382) : "";
            } else if (Intrinsics.m123810e(date, localDate) && !interfaceC24583d.mo72606h()) {
                C37921a c37921aM113651c = C37921a.m113651c(context, C18376R.string.accessibility_calendar_start_date_selected_live_announcement);
                String endDateAccessibilityLabel = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getEndDateAccessibilityLabel();
                if (endDateAccessibilityLabel == null) {
                    endDateAccessibilityLabel = resources.getString(C18376R.string.accessibility_calendar_default_end_date_label);
                    Intrinsics.checkNotNullExpressionValue(endDateAccessibilityLabel, "getString(...)");
                }
                string = c37921aM113651c.m113662l("end_date_label", endDateAccessibilityLabel).m113657b().toString();
            } else if (Intrinsics.m123810e(date, localDate2)) {
                C37921a c37921aM113662l = C37921a.m113651c(context, C18376R.string.accessibility_calendar_end_date_selected_live_announcement).m113662l("date_description", str);
                String endDateAccessibilityLabel2 = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getEndDateAccessibilityLabel();
                if (endDateAccessibilityLabel2 == null) {
                    endDateAccessibilityLabel2 = resources.getString(C18376R.string.accessibility_calendar_default_end_date_label);
                    Intrinsics.checkNotNullExpressionValue(endDateAccessibilityLabel2, "getString(...)");
                }
                String string3 = c37921aM113662l.m113662l("end_date_label", endDateAccessibilityLabel2).m113657b().toString();
                if (!z14) {
                    C37921a c37921aM113651c2 = C37921a.m113651c(context, C18376R.string.accessibility_calendar_end_date_manual_submit_live_announcement);
                    String startDateAccessibilityLabel = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getStartDateAccessibilityLabel();
                    if (startDateAccessibilityLabel == null) {
                        startDateAccessibilityLabel = resources.getString(C18376R.string.accessibility_calendar_default_start_date_label);
                        Intrinsics.checkNotNullExpressionValue(startDateAccessibilityLabel, "getString(...)");
                    }
                    C37921a c37921aM113662l2 = c37921aM113651c2.m113662l("start_date_label", startDateAccessibilityLabel);
                    String endDateAccessibilityLabel3 = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getEndDateAccessibilityLabel();
                    if (endDateAccessibilityLabel3 == null) {
                        endDateAccessibilityLabel3 = resources.getString(C18376R.string.accessibility_calendar_default_end_date_label);
                        Intrinsics.checkNotNullExpressionValue(endDateAccessibilityLabel3, "getString(...)");
                    }
                    string2 = c37921aM113662l2.m113662l("end_date_label", endDateAccessibilityLabel3).m113657b().toString();
                }
                string = string3 + " " + string2;
            }
        }
        if (string != null) {
            view.announceForAccessibility(string);
        }
    }

    /* renamed from: m */
    public static final String m72124m(EGDSCalendarAttributes eGDSCalendarAttributes, DayState dayState, InterfaceC24583d interfaceC24583d, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048a2;
        interfaceC3048a.mo12271u(-1961005733);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1961005733, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.day.buildDateContentDescription (DayContainer.kt:255)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        StringBuilder sb4 = new StringBuilder();
        String strM72125n = DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).format(dayState.getDate());
        DatesAccessibilityLabels datesAccessibilityLabels = eGDSCalendarAttributes.getDatesAccessibilityLabels();
        boolean isCurrentDay = dayState.getIsCurrentDay();
        boolean zBooleanValue = eGDSCalendarAttributes.getDayCell().m273315b().invoke(dayState).booleanValue();
        interfaceC3048a.mo12271u(196216395);
        if (isCurrentDay) {
            sb4.append(C71330i.m223057b(C18376R.string.accessibility_calendar_today_date_label, interfaceC3048a, 0) + " ");
        }
        interfaceC3048a.mo12262r();
        EnumC7844b selectionMode = interfaceC24583d.getSelectionMode();
        if (selectionMode == EnumC7844b.f40264f || selectionMode == EnumC7844b.f40263e) {
            Intrinsics.m123812g(strM72125n);
            interfaceC3048a2 = interfaceC3048a;
            strM72125n = m72125n(context, strM72125n, datesAccessibilityLabels, interfaceC24583d, dayState, zBooleanValue, interfaceC3048a2, ((i14 << 3) & 7168) | 8 | ((i14 << 9) & 57344));
        } else {
            interfaceC3048a2 = interfaceC3048a;
        }
        sb4.append(strM72125n);
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return string;
    }

    /* renamed from: n */
    public static final String m72125n(Context context, String str, DatesAccessibilityLabels datesAccessibilityLabels, InterfaceC24583d interfaceC24583d, DayState dayState, boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM72122k;
        interfaceC3048a.mo12271u(-774074337);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-774074337, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.day.dateContentDescription (DayContainer.kt:287)");
        }
        List<LocalDate> listM72622b = interfaceC24583d.getSelection().m72622b();
        boolean zIsEmpty = listM72622b.isEmpty();
        LocalDate localDate = (LocalDate) CollectionsKt.firstOrNull(listM72622b);
        LocalDate localDate2 = (LocalDate) CollectionsKt.m123306I0(listM72622b);
        LocalDate date = dayState.getDate();
        if (zIsEmpty) {
            interfaceC3048a.mo12271u(-2101486827);
            interfaceC3048a.mo12262r();
            strM72122k = m72122k(context, z14, str, datesAccessibilityLabels);
        } else if (interfaceC24583d.getSelectionMode() == EnumC7844b.f40263e && Intrinsics.m123810e(date, localDate)) {
            interfaceC3048a.mo12271u(-721376882);
            interfaceC3048a.mo12262r();
            strM72122k = C37921a.m113651c(context, C18376R.string.accessibility_calendar_single_date_selected_content_description).m113662l("date_description", str).m113662l("single_date_label", datesAccessibilityLabels.getSingleDateAccessibilityLabel()).m113657b().toString();
        } else if (Intrinsics.m123810e(date, localDate) && Intrinsics.m123810e(localDate, localDate2) && interfaceC24583d.mo72606h()) {
            interfaceC3048a.mo12271u(-720897653);
            C37921a c37921aM113662l = C37921a.m113651c(context, C18376R.string.f55981x8ee13f71).m113662l("date_description", str);
            String startDateAccessibilityLabel = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getStartDateAccessibilityLabel();
            interfaceC3048a.mo12271u(-2101457554);
            if (startDateAccessibilityLabel == null) {
                startDateAccessibilityLabel = C71330i.m223057b(C18376R.string.accessibility_calendar_default_start_date_label, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C37921a c37921aM113662l2 = c37921aM113662l.m113662l("start_date_label", startDateAccessibilityLabel);
            String endDateAccessibilityLabel = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getEndDateAccessibilityLabel();
            if (endDateAccessibilityLabel == null) {
                endDateAccessibilityLabel = C71330i.m223057b(C18376R.string.accessibility_calendar_default_end_date_label, interfaceC3048a, 0);
            }
            strM72122k = c37921aM113662l2.m113662l("end_date_label", endDateAccessibilityLabel).m113657b().toString();
            interfaceC3048a.mo12262r();
        } else if (Intrinsics.m123810e(date, localDate)) {
            interfaceC3048a.mo12271u(-720188125);
            C37921a c37921aM113662l3 = C37921a.m113651c(context, C18376R.string.accessibility_calendar_start_date_selected_content_description).m113662l("date_description", str);
            String startDateAccessibilityLabel2 = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getStartDateAccessibilityLabel();
            if (startDateAccessibilityLabel2 == null) {
                startDateAccessibilityLabel2 = C71330i.m223057b(C18376R.string.accessibility_calendar_default_start_date_label, interfaceC3048a, 0);
            }
            strM72122k = c37921aM113662l3.m113662l("start_date_label", startDateAccessibilityLabel2).m113657b().toString();
            interfaceC3048a.mo12262r();
        } else if (Intrinsics.m123810e(date, localDate2)) {
            interfaceC3048a.mo12271u(-719688405);
            C37921a c37921aM113662l4 = C37921a.m113651c(context, C18376R.string.accessibility_calendar_end_date_selected_content_description).m113662l("date_description", str);
            String endDateAccessibilityLabel2 = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getEndDateAccessibilityLabel();
            if (endDateAccessibilityLabel2 == null) {
                endDateAccessibilityLabel2 = C71330i.m223057b(C18376R.string.accessibility_calendar_default_end_date_label, interfaceC3048a, 0);
            }
            strM72122k = c37921aM113662l4.m113662l("end_date_label", endDateAccessibilityLabel2).m113657b().toString();
            interfaceC3048a.mo12262r();
        } else if (date.isAfter(localDate) && date.isBefore(localDate2)) {
            interfaceC3048a.mo12271u(-719152043);
            C37921a c37921aM113662l5 = C37921a.m113651c(context, C18376R.string.f55980x67585de9).m113662l("date_description", str);
            String startDateAccessibilityLabel3 = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getStartDateAccessibilityLabel();
            interfaceC3048a.mo12271u(-2101401554);
            if (startDateAccessibilityLabel3 == null) {
                startDateAccessibilityLabel3 = C71330i.m223057b(C18376R.string.accessibility_calendar_default_start_date_label, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C37921a c37921aM113662l6 = c37921aM113662l5.m113662l("start_date_label", startDateAccessibilityLabel3);
            String endDateAccessibilityLabel3 = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getEndDateAccessibilityLabel();
            if (endDateAccessibilityLabel3 == null) {
                endDateAccessibilityLabel3 = C71330i.m223057b(C18376R.string.accessibility_calendar_default_end_date_label, interfaceC3048a, 0);
            }
            strM72122k = c37921aM113662l6.m113662l("end_date_label", endDateAccessibilityLabel3).m113657b().toString();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-2101386763);
            interfaceC3048a.mo12262r();
            strM72122k = m72122k(context, z14, str, datesAccessibilityLabels);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM72122k;
    }

    /* renamed from: o */
    public static final void m72126o(InterfaceC26241c interfaceC26241c, LocalDate localDate, InterfaceC26980a interfaceC26980a, int i14, long j14) {
        int i15;
        float fMo6765w1 = interfaceC26241c.mo6765w1(C42759h.m134762p(1));
        if (Duration.between(localDate.atStartOfDay(), interfaceC26980a.getDate().atStartOfDay()).toDays() < 7) {
            i15 = 2;
            InterfaceC26244f.m77890q0(interfaceC26241c, j14, C21061g.INSTANCE.m61908c(), C21062h.m61909a(C21067m.m61968i(interfaceC26241c.mo77893d()) - (fMo6765w1 / 2), 0.0f), fMo6765w1, 0, null, 0.0f, null, 0, 496, null);
        } else {
            i15 = 2;
        }
        float f14 = fMo6765w1 / i15;
        InterfaceC26244f.m77890q0(interfaceC26241c, j14, C21062h.m61909a(C21067m.m61968i(interfaceC26241c.mo77893d()) - f14, 0.0f), C21062h.m61909a(C21067m.m61968i(interfaceC26241c.mo77893d()) - f14, C21067m.m61966g(interfaceC26241c.mo77893d()) - f14), fMo6765w1, 0, null, 0.0f, null, 0, 496, null);
        InterfaceC26244f.m77890q0(interfaceC26241c, j14, C21062h.m61909a(0.0f, C21067m.m61966g(interfaceC26241c.mo77893d()) - f14), C21062h.m61909a(C21067m.m61968i(interfaceC26241c.mo77893d()) - f14, C21067m.m61966g(interfaceC26241c.mo77893d()) - f14), fMo6765w1, 0, null, 0.0f, null, 0, 496, null);
        if (i14 == 0) {
            InterfaceC26244f.m77890q0(interfaceC26241c, j14, C21061g.INSTANCE.m61908c(), C21062h.m61909a(0.0f, C21067m.m61966g(interfaceC26241c.mo77893d()) - f14), fMo6765w1, 0, null, 0.0f, null, 0, 496, null);
        }
    }

    /* renamed from: p */
    public static final void m72127p(InterfaceC26241c interfaceC26241c, DayState dayState, LocalDate localDate, int i14, long j14) {
        if (dayState.m80094f() && dayState.getSelectionState().getSelection().getStartEndRangeSameDate()) {
            m72126o(interfaceC26241c, localDate, dayState, i14, j14);
            interfaceC26241c.mo77875z0();
        } else {
            interfaceC26241c.mo77875z0();
            m72126o(interfaceC26241c, localDate, dayState, i14, j14);
        }
    }

    /* renamed from: q */
    public static final Pair<BorderStroke, InterfaceC3172f2> m72128q(boolean z14, EnumC87075k enumC87075k, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1585859567);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1585859567, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.day.getPressedContainerBorder (DayContainer.kt:229)");
        }
        interfaceC3048a.mo12271u(-803284521);
        BorderStroke borderStrokeM7183a = z14 ? C1962k.m7183a(C18518c.f60317a.m48456s0(interfaceC3048a, C18518c.f60318b), C18516a.f60310a.m46920H3(interfaceC3048a, C18516a.f60311b)) : C1962k.m7183a(C42759h.m134762p(0), Color.INSTANCE.m13137g());
        interfaceC3048a.mo12262r();
        Pair<BorderStroke, InterfaceC3172f2> pairM122991a = TuplesKt.m122991a(borderStrokeM7183a, C2329e.m8720d(enumC87075k.m273310b(interfaceC3048a, (i14 >> 3) & 14)));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pairM122991a;
    }

    /* renamed from: r */
    public static final float m72129r(@NotNull InterfaceC26980a day, @NotNull InterfaceC24583d selectionState) {
        Intrinsics.checkNotNullParameter(day, "day");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        return (selectionState.mo72599a(day.getDate()) && selectionState.getSelection().getStartEndRangeSameDate()) ? 1.0f : 0.0f;
    }
}
