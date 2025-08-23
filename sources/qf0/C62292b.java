package qf0;

import af0.C0754a;
import af0.C0755b;
import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import hg0.EnumC32070c;
import hg0.InterfaceC32069b;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kg0.C40418b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mf0.C52159c;
import mf0.EnumC52158b;
import org.jetbrains.annotations.NotNull;
import pg0.AbstractC60023a;
import rf0.C65344d;

/* compiled from: SdkInternalLogger.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0000\u0018\u0000 12\u00020\u0001:\u0001(B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\b\u0010\tJW\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J]\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJE\u0010!\u001a\u00020\u00172\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"J1\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010)J%\u0010,\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0004H\u0016¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b.\u0010/J7\u00101\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\u00100\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b1\u00102J7\u00103\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\u00100\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b3\u00102JM\u00107\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\u00100\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000e05H\u0002¢\u0006\u0004\b7\u00108JO\u00109\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\u00100\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b9\u0010:J\u0013\u0010<\u001a\u00020;*\u00020\nH\u0002¢\u0006\u0004\b<\u0010=J\u0013\u0010>\u001a\u00020\u000e*\u00020\u000eH\u0002¢\u0006\u0004\b>\u0010?R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010@R\u001a\u0010D\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010A\u001a\u0004\bB\u0010CR\u001c\u0010F\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010A\u001a\u0004\bE\u0010CR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000e058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010GR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000e058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010GR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000e058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010G¨\u0006K"}, m122960d2 = {"Lqf0/b;", "Lbf0/a;", "Ldf0/e;", "sdkCore", "Lkotlin/Function0;", "Lqf0/a;", "userLogHandlerFactory", "maintainerLogHandlerFactory", "<init>", "(Ldf0/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lbf0/a$c;", BranchConstants.BRANCH_EVENT_LEVEL, "Lbf0/a$d;", "target", "", "messageBuilder", "", "throwable", "", "onlyOnce", "", "", "additionalProperties", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbf0/a$c;Lbf0/a$d;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;ZLjava/util/Map;)V", "", "targets", "e", "(Lbf0/a$c;Ljava/util/List;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;ZLjava/util/Map;)V", "", "samplingRate", "creationSampleRate", "d", "(Lkotlin/jvm/functions/Function0;Ljava/util/Map;FLjava/lang/Float;)V", "callerClass", "Lhg0/c;", "metric", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "Lhg0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lhg0/c;FLjava/lang/String;)Lhg0/b;", "Lpg0/a$a;", "apiUsageEventBuilder", "b", "(FLkotlin/jvm/functions/Function0;)V", "i", "(F)Z", "error", "h", "(Lbf0/a$c;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;Z)V", PhoneLaunchActivity.TAG, "handler", "", "knownSingleMessages", "j", "(Lqf0/a;Lbf0/a$c;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;ZLjava/util/Set;)V", "g", "(Lbf0/a$c;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;ZLjava/util/Map;)V", "", "k", "(Lbf0/a$c;)I", "l", "(Ljava/lang/String;)Ljava/lang/String;", "Ldf0/e;", "Lqf0/a;", "getUserLogger$dd_sdk_android_core_release", "()Lqf0/a;", "userLogger", "getMaintainerLogger$dd_sdk_android_core_release", "maintainerLogger", "Ljava/util/Set;", "onlyOnceUserMessages", "onlyOnceMaintainerMessages", "onlyOnceTelemetryMessages", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qf0.b */
/* loaded from: classes17.dex */
public final class C62292b implements InterfaceC6448a {

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC21725e sdkCore;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C62291a userLogger;

    /* renamed from: d, reason: from kotlin metadata */
    public final C62291a maintainerLogger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Set<String> onlyOnceUserMessages;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Set<String> onlyOnceMaintainerMessages;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Set<String> onlyOnceTelemetryMessages;

    /* compiled from: SdkInternalLogger.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lqf0/a;", "g", "()Lqf0/a;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: qf0.b$a */
    public static final class a extends Lambda implements Function0<C62291a> {

        /* renamed from: d */
        public static final a f248172d = new a();

        /* compiled from: SdkInternalLogger.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", BranchConstants.BRANCH_EVENT_LEVEL, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
        /* renamed from: qf0.b$a$a, reason: collision with other inner class name */
        public static final class C90064a extends Lambda implements Function1<Integer, Boolean> {

            /* renamed from: d */
            public static final C90064a f248173d = new C90064a();

            public C90064a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final Boolean m194082a(int i14) {
                return Boolean.valueOf(i14 >= C0755b.m2489c());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return m194082a(num.intValue());
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C62291a invoke() {
            return new C62291a("Datadog", C90064a.f248173d);
        }
    }

    /* compiled from: SdkInternalLogger.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lqf0/a;", "g", "()Lqf0/a;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: qf0.b$b */
    public static final class b extends Lambda implements Function0<C62291a> {

        /* renamed from: d */
        public static final b f248174d = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C62291a invoke() {
            Boolean LOGCAT_ENABLED = C0754a.f3837a;
            Intrinsics.checkNotNullExpressionValue(LOGCAT_ENABLED, "LOGCAT_ENABLED");
            Function1 function1 = null;
            Object[] objArr = 0;
            if (LOGCAT_ENABLED.booleanValue()) {
                return new C62291a("DD_LOG", function1, 2, objArr == true ? 1 : 0);
            }
            return null;
        }
    }

    /* compiled from: SdkInternalLogger.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: qf0.b$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f248175a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f248176b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f248177c;

        static {
            int[] iArr = new int[InterfaceC6448a.d.values().length];
            try {
                iArr[InterfaceC6448a.d.USER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC6448a.d.MAINTAINER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC6448a.d.TELEMETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f248175a = iArr;
            int[] iArr2 = new int[EnumC32070c.values().length];
            try {
                iArr2[EnumC32070c.MethodCalled.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            f248176b = iArr2;
            int[] iArr3 = new int[InterfaceC6448a.c.values().length];
            try {
                iArr3[InterfaceC6448a.c.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[InterfaceC6448a.c.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[InterfaceC6448a.c.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[InterfaceC6448a.c.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[InterfaceC6448a.c.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            f248177c = iArr3;
        }
    }

    public C62292b(InterfaceC21725e interfaceC21725e, @NotNull Function0<C62291a> userLogHandlerFactory, @NotNull Function0<C62291a> maintainerLogHandlerFactory) {
        Intrinsics.checkNotNullParameter(userLogHandlerFactory, "userLogHandlerFactory");
        Intrinsics.checkNotNullParameter(maintainerLogHandlerFactory, "maintainerLogHandlerFactory");
        this.sdkCore = interfaceC21725e;
        this.userLogger = userLogHandlerFactory.invoke();
        this.maintainerLogger = maintainerLogHandlerFactory.invoke();
        this.onlyOnceUserMessages = new LinkedHashSet();
        this.onlyOnceMaintainerMessages = new LinkedHashSet();
        this.onlyOnceTelemetryMessages = new LinkedHashSet();
    }

    @Override // bf0.InterfaceC6448a
    /* renamed from: a */
    public void mo28019a(@NotNull InterfaceC6448a.c level, @NotNull InterfaceC6448a.d target, @NotNull Function0<String> messageBuilder, Throwable throwable, boolean onlyOnce, Map<String, ? extends Object> additionalProperties) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        int i14 = d.f248175a[target.ordinal()];
        if (i14 == 1) {
            m194076h(level, messageBuilder, throwable, onlyOnce);
        } else if (i14 == 2) {
            m194074f(level, messageBuilder, throwable, onlyOnce);
        } else {
            if (i14 != 3) {
                return;
            }
            m194075g(level, messageBuilder, throwable, onlyOnce, additionalProperties);
        }
    }

    @Override // bf0.InterfaceC6448a
    /* renamed from: b */
    public void mo28020b(float samplingRate, @NotNull Function0<? extends AbstractC60023a.a> apiUsageEventBuilder) {
        InterfaceC21725e interfaceC21725e;
        InterfaceC21724d feature;
        Intrinsics.checkNotNullParameter(apiUsageEventBuilder, "apiUsageEventBuilder");
        if (!m194077i(samplingRate) || (interfaceC21725e = this.sdkCore) == null || (feature = interfaceC21725e.getFeature("rum")) == null) {
            return;
        }
        AbstractC60023a.a aVarInvoke = apiUsageEventBuilder.invoke();
        C52159c.m164124c(aVarInvoke.m187468a(), EnumC52158b.REPORTING_SAMPLING_RATE, Float.valueOf(samplingRate));
        feature.mo63805a(aVarInvoke);
    }

    @Override // bf0.InterfaceC6448a
    /* renamed from: c */
    public InterfaceC32069b mo28021c(@NotNull String callerClass, @NotNull EnumC32070c metric, float samplingRate, @NotNull String operationName) {
        Intrinsics.checkNotNullParameter(callerClass, "callerClass");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        if (!m194077i(samplingRate)) {
            return null;
        }
        if (d.f248176b[metric.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        return new C65344d(this, operationName, callerClass, samplingRate, 0L, 16, null);
    }

    @Override // bf0.InterfaceC6448a
    /* renamed from: d */
    public void mo28022d(@NotNull Function0<String> messageBuilder, @NotNull Map<String, ? extends Object> additionalProperties, float samplingRate, Float creationSampleRate) {
        InterfaceC21725e interfaceC21725e;
        InterfaceC21724d feature;
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
        if (!m194077i(samplingRate) || (interfaceC21725e = this.sdkCore) == null || (feature = interfaceC21725e.getFeature("rum")) == null) {
            return;
        }
        feature.mo63805a(new AbstractC60023a.Metric(messageBuilder.invoke(), C52159c.m164124c(C52159c.m164124c(C41077t.m123589B(additionalProperties), EnumC52158b.CREATION_SAMPLING_RATE, creationSampleRate), EnumC52158b.REPORTING_SAMPLING_RATE, Float.valueOf(samplingRate))));
    }

    @Override // bf0.InterfaceC6448a
    /* renamed from: e */
    public void mo28023e(@NotNull InterfaceC6448a.c level, @NotNull List<? extends InterfaceC6448a.d> targets, @NotNull Function0<String> messageBuilder, Throwable throwable, boolean onlyOnce, Map<String, ? extends Object> additionalProperties) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        Iterator<T> it = targets.iterator();
        while (it.hasNext()) {
            mo28019a(level, (InterfaceC6448a.d) it.next(), messageBuilder, throwable, onlyOnce, additionalProperties);
        }
    }

    /* renamed from: f */
    public final void m194074f(InterfaceC6448a.c level, Function0<String> messageBuilder, Throwable error, boolean onlyOnce) {
        C62291a c62291a = this.maintainerLogger;
        if (c62291a != null) {
            m194078j(c62291a, level, messageBuilder, error, onlyOnce, this.onlyOnceMaintainerMessages);
        }
    }

    /* renamed from: g */
    public final void m194075g(InterfaceC6448a.c level, Function0<String> messageBuilder, Throwable error, boolean onlyOnce, Map<String, ? extends Object> additionalProperties) {
        InterfaceC21724d feature;
        InterfaceC21725e interfaceC21725e = this.sdkCore;
        if (interfaceC21725e == null || (feature = interfaceC21725e.getFeature("rum")) == null) {
            return;
        }
        String strInvoke = messageBuilder.invoke();
        if (onlyOnce) {
            if (this.onlyOnceTelemetryMessages.contains(strInvoke)) {
                return;
            } else {
                this.onlyOnceTelemetryMessages.add(strInvoke);
            }
        }
        feature.mo63805a((level == InterfaceC6448a.c.ERROR || level == InterfaceC6448a.c.WARN || error != null) ? new AbstractC60023a.d.b(strInvoke, additionalProperties, error, null, null, 24, null) : new AbstractC60023a.d.a(strInvoke, additionalProperties));
    }

    /* renamed from: h */
    public final void m194076h(InterfaceC6448a.c level, Function0<String> messageBuilder, Throwable error, boolean onlyOnce) {
        m194078j(this.userLogger, level, messageBuilder, error, onlyOnce, this.onlyOnceUserMessages);
    }

    /* renamed from: i */
    public final boolean m194077i(float samplingRate) {
        return new C40418b(samplingRate).mo121399b(Unit.f159932a);
    }

    /* renamed from: j */
    public final void m194078j(C62291a handler, InterfaceC6448a.c level, Function0<String> messageBuilder, Throwable error, boolean onlyOnce, Set<String> knownSingleMessages) {
        if (handler.m194070a(m194079k(level))) {
            String strM194080l = m194080l(messageBuilder.invoke());
            if (onlyOnce) {
                if (knownSingleMessages.contains(strM194080l)) {
                    return;
                } else {
                    knownSingleMessages.add(strM194080l);
                }
            }
            handler.m194071b(m194079k(level), strM194080l, error);
        }
    }

    /* renamed from: k */
    public final int m194079k(InterfaceC6448a.c cVar) {
        int i14 = d.f248177c[cVar.ordinal()];
        if (i14 == 1) {
            return 2;
        }
        if (i14 == 2) {
            return 3;
        }
        if (i14 == 3) {
            return 4;
        }
        if (i14 == 4) {
            return 5;
        }
        if (i14 == 5) {
            return 6;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: l */
    public final String m194080l(String str) {
        InterfaceC21725e interfaceC21725e = this.sdkCore;
        String name = interfaceC21725e != null ? interfaceC21725e.getName() : null;
        if (name == null) {
            return str;
        }
        return "[" + name + "]: " + str;
    }

    public /* synthetic */ C62292b(InterfaceC21725e interfaceC21725e, Function0 function0, Function0 function02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC21725e, (i14 & 2) != 0 ? a.f248172d : function0, (i14 & 4) != 0 ? b.f248174d : function02);
    }
}
