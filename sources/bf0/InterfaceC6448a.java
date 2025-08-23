package bf0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import hg0.EnumC32070c;
import hg0.InterfaceC32069b;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import pg0.AbstractC60023a;
import qf0.C62292b;

/* compiled from: InternalLogger.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u00102\u00020\u0001:\u0003\u0010 \u0019J]\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\rH&¢\u0006\u0004\b\u0010\u0010\u0011Jc\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\rH&¢\u0006\u0004\b\u0014\u0010\u0015JI\u0010\u0019\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r2\b\b\u0001\u0010\u0017\u001a\u00020\u00162\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0016H'¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0001\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0007H'¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\u000f2\b\b\u0003\u0010\u0017\u001a\u00020\u00162\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0006H'¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lbf0/a;", "", "Lbf0/a$c;", BranchConstants.BRANCH_EVENT_LEVEL, "Lbf0/a$d;", "target", "Lkotlin/Function0;", "", "messageBuilder", "", "throwable", "", "onlyOnce", "", "additionalProperties", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbf0/a$c;Lbf0/a$d;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;ZLjava/util/Map;)V", "", "targets", "e", "(Lbf0/a$c;Ljava/util/List;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;ZLjava/util/Map;)V", "", "samplingRate", "creationSampleRate", "d", "(Lkotlin/jvm/functions/Function0;Ljava/util/Map;FLjava/lang/Float;)V", "callerClass", "Lhg0/c;", "metric", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "Lhg0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lhg0/c;FLjava/lang/String;)Lhg0/b;", "Lpg0/a$a;", "apiUsageEventBuilder", "b", "(FLkotlin/jvm/functions/Function0;)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bf0.a */
/* loaded from: classes17.dex */
public interface InterfaceC6448a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f33561a;

    /* compiled from: InternalLogger.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lbf0/a$a;", "", "<init>", "()V", "Lbf0/a;", "b", "Lbf0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbf0/a;", "UNBOUND", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bf0.a$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f33561a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC6448a UNBOUND = new C62292b(null, null, null, 6, null);

        @NotNull
        /* renamed from: a */
        public final InterfaceC6448a m28024a() {
            return UNBOUND;
        }
    }

    /* compiled from: InternalLogger.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bf0.a$b */
    public static final class b {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ void m28025a(InterfaceC6448a interfaceC6448a, c cVar, d dVar, Function0 function0, Throwable th4, boolean z14, Map map, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i14 & 8) != 0) {
                th4 = null;
            }
            if ((i14 & 16) != 0) {
                z14 = false;
            }
            if ((i14 & 32) != 0) {
                map = null;
            }
            interfaceC6448a.mo28019a(cVar, dVar, function0, th4, z14, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ void m28026b(InterfaceC6448a interfaceC6448a, c cVar, List list, Function0 function0, Throwable th4, boolean z14, Map map, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i14 & 8) != 0) {
                th4 = null;
            }
            if ((i14 & 16) != 0) {
                z14 = false;
            }
            if ((i14 & 32) != 0) {
                map = null;
            }
            interfaceC6448a.mo28023e(cVar, list, function0, th4, z14, map);
        }

        /* renamed from: c */
        public static /* synthetic */ void m28027c(InterfaceC6448a interfaceC6448a, float f14, Function0 function0, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logApiUsage");
            }
            if ((i14 & 1) != 0) {
                f14 = 15.0f;
            }
            interfaceC6448a.mo28020b(f14, function0);
        }

        /* renamed from: d */
        public static /* synthetic */ void m28028d(InterfaceC6448a interfaceC6448a, Function0 function0, Map map, float f14, Float f15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logMetric");
            }
            if ((i14 & 8) != 0) {
                f15 = null;
            }
            interfaceC6448a.mo28022d(function0, map, f14, f15);
        }
    }

    /* compiled from: InternalLogger.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lbf0/a$c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bf0.a$c */
    public enum c {
        VERBOSE,
        DEBUG,
        INFO,
        WARN,
        ERROR
    }

    /* compiled from: InternalLogger.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lbf0/a$d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bf0.a$d */
    public enum d {
        USER,
        MAINTAINER,
        TELEMETRY
    }

    /* renamed from: a */
    void mo28019a(@NotNull c level, @NotNull d target, @NotNull Function0<String> messageBuilder, Throwable throwable, boolean onlyOnce, Map<String, ? extends Object> additionalProperties);

    /* renamed from: b */
    void mo28020b(float samplingRate, @NotNull Function0<? extends AbstractC60023a.a> apiUsageEventBuilder);

    /* renamed from: c */
    InterfaceC32069b mo28021c(@NotNull String callerClass, @NotNull EnumC32070c metric, float samplingRate, @NotNull String operationName);

    /* renamed from: d */
    void mo28022d(@NotNull Function0<String> messageBuilder, @NotNull Map<String, ? extends Object> additionalProperties, float samplingRate, Float creationSampleRate);

    /* renamed from: e */
    void mo28023e(@NotNull c level, @NotNull List<? extends d> targets, @NotNull Function0<String> messageBuilder, Throwable throwable, boolean onlyOnce, Map<String, ? extends Object> additionalProperties);
}
