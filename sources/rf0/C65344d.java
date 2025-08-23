package rf0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import hg0.EnumC32068a;
import hg0.InterfaceC32069b;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: MethodCalledTelemetry.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001\u0010B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lrf0/d;", "Lhg0/b;", "Lbf0/a;", "internalLogger", "", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "callerClass", "", "creationSampleRate", "", "startTime", "<init>", "(Lbf0/a;Ljava/lang/String;Ljava/lang/String;FJ)V", "", "isSuccessful", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V", "Lbf0/a;", "getInternalLogger$dd_sdk_android_core_release", "()Lbf0/a;", "b", "Ljava/lang/String;", "getOperationName$dd_sdk_android_core_release", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getCallerClass$dd_sdk_android_core_release", "d", "F", "getCreationSampleRate$dd_sdk_android_core_release", "()F", "e", "J", "getStartTime$dd_sdk_android_core_release", "()J", PhoneLaunchActivity.TAG, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: rf0.d */
/* loaded from: classes17.dex */
public final class C65344d implements InterfaceC32069b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String operationName;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String callerClass;

    /* renamed from: d, reason: from kotlin metadata */
    public final float creationSampleRate;

    /* renamed from: e, reason: from kotlin metadata */
    public final long startTime;

    /* compiled from: MethodCalledTelemetry.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rf0.d$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f261854d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "[Mobile Metric] Method Called";
        }
    }

    public C65344d(@NotNull InterfaceC6448a internalLogger, @NotNull String operationName, @NotNull String callerClass, float f14, long j14) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        Intrinsics.checkNotNullParameter(callerClass, "callerClass");
        this.internalLogger = internalLogger;
        this.operationName = operationName;
        this.callerClass = callerClass;
        this.creationSampleRate = f14;
        this.startTime = j14;
    }

    @Override // hg0.InterfaceC32069b
    /* renamed from: a */
    public void mo94953a(boolean isSuccessful) {
        long jNanoTime = System.nanoTime() - this.startTime;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("execution_time", Long.valueOf(jNanoTime));
        linkedHashMap.put("operation_name", this.operationName);
        linkedHashMap.put("caller_class", this.callerClass);
        linkedHashMap.put("is_successful", Boolean.valueOf(isSuccessful));
        linkedHashMap.put("metric_type", "method called");
        this.internalLogger.mo28022d(b.f261854d, linkedHashMap, EnumC32068a.ALL.getRate(), Float.valueOf(this.creationSampleRate));
    }

    public /* synthetic */ C65344d(InterfaceC6448a interfaceC6448a, String str, String str2, float f14, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC6448a, str, str2, f14, (i14 & 16) != 0 ? System.nanoTime() : j14);
    }
}
