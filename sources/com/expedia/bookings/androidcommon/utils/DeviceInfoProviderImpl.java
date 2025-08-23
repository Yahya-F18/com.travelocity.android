package com.expedia.bookings.androidcommon.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: DeviceInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/DeviceInfoProviderImpl;", "Lcom/expedia/bookings/androidcommon/utils/DeviceInfoProvider;", "context", "Landroid/content/Context;", "ioCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)V", "telephonyManager", "Landroid/telephony/TelephonyManager;", "operator", "", "getOperator", "()Ljava/lang/String;", "_deviceInfo", "Lcom/expedia/bookings/androidcommon/utils/DeviceInfo;", "deviceInfo", "getDeviceInfo", "()Lcom/expedia/bookings/androidcommon/utils/DeviceInfo;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class DeviceInfoProviderImpl implements DeviceInfoProvider {

    @NotNull
    private DeviceInfo _deviceInfo;

    @NotNull
    private final Context context;

    @NotNull
    private final CoroutineContext ioCoroutineContext;
    private final String operator;
    private final TelephonyManager telephonyManager;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: DeviceInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.utils.DeviceInfoProviderImpl$1", m123675f = "DeviceInfoProvider.kt", m123676l = {69}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.utils.DeviceInfoProviderImpl$1 */
    public static final class C106361 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C106361(Continuation<? super C106361> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C106361 c106361 = DeviceInfoProviderImpl.this.new C106361(continuation);
            c106361.L$0 = obj;
            return c106361;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DeviceInfoProviderImpl deviceInfoProviderImpl;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    DeviceInfoProviderImpl deviceInfoProviderImpl2 = DeviceInfoProviderImpl.this;
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = DeviceInfoProviderImpl.INSTANCE;
                    Runtime runtime = Runtime.getRuntime();
                    Intrinsics.checkNotNullExpressionValue(runtime, "getRuntime(...)");
                    this.L$0 = deviceInfoProviderImpl2;
                    this.label = 1;
                    Object objPerformRootCheck = companion2.performRootCheck(runtime, this);
                    if (objPerformRootCheck == objM68194g) {
                        return objM68194g;
                    }
                    obj = objPerformRootCheck;
                    deviceInfoProviderImpl = deviceInfoProviderImpl2;
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    deviceInfoProviderImpl = (DeviceInfoProviderImpl) this.L$0;
                    ResultKt.m122984b(obj);
                }
                deviceInfoProviderImpl._deviceInfo = DeviceInfo.copy$default(deviceInfoProviderImpl._deviceInfo, Boxing.m123669a(((Boolean) obj).booleanValue()), false, null, null, null, null, 62, null);
                Result.m122974b(Unit.f159932a);
            } catch (Throwable th4) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m122974b(ResultKt.m122983a(th4));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C106361) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DeviceInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0005H\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/DeviceInfoProviderImpl$Companion;", "", "<init>", "()V", "performRootCheck", "", "runtime", "Ljava/lang/Runtime;", "(Ljava/lang/Runtime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkEmulator", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"HardwareIds"})
        public final boolean checkEmulator() {
            String str = Build.BRAND;
            if (str == null) {
                str = "";
            }
            String str2 = Build.DEVICE;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = Build.FINGERPRINT;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = Build.MODEL;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = Build.HARDWARE;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = Build.PRODUCT;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = Build.BOARD;
            if (str7 == null) {
                str7 = "";
            }
            String str8 = Build.MANUFACTURER;
            if (str8 == null) {
                str8 = "";
            }
            String str9 = Build.HOST;
            if (str9 == null) {
                str9 = "";
            }
            String str10 = Build.BOOTLOADER;
            if (str10 == null) {
                str10 = "";
            }
            String str11 = Build.SERIAL;
            return C41405k.m130411N(str3, "generic", true) || C41405k.m130411N(str3, "unknown", true) || StringsKt.m130297S(str4, "google_sdk", true) || StringsKt.m130297S(str4, "droid4x", true) || StringsKt.m130297S(str4, "Emulator", true) || StringsKt.m130297S(str4, "Android SDK built for x86", true) || C41405k.m130411N(str4, "iToolsAVM", true) || StringsKt.m130297S(str8, "Genymotion", true) || C41405k.m130411N(str8, "iToolsAVM", true) || StringsKt.m130297S(str5, "goldfish", true) || StringsKt.m130297S(str5, "vbox86", true) || StringsKt.m130297S(str5, "ranchu", true) || StringsKt.m130297S(str5, "nox", true) || StringsKt.m130297S(str6, "sdk_google", true) || StringsKt.m130297S(str6, "google_sdk", true) || StringsKt.m130297S(str6, "sdk", true) || StringsKt.m130297S(str6, "sdk_x86", true) || StringsKt.m130297S(str6, "vbox86p", true) || StringsKt.m130297S(str6, "emulator", true) || StringsKt.m130297S(str6, "simulator", true) || StringsKt.m130297S(str6, "nox", true) || (C41405k.m130411N(str, "generic", true) && C41405k.m130411N(str2, "generic", true)) || C41405k.m130411N(str2, "iToolsAVM", true) || StringsKt.m130297S(str7, "nox", true) || StringsKt.m130297S(str9, "Droid4x-BuildStation", true) || C41405k.m130398A(str9, "Build2", true) || StringsKt.m130297S(str10, "nox", true) || StringsKt.m130297S(str11 != null ? str11 : "", "nox", true);
        }

        public final Object performRootCheck(@NotNull Runtime runtime, @NotNull Continuation<? super Boolean> continuation) {
            return C84078i.m264606g(C84060e1.m264495b(), new DeviceInfoProviderImpl$Companion$performRootCheck$2(runtime, null), continuation);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DeviceInfoProviderImpl(@org.jetbrains.annotations.NotNull android.content.Context r11, @com.expedia.bookings.scheduler.BexDispatcher(com.expedia.bookings.scheduler.BexDispatchers.f48983IO) @org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext r12) {
        /*
            r10 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "ioCoroutineContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r10.<init>()
            r10.context = r11
            r10.ioCoroutineContext = r12
            java.lang.String r0 = "phone"
            java.lang.Object r11 = r11.getSystemService(r0)
            boolean r0 = r11 instanceof android.telephony.TelephonyManager
            r1 = 0
            if (r0 == 0) goto L20
            android.telephony.TelephonyManager r11 = (android.telephony.TelephonyManager) r11
            goto L21
        L20:
            r11 = r1
        L21:
            r10.telephonyManager = r11
            if (r11 == 0) goto L2a
            java.lang.String r0 = r11.getNetworkOperator()
            goto L2b
        L2a:
            r0 = r1
        L2b:
            r10.operator = r0
            com.expedia.bookings.androidcommon.utils.DeviceInfoProviderImpl$Companion r2 = com.expedia.bookings.androidcommon.utils.DeviceInfoProviderImpl.INSTANCE
            boolean r5 = r2.checkEmulator()
            if (r11 == 0) goto L3b
            java.lang.String r11 = r11.getNetworkOperatorName()
            r6 = r11
            goto L3c
        L3b:
            r6 = r1
        L3c:
            java.lang.String r11 = "substring(...)"
            r2 = 3
            if (r0 == 0) goto L57
            int r3 = r0.length()
            if (r3 < r2) goto L4a
            r3 = r0
            goto L4b
        L4a:
            r3 = r1
        L4b:
            if (r3 == 0) goto L57
            r4 = 0
            java.lang.String r3 = r3.substring(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r11)
            r7 = r3
            goto L58
        L57:
            r7 = r1
        L58:
            if (r0 == 0) goto L6d
            int r3 = r0.length()
            if (r3 <= r2) goto L61
            goto L62
        L61:
            r0 = r1
        L62:
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.substring(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r11)
            r8 = r0
            goto L6e
        L6d:
            r8 = r1
        L6e:
            java.util.TimeZone r11 = java.util.TimeZone.getDefault()
            java.lang.String r9 = r11.getID()
            java.lang.String r11 = "getID(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r11)
            com.expedia.bookings.androidcommon.utils.DeviceInfo r3 = new com.expedia.bookings.androidcommon.utils.DeviceInfo
            r4 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10._deviceInfo = r3
            java.lang.Boolean r11 = r3.isRooted()
            if (r11 != 0) goto L99
            xv3.o0 r2 = xv3.C84107p0.m264714a(r12)
            com.expedia.bookings.androidcommon.utils.DeviceInfoProviderImpl$1 r5 = new com.expedia.bookings.androidcommon.utils.DeviceInfoProviderImpl$1
            r5.<init>(r1)
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            xv3.C84078i.m264603d(r2, r3, r4, r5, r6, r7)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.utils.DeviceInfoProviderImpl.<init>(android.content.Context, kotlin.coroutines.CoroutineContext):void");
    }

    @Override // com.expedia.bookings.androidcommon.utils.DeviceInfoProvider
    @NotNull
    /* renamed from: getDeviceInfo, reason: from getter */
    public DeviceInfo get_deviceInfo() {
        return this._deviceInfo;
    }

    public final String getOperator() {
        return this.operator;
    }
}
