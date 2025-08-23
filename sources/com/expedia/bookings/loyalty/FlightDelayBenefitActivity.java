package com.expedia.bookings.loyalty;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.cy0;
import md0.hy0;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import rz2.C66903q;

/* compiled from: FlightDelayBenefitActivity.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014R$\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/FlightDelayBenefitActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "navUtils", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "getNavUtils$project_travelocityRelease$annotations", "getNavUtils$project_travelocityRelease", "()Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "setNavUtils$project_travelocityRelease", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "telemetryProvider", "Lcom/expedia/bookings/loyalty/FDBTelemetryProvider;", "getTelemetryProvider", "()Lcom/expedia/bookings/loyalty/FDBTelemetryProvider;", "setTelemetryProvider", "(Lcom/expedia/bookings/loyalty/FDBTelemetryProvider;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightDelayBenefitActivity extends AbstractAppCompatActivity {

    @NotNull
    private static final String FDB_FLIGHT_REGISTRATION_ID = "FDB_FLIGHT_REGISTRATION_ID";

    @NotNull
    private static final String FDB_ORDER_ID = "FDB_ORDER_ID";

    @NotNull
    private static final String FDB_PAGE_ORIGIN = "FDB_PAGE_ORIGIN";

    @NotNull
    private static final String FDB_REDIRECT_URL = "FDB_REDIRECT_URL";

    @NotNull
    private static final String FDB_SOURCE = "FDB_SOURCE";
    public INavUtilsWrapper navUtils;
    public FDBTelemetryProvider telemetryProvider;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: FlightDelayBenefitActivity.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/FlightDelayBenefitActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "flightRegistrationId", "orderId", "Lmd0/cy0;", "source", "Lmd0/hy0;", "pageOrigin", "redirectUrl", "Landroid/content/Intent;", "buildIntent", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lmd0/cy0;Lmd0/hy0;Ljava/lang/String;)Landroid/content/Intent;", FlightDelayBenefitActivity.FDB_FLIGHT_REGISTRATION_ID, "Ljava/lang/String;", FlightDelayBenefitActivity.FDB_ORDER_ID, FlightDelayBenefitActivity.FDB_SOURCE, FlightDelayBenefitActivity.FDB_REDIRECT_URL, FlightDelayBenefitActivity.FDB_PAGE_ORIGIN, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent buildIntent$default(Companion companion, Context context, String str, String str2, cy0 cy0Var, hy0 hy0Var, String str3, int i14, Object obj) {
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            if ((i14 & 8) != 0) {
                cy0Var = null;
            }
            if ((i14 & 16) != 0) {
                hy0Var = null;
            }
            if ((i14 & 32) != 0) {
                str3 = null;
            }
            return companion.buildIntent(context, str, str2, cy0Var, hy0Var, str3);
        }

        @JvmStatic
        @NotNull
        public final Intent buildIntent(@NotNull Context context, String flightRegistrationId, String orderId, cy0 source, hy0 pageOrigin, String redirectUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) FlightDelayBenefitActivity.class);
            intent.putExtra(FlightDelayBenefitActivity.FDB_FLIGHT_REGISTRATION_ID, flightRegistrationId);
            intent.putExtra(FlightDelayBenefitActivity.FDB_ORDER_ID, orderId);
            intent.putExtra(FlightDelayBenefitActivity.FDB_SOURCE, source != null ? source.getRawValue() : null);
            intent.putExtra(FlightDelayBenefitActivity.FDB_REDIRECT_URL, redirectUrl);
            intent.putExtra(FlightDelayBenefitActivity.FDB_PAGE_ORIGIN, pageOrigin != null ? pageOrigin.getRawValue() : null);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent buildIntent(@NotNull Context context, String str, String str2, cy0 cy0Var, hy0 hy0Var, String str3) {
        return INSTANCE.buildIntent(context, str, str2, cy0Var, hy0Var, str3);
    }

    @NotNull
    public final INavUtilsWrapper getNavUtils$project_travelocityRelease() {
        INavUtilsWrapper iNavUtilsWrapper = this.navUtils;
        if (iNavUtilsWrapper != null) {
            return iNavUtilsWrapper;
        }
        Intrinsics.m123828w("navUtils");
        return null;
    }

    @NotNull
    public final FDBTelemetryProvider getTelemetryProvider() {
        FDBTelemetryProvider fDBTelemetryProvider = this.telemetryProvider;
        if (fDBTelemetryProvider != null) {
            return fDBTelemetryProvider;
        }
        Intrinsics.m123828w("telemetryProvider");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra(FDB_FLIGHT_REGISTRATION_ID);
        if (stringExtra == null) {
            stringExtra = "";
        }
        final String str = stringExtra;
        final String stringExtra2 = intent.getStringExtra(FDB_ORDER_ID);
        String stringExtra3 = intent.getStringExtra(FDB_SOURCE);
        final cy0 cy0VarM148579a = stringExtra3 != null ? cy0.INSTANCE.m148579a(stringExtra3) : null;
        final String stringExtra4 = intent.getStringExtra(FDB_REDIRECT_URL);
        String stringExtra5 = intent.getStringExtra(FDB_PAGE_ORIGIN);
        final hy0 hy0VarM151324a = stringExtra5 != null ? hy0.INSTANCE.m151324a(stringExtra5) : null;
        C21021e.m61612b(this, null, C76975c.m241306c(-404432547, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.FlightDelayBenefitActivity$onCreate$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-404432547, i14, -1, "com.expedia.bookings.loyalty.FlightDelayBenefitActivity.onCreate.<anonymous>.<anonymous> (FlightDelayBenefitActivity.kt:36)");
                }
                final FlightDelayBenefitActivity flightDelayBenefitActivity = this.this$0;
                final String str2 = str;
                final String str3 = stringExtra2;
                final cy0 cy0Var = cy0VarM148579a;
                final hy0 hy0Var = hy0VarM151324a;
                final String str4 = stringExtra4;
                Function0.m31516e(C76975c.m241308e(548722563, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.FlightDelayBenefitActivity$onCreate$1$1.1

                    /* compiled from: FlightDelayBenefitActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.loyalty.FlightDelayBenefitActivity$onCreate$1$1$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ String $flightRegistrationId;
                        final /* synthetic */ String $orderId;
                        final /* synthetic */ hy0 $pageOrigin;
                        final /* synthetic */ String $redirectUrl;
                        final /* synthetic */ cy0 $source;
                        final /* synthetic */ FlightDelayBenefitActivity this$0;

                        public AnonymousClass1(String str, String str2, cy0 cy0Var, hy0 hy0Var, String str3, FlightDelayBenefitActivity flightDelayBenefitActivity) {
                            this.$flightRegistrationId = str;
                            this.$orderId = str2;
                            this.$source = cy0Var;
                            this.$pageOrigin = hy0Var;
                            this.$redirectUrl = str3;
                            this.this$0 = flightDelayBenefitActivity;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(FlightDelayBenefitActivity flightDelayBenefitActivity) {
                            flightDelayBenefitActivity.onBackPressed();
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(FlightDelayBenefitActivity flightDelayBenefitActivity, String link) {
                            Intrinsics.checkNotNullParameter(link, "link");
                            INavUtilsWrapper.DefaultImpls.startWebViewActivity$default(flightDelayBenefitActivity.getNavUtils$project_travelocityRelease(), flightDelayBenefitActivity, link, false, 4, null);
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(181500611, i14, -1, "com.expedia.bookings.loyalty.FlightDelayBenefitActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightDelayBenefitActivity.kt:38)");
                            }
                            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(this.$flightRegistrationId);
                            AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(this.$orderId);
                            AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(this.$source);
                            AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(this.$pageOrigin);
                            AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(this.$redirectUrl);
                            interfaceC3048a.mo12271u(-984656848);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final FlightDelayBenefitActivity flightDelayBenefitActivity = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0063: CONSTRUCTOR (r8v1 'objMo12199O' java.lang.Object) = (r7v0 'flightDelayBenefitActivity' com.expedia.bookings.loyalty.FlightDelayBenefitActivity A[DONT_INLINE]) A[MD:(com.expedia.bookings.loyalty.FlightDelayBenefitActivity):void (m)] (LINE:13) call: com.expedia.bookings.loyalty.a.<init>(com.expedia.bookings.loyalty.FlightDelayBenefitActivity):void type: CONSTRUCTOR in method: com.expedia.bookings.loyalty.FlightDelayBenefitActivity.onCreate.1.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes4.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.loyalty.a, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 25 more
                                    */
                                /*
                                    this = this;
                                    r0 = r20
                                    r15 = r21
                                    r1 = r22
                                    r2 = r1 & 3
                                    r3 = 2
                                    if (r2 != r3) goto L16
                                    boolean r2 = r15.mo12229d()
                                    if (r2 != 0) goto L12
                                    goto L16
                                L12:
                                    r15.mo12256p()
                                    return
                                L16:
                                    boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                                    if (r2 == 0) goto L25
                                    r2 = -1
                                    java.lang.String r3 = "com.expedia.bookings.loyalty.FlightDelayBenefitActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightDelayBenefitActivity.kt:38)"
                                    r4 = 181500611(0xad17ac3, float:2.0172146E-32)
                                    androidx.compose.runtime.C3049b.m12472S(r4, r1, r2, r3)
                                L25:
                                    ma.w0$b r1 = ma.AbstractC46506w0.INSTANCE
                                    java.lang.String r2 = r0.$flightRegistrationId
                                    ma.w0 r2 = r1.m146519c(r2)
                                    java.lang.String r3 = r0.$orderId
                                    ma.w0 r3 = r1.m146519c(r3)
                                    md0.cy0 r4 = r0.$source
                                    ma.w0 r4 = r1.m146519c(r4)
                                    md0.hy0 r5 = r0.$pageOrigin
                                    ma.w0 r5 = r1.m146519c(r5)
                                    java.lang.String r6 = r0.$redirectUrl
                                    ma.w0 r1 = r1.m146519c(r6)
                                    r6 = -984656848(0xffffffffc54f5430, float:-3317.2617)
                                    r15.mo12271u(r6)
                                    com.expedia.bookings.loyalty.FlightDelayBenefitActivity r6 = r0.this$0
                                    boolean r6 = r15.mo12203Q(r6)
                                    com.expedia.bookings.loyalty.FlightDelayBenefitActivity r7 = r0.this$0
                                    java.lang.Object r8 = r15.mo12199O()
                                    if (r6 != 0) goto L61
                                    androidx.compose.runtime.a$a r6 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                    java.lang.Object r6 = r6.m12453a()
                                    if (r8 != r6) goto L69
                                L61:
                                    com.expedia.bookings.loyalty.a r8 = new com.expedia.bookings.loyalty.a
                                    r8.<init>(r7)
                                    r15.mo12187I(r8)
                                L69:
                                    r13 = r8
                                    kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
                                    r15.mo12262r()
                                    r6 = -984654701(0xffffffffc54f5c93, float:-3317.786)
                                    r15.mo12271u(r6)
                                    com.expedia.bookings.loyalty.FlightDelayBenefitActivity r6 = r0.this$0
                                    boolean r6 = r15.mo12203Q(r6)
                                    com.expedia.bookings.loyalty.FlightDelayBenefitActivity r0 = r0.this$0
                                    java.lang.Object r7 = r15.mo12199O()
                                    if (r6 != 0) goto L8b
                                    androidx.compose.runtime.a$a r6 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                    java.lang.Object r6 = r6.m12453a()
                                    if (r7 != r6) goto L93
                                L8b:
                                    com.expedia.bookings.loyalty.b r7 = new com.expedia.bookings.loyalty.b
                                    r7.<init>(r0)
                                    r15.mo12187I(r7)
                                L93:
                                    r14 = r7
                                    kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
                                    r15.mo12262r()
                                    r17 = 0
                                    r18 = 8129(0x1fc1, float:1.1391E-41)
                                    r0 = 0
                                    r6 = 0
                                    r7 = 0
                                    r8 = 0
                                    r9 = 0
                                    r10 = 0
                                    r11 = 0
                                    r12 = 0
                                    r16 = 0
                                    r19 = r5
                                    r5 = r1
                                    r1 = r2
                                    r2 = r3
                                    r3 = r4
                                    r4 = r19
                                    j22.C36049r0.m107853b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                                    boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                    if (r0 == 0) goto Lbb
                                    androidx.compose.runtime.C3049b.m12471R()
                                Lbb:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.FlightDelayBenefitActivity$onCreate$1$1.C119211.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(548722563, i15, -1, "com.expedia.bookings.loyalty.FlightDelayBenefitActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (FlightDelayBenefitActivity.kt:37)");
                            }
                            C53482q.m167585a(C66903q.m209721T().m167645d(flightDelayBenefitActivity.getTelemetryProvider()), C76975c.m241308e(181500611, true, new AnonymousClass1(str2, str3, cy0Var, hy0Var, str4, flightDelayBenefitActivity), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), 1, null);
        }

        public final void setNavUtils$project_travelocityRelease(@NotNull INavUtilsWrapper iNavUtilsWrapper) {
            Intrinsics.checkNotNullParameter(iNavUtilsWrapper, "<set-?>");
            this.navUtils = iNavUtilsWrapper;
        }

        public final void setTelemetryProvider(@NotNull FDBTelemetryProvider fDBTelemetryProvider) {
            Intrinsics.checkNotNullParameter(fDBTelemetryProvider, "<set-?>");
            this.telemetryProvider = fDBTelemetryProvider;
        }

        public static /* synthetic */ void getNavUtils$project_travelocityRelease$annotations() {
        }
    }
