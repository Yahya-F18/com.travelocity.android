package xh2;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bc3.C6361b;
import cc3.EnumC7844b;
import ce3.C8051o;
import ce3.EnumC8038b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.lodging.C9324R;
import du3.C23268a;
import ec3.C24584e;
import ec3.InterfaceC24583d;
import ec3.Selection;
import fc3.DayState;
import gc3.EGDSCalendarNavigationAttributes;
import he3.C31976a;
import ja3.EnumC36354b;
import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C73858g;
import kotlin.C90423g0;
import kotlin.EnumC73855f;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import lc3.AbstractC43620d;
import lc3.EGDSDateSelectorAttributes;
import lc3.EnumC43619c;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DateInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import okhttp3.HttpUrl;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p556qy.PropertyAvailabilityQuery;
import p607t1.C71330i;
import p658v0.C76975c;
import p662v4.C77246a;
import qa3.C62169b;
import ra3.EnumC63917a;
import ra3.EnumC63918b;
import ra3.EnumC63919c;
import ra3.EnumC63921e;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xh2.AbstractC82992a;
import xv3.InterfaceC84103o0;
import yh2.AvailabilityDay;
import yh2.EnumC85449g;
import yh2.PropertyAvailabilityData;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;
import zb3.EGDSDayCellAttributes;
import zb3.EnumC87075k;
import zz2.C89027h;

/* compiled from: AvailabilityCalendar.kt */
@Metadata(m122959d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0088\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001an\u0010!\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0018\u0010 \u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0012H\u0001¢\u0006\u0004\b!\u0010\"\u001an\u0010%\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010 \u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u001e2\u0006\u0010\t\u001a\u00020\b2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0012H\u0001¢\u0006\u0004\b%\u0010&\u001a#\u0010(\u001a\u00020'2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010+\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010*\u001a\u00020\u001fH\u0003¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010-\u001a\u00020'2\u0006\u0010*\u001a\u00020\u001fH\u0003¢\u0006\u0004\b-\u0010.\u001a\u0017\u0010/\u001a\u00020'2\u0006\u0010*\u001a\u00020\u001fH\u0003¢\u0006\u0004\b/\u0010.\u001a\u001f\u00102\u001a\u00020\u001c2\u0006\u00101\u001a\u0002002\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b2\u00103\u001a\u0019\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0004\b6\u00107\u001a\u0017\u00109\u001a\u0002082\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b9\u0010:\u001a\u001f\u0010<\u001a\u00020;2\u0006\u00101\u001a\u0002002\u0006\u0010*\u001a\u00020\u001fH\u0002¢\u0006\u0004\b<\u0010=\u001a\u0019\u0010A\u001a\u00020@2\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bA\u0010B\u001a!\u0010C\u001a\u00020\u001c2\u0006\u00101\u001a\u0002002\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\bC\u00103\u001a!\u0010E\u001a\u00020D2\u0006\u00101\u001a\u0002002\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\bE\u0010F\u001a\u001f\u0010J\u001a\u00020I2\u0006\u0010G\u001a\u0002082\u0006\u0010H\u001a\u00020DH\u0002¢\u0006\u0004\bJ\u0010K\u001a!\u0010M\u001a\u0004\u0018\u00010L2\u0006\u00101\u001a\u0002002\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bM\u0010N\u001a$\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001f0P*\u00020\u001f2\b\u0010O\u001a\u0004\u0018\u00010\u001fH\u0082\u0004¢\u0006\u0004\bQ\u0010R\u001a\u0013\u0010T\u001a\u00020\u001f*\u00020SH\u0002¢\u0006\u0004\bT\u0010U\u001a#\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bV\u0010W\" \u0010]\u001a\b\u0012\u0004\u0012\u00020\u00100X8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\¨\u0006_²\u0006\u0010\u00104\u001a\u0004\u0018\u00010\u001f8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010^\u001a\u0004\u0018\u00010\u001f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lmd0/w23;", "propertySearchCriteriaInput", "", "monthsToShow", "Lja3/b;", "navigationType", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "Ltp1/f;", "lodgingTemplate", "Lkotlin/Function1;", "Lxh2/a;", "Lkotlin/ParameterName;", "name", "action", "", "m", "(Lmd0/u40;Ljava/lang/String;Lmd0/w23;JLja3/b;Lwz2/a;Luz2/f;Lvz2/e;Ltp1/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lqy/h$i;", "result", "", "isLoading", "Lkotlin/Pair;", "Ljava/time/LocalDate;", "datesSelected", "n", "(Lqy/h$i;ZLkotlin/Pair;JLja3/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lyh2/h;", "data", "o", "(Lyh2/h;ZJLkotlin/Pair;Lja3/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lzb3/n;", "N", "(Lyh2/h;ZLandroidx/compose/runtime/a;II)Lzb3/n;", "today", "O", "(Lyh2/h;Ljava/time/LocalDate;Landroidx/compose/runtime/a;I)Lzb3/n;", "T", "(Ljava/time/LocalDate;Landroidx/compose/runtime/a;I)Lzb3/n;", "Q", "Lfc3/b;", "dayState", "W", "(Lfc3/b;Lyh2/h;)Z", "checkInDate", "", "M", "(Ljava/time/LocalDate;)I", "Lra3/a;", "X", "(Lfc3/b;)Lra3/a;", "Lra3/b;", "b0", "(Lfc3/b;Ljava/time/LocalDate;)Lra3/b;", "Lyh2/g;", "availability", "Lce3/b;", "V", "(Lyh2/g;)Lce3/b;", "Y", "Lra3/e;", "a0", "(Lfc3/b;Lyh2/h;)Lra3/e;", "dayTemplateSelection", "dayTemplateTheme", "Lra3/c;", "Z", "(Lra3/a;Lra3/e;)Lra3/c;", "Lyh2/b;", "d0", "(Lfc3/b;Lyh2/h;)Lyh2/b;", "date", "", "c0", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/util/List;", "Lmd0/fc0;", "e0", "(Lmd0/fc0;)Ljava/time/LocalDate;", "f0", "(Lmd0/w23;)Lkotlin/Pair;", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "getLocalAvailabilityCalendarPropertyTypeProvider", "()Ln0/u1;", "LocalAvailabilityCalendarPropertyTypeProvider", "cachedCheckInDate", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xh2.n */
/* loaded from: classes19.dex */
public final class C83005n {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<EnumC73855f> f342514a = C53482q.m167588d(null, new Function0() { // from class: xh2.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C83005n.m261981B();
        }
    }, 1, null);

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendarKt$AvailabilityCalendar$1$1", m123675f = "AvailabilityCalendar.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xh2.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f342515d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyAvailabilityQuery.Data> f342516e;

        /* renamed from: f */
        public final /* synthetic */ PropertyAvailabilityQuery f342517f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f342518g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f342519h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyAvailabilityQuery.Data> interfaceC0087n, PropertyAvailabilityQuery propertyAvailabilityQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f342516e = interfaceC0087n;
            this.f342517f = propertyAvailabilityQuery;
            this.f342518g = enumC81214a;
            this.f342519h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f342516e, this.f342517f, this.f342518g, this.f342519h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f342515d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f342516e, this.f342517f, this.f342518g, this.f342519h, false, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendarKt$AvailabilityCalendar$2$1", m123675f = "AvailabilityCalendar.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xh2.n$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f342520d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertyAvailabilityQuery.Data>> f342521e;

        /* renamed from: f */
        public final /* synthetic */ List<PropertyAvailabilityQuery.PropertyAvailabilityCalendar> f342522f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f342523g;

        /* renamed from: h */
        public final /* synthetic */ String f342524h;

        /* renamed from: i */
        public final /* synthetic */ List<PropertyAvailabilityQuery.Day> f342525i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<PropertyAvailabilityQuery.Data>> interfaceC53426d3, List<PropertyAvailabilityQuery.PropertyAvailabilityCalendar> list, InterfaceC74589u interfaceC74589u, String str, List<PropertyAvailabilityQuery.Day> list2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f342521e = interfaceC53426d3;
            this.f342522f = list;
            this.f342523g = interfaceC74589u;
            this.f342524h = str;
            this.f342525i = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f342521e, this.f342522f, this.f342523g, this.f342524h, this.f342525i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f342520d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f342521e.getValue() instanceof AbstractC76863d.Loading) {
                return Unit.f159932a;
            }
            List<PropertyAvailabilityQuery.PropertyAvailabilityCalendar> list = this.f342522f;
            String str = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            if (list == null || list.isEmpty()) {
                InterfaceC74589u interfaceC74589u = this.f342523g;
                String str2 = "No calendars found for propertyId: " + this.f342524h;
                if (this.f342522f == null) {
                    str = "null";
                }
                C89027h.m279697d(interfaceC74589u, "AvailabilityCalendar", str2, C41077t.m123594n(TuplesKt.m122991a("Calendars", str), TuplesKt.m122991a("LoB", "Lodging")));
            } else {
                List<PropertyAvailabilityQuery.Day> list2 = this.f342525i;
                if (list2 == null || list2.isEmpty()) {
                    InterfaceC74589u interfaceC74589u2 = this.f342523g;
                    String str3 = "Calendar data found but no data found for the days. For propertyId: " + this.f342524h;
                    if (this.f342525i == null) {
                        str = "null";
                    }
                    C89027h.m279697d(interfaceC74589u2, "AvailabilityCalendar", str3, C41077t.m123594n(TuplesKt.m122991a("Calendar.days", str), TuplesKt.m122991a("LoB", "Lodging")));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.n$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<PropertyAvailabilityQuery.PropertyAvailabilityCalendar> f342526d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertyAvailabilityQuery.Data>> f342527e;

        /* renamed from: f */
        public final /* synthetic */ PropertySearchCriteriaInput f342528f;

        /* renamed from: g */
        public final /* synthetic */ long f342529g;

        /* renamed from: h */
        public final /* synthetic */ EnumC36354b f342530h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC82992a, Unit> f342531i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<PropertyAvailabilityQuery.PropertyAvailabilityCalendar> list, InterfaceC53426d3<? extends AbstractC76863d<PropertyAvailabilityQuery.Data>> interfaceC53426d3, PropertySearchCriteriaInput propertySearchCriteriaInput, long j14, EnumC36354b enumC36354b, Function1<? super AbstractC82992a, Unit> function1) {
            this.f342526d = list;
            this.f342527e = interfaceC53426d3;
            this.f342528f = propertySearchCriteriaInput;
            this.f342529g = j14;
            this.f342530h = enumC36354b;
            this.f342531i = function1;
        }

        /* renamed from: a */
        public final void m262038a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1417873580, i14, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendar.<anonymous> (AvailabilityCalendar.kt:150)");
            }
            List<PropertyAvailabilityQuery.PropertyAvailabilityCalendar> list = this.f342526d;
            C83005n.m262025n(list != null ? (PropertyAvailabilityQuery.PropertyAvailabilityCalendar) CollectionsKt.firstOrNull(list) : null, this.f342527e.getValue() instanceof AbstractC76863d.Loading, C83005n.m262017f0(this.f342528f), this.f342529g, this.f342530h, this.f342531i, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m262038a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendarKt$AvailabilityCalendar$5$1$1", m123675f = "AvailabilityCalendar.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xh2.n$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f342532d;

        /* renamed from: e */
        public final /* synthetic */ C83012u f342533e;

        /* renamed from: f */
        public final /* synthetic */ PropertyAvailabilityQuery.PropertyAvailabilityCalendar f342534f;

        /* renamed from: g */
        public final /* synthetic */ List<PropertyAvailabilityQuery.Day> f342535g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<LocalDate> f342536h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C83012u c83012u, PropertyAvailabilityQuery.PropertyAvailabilityCalendar propertyAvailabilityCalendar, List<PropertyAvailabilityQuery.Day> list, InterfaceC53449i1<LocalDate> interfaceC53449i1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f342533e = c83012u;
            this.f342534f = propertyAvailabilityCalendar;
            this.f342535g = list;
            this.f342536h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f342533e, this.f342534f, this.f342535g, this.f342536h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f342532d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f342533e.m262058r3(this.f342534f.getConfiguration(), this.f342535g, C83005n.m262036y(this.f342536h));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.n$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f342537a;

        static {
            int[] iArr = new int[EnumC85449g.values().length];
            try {
                iArr[EnumC85449g.f352711f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC85449g.f352712g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f342537a = iArr;
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.n$f */
    public static final class f implements Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyAvailabilityData f342538d;

        /* renamed from: e */
        public final /* synthetic */ LocalDate f342539e;

        public f(PropertyAvailabilityData propertyAvailabilityData, LocalDate localDate) {
            this.f342538d = propertyAvailabilityData;
            this.f342539e = localDate;
        }

        /* renamed from: a */
        public final void m262039a(InterfaceC2021k EGDSDayCellAttributes, DayState it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            EnumC85449g availability;
            Intrinsics.checkNotNullParameter(EGDSDayCellAttributes, "$this$EGDSDayCellAttributes");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 48) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 32 : 16);
            } else {
                i15 = i14;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-337669156, i15, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.dayCellAttributesAvailability.<anonymous> (AvailabilityCalendar.kt:326)");
            }
            AvailabilityDay availabilityDayM262013d0 = C83005n.m262013d0(it, this.f342538d);
            if (availabilityDayM262013d0 == null || (availability = availabilityDayM262013d0.getAvailability()) == null) {
                availability = this.f342538d.getDefaults().getAvailability();
            }
            EnumC63917a enumC63917aM262003X = C83005n.m262003X(it);
            EnumC63921e enumC63921eM262007a0 = C83005n.m262007a0(it, this.f342538d);
            String strValueOf = String.valueOf(it.getDate().getDayOfMonth());
            boolean zM262004Y = C83005n.m262004Y(it, this.f342538d);
            EnumC63918b enumC63918bM262009b0 = C83005n.m262009b0(it, this.f342539e);
            EnumC8038b enumC8038bM262001V = C83005n.m262001V(availability);
            EnumC63919c enumC63919cM262005Z = C83005n.m262005Z(enumC63917aM262003X, enumC63921eM262007a0);
            Modifier.Companion companion = Modifier.INSTANCE;
            String string = it.getDate().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C8051o.m33122b(strValueOf, C3519q2.m15206a(companion, string), zM262004Y, false, enumC63918bM262009b0, enumC8038bM262001V, enumC63917aM262003X, enumC63919cM262005Z, enumC63921eM262007a0, interfaceC3048a, 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState dayState, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m262039a(interfaceC2021k, dayState, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.n$g */
    public static final class g implements Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LocalDate f342540d;

        /* renamed from: e */
        public final /* synthetic */ boolean f342541e;

        public g(LocalDate localDate, boolean z14) {
            this.f342540d = localDate;
            this.f342541e = z14;
        }

        /* renamed from: a */
        public final void m262040a(InterfaceC2021k EGDSDayCellAttributes, DayState it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            Intrinsics.checkNotNullParameter(EGDSDayCellAttributes, "$this$EGDSDayCellAttributes");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 48) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 32 : 16);
            } else {
                i15 = i14;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1253590041, i15, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.dayCellAttributesBasic.<anonymous> (AvailabilityCalendar.kt:384)");
            }
            EnumC85449g enumC85449g = C83005n.m261997R(it, this.f342541e, this.f342540d) ? EnumC85449g.f352709d : EnumC85449g.f352710e;
            EnumC63917a enumC63917aM262003X = C83005n.m262003X(it);
            EnumC63921e enumC63921eM262007a0 = C83005n.m262007a0(it, null);
            String strValueOf = String.valueOf(it.getDate().getDayOfMonth());
            EnumC63918b enumC63918bM262009b0 = C83005n.m262009b0(it, this.f342540d);
            EnumC8038b enumC8038bM262001V = C83005n.m262001V(enumC85449g);
            EnumC63919c enumC63919cM262005Z = C83005n.m262005Z(enumC63917aM262003X, enumC63921eM262007a0);
            Modifier.Companion companion = Modifier.INSTANCE;
            String string = it.getDate().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C8051o.m33122b(strValueOf, C3519q2.m15206a(companion, string), false, false, enumC63918bM262009b0, enumC8038bM262001V, enumC63917aM262003X, enumC63919cM262005Z, enumC63921eM262007a0, interfaceC3048a, 3456, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState dayState, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m262040a(interfaceC2021k, dayState, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.n$h */
    public static final class h implements Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LocalDate f342542d;

        public h(LocalDate localDate) {
            this.f342542d = localDate;
        }

        /* renamed from: a */
        public final void m262041a(InterfaceC2021k EGDSDayCellAttributes, DayState it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            Intrinsics.checkNotNullParameter(EGDSDayCellAttributes, "$this$EGDSDayCellAttributes");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 48) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 32 : 16);
            } else {
                i15 = i14;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1804576459, i15, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.dayCellAttributesLoading.<anonymous> (AvailabilityCalendar.kt:351)");
            }
            EnumC85449g enumC85449g = EnumC85449g.f352709d;
            EnumC63917a enumC63917a = EnumC63917a.f254857d;
            EnumC63921e enumC63921e = EnumC63921e.f254905d;
            String strValueOf = String.valueOf(it.getDate().getDayOfMonth());
            EnumC63918b enumC63918bM262009b0 = C83005n.m262009b0(it, this.f342542d);
            EnumC8038b enumC8038bM262001V = C83005n.m262001V(enumC85449g);
            EnumC63919c enumC63919cM262005Z = C83005n.m262005Z(enumC63917a, enumC63921e);
            Modifier.Companion companion = Modifier.INSTANCE;
            String string = it.getDate().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C8051o.m33122b(strValueOf, C3519q2.m15206a(companion, string), false, true, enumC63918bM262009b0, enumC8038bM262001V, enumC63917a, enumC63919cM262005Z, enumC63921e, interfaceC3048a, 102239616, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState dayState, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m262041a(interfaceC2021k, dayState, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final LocalDate m261980A(InterfaceC53449i1<LocalDate> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: B */
    public static final EnumC73855f m261981B() {
        return EnumC73855f.f298398i;
    }

    /* renamed from: M */
    public static final int m261992M(LocalDate localDate) {
        if (localDate == null) {
            return 0;
        }
        return (int) C41123b.m123970h(ChronoUnit.MONTHS.between(YearMonth.now(), localDate), 0L);
    }

    /* renamed from: N */
    public static final EGDSDayCellAttributes m261993N(PropertyAvailabilityData propertyAvailabilityData, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        EGDSDayCellAttributes eGDSDayCellAttributesM261996Q;
        interfaceC3048a.mo12271u(1934231222);
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1934231222, i14, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.dayCellAttributes (AvailabilityCalendar.kt:305)");
        }
        interfaceC3048a.mo12271u(391291243);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = LocalDate.now();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        LocalDate localDate = (LocalDate) objMo12199O;
        interfaceC3048a.mo12262r();
        if (propertyAvailabilityData != null) {
            interfaceC3048a.mo12271u(-754814422);
            Intrinsics.m123812g(localDate);
            eGDSDayCellAttributesM261996Q = m261994O(propertyAvailabilityData, localDate, interfaceC3048a, i14 & 14);
            interfaceC3048a.mo12262r();
        } else if (z14) {
            interfaceC3048a.mo12271u(-754721732);
            Intrinsics.m123812g(localDate);
            eGDSDayCellAttributesM261996Q = m261999T(localDate, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-754661282);
            Intrinsics.m123812g(localDate);
            eGDSDayCellAttributesM261996Q = m261996Q(localDate, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDayCellAttributesM261996Q;
    }

    /* renamed from: O */
    public static final EGDSDayCellAttributes m261994O(final PropertyAvailabilityData propertyAvailabilityData, LocalDate localDate, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(667496364);
        if (C3049b.m12463J()) {
            C3049b.m12472S(667496364, i14, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.dayCellAttributesAvailability (AvailabilityCalendar.kt:320)");
        }
        interfaceC3048a.mo12271u(356709734);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(propertyAvailabilityData);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: xh2.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C83005n.m261995P(propertyAvailabilityData, (DayState) obj));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        EGDSDayCellAttributes eGDSDayCellAttributes = new EGDSDayCellAttributes(null, null, (Function1) objMo12199O, null, null, C76975c.m241308e(-337669156, true, new f(propertyAvailabilityData, localDate), interfaceC3048a, 54), 27, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDayCellAttributes;
    }

    /* renamed from: P */
    public static final boolean m261995P(PropertyAvailabilityData propertyAvailabilityData, DayState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return m262002W(it, propertyAvailabilityData);
    }

    /* renamed from: Q */
    public static final EGDSDayCellAttributes m261996Q(final LocalDate localDate, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1410635703);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1410635703, i14, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.dayCellAttributesBasic (AvailabilityCalendar.kt:372)");
        }
        final boolean zM232955a = C73858g.m232955a((EnumC73855f) interfaceC3048a.mo12231e(f342514a));
        interfaceC3048a.mo12271u(-533606924);
        boolean zMo12274v = interfaceC3048a.mo12274v(zM232955a) | interfaceC3048a.mo12203Q(localDate);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: xh2.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C83005n.m261998S(zM232955a, localDate, (DayState) obj));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        EGDSDayCellAttributes eGDSDayCellAttributes = new EGDSDayCellAttributes(null, null, (Function1) objMo12199O, null, null, C76975c.m241308e(-1253590041, true, new g(localDate, zM232955a), interfaceC3048a, 54), 27, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDayCellAttributes;
    }

    /* renamed from: R */
    public static final boolean m261997R(DayState dayState, boolean z14, LocalDate localDate) {
        return z14 ? dayState.getDate().isAfter(localDate.minusDays(1L)) : dayState.getDate().isAfter(localDate);
    }

    /* renamed from: S */
    public static final boolean m261998S(boolean z14, LocalDate localDate, DayState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return m261997R(it, z14, localDate);
    }

    /* renamed from: T */
    public static final EGDSDayCellAttributes m261999T(LocalDate localDate, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1284144891);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1284144891, i14, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.dayCellAttributesLoading (AvailabilityCalendar.kt:347)");
        }
        interfaceC3048a.mo12271u(883821046);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: xh2.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C83005n.m262000U((DayState) obj));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        EGDSDayCellAttributes eGDSDayCellAttributes = new EGDSDayCellAttributes(null, null, (Function1) objMo12199O, null, null, C76975c.m241308e(-1804576459, true, new h(localDate), interfaceC3048a, 54), 27, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDayCellAttributes;
    }

    /* renamed from: U */
    public static final boolean m262000U(DayState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* renamed from: V */
    public static final EnumC8038b m262001V(EnumC85449g enumC85449g) {
        int i14 = enumC85449g == null ? -1 : e.f342537a[enumC85449g.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC8038b.f41341d : EnumC8038b.f41343f : EnumC8038b.f41342e;
    }

    /* renamed from: W */
    public static final boolean m262002W(DayState dayState, PropertyAvailabilityData propertyAvailabilityData) {
        AvailabilityDay availabilityDayM262013d0 = m262013d0(dayState, propertyAvailabilityData);
        return availabilityDayM262013d0 != null ? availabilityDayM262013d0.getIsSelectable() : propertyAvailabilityData.getDefaults().getIsSelectable();
    }

    /* renamed from: X */
    public static final EnumC63917a m262003X(DayState dayState) {
        List<LocalDate> listM72622b = dayState.getSelectionState().getSelection().m72622b();
        LocalDate date = dayState.getDate();
        return dayState.m80093e() ? (Intrinsics.m123810e(date, CollectionsKt.firstOrNull(listM72622b)) || Intrinsics.m123810e(date, CollectionsKt.m123306I0(listM72622b))) ? EnumC63917a.f254859f : EnumC63917a.f254858e : EnumC63917a.f254857d;
    }

    /* renamed from: Y */
    public static final boolean m262004Y(DayState dayState, PropertyAvailabilityData propertyAvailabilityData) {
        EnumC85449g availability;
        if (propertyAvailabilityData == null) {
            return false;
        }
        AvailabilityDay availabilityDayM262013d0 = m262013d0(dayState, propertyAvailabilityData);
        if (availabilityDayM262013d0 == null || (availability = availabilityDayM262013d0.getAvailability()) == null) {
            availability = propertyAvailabilityData.getDefaults().getAvailability();
        }
        return (availability == EnumC85449g.f352710e) && !dayState.m80093e();
    }

    /* renamed from: Z */
    public static final EnumC63919c m262005Z(EnumC63917a enumC63917a, EnumC63921e enumC63921e) {
        return enumC63917a == EnumC63917a.f254859f ? EnumC63919c.f254870f : enumC63921e == EnumC63921e.f254908g ? EnumC63919c.f254871g : EnumC63919c.f254868d;
    }

    /* renamed from: a0 */
    public static final EnumC63921e m262007a0(DayState dayState, PropertyAvailabilityData propertyAvailabilityData) {
        List<LocalDate> listM72622b = dayState.getSelectionState().getSelection().m72622b();
        LocalDate date = dayState.getDate();
        return !listM72622b.isEmpty() && date.compareTo((ChronoLocalDate) CollectionsKt.m123361v0(listM72622b)) > 0 && date.compareTo((ChronoLocalDate) CollectionsKt.m123304G0(listM72622b)) < 0 ? EnumC63921e.f254905d : propertyAvailabilityData != null ? m262002W(dayState, propertyAvailabilityData) : true ? EnumC63921e.f254908g : !m262004Y(dayState, propertyAvailabilityData) ? EnumC63921e.f254905d : EnumC63921e.f254907f;
    }

    /* renamed from: b0 */
    public static final EnumC63918b m262009b0(DayState dayState, LocalDate localDate) {
        return dayState.getDate().isBefore(localDate) ? EnumC63918b.f254863e : dayState.getDate().isEqual(localDate) ? EnumC63918b.f254864f : EnumC63918b.f254865g;
    }

    /* renamed from: c0 */
    public static final List<LocalDate> m262011c0(LocalDate localDate, LocalDate localDate2) {
        if (Intrinsics.m123810e(localDate, localDate2) || localDate2 == null) {
            return C41062e.m123518e(localDate);
        }
        if (localDate.isAfter(localDate2)) {
            return C41063f.m123527n();
        }
        int days = ((int) Duration.between(localDate.atStartOfDay(), localDate2.atStartOfDay()).toDays()) + 1;
        ArrayList arrayList = new ArrayList(days);
        for (int i14 = 0; i14 < days; i14++) {
            arrayList.add(localDate.plusDays(i14));
        }
        return arrayList;
    }

    /* renamed from: d0 */
    public static final AvailabilityDay m262013d0(DayState dayState, PropertyAvailabilityData propertyAvailabilityData) {
        return propertyAvailabilityData.m268477a().get(dayState.getDate().toString());
    }

    /* renamed from: e0 */
    public static final LocalDate m262015e0(DateInput dateInput) {
        LocalDate localDateOf = LocalDate.of(dateInput.getYear(), dateInput.getMonth(), dateInput.getDay());
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        return localDateOf;
    }

    /* renamed from: f0 */
    public static final Pair<LocalDate, LocalDate> m262017f0(PropertySearchCriteriaInput propertySearchCriteriaInput) {
        PrimaryPropertyCriteriaInput primary;
        AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c;
        PropertyDateRangeInput propertyDateRangeInputM146515a;
        if (propertySearchCriteriaInput == null || (primary = propertySearchCriteriaInput.getPrimary()) == null || (abstractC46506w0M153515c = primary.m153515c()) == null || (propertyDateRangeInputM146515a = abstractC46506w0M153515c.m146515a()) == null) {
            return null;
        }
        return TuplesKt.m122991a(m262015e0(propertyDateRangeInputM146515a.getCheckInDate()), m262015e0(propertyDateRangeInputM146515a.getCheckOutDate()));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0111  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m262024m(@org.jetbrains.annotations.NotNull final md0.ContextInput r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, md0.PropertySearchCriteriaInput r24, long r25, ja3.EnumC36354b r27, wz2.EnumC81214a r28, uz2.EnumC76865f r29, vz2.AbstractC78634e r30, @org.jetbrains.annotations.NotNull final kotlin.EnumC73855f r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super xh2.AbstractC82992a, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xh2.C83005n.m262024m(md0.u40, java.lang.String, md0.w23, long, ja3.b, wz2.a, uz2.f, vz2.e, tp1.f, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final void m262025n(final PropertyAvailabilityQuery.PropertyAvailabilityCalendar propertyAvailabilityCalendar, final boolean z14, final Pair<LocalDate, LocalDate> pair, final long j14, @NotNull final EnumC36354b navigationType, @NotNull final Function1<? super AbstractC82992a, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        LocalDate localDate;
        PropertyAvailabilityQuery.PropertyAvailabilityCalendar propertyAvailabilityCalendar2 = propertyAvailabilityCalendar;
        Intrinsics.checkNotNullParameter(navigationType, "navigationType");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1788625112);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyAvailabilityCalendar2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(pair) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(navigationType) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1788625112, i16, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendar (AvailabilityCalendar.kt:170)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(772334720);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C83012u(interfaceC74589u);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C83012u c83012u = (C83012u) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(772337754);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(((pair != null ? pair.m122971f() : null) != null || pair == null) ? null : pair.m122970e(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(772346588);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(pair != null ? pair.m122970e() : null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            List<PropertyAvailabilityQuery.Day> listM197254b = propertyAvailabilityCalendar2 != null ? propertyAvailabilityCalendar2.m197254b() : null;
            interfaceC3048aMo12172C.mo12271u(772349396);
            if (listM197254b != null) {
                LocalDate localDateM262036y = m262036y(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12271u(743436557);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c83012u) | interfaceC3048aMo12172C.mo12203Q(propertyAvailabilityCalendar2) | interfaceC3048aMo12172C.mo12203Q(listM197254b);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                    localDate = localDateM262036y;
                    objMo12199O4 = new d(c83012u, propertyAvailabilityCalendar2, listM197254b, interfaceC53449i1, null);
                    c83012u = c83012u;
                    propertyAvailabilityCalendar2 = propertyAvailabilityCalendar2;
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                } else {
                    localDate = localDateM262036y;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167426f(propertyAvailabilityCalendar2, localDate, (Function2) objMo12199O4, interfaceC3048aMo12172C, i16 & 14);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            PropertyAvailabilityData propertyAvailabilityData = (PropertyAvailabilityData) C77246a.m242495c(c83012u.m262057q3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            interfaceC3048aMo12172C.mo12271u(772369278);
            boolean z15 = (458752 & i16) == 131072;
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: xh2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83005n.m262028q(action, interfaceC53449i1, interfaceC53449i12, (AbstractC82992a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            m262026o(propertyAvailabilityData, z14, j14, pair, navigationType, (Function1) objMo12199O5, interfaceC3048aMo12172C, (i16 & 112) | ((i16 >> 3) & 896) | ((i16 << 3) & 7168) | (57344 & i16));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xh2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83005n.m262029r(propertyAvailabilityCalendar, z14, pair, j14, navigationType, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final void m262026o(final PropertyAvailabilityData propertyAvailabilityData, final boolean z14, final long j14, final Pair<LocalDate, LocalDate> pair, @NotNull final EnumC36354b navigationType, @NotNull final Function1<? super AbstractC82992a, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(navigationType, "navigationType");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-203080944);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyAvailabilityData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(pair) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(navigationType) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-203080944, i15, -1, "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendar (AvailabilityCalendar.kt:253)");
            }
            LocalDate localDateM122970e = pair != null ? pair.m122970e() : null;
            LocalDate localDateM122971f = pair != null ? pair.m122971f() : null;
            EnumC7844b enumC7844b = EnumC7844b.f40264f;
            Selection selection = (localDateM122970e == null || z14) ? new Selection(null, false, 3, null) : new Selection(m262011c0(localDateM122970e, localDateM122971f), false, 2, null);
            C31976a c31976a = C31976a.f120199d;
            interfaceC3048aMo12172C.mo12271u(772442787);
            int i16 = 458752 & i15;
            boolean z15 = i16 == 131072;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: xh2.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C83005n.m262030s(action, (Selection) obj, (Selection) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC24583d interfaceC24583dM72624a = C24584e.m72624a(false, selection, enumC7844b, c31976a, false, (Function2) objMo12199O, null, interfaceC3048aMo12172C, 3456, 81);
            EGDSCalendarAttributes eGDSCalendarAttributes = new EGDSCalendarAttributes(null, m261993N(propertyAvailabilityData, z14, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT, 0), EnumC87075k.f360010e, null, false, false, false, m261992M(localDateM122970e), 121, null);
            EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes = new EGDSCalendarNavigationAttributes(navigationType, 0, (int) j14, null, 10, null);
            EGDSDateSelectorAttributes eGDSDateSelectorAttributes = new EGDSDateSelectorAttributes(false, true, false, C71330i.m223057b(C9324R.string.availability_calendar_start_date_placeholder, interfaceC3048aMo12172C, 0), C71330i.m223057b(C9324R.string.availability_calendar_end_date_placeholder, interfaceC3048aMo12172C, 0), C71330i.m223057b(C9324R.string.availability_calendar_clear_button, interfaceC3048aMo12172C, 0), (String) null, (Function1) null, C71330i.m223057b(C9324R.string.availability_calendar_submit_button, interfaceC3048aMo12172C, 0), (AbstractC43620d) new AbstractC43620d.c(false, 1, null), (Function2) null, 1221, (DefaultConstructorMarker) null);
            C6361b c6361b = new C6361b();
            YearMonth yearMonthNow = YearMonth.now();
            Intrinsics.checkNotNullExpressionValue(yearMonthNow, "now(...)");
            YearMonth yearMonthPlusMonths = YearMonth.now().plusMonths(j14);
            Intrinsics.checkNotNullExpressionValue(yearMonthPlusMonths, "plusMonths(...)");
            EGDSCalendarDates eGDSCalendarDates = new EGDSCalendarDates(yearMonthNow, yearMonthPlusMonths, null, 4, null);
            interfaceC3048aMo12172C.mo12271u(772494486);
            boolean z16 = i16 == 131072;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xh2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83005n.m262031t(action);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(772497241);
            boolean z17 = i16 == 131072;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: xh2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83005n.m262032u(action, (EnumC43619c) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(772501242);
            boolean z18 = i16 == 131072;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z18 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: xh2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83005n.m262033v(action, (InterfaceC24583d) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C62169b.m193730r(eGDSCalendarDates, eGDSCalendarAttributes, c6361b, eGDSCalendarNavigationAttributes, eGDSDateSelectorAttributes, null, null, interfaceC24583dM72624a, function0, null, function1, (Function1) objMo12199O4, interfaceC3048a2, EGDSCalendarDates.f359993e | 384 | (EGDSDateSelectorAttributes.f174667n << 12), 0, 608);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xh2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83005n.m262034w(propertyAvailabilityData, z14, j14, pair, navigationType, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final void m262027p(InterfaceC53449i1<LocalDate> interfaceC53449i1, LocalDate localDate) {
        interfaceC53449i1.setValue(localDate);
    }

    /* renamed from: q */
    public static final Unit m262028q(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AbstractC82992a calendarAction) {
        Intrinsics.checkNotNullParameter(calendarAction, "calendarAction");
        LocalDate localDate = null;
        if (calendarAction instanceof AbstractC82992a.OnSelectedDates) {
            AbstractC82992a.OnSelectedDates onSelectedDates = (AbstractC82992a.OnSelectedDates) calendarAction;
            LocalDate localDate2 = (LocalDate) CollectionsKt.firstOrNull(onSelectedDates.getNewSelection().m72622b());
            if (localDate2 != null && Intrinsics.m123810e(localDate2, CollectionsKt.m123306I0(onSelectedDates.getNewSelection().m72622b()))) {
                localDate = localDate2;
            }
            m262037z(interfaceC53449i1, localDate);
            m262027p(interfaceC53449i12, localDate2);
            function1.invoke(new AbstractC82992a.OnSelectedDates(onSelectedDates.getOldSelection(), onSelectedDates.getNewSelection()));
        } else if (calendarAction instanceof AbstractC82992a.OnDatesSubmitted) {
            function1.invoke(new AbstractC82992a.OnDatesSubmitted(((AbstractC82992a.OnDatesSubmitted) calendarAction).getSelectionState()));
        } else {
            AbstractC82992a.e eVar = AbstractC82992a.e.f342477a;
            if (Intrinsics.m123810e(calendarAction, eVar)) {
                function1.invoke(eVar);
            } else {
                AbstractC82992a.b bVar = AbstractC82992a.b.f342473a;
                if (Intrinsics.m123810e(calendarAction, bVar)) {
                    function1.invoke(bVar);
                } else {
                    if (!(calendarAction instanceof AbstractC82992a.OnPlaybackClick)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (((AbstractC82992a.OnPlaybackClick) calendarAction).getPlaybackSectionContent() == EnumC43619c.f174683d) {
                        m262037z(interfaceC53449i1, null);
                    } else if (m261980A(interfaceC53449i12) != null) {
                        m262037z(interfaceC53449i1, m261980A(interfaceC53449i12));
                    }
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m262029r(PropertyAvailabilityQuery.PropertyAvailabilityCalendar propertyAvailabilityCalendar, boolean z14, Pair pair, long j14, EnumC36354b enumC36354b, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m262025n(propertyAvailabilityCalendar, z14, pair, j14, enumC36354b, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m262030s(Function1 function1, Selection oldSelection, Selection newSelection) {
        Intrinsics.checkNotNullParameter(oldSelection, "oldSelection");
        Intrinsics.checkNotNullParameter(newSelection, "newSelection");
        function1.invoke(new AbstractC82992a.OnSelectedDates(oldSelection, newSelection));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m262031t(Function1 function1) {
        function1.invoke(AbstractC82992a.e.f342477a);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m262032u(Function1 function1, EnumC43619c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC82992a.OnPlaybackClick(it));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m262033v(Function1 function1, InterfaceC24583d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC82992a.OnDatesSubmitted(it));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m262034w(PropertyAvailabilityData propertyAvailabilityData, boolean z14, long j14, Pair pair, EnumC36354b enumC36354b, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m262026o(propertyAvailabilityData, z14, j14, pair, enumC36354b, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m262035x(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, long j14, EnumC36354b enumC36354b, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, EnumC73855f enumC73855f, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m262024m(contextInput, str, propertySearchCriteriaInput, j14, enumC36354b, enumC81214a, enumC76865f, abstractC78634e, enumC73855f, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final LocalDate m262036y(InterfaceC53449i1<LocalDate> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: z */
    public static final void m262037z(InterfaceC53449i1<LocalDate> interfaceC53449i1, LocalDate localDate) {
        interfaceC53449i1.setValue(localDate);
    }
}
