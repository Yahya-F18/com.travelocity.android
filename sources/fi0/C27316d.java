package fi0;

import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Extensions;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import ff0.EnumC27078c;
import ff0.InterfaceC27077b;
import ff0.RawBatchEvent;
import gi0.InterfaceC30146c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import ji0.InterfaceC36670a;
import ki0.SpanEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import ng0.InterfaceC55055a;
import org.jetbrains.annotations.NotNull;
import xi0.InterfaceC83018b;
import zi0.C87432b;

/* compiled from: TraceWriter.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001/BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J'\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, m122960d2 = {"Lfi0/d;", "Lxi0/b;", "Ldf0/e;", "sdkCore", "Lgi0/c;", "Lzi0/b;", "Lki0/a;", "ddSpanToSpanEventMapper", "Lng0/a;", "eventMapper", "Lji0/a;", "serializer", "Lbf0/a;", "internalLogger", "<init>", "(Ldf0/e;Lgi0/c;Lng0/a;Lji0/a;Lbf0/a;)V", "", "start", "()V", "", Extensions.KEY_TRACE, "u", "(Ljava/util/List;)V", "close", "F0", "Lcf0/a;", "datadogContext", "Lff0/b;", "writer", "span", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcf0/a;Lff0/b;Lzi0/b;)V", "d", "Ldf0/e;", "e", "Lgi0/c;", "getDdSpanToSpanEventMapper$dd_sdk_android_trace_release", "()Lgi0/c;", PhoneLaunchActivity.TAG, "Lng0/a;", "getEventMapper$dd_sdk_android_trace_release", "()Lng0/a;", "g", "Lji0/a;", "h", "Lbf0/a;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: fi0.d */
/* loaded from: classes17.dex */
public final class C27316d implements InterfaceC83018b {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    @NotNull
    public static final Set<Integer> f100421j = C41081x.m123634j(0, -1);

    /* renamed from: k */
    @NotNull
    public static final Set<Integer> f100422k;

    /* renamed from: l */
    @NotNull
    public static final Set<Integer> f100423l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC30146c<C87432b, SpanEvent> ddSpanToSpanEventMapper;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC55055a<SpanEvent> eventMapper;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36670a<SpanEvent> serializer;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: TraceWriter.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007¨\u0006\u000e"}, m122960d2 = {"Lfi0/d$a;", "", "<init>", "()V", "", "", "DROP_SAMPLING_PRIORITIES", "Ljava/util/Set;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "", "ERROR_SERIALIZING", "Ljava/lang/String;", "KEEP_SAMPLING_PRIORITIES", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fi0.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Set<Integer> m81216a() {
            return C27316d.f100421j;
        }

        public Companion() {
        }
    }

    /* compiled from: TraceWriter.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcf0/a;", "datadogContext", "Lff0/b;", "eventBatchWriter", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Lff0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    @SourceDebugExtension
    /* renamed from: fi0.d$b */
    public static final class b extends Lambda implements Function2<DatadogContext, InterfaceC27077b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<C87432b> f100429d;

        /* renamed from: e */
        public final /* synthetic */ C27316d f100430e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends C87432b> list, C27316d c27316d) {
            super(2);
            this.f100429d = list;
            this.f100430e = c27316d;
        }

        /* renamed from: a */
        public final void m81217a(@NotNull DatadogContext datadogContext, @NotNull InterfaceC27077b eventBatchWriter) {
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            Intrinsics.checkNotNullParameter(eventBatchWriter, "eventBatchWriter");
            List<C87432b> list = this.f100429d;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C87432b c87432b = (C87432b) obj;
                if (c87432b.m274662t() == null || !C27316d.INSTANCE.m81216a().contains(c87432b.m274662t())) {
                    arrayList.add(obj);
                }
            }
            C27316d c27316d = this.f100430e;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c27316d.m81215c(datadogContext, eventBatchWriter, (C87432b) it.next());
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(DatadogContext datadogContext, InterfaceC27077b interfaceC27077b) {
            m81217a(datadogContext, interfaceC27077b);
            return Unit.f159932a;
        }
    }

    /* compiled from: TraceWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fi0.d$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ SpanEvent f100431d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SpanEvent spanEvent) {
            super(0);
            this.f100431d = spanEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Error serializing %s model", Arrays.copyOf(new Object[]{this.f100431d.getClass().getSimpleName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    static {
        Set<Integer> setM123634j = C41081x.m123634j(1, 2);
        f100422k = setM123634j;
        f100423l = C41082y.m123638n(setM123634j, Integer.MIN_VALUE);
    }

    public C27316d(@NotNull InterfaceC21725e sdkCore, @NotNull InterfaceC30146c<C87432b, SpanEvent> ddSpanToSpanEventMapper, @NotNull InterfaceC55055a<SpanEvent> eventMapper, @NotNull InterfaceC36670a<SpanEvent> serializer, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(ddSpanToSpanEventMapper, "ddSpanToSpanEventMapper");
        Intrinsics.checkNotNullParameter(eventMapper, "eventMapper");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.sdkCore = sdkCore;
        this.ddSpanToSpanEventMapper = ddSpanToSpanEventMapper;
        this.eventMapper = eventMapper;
        this.serializer = serializer;
        this.internalLogger = internalLogger;
    }

    /* renamed from: c */
    public final void m81215c(DatadogContext datadogContext, InterfaceC27077b writer, C87432b span) {
        SpanEvent map = this.eventMapper.map(this.ddSpanToSpanEventMapper.mo89945a(datadogContext, span));
        if (map == null) {
            return;
        }
        try {
            String strMo89958a = this.serializer.mo89958a(datadogContext, map);
            if (strMo89958a != null) {
                byte[] bytes = strMo89958a.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                if (bytes != null) {
                    synchronized (this) {
                        writer.mo80390a(new RawBatchEvent(bytes, null, 2, null), null, EnumC27078c.DEFAULT);
                    }
                }
            }
        } catch (Throwable th4) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), new c(map), th4, false, null, 48, null);
        }
    }

    @Override // xi0.InterfaceC83018b
    /* renamed from: u */
    public void mo81212u(List<? extends C87432b> trace) {
        InterfaceC21724d feature;
        if (trace == null || (feature = this.sdkCore.getFeature("tracing")) == null) {
            return;
        }
        InterfaceC21724d.a.m63809a(feature, false, new b(trace, this), 1, null);
    }

    @Override // xi0.InterfaceC83018b
    /* renamed from: F0 */
    public void mo81211F0() {
    }

    @Override // xi0.InterfaceC83018b, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // xi0.InterfaceC83018b
    public void start() {
    }
}
