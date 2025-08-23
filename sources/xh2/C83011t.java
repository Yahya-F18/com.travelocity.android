package xh2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.lodging.C9324R;
import du3.C23268a;
import java.time.LocalDate;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.DateRangeInput;
import md3.AbstractC52073a;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p556qy.PropertyAvailabilityQuery;
import p607t1.C71330i;
import pc3.EnumC59867a;
import pq1.C60875j;
import qr1.C62963h;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: AvailabilityCalendarMessage.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lmd0/lc0;", "dateRange", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", PhoneLaunchActivity.TAG, "(Lmd0/u40;Ljava/lang/String;Lmd0/lc0;Lwz2/a;Luz2/f;Lvz2/e;Landroidx/compose/runtime/a;II)V", "l", "(Landroidx/compose/runtime/a;I)V", "Lxh2/v;", "state", "g", "(Lxh2/v;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xh2.t */
/* loaded from: classes19.dex */
public final class C83011t {

    /* compiled from: AvailabilityCalendarMessage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendarMessageKt$AvailabilityCalendarMessage$2$1", m123675f = "AvailabilityCalendarMessage.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xh2.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f342570d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyAvailabilityQuery.Data> f342571e;

        /* renamed from: f */
        public final /* synthetic */ PropertyAvailabilityQuery f342572f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f342573g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f342574h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyAvailabilityQuery.Data> interfaceC0087n, PropertyAvailabilityQuery propertyAvailabilityQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f342571e = interfaceC0087n;
            this.f342572f = propertyAvailabilityQuery;
            this.f342573g = enumC81214a;
            this.f342574h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f342571e, this.f342572f, this.f342573g, this.f342574h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f342570d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f342571e, this.f342572f, this.f342573g, this.f342574h, false, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AvailabilityCalendarMessage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendarMessageKt$AvailabilityCalendarMessage$3$1", m123675f = "AvailabilityCalendarMessage.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xh2.t$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f342575d;

        /* renamed from: e */
        public final /* synthetic */ List<PropertyAvailabilityQuery.PropertyAvailabilityCalendar> f342576e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f342577f;

        /* renamed from: g */
        public final /* synthetic */ String f342578g;

        /* renamed from: h */
        public final /* synthetic */ DateRangeInput f342579h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<PropertyAvailabilityQuery.PropertyAvailabilityCalendar> list, InterfaceC74589u interfaceC74589u, String str, DateRangeInput dateRangeInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f342576e = list;
            this.f342577f = interfaceC74589u;
            this.f342578g = str;
            this.f342579h = dateRangeInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f342576e, this.f342577f, this.f342578g, this.f342579h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f342575d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<PropertyAvailabilityQuery.PropertyAvailabilityCalendar> list = this.f342576e;
            if (list == null || list.isEmpty()) {
                C74588t.m234663a(this.f342577f, new AbstractC74587s.Error("AvailabilityCalendarMessage", "No calendars found for propertyId: " + this.f342578g + " and dateRange: " + this.f342579h, C41077t.m123594n(TuplesKt.m122991a("Calendars", this.f342576e == null ? "null" : HttpUrl.PATH_SEGMENT_ENCODE_SET_URI), TuplesKt.m122991a("LoB", "Lodging"))));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AvailabilityCalendarMessage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendarMessageKt$AvailabilityCalendarMessage$4$1$1", m123675f = "AvailabilityCalendarMessage.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xh2.t$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f342580d;

        /* renamed from: e */
        public final /* synthetic */ C83012u f342581e;

        /* renamed from: f */
        public final /* synthetic */ PropertyAvailabilityQuery.PropertyAvailabilityCalendar f342582f;

        /* renamed from: g */
        public final /* synthetic */ DateRangeInput f342583g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C83012u c83012u, PropertyAvailabilityQuery.PropertyAvailabilityCalendar propertyAvailabilityCalendar, DateRangeInput dateRangeInput, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f342581e = c83012u;
            this.f342582f = propertyAvailabilityCalendar;
            this.f342583g = dateRangeInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f342581e, this.f342582f, this.f342583g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f342580d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C83012u c83012u = this.f342581e;
            PropertyAvailabilityQuery.Configuration configuration = this.f342582f.getConfiguration();
            List<PropertyAvailabilityQuery.Day> listM197254b = this.f342582f.m197254b();
            if (listM197254b == null) {
                listM197254b = C41063f.m123527n();
            }
            c83012u.m262058r3(configuration, listM197254b, LocalDate.of(this.f342583g.getStart().getYear(), this.f342583g.getStart().getMonth(), this.f342583g.getStart().getDay()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AvailabilityCalendarMessage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.t$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f342584a;

        static {
            int[] iArr = new int[EnumC83013v.values().length];
            try {
                iArr[EnumC83013v.f342593d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC83013v.f342594e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC83013v.f342595f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f342584a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0118  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m262047f(@org.jetbrains.annotations.NotNull final md0.ContextInput r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, final md0.DateRangeInput r26, wz2.EnumC81214a r27, uz2.EnumC76865f r28, vz2.AbstractC78634e r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 895
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xh2.C83011t.m262047f(md0.u40, java.lang.String, md0.lc0, wz2.a, uz2.f, vz2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final void m262048g(@NotNull final EnumC83013v state, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Triple triple;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(788657060);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(788657060, i15, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendarMessage (AvailabilityCalendarMessage.kt:141)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "availability message");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            int i16 = d.f342584a[state.ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(-1829707058);
                triple = new Triple("icon__check_circle", C71330i.m223057b(C9324R.string.availability_available, interfaceC3048aMo12172C, 0), Color.m13116j(C18516a.f60310a.m47732m(interfaceC3048aMo12172C, C18516a.f60311b)));
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048aMo12172C.mo12271u(-1829700239);
                triple = new Triple("icon__error_outline", C71330i.m223057b(C9324R.string.availability_unavailable, interfaceC3048aMo12172C, 0), Color.m13116j(C18516a.f60310a.m47810p(interfaceC3048aMo12172C, C18516a.f60311b)));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048aMo12172C.mo12271u(-1829708420);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1829693426);
                triple = new Triple("icon__error_outline", C71330i.m223057b(C9324R.string.availability_no_dates, interfaceC3048aMo12172C, 0), Color.m13116j(C18516a.f60310a.m47810p(interfaceC3048aMo12172C, C18516a.f60311b)));
                interfaceC3048aMo12172C.mo12262r();
            }
            String str = (String) triple.m122985a();
            String str2 = (String) triple.m122986b();
            long value = ((Color) triple.m122987c()).getValue();
            Integer numM195972m = C62963h.m195972m(str, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(-1829686716);
            if (numM195972m != null) {
                C18470y.m46503d(numM195972m.intValue(), EnumC59867a.f237977h, null, null, value, interfaceC3048aMo12172C, 48, 12);
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str2, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xh2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83011t.m262050i(state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m262049h(ContextInput contextInput, String str, DateRangeInput dateRangeInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m262047f(contextInput, str, dateRangeInput, enumC81214a, enumC76865f, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m262050i(EnumC83013v enumC83013v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m262048g(enumC83013v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m262051j(ContextInput contextInput, String str, DateRangeInput dateRangeInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m262047f(contextInput, str, dateRangeInput, enumC81214a, enumC76865f, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m262052k(ContextInput contextInput, String str, DateRangeInput dateRangeInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m262047f(contextInput, str, dateRangeInput, enumC81214a, enumC76865f, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m262053l(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(691056386);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(691056386, i14, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendarMessageLoading (AvailabilityCalendarMessage.kt:134)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C60875j.m190242r(null, null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 384, 123);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xh2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83011t.m262054m(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m262054m(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m262053l(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
