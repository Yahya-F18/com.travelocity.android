package xh2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p556qy.PropertyAvailabilityQuery;
import tz2.InterfaceC74589u;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import yh2.C85446d;
import yh2.PropertyAvailabilityData;
import zz2.C89027h;

/* compiled from: AvailabilityCalendarViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lxh2/u;", "Landroidx/lifecycle/d1;", "Ltz2/u;", "telemetry", "<init>", "(Ltz2/u;)V", "Lqy/h$c;", "configuration", "", "Lqy/h$f;", "days", "Ljava/time/LocalDate;", "checkInDate", "Lxv3/b2;", "r3", "(Lqy/h$c;Ljava/util/List;Ljava/time/LocalDate;)Lxv3/b2;", "d", "Ltz2/u;", "Law3/e0;", "Lyh2/h;", "e", "Law3/e0;", "_parsedData", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "q3", "()Law3/s0;", "parsedData", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xh2.u */
/* loaded from: classes19.dex */
public final class C83012u extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetry;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<PropertyAvailabilityData> _parsedData;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<PropertyAvailabilityData> parsedData;

    /* compiled from: AvailabilityCalendarViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.vrdifferentiators.availabilitycalendar.AvailabilityCalendarViewModel$parsePropertyAvailabilityData$1", m123675f = "AvailabilityCalendarViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xh2.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f342588d;

        /* renamed from: f */
        public final /* synthetic */ PropertyAvailabilityQuery.Configuration f342590f;

        /* renamed from: g */
        public final /* synthetic */ List<PropertyAvailabilityQuery.Day> f342591g;

        /* renamed from: h */
        public final /* synthetic */ LocalDate f342592h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PropertyAvailabilityQuery.Configuration configuration, List<PropertyAvailabilityQuery.Day> list, LocalDate localDate, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f342590f = configuration;
            this.f342591g = list;
            this.f342592h = localDate;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C83012u.this.new a(this.f342590f, this.f342591g, this.f342592h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f342588d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            try {
                C83012u.this._parsedData.setValue(C85446d.f352702a.m268462h(this.f342590f, this.f342591g, this.f342592h));
            } catch (Exception e14) {
                C89027h.m279697d(C83012u.this.telemetry, "AvailabilityCalendar", "The parser failed with the following message: " + e14.getMessage(), C41077t.m123594n(TuplesKt.m122991a("Exception", e14.toString()), TuplesKt.m122991a("LoB", "Lodging")));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C83012u(@NotNull InterfaceC74589u telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.telemetry = telemetry;
        InterfaceC5597e0<PropertyAvailabilityData> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._parsedData = interfaceC5597e0M25784a;
        this.parsedData = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5625s0<PropertyAvailabilityData> m262057q3() {
        return this.parsedData;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC84046b2 m262058r3(@NotNull PropertyAvailabilityQuery.Configuration configuration, @NotNull List<PropertyAvailabilityQuery.Day> days, LocalDate checkInDate) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(days, "days");
        return C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264494a(), null, new a(configuration, days, checkInDate, null), 2, null);
    }
}
