package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bb3.C6305f;
import bc3.C6361b;
import bp2.DatePickerData;
import bp2.DateSelectorAttributes;
import bp2.MonthlyPriceInsights;
import cc3.EnumC7844b;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import cf3.C8145a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState;
import cp2.CalendarFlexDateOption;
import cp2.DateSelectorState;
import cp2.EnumC20422c;
import cp2.EnumC20426g;
import cp2.LegalTextState;
import dp2.C22884c;
import du3.C23268a;
import ec3.C24584e;
import ec3.InterfaceC24583d;
import ec3.Selection;
import fc3.DayState;
import gb3.C29279h;
import gc3.EGDSCalendarNavigationAttributes;
import ge.EgdsBasicTab;
import ge.EgdsBasicTabs;
import h10.EGDSDatePickerFlexibilityDatesContentFragment;
import hq2.SoftPackagesState;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C6471c;
import kotlin.C6473e;
import kotlin.C85857x;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import lc3.EGDSDateSelectorAttributes;
import nd3.AbstractC54951c;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarActionElement;
import nd3.EGDSToolBarActionItem;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import qa3.C62169b;
import qr1.C62963h;
import ra3.C63920d;
import ra3.EnumC63917a;
import ra3.EnumC63918b;
import ra3.EnumC63919c;
import rz2.C66903q;
import tz2.AbstractC74583o;
import uo2.C76118a;
import w12.EnumC78671a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87005e;
import za3.C87006f;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;
import zc3.EGDSPillAttributes;
import zo2.InterfaceC88094a;
import zo2.InterfaceC88095b;

/* compiled from: DateSelectorComponent.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0081\u0002\u0010\u001c\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072O\u0010\u0015\u001aK\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\b0\u000f2#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\b0\u00162\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001aI\u0010%\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010$\u001a\u00020#2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b%\u0010&\u001am\u0010(\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u00162\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b(\u0010)\u001aC\u0010/\u001a\u00020\b2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00002\u0006\u0010-\u001a\u00020,2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b/\u00100\u001a;\u00102\u001a\u0002012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b2\u00103\u001a\u0013\u00105\u001a\u000204*\u00020*H\u0002¢\u0006\u0004\b5\u00106\u001a\u000f\u00107\u001a\u00020\nH\u0003¢\u0006\u0004\b7\u00108\u001a\u000f\u00109\u001a\u00020\nH\u0003¢\u0006\u0004\b9\u00108\u001a_\u0010>\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010$\u001a\u00020#2\u0006\u0010;\u001a\u00020:2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u00002\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b>\u0010?\u001a3\u0010@\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u0016H\u0002¢\u0006\u0004\b@\u0010A\u001a3\u0010C\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010B\u001a\u00020\nH\u0003¢\u0006\u0004\bC\u0010D\u001a\u001f\u0010H\u001a\u00020\b2\u0006\u0010E\u001a\u00020\n2\u0006\u0010G\u001a\u00020FH\u0003¢\u0006\u0004\bH\u0010I\u001a\u0017\u0010K\u001a\u00020J2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bK\u0010L\u001a\u001f\u0010N\u001a\u00020M2\u0006\u0010E\u001a\u00020\n2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bN\u0010O\u001a\u0017\u0010Q\u001a\u00020P2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bQ\u0010R¨\u0006S"}, m122960d2 = {"", "Landroidx/compose/ui/Modifier;", "tabsModifiers", "Lbp2/a;", "datePickerData", "Lcp2/g;", "modeSelected", "Lkotlin/Function0;", "", "onSheetDismissed", "", "flexibleCalendarDatesEnabled", "flexibleDatesEnabled", "monthlyPriceInsightsEnabled", "onDateSelectorWithFlexDates", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "startDate", "endDate", "onDoneButtonClicked", "Lkotlin/Function1;", "onFlexDatesDoneButtonClicked", "isSingle", "allowSameDateSelection", "Lhq2/v;", "softPackagesState", "F", "(Ljava/util/List;Lbp2/a;Lcp2/g;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;ZZLhq2/v;Landroidx/compose/runtime/a;III)V", "Lcp2/e;", "state", "Lzo2/a;", "action", "modifier", "Lbp2/c;", "dateSelectorAttributes", "y", "(Lcp2/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lbp2/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "dateSelector", "K", "(Ljava/util/List;Lcp2/e;Lbp2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lnd3/a;", "actions", "Lcf3/a;", "bottomSheetState", "content", "Q", "(Ljava/util/List;Lcf3/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lcd3/d;", "h0", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)Lcd3/d;", "Lnd3/e;", "k0", "(Lnd3/a;)Lnd3/e;", "j0", "(Landroidx/compose/runtime/a;I)Z", "i0", "Lh10/k;", "flexibleDatesDatePicker", "Lge/d1$a;", "flexibleDatesTabs", "W", "(Landroidx/compose/ui/Modifier;Lcp2/e;Lkotlin/jvm/functions/Function1;Lbp2/c;Lh10/k;Ljava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "f0", "(Lcp2/e;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2;", "showFlexibleDatePill", "N", "(Lcp2/e;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;I)V", "isEnabled", "Lfc3/b;", "dayState", "w", "(ZLfc3/b;Landroidx/compose/runtime/a;I)V", "Lra3/c;", "g0", "(Lfc3/b;)Lra3/c;", "Lra3/b;", "e0", "(ZLfc3/b;)Lra3/b;", "Lra3/a;", "d0", "(Lfc3/b;)Lra3/a;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yo2.x */
/* loaded from: classes2.dex */
public final class C85857x {

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.DateSelectorComponentKt$DateSelector$3$1$1", m123675f = "DateSelectorComponent.kt", m123676l = {200}, m123677m = "invokeSuspend")
    /* renamed from: yo2.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354051d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f354052e;

        /* renamed from: f */
        public final /* synthetic */ DateSelectorAttributes f354053f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC24583d interfaceC24583d, DateSelectorAttributes dateSelectorAttributes, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f354052e = interfaceC24583d;
            this.f354053f = dateSelectorAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f354052e, this.f354053f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f354051d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                int iIndexOf = this.f354053f.getCalendarDates().m273300a().indexOf(YearMonth.from((TemporalAccessor) CollectionsKt.m123361v0(this.f354052e.getSelection().m72622b())));
                C6361b scroller = this.f354053f.getScroller();
                this.f354051d = 1;
                if (scroller.m27726d(iIndexOf, 0, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.DateSelectorComponentKt$DateSelectorComponent$3$1", m123675f = "DateSelectorComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yo2.x$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354054d;

        /* renamed from: e */
        public final /* synthetic */ C22884c f354055e;

        /* renamed from: f */
        public final /* synthetic */ DatePickerData f354056f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C22884c c22884c, DatePickerData datePickerData, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f354055e = c22884c;
            this.f354056f = datePickerData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f354055e, this.f354056f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f354054d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f354055e.m67020D(this.f354056f.getPricingInsightsData());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.DateSelectorComponentKt$DateSelectorComponent$4$1", m123675f = "DateSelectorComponent.kt", m123676l = {114}, m123677m = "invokeSuspend")
    /* renamed from: yo2.x$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354057d;

        /* renamed from: e */
        public final /* synthetic */ C22884c f354058e;

        /* renamed from: f */
        public final /* synthetic */ boolean f354059f;

        /* renamed from: g */
        public final /* synthetic */ Function3<String, String, DatePickerData, Unit> f354060g;

        /* renamed from: h */
        public final /* synthetic */ Function1<DatePickerData, Unit> f354061h;

        /* compiled from: DateSelectorComponent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yo2.x$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ boolean f354062d;

            /* renamed from: e */
            public final /* synthetic */ C22884c f354063e;

            /* renamed from: f */
            public final /* synthetic */ Function3<String, String, DatePickerData, Unit> f354064f;

            /* renamed from: g */
            public final /* synthetic */ Function1<DatePickerData, Unit> f354065g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(boolean z14, C22884c c22884c, Function3<? super String, ? super String, ? super DatePickerData, Unit> function3, Function1<? super DatePickerData, Unit> function1) {
                this.f354062d = z14;
                this.f354063e = c22884c;
                this.f354064f = function3;
                this.f354065g = function1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC88095b interfaceC88095b, Continuation<? super Unit> continuation) {
                if (interfaceC88095b instanceof InterfaceC88095b.a) {
                    if (this.f354062d) {
                        this.f354063e.m67021c(new InterfaceC88094a.UpdateBottomSheet(false));
                    }
                    InterfaceC88095b.a aVar = (InterfaceC88095b.a) interfaceC88095b;
                    this.f354064f.invoke(aVar.getStartDate(), aVar.getEndDate(), aVar.getDatePickerData());
                } else {
                    if (!(interfaceC88095b instanceof InterfaceC88095b.b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (this.f354062d) {
                        this.f354063e.m67021c(new InterfaceC88094a.UpdateBottomSheet(false));
                    }
                    this.f354065g.invoke(((InterfaceC88095b.b) interfaceC88095b).getDatePickerData());
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C22884c c22884c, boolean z14, Function3<? super String, ? super String, ? super DatePickerData, Unit> function3, Function1<? super DatePickerData, Unit> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f354058e = c22884c;
            this.f354059f = z14;
            this.f354060g = function3;
            this.f354061h = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f354058e, this.f354059f, this.f354060g, this.f354061h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f354057d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<InterfaceC88095b> interfaceC5604iM67028k = this.f354058e.m67028k();
                a aVar = new a(this.f354059f, this.f354058e, this.f354060g, this.f354061h);
                this.f354057d = 1;
                if (interfaceC5604iM67028k.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo2.x$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<InterfaceC88094a, Unit> {
        public d(Object obj) {
            super(1, obj, C22884c.class, "action", "action(Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/action/DateSelectorAction;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC88094a interfaceC88094a) {
            m269549r(interfaceC88094a);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m269549r(InterfaceC88094a p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C22884c) this.receiver).m67021c(p04);
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yo2.x$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DateSelectorState f354066d;

        /* renamed from: e */
        public final /* synthetic */ C22884c f354067e;

        /* renamed from: f */
        public final /* synthetic */ List<Modifier> f354068f;

        /* renamed from: g */
        public final /* synthetic */ DateSelectorAttributes f354069g;

        /* renamed from: h */
        public final /* synthetic */ boolean f354070h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f354071i;

        /* compiled from: DateSelectorComponent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yo2.x$e$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC88094a, Unit> {
            public a(Object obj) {
                super(1, obj, C22884c.class, "action", "action(Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/action/DateSelectorAction;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC88094a interfaceC88094a) {
                m269553r(interfaceC88094a);
                return Unit.f159932a;
            }

            /* renamed from: r */
            public final void m269553r(InterfaceC88094a p04) {
                Intrinsics.checkNotNullParameter(p04, "p0");
                ((C22884c) this.receiver).m67021c(p04);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e(DateSelectorState dateSelectorState, C22884c c22884c, List<? extends Modifier> list, DateSelectorAttributes dateSelectorAttributes, boolean z14, Function0<Unit> function0) {
            this.f354066d = dateSelectorState;
            this.f354067e = c22884c;
            this.f354068f = list;
            this.f354069g = dateSelectorAttributes;
            this.f354070h = z14;
            this.f354071i = function0;
        }

        /* renamed from: h */
        public static final Unit m269551h(boolean z14, Function0 function0) {
            if (!z14) {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m269552g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-576968786, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.DateSelectorComponent.<anonymous> (DateSelectorComponent.kt:149)");
            }
            DateSelectorState dateSelectorState = this.f354066d;
            C22884c c22884c = this.f354067e;
            interfaceC3048a.mo12271u(2137701341);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c22884c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c22884c);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Function1 function1 = (Function1) ((KFunction) objMo12199O);
            Modifier modifier = (Modifier) CollectionsKt.m123365x0(this.f354068f, 0);
            if (modifier == null) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            DateSelectorAttributes dateSelectorAttributes = this.f354069g;
            interfaceC3048a.mo12271u(2137707099);
            boolean zMo12274v = interfaceC3048a.mo12274v(this.f354070h) | interfaceC3048a.mo12268t(this.f354071i);
            final boolean z14 = this.f354070h;
            final Function0<Unit> function0 = this.f354071i;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: yo2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85857x.e.m269551h(z14, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C85857x.m269546y(dateSelectorState, function1, modifier2, dateSelectorAttributes, (Function0) objMo12199O2, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m269552g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo2.x$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<InterfaceC88094a, Unit> {
        public f(Object obj) {
            super(1, obj, C22884c.class, "action", "action(Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/action/DateSelectorAction;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC88094a interfaceC88094a) {
            m269554r(interfaceC88094a);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m269554r(InterfaceC88094a p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C22884c) this.receiver).m67021c(p04);
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.DateSelectorComponentKt$FlexibleDateSelectorWrapper$1$1", m123675f = "DateSelectorComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yo2.x$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354072d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f354073e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0<Unit> function0, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f354073e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f354073e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f354072d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f354073e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo2.x$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Modifier> f354074d;

        /* renamed from: e */
        public final /* synthetic */ DateSelectorState f354075e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC88094a, Unit> f354076f;

        /* renamed from: g */
        public final /* synthetic */ DateSelectorAttributes f354077g;

        /* renamed from: h */
        public final /* synthetic */ EGDSDatePickerFlexibilityDatesContentFragment f354078h;

        /* renamed from: i */
        public final /* synthetic */ List<EgdsBasicTabs.Tab> f354079i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f354080j;

        /* JADX WARN: Multi-variable type inference failed */
        public h(List<? extends Modifier> list, DateSelectorState dateSelectorState, Function1<? super InterfaceC88094a, Unit> function1, DateSelectorAttributes dateSelectorAttributes, EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment, List<EgdsBasicTabs.Tab> list2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f354074d = list;
            this.f354075e = dateSelectorState;
            this.f354076f = function1;
            this.f354077g = dateSelectorAttributes;
            this.f354078h = eGDSDatePickerFlexibilityDatesContentFragment;
            this.f354079i = list2;
            this.f354080j = function2;
        }

        /* renamed from: a */
        public final void m269555a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1123884922, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.FlexibleDateSelectorWrapper.<anonymous> (DateSelectorComponent.kt:234)");
            }
            Modifier modifier = (Modifier) CollectionsKt.m123365x0(this.f354074d, 1);
            if (modifier == null) {
                modifier = Modifier.INSTANCE;
            }
            C85857x.m269507W(modifier, this.f354075e, this.f354076f, this.f354077g, this.f354078h, this.f354079i, this.f354080j, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269555a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo2.x$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f354081d;

        /* JADX WARN: Multi-variable type inference failed */
        public i(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f354081d = function2;
        }

        /* renamed from: a */
        public final void m269556a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-661676081, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.FlexibleDateSelectorWrapper.<anonymous> (DateSelectorComponent.kt:250)");
            }
            this.f354081d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269556a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yo2.x$j */
    public static final class j implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C8145a f354082d;

        /* renamed from: e */
        public final /* synthetic */ List<EGDSToolBarActionElement> f354083e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f354084f;

        /* JADX WARN: Multi-variable type inference failed */
        public j(C8145a c8145a, List<EGDSToolBarActionElement> list, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f354082d = c8145a;
            this.f354083e = list;
            this.f354084f = function2;
        }

        /* renamed from: i */
        public static final Unit m269559i(C8145a c8145a) {
            c8145a.m33440f();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m269560k(List list, EGDSToolBarActionElement action) {
            Intrinsics.checkNotNullParameter(action, "action");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EGDSToolBarActionElement eGDSToolBarActionElement = (EGDSToolBarActionElement) it.next();
                if (Intrinsics.m123810e(eGDSToolBarActionElement, action)) {
                    eGDSToolBarActionElement.m171011a().invoke();
                    return Unit.f159932a;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        /* renamed from: h */
        public final void m269561h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-993633967, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.Sheet.<anonymous> (DateSelectorComponent.kt:278)");
            }
            final C8145a c8145a = this.f354082d;
            final List<EGDSToolBarActionElement> list = this.f354083e;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f354084f;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC54976y.a aVar = new AbstractC54976y.a(C76118a.m238292e(interfaceC3048a, 0));
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            String strM223057b = C71330i.m223057b(C18376R.string.accessibility_close_button, interfaceC3048a, 0);
            Modifier modifierM15206a = C3519q2.m15206a(companion, "SearchFormEGDSTeamToolbar");
            interfaceC3048a.mo12271u(-1233420843);
            boolean zMo12268t = interfaceC3048a.mo12268t(c8145a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yo2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85857x.j.m269559i(c8145a);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1233413298);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(list);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: yo2.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C85857x.j.m269560k(list, (EGDSToolBarActionElement) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C29279h.m87161b(aVar, enumC54971t, function0, modifierM15206a, null, null, null, false, strM223057b, null, list, (Function1) objMo12199O2, null, interfaceC3048a, AbstractC54976y.a.f217507d | 3120, 0, 4848);
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m269561h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo2.x$k */
    public /* synthetic */ class k {

        /* renamed from: a */
        public static final /* synthetic */ int[] f354085a;

        static {
            int[] iArr = new int[EnumC20422c.values().length];
            try {
                iArr[EnumC20422c.f70164f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20422c.f70165g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f354085a = iArr;
        }
    }

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo2.x$l */
    public static final class l implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DateSelectorState f354086d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC88094a, Unit> f354087e;

        /* renamed from: f */
        public final /* synthetic */ boolean f354088f;

        /* JADX WARN: Multi-variable type inference failed */
        public l(DateSelectorState dateSelectorState, Function1<? super InterfaceC88094a, Unit> function1, boolean z14) {
            this.f354086d = dateSelectorState;
            this.f354087e = function1;
            this.f354088f = z14;
        }

        /* renamed from: a */
        public final void m269562a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1354767849, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.getSelectorAlertContent.<anonymous> (DateSelectorComponent.kt:421)");
            }
            C85857x.m269498N(this.f354086d, this.f354087e, this.f354088f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269562a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m269485A(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m269486B(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m269487C(InterfaceC84103o0 interfaceC84103o0, InterfaceC24583d interfaceC24583d, DateSelectorAttributes dateSelectorAttributes) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC24583d, dateSelectorAttributes, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m269488D(Function1 function1, DateSelectorAttributes dateSelectorAttributes, InterfaceC24583d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new InterfaceC88094a.OnDoneButtonClicked(it, dateSelectorAttributes.getUpperBound()));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m269489E(DateSelectorState dateSelectorState, Function1 function1, Modifier modifier, DateSelectorAttributes dateSelectorAttributes, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m269546y(dateSelectorState, function1, modifier, dateSelectorAttributes, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012e  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269490F(java.util.List<? extends androidx.compose.p019ui.Modifier> r40, @org.jetbrains.annotations.NotNull final bp2.DatePickerData r41, cp2.EnumC20426g r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r43, boolean r44, boolean r45, boolean r46, kotlin.jvm.functions.Function0<kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super bp2.DatePickerData, kotlin.Unit> r48, kotlin.jvm.functions.Function1<? super bp2.DatePickerData, kotlin.Unit> r49, boolean r50, boolean r51, hq2.SoftPackagesState r52, androidx.compose.runtime.InterfaceC3048a r53, final int r54, final int r55, final int r56) {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C85857x.m269490F(java.util.List, bp2.a, cp2.g, kotlin.jvm.functions.Function0, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, boolean, boolean, hq2.v, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m269491G() {
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m269492H(DatePickerData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m269493I(List list, DatePickerData datePickerData, EnumC20426g enumC20426g, Function0 function0, boolean z14, boolean z15, boolean z16, Function0 function02, Function3 function3, Function1 function1, boolean z17, boolean z18, SoftPackagesState softPackagesState, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m269490F(list, datePickerData, enumC20426g, function0, z14, z15, z16, function02, function3, function1, z17, z18, softPackagesState, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m269494J(List list, DatePickerData datePickerData, EnumC20426g enumC20426g, Function0 function0, boolean z14, boolean z15, boolean z16, Function0 function02, Function3 function3, Function1 function1, boolean z17, boolean z18, SoftPackagesState softPackagesState, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m269490F(list, datePickerData, enumC20426g, function0, z14, z15, z16, function02, function3, function1, z17, z18, softPackagesState, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011b  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269495K(java.util.List<? extends androidx.compose.p019ui.Modifier> r25, final cp2.DateSelectorState r26, final bp2.DateSelectorAttributes r27, final kotlin.jvm.functions.Function1<? super zo2.InterfaceC88094a, kotlin.Unit> r28, final kotlin.jvm.functions.Function0<kotlin.Unit> r29, final kotlin.jvm.functions.Function0<kotlin.Unit> r30, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C85857x.m269495K(java.util.List, cp2.e, bp2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m269496L(Function1 function1) {
        function1.invoke(InterfaceC88094a.a.f364491a);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m269497M(List list, DateSelectorState dateSelectorState, DateSelectorAttributes dateSelectorAttributes, Function1 function1, Function0 function0, Function0 function02, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m269495K(list, dateSelectorState, dateSelectorAttributes, function1, function0, function02, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m269498N(final DateSelectorState dateSelectorState, final Function1<? super InterfaceC88094a, Unit> function1, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-729319930);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(dateSelectorState) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-729319930, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.SelectorAlertContent (DateSelectorComponent.kt:437)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(-55349135);
            if (z14) {
                float fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
                int selectedIndex = dateSelectorState.getCalendarFlexDateState().getSelectedIndex();
                interfaceC3048aMo12172C.mo12271u(-55341237);
                List<CalendarFlexDateOption> listM59358c = dateSelectorState.getCalendarFlexDateState().m59358c();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM59358c, 10));
                for (CalendarFlexDateOption calendarFlexDateOption : listM59358c) {
                    String label = calendarFlexDateOption.getLabel();
                    String leadingIconToken = calendarFlexDateOption.getLeadingIconToken();
                    interfaceC3048aMo12172C.mo12271u(-55338900);
                    Integer numM195972m = leadingIconToken != null ? C62963h.m195972m(leadingIconToken, null, interfaceC3048aMo12172C, 0, 1) : null;
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList.add(new EGDSPillAttributes(label, numM195972m, null, false, 12, null));
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-55336635);
                boolean z15 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yo2.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C85857x.m269499O(function1, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C6473e.m28129b(null, fM48144E5, null, arrayList, selectedIndex, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 5);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85857x.m269500P(dateSelectorState, function1, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m269499O(Function1 function1, int i14) {
        function1.invoke(new InterfaceC88094a.UpdateCalendarFlexSelectedOption(i14));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m269500P(DateSelectorState dateSelectorState, Function1 function1, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269498N(dateSelectorState, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m269501Q(List<EGDSToolBarActionElement> list, final C8145a c8145a, final Function0<Unit> function0, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        List<EGDSToolBarActionElement> list2;
        int i16;
        List<EGDSToolBarActionElement> list3;
        final List<EGDSToolBarActionElement> list4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1379751987);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            list2 = list;
        } else if ((i14 & 6) == 0) {
            list2 = list;
            i16 = (interfaceC3048aMo12172C.mo12203Q(list2) ? 4 : 2) | i14;
        } else {
            list2 = list;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c8145a) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            list4 = list2;
        } else {
            List<EGDSToolBarActionElement> listM123527n = i17 != 0 ? C41063f.m123527n() : list2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1379751987, i18, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.Sheet (DateSelectorComponent.kt:261)");
            }
            interfaceC3048aMo12172C.mo12271u(-1778515343);
            boolean zM269530j0 = m269530j0(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (zM269530j0) {
                interfaceC3048aMo12172C.mo12271u(700667789);
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C76118a.m238289b(interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(-1778508901);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new Function1() { // from class: yo2.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C85857x.m269502R((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), "DateSelectorBottomSheet");
                interfaceC3048aMo12172C.mo12271u(-1778499707);
                int i19 = i18 & 112;
                boolean z14 = (i19 == 32) | ((i18 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: yo2.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85857x.m269503S(c8145a, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C6471c.m28081a(modifierM15206a, c8145a, false, null, false, true, (Function0) objMo12199O2, null, C76975c.m241308e(-993633967, true, new j(c8145a, listM123527n, function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, i19 | 100884480, 140);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
                list3 = listM123527n;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1778468368);
                boolean zM269528i0 = m269528i0(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                if (zM269528i0) {
                    interfaceC3048aMo12172C.mo12271u(702091030);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(-1778465221);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: yo2.d
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C85857x.m269504T((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    int i24 = i18 >> 3;
                    List<EGDSToolBarActionElement> list5 = listM123527n;
                    list3 = list5;
                    C87006f.m273044b(C2043r1.m7573h(C77028m.m241498f(companion2, false, (Function1) objMo12199O3, 1, null), 0.0f, 1, null), EnumC54971t.f217476f, function0, m269526h0(list5, function0, function2, interfaceC3048aMo12172C, (i18 & 14) | (i24 & 112) | (i24 & 896), 0), true, false, interfaceC3048aMo12172C, 221232 | (i18 & 896) | (AbstractC7990d.f41022c << 9), 0);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    list3 = listM123527n;
                    interfaceC3048aMo12172C.mo12271u(702501904);
                    int i25 = i18 >> 3;
                    AbstractC7990d abstractC7990dM269526h0 = m269526h0(list3, function0, function2, interfaceC3048aMo12172C, (i18 & 14) | (i25 & 112) | (i25 & 896), 0);
                    EnumC7989c enumC7989c = EnumC7989c.f41017g;
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(-1778446629);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: yo2.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C85857x.m269505U((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C87005e.m273033a(abstractC7990dM269526h0, C77028m.m241498f(companion3, false, (Function1) objMo12199O4, 1, null), false, enumC7989c, function0, interfaceC3048aMo12172C, AbstractC7990d.f41022c | 3072 | (57344 & (i18 << 6)), 4);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            list4 = list3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85857x.m269506V(list4, c8145a, function0, function2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m269502R(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m269503S(C8145a c8145a, Function0 function0) {
        if (!c8145a.m33438d()) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m269504T(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m269505U(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m269506V(List list, C8145a c8145a, Function0 function0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m269501Q(list, c8145a, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m269507W(final Modifier modifier, final DateSelectorState dateSelectorState, final Function1<? super InterfaceC88094a, Unit> function1, final DateSelectorAttributes dateSelectorAttributes, final EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment, final List<EgdsBasicTabs.Tab> list, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String label;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(366413674);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dateSelectorState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dateSelectorAttributes) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(eGDSDatePickerFlexibilityDatesContentFragment) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(366413674, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.ShowContentWithFlexibleDates (DateSelectorComponent.kt:375)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(979165336);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                EgdsBasicTab egdsBasicTab = ((EgdsBasicTabs.Tab) it.next()).getEgdsBasicTab();
                EGDSTab eGDSTab = null;
                if (egdsBasicTab != null && (label = egdsBasicTab.getLabel()) != null) {
                    eGDSTab = new EGDSTab(label, false, 2, null);
                }
                if (eGDSTab != null) {
                    arrayList.add(eGDSTab);
                }
            }
            if (arrayList.isEmpty()) {
                interfaceC3048aMo12172C.mo12262r();
            } else {
                AbstractC40124b.c cVar = AbstractC40124b.c.f156113f;
                int selectedTabIndex = dateSelectorState.getSelectedTabIndex();
                interfaceC3048aMo12172C.mo12271u(585784126);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yo2.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C85857x.m269508X(function1, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i16 = i15;
                C6305f.m27639c(cVar, arrayList, selectedTabIndex, null, 0.0f, (Function1) objMo12199O, interfaceC3048aMo12172C, AbstractC40124b.c.f156115h, 24);
                int i17 = k.f354085a[EnumC20422c.INSTANCE.m59364b(dateSelectorState.getSelectedTabIndex()).ordinal()];
                if (i17 == 1) {
                    interfaceC3048aMo12172C.mo12271u(585789800);
                    function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 18) & 14));
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (i17 != 2) {
                        interfaceC3048aMo12172C.mo12271u(585787521);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(979699341);
                    abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322529j.getId());
                    FlexibleDatesContentState flexibleDatesContentState = dateSelectorState.getFlexibleDatesContentState();
                    LegalTextState legalTextState = dateSelectorState.getLegalTextState();
                    boolean monthlyPriceInsightsEnabled = dateSelectorState.getFeatures().getMonthlyPriceInsightsEnabled();
                    MonthlyPriceInsights monthlyPriceInsights = dateSelectorState.getMonthlyPriceInsights();
                    String submitButtonLabel = dateSelectorAttributes.getSubmitButtonLabel();
                    if (submitButtonLabel == null) {
                        submitButtonLabel = "";
                    }
                    C85838n0.m269457m(modifier, eGDSDatePickerFlexibilityDatesContentFragment, flexibleDatesContentState, legalTextState, function1, function1, monthlyPriceInsightsEnabled, monthlyPriceInsights, submitButtonLabel, m269528i0(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 9) & 112) | (57344 & (i16 << 6)) | (458752 & (i16 << 9)), 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85857x.m269509Y(modifier, dateSelectorState, function1, dateSelectorAttributes, eGDSDatePickerFlexibilityDatesContentFragment, list, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m269508X(Function1 function1, int i14) {
        function1.invoke(new InterfaceC88094a.OnSelectedTab(i14));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m269509Y(Modifier modifier, DateSelectorState dateSelectorState, Function1 function1, DateSelectorAttributes dateSelectorAttributes, EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment, List list, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269507W(modifier, dateSelectorState, function1, dateSelectorAttributes, eGDSDatePickerFlexibilityDatesContentFragment, list, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final EnumC63917a m269518d0(DayState dayState) {
        List<LocalDate> listM72622b = dayState.getSelectionState().getSelection().m72622b();
        LocalDate date = dayState.getDate();
        return dayState.m80093e() ? (Intrinsics.m123810e(date, CollectionsKt.firstOrNull(listM72622b)) || Intrinsics.m123810e(date, CollectionsKt.m123306I0(listM72622b))) ? EnumC63917a.f254859f : EnumC63917a.f254858e : EnumC63917a.f254857d;
    }

    /* renamed from: e0 */
    public static final EnumC63918b m269520e0(boolean z14, DayState dayState) {
        return (z14 && dayState.getIsFromCurrentMonth()) ? EnumC63918b.f254862d : EnumC63918b.f254863e;
    }

    /* renamed from: f0 */
    public static final Function2<InterfaceC3048a, Integer, Unit> m269522f0(DateSelectorState dateSelectorState, Function1<? super InterfaceC88094a, Unit> function1) {
        boolean z14 = dateSelectorState.getFeatures().getFlexibleCalendarDatesEnabled() && !dateSelectorState.getCalendarFlexDateState().m59358c().isEmpty();
        if (z14) {
            return C76975c.m241306c(-1354767849, true, new l(dateSelectorState, function1, z14));
        }
        return null;
    }

    /* renamed from: g0 */
    public static final EnumC63919c m269524g0(DayState dayState) {
        return dayState.m80094f() ? EnumC63919c.f254870f : EnumC63919c.f254868d;
    }

    /* renamed from: h0 */
    public static final AbstractC7990d m269526h0(List<EGDSToolBarActionElement> list, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) throws Resources.NotFoundException {
        AbstractC7990d eVar;
        interfaceC3048a.mo12271u(-971899765);
        List<EGDSToolBarActionElement> listM123527n = (i15 & 1) != 0 ? C41063f.m123527n() : list;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-971899765, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.getToolbarStyle (DateSelectorComponent.kt:320)");
        }
        String strM223057b = C71330i.m223057b(C18376R.string.accessibility_close_button, interfaceC3048a, 0);
        if (C76118a.m238294g(interfaceC3048a, 0)) {
            eVar = new AbstractC7990d.f("", function0, strM223057b, null, listM123527n, null, false, function2, 40, null);
        } else {
            List<EGDSToolBarActionElement> list2 = listM123527n;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(m269532k0((EGDSToolBarActionElement) it.next()));
            }
            eVar = new AbstractC7990d.e("", function0, strM223057b, null, arrayList, null, false, function2, 40, null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eVar;
    }

    /* renamed from: i0 */
    public static final boolean m269528i0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1133415004);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1133415004, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.shouldBeFullScreen (DateSelectorComponent.kt:364)");
        }
        boolean zM238297j = C76118a.m238297j(interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM238297j;
    }

    /* renamed from: j0 */
    public static final boolean m269530j0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1221655694);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1221655694, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.shouldBeModalScreen (DateSelectorComponent.kt:361)");
        }
        boolean z14 = false;
        if (C76118a.m238297j(interfaceC3048a, 0) && C76118a.m238293f(interfaceC3048a, 0)) {
            z14 = true;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: k0 */
    public static final EGDSToolBarActionItem m269532k0(EGDSToolBarActionElement eGDSToolBarActionElement) {
        AbstractC54951c iconContent = eGDSToolBarActionElement.getIconContent();
        return new EGDSToolBarActionItem(eGDSToolBarActionElement.getId(), iconContent instanceof AbstractC54951c.Icon ? Integer.valueOf(((AbstractC54951c.Icon) iconContent).getIconResource()) : iconContent instanceof AbstractC54951c.Badge ? Integer.valueOf(((AbstractC54951c.Badge) iconContent).getIconResource()) : null, eGDSToolBarActionElement.getTitle(), eGDSToolBarActionElement.getContentDescription(), eGDSToolBarActionElement.getOnClickLabel(), eGDSToolBarActionElement.getEnabled(), eGDSToolBarActionElement.m171011a());
    }

    /* renamed from: w */
    public static final void m269544w(final boolean z14, final DayState dayState, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1412450988);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dayState) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1412450988, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.CustomizeSelectedDay (DateSelectorComponent.kt:458)");
            }
            C63920d.m198799b(String.valueOf(dayState.getDate().getDayOfMonth()), m269524g0(dayState), m269520e0(z14, dayState), Modifier.INSTANCE, null, m269518d0(dayState), interfaceC3048aMo12172C, 3072, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85857x.m269545x(z14, dayState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m269545x(boolean z14, DayState dayState, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m269544w(z14, dayState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m269546y(final DateSelectorState dateSelectorState, final Function1<? super InterfaceC88094a, Unit> function1, final Modifier modifier, final DateSelectorAttributes dateSelectorAttributes, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        DateSelectorState dateSelectorState2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1358079188);
        if ((i14 & 6) == 0) {
            dateSelectorState2 = dateSelectorState;
            i15 = (interfaceC3048aMo12172C.mo12203Q(dateSelectorState2) ? 4 : 2) | i14;
        } else {
            dateSelectorState2 = dateSelectorState;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dateSelectorAttributes) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1358079188, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.DateSelector (DateSelectorComponent.kt:172)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            EnumC7844b selectionMode = dateSelectorState2.getSelectionMode();
            Selection dateSelection = dateSelectorState2.getDateSelection();
            interfaceC3048aMo12172C.mo12271u(968151535);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function2() { // from class: yo2.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C85857x.m269547z(function1, (Selection) obj, (Selection) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i15;
            final InterfaceC24583d interfaceC24583dM72624a = C24584e.m72624a(false, dateSelection, selectionMode, null, true, (Function2) objMo12199O2, null, interfaceC3048aMo12172C, 24576, 73);
            EGDSCalendarDates calendarDates = dateSelectorAttributes.getCalendarDates();
            interfaceC3048aMo12172C.mo12271u(968159791);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: yo2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C85857x.m269485A((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifier, false, (Function1) objMo12199O3, 1, null), "DateSelector");
            EGDSCalendarAttributes calendarAttributes = dateSelectorAttributes.getCalendarAttributes();
            C6361b scroller = dateSelectorAttributes.getScroller();
            EGDSCalendarNavigationAttributes calendarNavigationAttributes = dateSelectorAttributes.getCalendarNavigationAttributes();
            EGDSDateSelectorAttributes attributes = dateSelectorAttributes.getAttributes();
            interfaceC3048aMo12172C.mo12271u(968163553);
            boolean z15 = (i17 & 57344) == 16384;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: yo2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85857x.m269486B(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function02 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(968176645);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12268t(interfaceC24583dM72624a) | interfaceC3048aMo12172C.mo12203Q(dateSelectorAttributes);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: yo2.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85857x.m269487C(coroutineScope, interfaceC24583dM72624a, dateSelectorAttributes);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function0 function03 = (Function0) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(968188157);
            boolean zMo12203Q2 = (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(dateSelectorAttributes);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: yo2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C85857x.m269488D(function1, dateSelectorAttributes, (InterfaceC24583d) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62169b.m193730r(calendarDates, calendarAttributes, scroller, calendarNavigationAttributes, attributes, modifierM15206a, null, interfaceC24583dM72624a, function02, function03, null, (Function1) objMo12199O6, interfaceC3048aMo12172C, EGDSCalendarDates.f359993e | (EGDSDateSelectorAttributes.f174667n << 12), 0, 1088);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85857x.m269489E(dateSelectorState, function1, modifier, dateSelectorAttributes, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m269547z(Function1 function1, Selection oldSelection, Selection newSelection) {
        Intrinsics.checkNotNullParameter(oldSelection, "oldSelection");
        Intrinsics.checkNotNullParameter(newSelection, "newSelection");
        function1.invoke(new InterfaceC88094a.OnSelectionChanged(oldSelection, newSelection));
        return Unit.f159932a;
    }
}
