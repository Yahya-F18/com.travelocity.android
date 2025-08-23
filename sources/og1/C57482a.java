package og1;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import kotlin.text.Regex;
import ma.AbstractC46506w0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import ug1.CardDetails;
import ug1.SecurePaymentModuleData;
import vd0.PaymentCardConfiguration;
import vd0.PaymentCardFormatPatterns;
import wg1.C79448e;
import wg1.C79449f;
import xv3.C84060e1;
import yd0.EnumC85269p0;
import yd0.FOPItemInput;
import yd0.PaymentCheckoutIdentifierInput;
import yd0.PaymentContextualInfoInput;
import yd0.PaymentMethodConfigurationInput;
import yd0.PaymentUpdateFOPRequestInput;
import yd0.UpdatePaymentMethodMutationRequestInput;
import yg1.InterfaceC85381a;

/* compiled from: SecurePaymentFields.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0005H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u0005H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0003J\u0015\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u0003J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010'\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, m122960d2 = {"Log1/a;", "", "<init>", "()V", "", "", "nonPCIData", "Lretrofit2/Response;", "Lxg1/a;", "C", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lug1/a;", "s", "()Lug1/a;", "t", "()Ljava/lang/String;", Defaults.ABLY_VERSION_PARAM, "cardNumber", "Lvd0/d$a;", "w", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lvd0/e0$a;", "u", "", "r", "fopId", "B", "(Ljava/lang/String;)V", "A", "D", "z", "binValue", "Lug1/b;", "securePaymentModuleData", "Lyd0/v0;", "y", "(Ljava/lang/String;Lug1/b;)Lyd0/v0;", "Lyd0/r0;", "x", "(Ljava/lang/String;Lug1/b;)Lyd0/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: og1.a */
/* loaded from: classes17.dex */
public final class C57482a {

    /* renamed from: b */
    public static C79448e f228417b;

    /* renamed from: c */
    public static C79449f f228418c;

    /* renamed from: d */
    public static SecurePaymentModuleData f228419d;

    /* renamed from: e */
    public static C57482a f228420e;

    /* renamed from: f */
    public static String f228421f;

    /* renamed from: h */
    @NotNull
    public static final InterfaceC5597e0<String> f228423h;

    /* renamed from: i */
    @NotNull
    public static final InterfaceC5625s0<String> f228424i;

    /* renamed from: j */
    @NotNull
    public static final InterfaceC5597e0<String> f228425j;

    /* renamed from: k */
    @NotNull
    public static final InterfaceC5625s0<String> f228426k;

    /* renamed from: l */
    @NotNull
    public static final InterfaceC5597e0<String> f228427l;

    /* renamed from: m */
    @NotNull
    public static final InterfaceC5625s0<String> f228428m;

    /* renamed from: n */
    @NotNull
    public static final InterfaceC5597e0<String> f228429n;

    /* renamed from: o */
    @NotNull
    public static final InterfaceC5625s0<String> f228430o;

    /* renamed from: p */
    @NotNull
    public static InterfaceC5597e0<Integer> f228431p;

    /* renamed from: q */
    @NotNull
    public static InterfaceC5597e0<Integer> f228432q;

    /* renamed from: r */
    @NotNull
    public static final InterfaceC5625s0<Integer> f228433r;

    /* renamed from: s */
    @NotNull
    public static final InterfaceC5625s0<Integer> f228434s;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    @NotNull
    public static final Map<String, Map<String, String>> f228422g = new LinkedHashMap();

    /* compiled from: SecurePaymentFields.kt */
    @Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\bJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\bJ/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001f\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00104\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\"\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b@\u0010>R\"\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>R\"\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010<\u001a\u0004\bD\u0010>R\"\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010<\u001a\u0004\bE\u0010>R\"\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010<\u001a\u0004\bF\u0010>R\u0014\u0010G\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010HR\u001c\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001c\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010LR\u001e\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u001e\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010LR\u001c\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010LR\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010LR\u0018\u0010R\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010HR.\u0010U\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006W"}, m122960d2 = {"Log1/a$a;", "", "<init>", "()V", "", "value", "", "q", "(Ljava/lang/String;)V", "p", "Lvd0/u$a;", "cardPatterns", "Lkotlin/text/Regex;", "b", "(Ljava/lang/String;Lvd0/u$a;)Lkotlin/text/Regex;", "n", "m", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lyg1/a;", "apolloClientProvider", "Lug1/b;", "securePaymentModuleData", "", "isSavedCardFlow", "Log1/a;", "j", "(Lokhttp3/OkHttpClient;Lyg1/a;Lug1/b;Z)Log1/a;", "", "maxLengthForCVV", "minLengthForCVV", "k", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lwg1/e;", "cardTypeService", "Lwg1/e;", "getCardTypeService$secure_payment_fields_productionRelease", "()Lwg1/e;", "l", "(Lwg1/e;)V", "Lwg1/f;", "savedCardTypeService", "Lwg1/f;", "getSavedCardTypeService$secure_payment_fields_productionRelease", "()Lwg1/f;", "o", "(Lwg1/f;)V", "Lug1/b;", "getSecurePaymentModuleData$secure_payment_fields_productionRelease", "()Lug1/b;", "s", "(Lug1/b;)V", "securePaymentFields", "Log1/a;", "i", "()Log1/a;", "r", "(Log1/a;)V", "Law3/s0;", "secureCardNumber", "Law3/s0;", "g", "()Law3/s0;", "secureCvv", "h", "errorMessageCardNumber", "d", "errorMessageCVV", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "CARD_NUMBER_KEY", "Ljava/lang/String;", "CVV_KEY", "Law3/e0;", "_errorMessageCVV", "Law3/e0;", "_errorMessageCardNumber", "_maxLengthForCVV", "_minLengthForCVV", "_secureCardNumber", "_secureCvv", "cardLogo", "", "", "ctaState", "Ljava/util/Map;", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: og1.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: b */
        public final Regex m179578b(@NotNull String value, @NotNull PaymentCardConfiguration.CardPatterns cardPatterns) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(cardPatterns, "cardPatterns");
            String pattern = cardPatterns.getPaymentCardFormatPatterns().getDefault();
            for (PaymentCardFormatPatterns.Pattern pattern2 : cardPatterns.getPaymentCardFormatPatterns().m243706b()) {
                if (new Regex(pattern2.getPaymentCardTypePattern().getRegex()).m130253h(value)) {
                    pattern = pattern2.getPaymentCardTypePattern().getPattern();
                }
            }
            return new Regex(pattern);
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC5625s0<String> m179579c() {
            return C57482a.f228430o;
        }

        @NotNull
        /* renamed from: d */
        public final InterfaceC5625s0<String> m179580d() {
            return C57482a.f228428m;
        }

        @NotNull
        /* renamed from: e */
        public final InterfaceC5625s0<Integer> m179581e() {
            return C57482a.f228433r;
        }

        @NotNull
        /* renamed from: f */
        public final InterfaceC5625s0<Integer> m179582f() {
            return C57482a.f228434s;
        }

        @NotNull
        /* renamed from: g */
        public final InterfaceC5625s0<String> m179583g() {
            return C57482a.f228424i;
        }

        @NotNull
        /* renamed from: h */
        public final InterfaceC5625s0<String> m179584h() {
            return C57482a.f228426k;
        }

        /* renamed from: i */
        public final C57482a m179585i() {
            return C57482a.f228420e;
        }

        @NotNull
        /* renamed from: j */
        public final C57482a m179586j(@NotNull OkHttpClient okHttpClient, @NotNull InterfaceC85381a apolloClientProvider, @NotNull SecurePaymentModuleData securePaymentModuleData, boolean isSavedCardFlow) {
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            Intrinsics.checkNotNullParameter(apolloClientProvider, "apolloClientProvider");
            Intrinsics.checkNotNullParameter(securePaymentModuleData, "securePaymentModuleData");
            if (isSavedCardFlow) {
                m179591o(new C79449f(apolloClientProvider, okHttpClient, C84060e1.m264495b()));
            } else {
                m179588l(new C79448e(apolloClientProvider, okHttpClient, C84060e1.m264495b()));
            }
            C57482a.INSTANCE.m179595s(securePaymentModuleData);
            C57482a c57482a = new C57482a(null);
            m179594r(c57482a);
            return c57482a;
        }

        /* renamed from: k */
        public final void m179587k(Integer maxLengthForCVV, Integer minLengthForCVV) {
            C57482a.f228431p.setValue(maxLengthForCVV);
            C57482a.f228432q.setValue(minLengthForCVV);
        }

        /* renamed from: l */
        public final void m179588l(C79448e c79448e) {
            C57482a.f228417b = c79448e;
        }

        /* renamed from: m */
        public final void m179589m(String value) {
            C57482a.f228429n.setValue(value);
        }

        /* renamed from: n */
        public final void m179590n(String value) {
            C57482a.f228427l.setValue(value);
        }

        /* renamed from: o */
        public final void m179591o(C79449f c79449f) {
            C57482a.f228418c = c79449f;
        }

        /* renamed from: p */
        public final void m179592p(String value) {
            C57482a.f228423h.setValue(value);
        }

        /* renamed from: q */
        public final void m179593q(String value) {
            C57482a.f228425j.setValue(value);
        }

        /* renamed from: r */
        public final void m179594r(C57482a c57482a) {
            C57482a.f228420e = c57482a;
        }

        /* renamed from: s */
        public final void m179595s(SecurePaymentModuleData securePaymentModuleData) {
            C57482a.f228419d = securePaymentModuleData;
        }

        public Companion() {
        }
    }

    /* compiled from: SecurePaymentFields.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.securePaymentFields.SecurePaymentFields", m123675f = "SecurePaymentFields.kt", m123676l = {234}, m123677m = "getCardType$secure_payment_fields_productionRelease")
    /* renamed from: og1.a$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f228435d;

        /* renamed from: f */
        public int f228437f;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f228435d = obj;
            this.f228437f |= Integer.MIN_VALUE;
            return C57482a.this.m179571u(null, this);
        }
    }

    /* compiled from: SecurePaymentFields.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.securePaymentFields.SecurePaymentFields", m123675f = "SecurePaymentFields.kt", m123676l = {167}, m123677m = "getSavedCardType$secure_payment_fields_productionRelease")
    /* renamed from: og1.a$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f228438d;

        /* renamed from: f */
        public int f228440f;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f228438d = obj;
            this.f228440f |= Integer.MIN_VALUE;
            return C57482a.this.m179573w(null, this);
        }
    }

    /* compiled from: SecurePaymentFields.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.securePaymentFields.SecurePaymentFields", m123675f = "SecurePaymentFields.kt", m123676l = {139}, m123677m = "tokenize")
    /* renamed from: og1.a$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f228441d;

        /* renamed from: f */
        public int f228443f;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f228441d = obj;
            this.f228443f |= Integer.MIN_VALUE;
            return C57482a.this.m179566C(null, this);
        }
    }

    static {
        InterfaceC5597e0<String> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        f228423h = interfaceC5597e0M25784a;
        f228424i = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<String> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        f228425j = interfaceC5597e0M25784a2;
        f228426k = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<String> interfaceC5597e0M25784a3 = C5629u0.m25784a(null);
        f228427l = interfaceC5597e0M25784a3;
        f228428m = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<String> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        f228429n = interfaceC5597e0M25784a4;
        f228430o = C5608k.m25678b(interfaceC5597e0M25784a4);
        f228431p = C5629u0.m25784a(null);
        f228432q = C5629u0.m25784a(null);
        f228433r = C5608k.m25678b(f228431p);
        f228434s = C5608k.m25678b(f228432q);
    }

    public /* synthetic */ C57482a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: A */
    public final void m179564A(@NotNull String fopId) {
        Intrinsics.checkNotNullParameter(fopId, "fopId");
        Map<String, String> map = f228422g.get(fopId);
        Map mapM123589B = map != null ? C41077t.m123589B(map) : null;
        String str = mapM123589B != null ? (String) mapM123589B.get("card_number") : null;
        String str2 = mapM123589B != null ? (String) mapM123589B.get("card_verification_value") : null;
        f228423h.setValue(str);
        f228425j.setValue(str2);
        f228427l.setValue(null);
        f228429n.setValue(null);
    }

    /* renamed from: B */
    public final void m179565B(@NotNull String fopId) {
        Intrinsics.checkNotNullParameter(fopId, "fopId");
        Map<String, String> map = f228422g.get(fopId);
        Map mapM123589B = map != null ? C41077t.m123589B(map) : null;
        String str = mapM123589B != null ? (String) mapM123589B.get("card_number") : null;
        String str2 = mapM123589B != null ? (String) mapM123589B.get("card_verification_value") : null;
        f228423h.setValue(str);
        f228425j.setValue(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m179566C(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.lang.Object> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super retrofit2.Response<xg1.EdgeToken>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof og1.C57482a.d
            if (r0 == 0) goto L13
            r0 = r7
            og1.a$d r0 = (og1.C57482a.d) r0
            int r1 = r0.f228443f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f228443f = r1
            goto L18
        L13:
            og1.a$d r0 = new og1.a$d
            r0.<init>(r7)
        L18:
            java.lang.Object r5 = r0.f228441d
            java.lang.Object r7 = du3.C23268a.m68194g()
            int r1 = r0.f228443f
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.m122984b(r5)
            goto L82
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.m122984b(r5)
            ug1.b r5 = og1.C57482a.f228419d
            if (r5 == 0) goto L87
            java.util.Map r6 = kotlin.collections.C41077t.m123589B(r6)
            aw3.e0<java.lang.String> r1 = og1.C57482a.f228423h
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L4f
            java.lang.CharSequence r1 = kotlin.text.StringsKt.m130352t1(r1)
            java.lang.String r1 = r1.toString()
            goto L50
        L4f:
            r1 = 0
        L50:
            java.lang.String r3 = ""
            if (r1 != 0) goto L55
            r1 = r3
        L55:
            java.lang.String r4 = "card_number"
            r6.put(r4, r1)
            aw3.e0<java.lang.String> r1 = og1.C57482a.f228425j
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L65
            goto L66
        L65:
            r3 = r1
        L66:
            java.lang.String r1 = "card_verification_value"
            r6.put(r1, r3)
            vg1.a r1 = vg1.C77764a.f317265a
            zg1.a r1 = r1.m243895c()
            java.lang.String r3 = r5.getTokenizerUrl()
            java.lang.String r5 = r5.getAccessToken()
            r0.f228443f = r2
            java.lang.Object r5 = r1.m274043a(r3, r6, r5, r0)
            if (r5 != r7) goto L82
            return r7
        L82:
            retrofit2.Response r5 = (retrofit2.Response) r5
            if (r5 == 0) goto L87
            return r5
        L87:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "SecurePaymentFields is not initialized"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: og1.C57482a.m179566C(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: D */
    public final void m179567D(@NotNull String fopId) {
        Map<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(fopId, "fopId");
        Map<String, Map<String, String>> map = f228422g;
        Map<String, String> map2 = map.get(fopId);
        if (map2 == null || (linkedHashMap = C41077t.m123589B(map2)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put("card_number", f228424i.getValue());
        linkedHashMap.put("card_verification_value", f228426k.getValue());
        map.put(fopId, linkedHashMap);
    }

    /* renamed from: r */
    public final void m179568r() {
        f228425j.setValue(null);
        f228423h.setValue(null);
        f228427l.setValue(null);
        f228429n.setValue(null);
    }

    @NotNull
    /* renamed from: s */
    public final CardDetails m179569s() {
        String value = f228424i.getValue();
        return new CardDetails(f228421f, "**** " + (value != null ? C41407m.m130430I1(value, 4) : null));
    }

    /* renamed from: t */
    public final String m179570t() {
        return f228428m.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m179571u(@org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super vd0.UpdatedFops.BinSpec> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof og1.C57482a.b
            if (r0 == 0) goto L13
            r0 = r10
            og1.a$b r0 = (og1.C57482a.b) r0
            int r1 = r0.f228437f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f228437f = r1
            goto L18
        L13:
            og1.a$b r0 = new og1.a$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f228435d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f228437f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.m122984b(r10)
            goto L59
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.m122984b(r10)
            ug1.b r10 = og1.C57482a.f228419d
            if (r10 == 0) goto L5c
            wg1.e r2 = og1.C57482a.f228417b
            if (r2 == 0) goto L5c
            yd0.h r5 = r10.getContextInput()
            r6 = 0
            r7 = 6
            java.lang.String r9 = r9.substring(r6, r7)
            java.lang.String r6 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r6)
            yd0.r0 r8 = r8.m179574x(r9, r10)
            r0.f228437f = r3
            java.lang.Object r10 = r2.m250563b(r5, r8, r0)
            if (r10 != r1) goto L59
            return r1
        L59:
            wg1.c r10 = (wg1.AbstractC79446c) r10
            goto L5d
        L5c:
            r10 = r4
        L5d:
            if (r10 == 0) goto Ld8
            boolean r8 = r10 instanceof wg1.AbstractC79446c.Success
            if (r8 == 0) goto Lcb
            ug1.b r8 = og1.C57482a.f228419d
            if (r8 == 0) goto L6c
            yd0.p0 r8 = r8.getPaymentMethod()
            goto L6d
        L6c:
            r8 = r4
        L6d:
            wg1.c$b r10 = (wg1.AbstractC79446c.Success) r10
            java.lang.Object r9 = r10.m250559a()
            td0.a$b r9 = (td0.AndroidSecureFieldsUpdateFOPMutation.Data) r9
            td0.a$c r9 = r9.getUpdateFops()
            java.util.List r9 = r9.m225322a()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L83:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L9f
            java.lang.Object r10 = r9.next()
            r0 = r10
            td0.a$d r0 = (td0.AndroidSecureFieldsUpdateFOPMutation.UpdatedFop) r0
            vd0.e0 r0 = r0.getUpdatedFops()
            vd0.e0$d r0 = r0.getPaymentOption()
            yd0.p0 r0 = r0.getPaymentMethod()
            if (r0 != r8) goto L83
            goto La0
        L9f:
            r10 = r4
        La0:
            td0.a$d r10 = (td0.AndroidSecureFieldsUpdateFOPMutation.UpdatedFop) r10
            if (r10 == 0) goto Lb5
            vd0.e0 r8 = r10.getUpdatedFops()
            if (r8 == 0) goto Lb5
            vd0.e0$c r8 = r8.getContextualInfo()
            if (r8 == 0) goto Lb5
            vd0.e0$a r8 = r8.getBinSpec()
            goto Lb6
        Lb5:
            r8 = r4
        Lb6:
            if (r8 == 0) goto Lc8
            vd0.e0$b r9 = r8.getCardLogo()
            if (r9 == 0) goto Lc8
            vd0.p r9 = r9.getMark()
            if (r9 == 0) goto Lc8
            java.lang.String r4 = r9.getToken()
        Lc8:
            og1.C57482a.f228421f = r4
            return r8
        Lcb:
            boolean r8 = r10 instanceof wg1.AbstractC79446c.Error
            if (r8 == 0) goto Ld2
            og1.C57482a.f228421f = r4
            return r4
        Ld2:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        Ld8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: og1.C57482a.m179571u(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: v */
    public final String m179572v() {
        return f228430o.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0111 A[RETURN] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m179573w(@org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super vd0.CreditCardPaymentMethodAttribute.BinSpec> r10) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: og1.C57482a.m179573w(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: x */
    public final PaymentUpdateFOPRequestInput m179574x(String binValue, SecurePaymentModuleData securePaymentModuleData) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        PaymentCheckoutIdentifierInput paymentCheckoutIdentifierInput = new PaymentCheckoutIdentifierInput(companion.m146518b(securePaymentModuleData.getCheckoutSessionId()), companion.m146518b(securePaymentModuleData.getCheckoutToken()));
        AbstractC46506w0.Present presentM146518b = companion.m146518b(securePaymentModuleData.getCheckoutSessionId());
        String fopId = securePaymentModuleData.getFopId();
        String str = fopId == null ? "" : fopId;
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(new PaymentContextualInfoInput(companion.m146518b(binValue), null, companion.m146517a(), companion.m146517a(), 2, null));
        EnumC85269p0 paymentMethod = securePaymentModuleData.getPaymentMethod();
        if (paymentMethod == null) {
            paymentMethod = EnumC85269p0.f351863k;
        }
        EnumC85269p0 enumC85269p0 = paymentMethod;
        String fopState = securePaymentModuleData.getFopState();
        return new PaymentUpdateFOPRequestInput(paymentCheckoutIdentifierInput, C41062e.m123518e(new FOPItemInput(str, presentM146518b2, enumC85269p0, null, fopState == null ? "" : fopState, null, 40, null)), null, presentM146518b, 4, null);
    }

    /* renamed from: y */
    public final UpdatePaymentMethodMutationRequestInput m179575y(String binValue, SecurePaymentModuleData securePaymentModuleData) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        PaymentCheckoutIdentifierInput paymentCheckoutIdentifierInput = new PaymentCheckoutIdentifierInput(companion.m146518b(securePaymentModuleData.getCheckoutSessionId()), companion.m146518b(securePaymentModuleData.getCheckoutToken()));
        String fopId = securePaymentModuleData.getFopId();
        if (fopId == null) {
            fopId = "";
        }
        String str = fopId;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(new PaymentMethodConfigurationInput(null, companion.m146518b(binValue), null, null, companion.m146517a(), null, companion.m146517a(), null, 173, null));
        EnumC85269p0 paymentMethod = securePaymentModuleData.getPaymentMethod();
        if (paymentMethod == null) {
            paymentMethod = EnumC85269p0.f351863k;
        }
        EnumC85269p0 enumC85269p0 = paymentMethod;
        String fopState = securePaymentModuleData.getFopState();
        if (fopState == null) {
            fopState = "STATE_SELECTED";
        }
        return new UpdatePaymentMethodMutationRequestInput(null, paymentCheckoutIdentifierInput, C41062e.m123518e(new FOPItemInput(str, null, enumC85269p0, presentM146518b, fopState, null, 34, null)), 1, null);
    }

    /* renamed from: z */
    public final void m179576z() {
        m179568r();
        f228422g.clear();
        f228419d = null;
    }

    public C57482a() {
    }
}
