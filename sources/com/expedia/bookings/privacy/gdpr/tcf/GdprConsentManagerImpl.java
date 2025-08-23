package com.expedia.bookings.privacy.gdpr.tcf;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.androidcommon.onetrust.OneTrustSdkLoader;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.utils.DateTimeSource;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import du3.C23268a;
import io.branch.referral.C35122c;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import xv3.InterfaceC84103o0;

/* compiled from: GdprConsentManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001ABY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010#\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010\u001dJ\u000f\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010\u001dJ\u000f\u0010&\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010\u001dJ\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170'H\u0016¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170'H\u0016¢\u0006\u0004\b*\u0010)J\u0010\u0010+\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b-\u0010,J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0'H\u0016¢\u0006\u0004\b/\u0010)J\u0017\u00101\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00107R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00108R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00109R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010:R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00170;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/tcf/GdprConsentManagerImpl;", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/onetrust/OneTrustSdkLoader;", "sdkLoader", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "posProvider", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "sdk", "Le4/e;", "Lh4/d;", PlaceTypes.STORE, "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lio/branch/referral/c;", "branch", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "firebaseAnalytics", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/expedia/bookings/androidcommon/onetrust/OneTrustSdkLoader;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lkotlin/coroutines/CoroutineContext;Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;Le4/e;Lcom/expedia/bookings/utils/DateTimeSource;Lio/branch/referral/c;Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "", "isConsented", "", "setBranchDMAParams", "(Z)V", "isTargetingGroupAllowedFromSdk", "()Z", "Lcom/expedia/bookings/privacy/gdpr/tcf/GdprConsentManagerImpl$CookieConsentGroup;", "group", "Lcom/google/firebase/analytics/FirebaseAnalytics$a;", "isFirebaseConsentGranted-3_bQAY8", "(Ljava/lang/String;)Lcom/google/firebase/analytics/FirebaseAnalytics$a;", "isFirebaseConsentGranted", "getAdsEnabledFromSdk", "isUpdated", "isGdprApplicable", "Law3/i;", "isAdvertisingAllowed", "()Law3/i;", "isLegacyAdvertisingAllowed", "shouldShowBanner", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "tcString", "allowed", "setLegacyAdvertisingAllowed", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Lcom/expedia/bookings/androidcommon/onetrust/OneTrustSdkLoader;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Le4/e;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lio/branch/referral/c;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "Law3/e0;", "advertisingAllowedLegacy", "Law3/e0;", "", "expirationDuration", "J", "CookieConsentGroup", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class GdprConsentManagerImpl implements GdprConsentManager {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> advertisingAllowedLegacy;

    @NotNull
    private final C35122c branch;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final DateTimeSource dateTimeSource;
    private final long expirationDuration;

    @NotNull
    private final FirebaseAnalytics firebaseAnalytics;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    @NotNull
    private final PointOfSaleSource posProvider;

    @NotNull
    private final OTPublishersHeadlessSDK sdk;

    @NotNull
    private final OneTrustSdkLoader sdkLoader;

    @NotNull
    private final InterfaceC23924e<AbstractC31320d> store;

    /* compiled from: GdprConsentManagerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/tcf/GdprConsentManagerImpl$CookieConsentGroup;", "", "id", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getId", "()Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @JvmInline
    public static final class CookieConsentGroup {

        @NotNull
        private final String id;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private static final String PERFORMANCE = m279890constructorimpl("C0002");

        @NotNull
        private static final String FUNCTIONAL = m279890constructorimpl("C0003");

        @NotNull
        private static final String TARGETING = m279890constructorimpl("C0004");

        @NotNull
        private static final String SOCIAL_MEDIA = m279890constructorimpl("C0005");

        /* compiled from: GdprConsentManagerImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/tcf/GdprConsentManagerImpl$CookieConsentGroup$Companion;", "", "<init>", "()V", "PERFORMANCE", "Lcom/expedia/bookings/privacy/gdpr/tcf/GdprConsentManagerImpl$CookieConsentGroup;", "getPERFORMANCE-Gc7WAQg", "()Ljava/lang/String;", "Ljava/lang/String;", "FUNCTIONAL", "getFUNCTIONAL-Gc7WAQg", "TARGETING", "getTARGETING-Gc7WAQg", "SOCIAL_MEDIA", "getSOCIAL_MEDIA-Gc7WAQg", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: getFUNCTIONAL-Gc7WAQg, reason: not valid java name */
            public final String m279896getFUNCTIONALGc7WAQg() {
                return CookieConsentGroup.FUNCTIONAL;
            }

            @NotNull
            /* renamed from: getPERFORMANCE-Gc7WAQg, reason: not valid java name */
            public final String m279897getPERFORMANCEGc7WAQg() {
                return CookieConsentGroup.PERFORMANCE;
            }

            @NotNull
            /* renamed from: getSOCIAL_MEDIA-Gc7WAQg, reason: not valid java name */
            public final String m279898getSOCIAL_MEDIAGc7WAQg() {
                return CookieConsentGroup.SOCIAL_MEDIA;
            }

            @NotNull
            /* renamed from: getTARGETING-Gc7WAQg, reason: not valid java name */
            public final String m279899getTARGETINGGc7WAQg() {
                return CookieConsentGroup.TARGETING;
            }

            private Companion() {
            }
        }

        private /* synthetic */ CookieConsentGroup(String str) {
            this.id = str;
        }

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ CookieConsentGroup m279889boximpl(String str) {
            return new CookieConsentGroup(str);
        }

        @NotNull
        /* renamed from: constructor-impl, reason: not valid java name */
        public static String m279890constructorimpl(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            return id4;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m279891equalsimpl(String str, Object obj) {
            return (obj instanceof CookieConsentGroup) && Intrinsics.m123810e(str, ((CookieConsentGroup) obj).m279895unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m279892equalsimpl0(String str, String str2) {
            return Intrinsics.m123810e(str, str2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m279893hashCodeimpl(String str) {
            return str.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m279894toStringimpl(String str) {
            return "CookieConsentGroup(id=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m279891equalsimpl(this.id, obj);
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return m279893hashCodeimpl(this.id);
        }

        public String toString() {
            return m279894toStringimpl(this.id);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m279895unboximpl() {
            return this.id;
        }
    }

    /* compiled from: GdprConsentManagerImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl", m123675f = "GdprConsentManagerImpl.kt", m123676l = {78, 81}, m123677m = "shouldShowBanner")
    /* renamed from: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$shouldShowBanner$1 */
    public static final class C121181 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C121181(Continuation<? super C121181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GdprConsentManagerImpl.this.shouldShowBanner(this);
        }
    }

    /* compiled from: GdprConsentManagerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$shouldShowBanner$2", m123675f = "GdprConsentManagerImpl.kt", m123676l = {83}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$shouldShowBanner$2 */
    public static final class C121192 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C121192(Continuation<? super C121192> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C121192 c121192 = GdprConsentManagerImpl.this.new C121192(continuation);
            c121192.L$0 = obj;
            return c121192;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM122974b;
            GdprConsentManagerImpl gdprConsentManagerImpl;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            boolean z14 = true;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    GdprConsentManagerImpl gdprConsentManagerImpl2 = GdprConsentManagerImpl.this;
                    Result.Companion companion = Result.INSTANCE;
                    OneTrustSdkLoader oneTrustSdkLoader = gdprConsentManagerImpl2.sdkLoader;
                    this.L$0 = gdprConsentManagerImpl2;
                    this.label = 1;
                    Object objLoadSdk = oneTrustSdkLoader.loadSdk(this);
                    if (objLoadSdk == objM68194g) {
                        return objM68194g;
                    }
                    obj = objLoadSdk;
                    gdprConsentManagerImpl = gdprConsentManagerImpl2;
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    gdprConsentManagerImpl = (GdprConsentManagerImpl) this.L$0;
                    ResultKt.m122984b(obj);
                }
                if (!((Boolean) obj).booleanValue() || !gdprConsentManagerImpl.sdk.shouldShowBanner()) {
                    z14 = false;
                }
                objM122974b = Result.m122974b(Boxing.m123669a(z14));
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(th4));
            }
            return Result.m122979g(objM122974b) ? Boxing.m123669a(false) : objM122974b;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Boolean> continuation) {
            return ((C121192) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GdprConsentManagerImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl", m123675f = "GdprConsentManagerImpl.kt", m123676l = {92, 104}, m123677m = "update")
    /* renamed from: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$update$1 */
    public static final class C121201 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C121201(Continuation<? super C121201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GdprConsentManagerImpl.this.update(this);
        }
    }

    public GdprConsentManagerImpl(@NotNull PersistenceProvider persistenceProvider, @NotNull OneTrustSdkLoader sdkLoader, @NotNull PointOfSaleSource posProvider, @BexDispatcher(BexDispatchers.f48983IO) @NotNull CoroutineContext coroutineContext, @NotNull OTPublishersHeadlessSDK sdk, @NotNull InterfaceC23924e<AbstractC31320d> store, @NotNull DateTimeSource dateTimeSource, @NotNull C35122c branch, @NotNull FirebaseAnalytics firebaseAnalytics) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(sdkLoader, "sdkLoader");
        Intrinsics.checkNotNullParameter(posProvider, "posProvider");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(branch, "branch");
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "firebaseAnalytics");
        this.persistenceProvider = persistenceProvider;
        this.sdkLoader = sdkLoader;
        this.posProvider = posProvider;
        this.coroutineContext = coroutineContext;
        this.sdk = sdk;
        this.store = store;
        this.dateTimeSource = dateTimeSource;
        this.branch = branch;
        this.firebaseAnalytics = firebaseAnalytics;
        this.advertisingAllowedLegacy = C5629u0.m25784a(Boolean.FALSE);
        this.expirationDuration = TimeUnit.DAYS.toMillis(365L);
    }

    private final boolean getAdsEnabledFromSdk() {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.sdk;
        CookieConsentGroup.Companion companion = CookieConsentGroup.INSTANCE;
        return oTPublishersHeadlessSDK.getConsentStatusForGroupId(companion.m279897getPERFORMANCEGc7WAQg()) == 1 && this.sdk.getConsentStatusForGroupId(companion.m279896getFUNCTIONALGc7WAQg()) == 1 && this.sdk.getConsentStatusForGroupId(companion.m279899getTARGETINGGc7WAQg()) == 1 && this.sdk.getConsentStatusForGroupId(companion.m279898getSOCIAL_MEDIAGc7WAQg()) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: isFirebaseConsentGranted-3_bQAY8, reason: not valid java name */
    public final FirebaseAnalytics.EnumC19301a m279888isFirebaseConsentGranted3_bQAY8(String group) {
        return this.sdk.getConsentStatusForGroupId(group) == 1 ? FirebaseAnalytics.EnumC19301a.GRANTED : FirebaseAnalytics.EnumC19301a.DENIED;
    }

    private final boolean isTargetingGroupAllowedFromSdk() {
        return this.sdk.getConsentStatusForGroupId(CookieConsentGroup.INSTANCE.m279899getTARGETINGGc7WAQg()) == 1;
    }

    private final boolean isUpdated() {
        return this.persistenceProvider.getLong(PreferencesKeys.GDPR_CONSENT_TIME, 0L) + this.expirationDuration > this.dateTimeSource.now().getMillis();
    }

    private final void setBranchDMAParams(boolean isConsented) {
        this.branch.m104951v0(true, isConsented, isConsented);
    }

    @Override // com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager
    @NotNull
    public InterfaceC5604i<Boolean> isAdvertisingAllowed() {
        InterfaceC5604i<Boolean> interfaceC5604iM25661L;
        if (isGdprApplicable()) {
            final InterfaceC5604i<AbstractC31320d> data = this.store.getData();
            interfaceC5604iM25661L = new InterfaceC5604i<Boolean>() { // from class: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$isAdvertisingAllowed$$inlined$map$1

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$isAdvertisingAllowed$$inlined$map$1$2 */
                public static final class C121162<T> implements InterfaceC5606j {
                    final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$isAdvertisingAllowed$$inlined$map$1$2", m123675f = "GdprConsentManagerImpl.kt", m123676l = {50}, m123677m = "emit")
                    /* renamed from: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$isAdvertisingAllowed$$inlined$map$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C121162.this.emit(null, this);
                        }
                    }

                    public C121162(InterfaceC5606j interfaceC5606j) {
                        this.$this_unsafeFlow = interfaceC5606j;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // aw3.InterfaceC5606j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$isAdvertisingAllowed$$inlined$map$1.C121162.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$isAdvertisingAllowed$$inlined$map$1$2$1 r0 = (com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$isAdvertisingAllowed$$inlined$map$1.C121162.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$isAdvertisingAllowed$$inlined$map$1$2$1 r0 = new com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$isAdvertisingAllowed$$inlined$map$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r6)
                            goto L59
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.m122984b(r6)
                            aw3.j r4 = r4.$this_unsafeFlow
                            h4.d r5 = (p278h4.AbstractC31320d) r5
                            com.expedia.bookings.privacy.gdpr.tcf.PreferencesKeys r6 = com.expedia.bookings.privacy.gdpr.tcf.PreferencesKeys.INSTANCE
                            h4.d$a r6 = r6.getADS_ENABLED()
                            java.lang.Object r5 = r5.mo93311b(r6)
                            java.lang.Boolean r5 = (java.lang.Boolean) r5
                            if (r5 == 0) goto L4b
                            boolean r5 = r5.booleanValue()
                            goto L4c
                        L4b:
                            r5 = 0
                        L4c:
                            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)
                            r0.label = r3
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L59
                            return r1
                        L59:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$isAdvertisingAllowed$$inlined$map$1.C121162.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                    Object objCollect = data.collect(new C121162(interfaceC5606j), continuation);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            };
        } else {
            interfaceC5604iM25661L = C5608k.m25661L(Boolean.FALSE);
        }
        return C5608k.m25707t(interfaceC5604iM25661L);
    }

    @Override // com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager
    public boolean isGdprApplicable() {
        return this.posProvider.getPointOfSale().isGdprEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    @Override // com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public aw3.InterfaceC5604i<java.lang.Boolean> isLegacyAdvertisingAllowed() {
        /*
            r3 = this;
            boolean r0 = r3.isGdprApplicable()
            if (r0 != 0) goto Ld
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            aw3.i r3 = aw3.C5608k.m25661L(r3)
            goto L2a
        Ld:
            aw3.e0<java.lang.Boolean> r0 = r3.advertisingAllowedLegacy
            boolean r1 = r3.isUpdated()
            if (r1 == 0) goto L21
            com.expedia.bookings.androidcommon.utils.PersistenceProvider r3 = r3.persistenceProvider
            java.lang.String r1 = "ADVERTISING_ALLOWED"
            r2 = 1
            boolean r3 = r3.getBoolean(r1, r2)
            if (r3 == 0) goto L21
            goto L22
        L21:
            r2 = 0
        L22:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r3)
            r3 = r0
        L2a:
            aw3.i r3 = aw3.C5608k.m25707t(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl.isLegacyAdvertisingAllowed():aw3.i");
    }

    @Override // com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager
    public void setLegacyAdvertisingAllowed(boolean allowed) {
        this.persistenceProvider.putBoolean(PreferencesKeys.LEGACY_ADS_ENABLED, allowed);
        this.persistenceProvider.putBoolean("TARGETING_ENABLED", allowed);
        setBranchDMAParams(allowed);
        this.advertisingAllowedLegacy.setValue(Boolean.valueOf(allowed));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object shouldShowBanner(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl.C121181
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$shouldShowBanner$1 r0 = (com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl.C121181) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$shouldShowBanner$1 r0 = new com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$shouldShowBanner$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r6)
            return r6
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl r5 = (com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl) r5
            kotlin.ResultKt.m122984b(r6)
            goto L54
        L3c:
            kotlin.ResultKt.m122984b(r6)
            boolean r6 = r5.isGdprApplicable()
            if (r6 == 0) goto L77
            aw3.i r6 = r5.tcString()
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = aw3.C5608k.m25653D(r6, r0)
            if (r6 != r1) goto L54
            goto L75
        L54:
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            boolean r6 = kotlin.text.StringsKt.m130339n0(r6)
            if (r6 != 0) goto L63
            boolean r6 = r5.isUpdated()
            if (r6 == 0) goto L63
            goto L77
        L63:
            kotlin.coroutines.CoroutineContext r6 = r5.coroutineContext
            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$shouldShowBanner$2 r2 = new com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$shouldShowBanner$2
            r4 = 0
            r2.<init>(r4)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = xv3.C84078i.m264606g(r6, r2, r0)
            if (r5 != r1) goto L76
        L75:
            return r1
        L76:
            return r5
        L77:
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl.shouldShowBanner(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.androidcommon.gdpr.tcf.TcStringProvider
    @NotNull
    public InterfaceC5604i<String> tcString() {
        final InterfaceC5604i<AbstractC31320d> data = this.store.getData();
        return C5608k.m25707t(new InterfaceC5604i<String>() { // from class: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$tcString$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$tcString$$inlined$map$1$2 */
            public static final class C121172<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$tcString$$inlined$map$1$2", m123675f = "GdprConsentManagerImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$tcString$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C121172.this.emit(null, this);
                    }
                }

                public C121172(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$tcString$$inlined$map$1.C121172.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$tcString$$inlined$map$1$2$1 r0 = (com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$tcString$$inlined$map$1.C121172.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$tcString$$inlined$map$1$2$1 r0 = new com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$tcString$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L51
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        h4.d r5 = (p278h4.AbstractC31320d) r5
                        com.expedia.bookings.privacy.gdpr.tcf.PreferencesKeys r6 = com.expedia.bookings.privacy.gdpr.tcf.PreferencesKeys.INSTANCE
                        h4.d$a r6 = r6.getTC_STRING()
                        java.lang.Object r5 = r5.mo93311b(r6)
                        java.lang.String r5 = (java.lang.String) r5
                        if (r5 != 0) goto L48
                        java.lang.String r5 = ""
                    L48:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L51
                        return r1
                    L51:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$tcString$$inlined$map$1.C121172.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super String> interfaceC5606j, Continuation continuation) {
                Object objCollect = data.collect(new C121172(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0093, code lost:
    
        if (xv3.C84078i.m264606g(r9, r2, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object update(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl.C121201
            if (r0 == 0) goto L13
            r0 = r9
            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$update$1 r0 = (com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl.C121201) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$update$1 r0 = new com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$update$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L9c
            goto L96
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            boolean r8 = r0.Z$0
            java.lang.Object r2 = r0.L$0
            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl r2 = (com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl) r2
            kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L9c
            r9 = r8
            r8 = r2
            goto L5e
        L41:
            kotlin.ResultKt.m122984b(r9)
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L9c
            boolean r9 = r8.getAdsEnabledFromSdk()     // Catch: java.lang.Throwable -> L9c
            e4.e<h4.d> r2 = r8.store     // Catch: java.lang.Throwable -> L9c
            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$update$2$1 r6 = new com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$update$2$1     // Catch: java.lang.Throwable -> L9c
            r6.<init>(r8, r9, r5)     // Catch: java.lang.Throwable -> L9c
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L9c
            r0.Z$0 = r9     // Catch: java.lang.Throwable -> L9c
            r0.label = r4     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r2 = p278h4.C31323g.m93336a(r2, r6, r0)     // Catch: java.lang.Throwable -> L9c
            if (r2 != r1) goto L5e
            goto L95
        L5e:
            com.expedia.bookings.androidcommon.utils.PersistenceProvider r2 = r8.persistenceProvider     // Catch: java.lang.Throwable -> L9c
            java.lang.String r4 = "ADVERTISING_ALLOWED"
            r2.putBoolean(r4, r9)     // Catch: java.lang.Throwable -> L9c
            com.expedia.bookings.androidcommon.utils.PersistenceProvider r9 = r8.persistenceProvider     // Catch: java.lang.Throwable -> L9c
            java.lang.String r2 = "GDPR_CONSENT_TIME"
            com.expedia.bookings.utils.DateTimeSource r4 = r8.dateTimeSource     // Catch: java.lang.Throwable -> L9c
            org.joda.time.DateTime r4 = r4.now()     // Catch: java.lang.Throwable -> L9c
            long r6 = r4.getMillis()     // Catch: java.lang.Throwable -> L9c
            r9.putLong(r2, r6)     // Catch: java.lang.Throwable -> L9c
            boolean r9 = r8.isTargetingGroupAllowedFromSdk()     // Catch: java.lang.Throwable -> L9c
            com.expedia.bookings.androidcommon.utils.PersistenceProvider r2 = r8.persistenceProvider     // Catch: java.lang.Throwable -> L9c
            java.lang.String r4 = "TARGETING_ENABLED"
            r2.putBoolean(r4, r9)     // Catch: java.lang.Throwable -> L9c
            r8.setBranchDMAParams(r9)     // Catch: java.lang.Throwable -> L9c
            kotlin.coroutines.CoroutineContext r9 = r8.coroutineContext     // Catch: java.lang.Throwable -> L9c
            com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$update$2$2 r2 = new com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$update$2$2     // Catch: java.lang.Throwable -> L9c
            r2.<init>(r8, r5)     // Catch: java.lang.Throwable -> L9c
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L9c
            r0.label = r3     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r8 = xv3.C84078i.m264606g(r9, r2, r0)     // Catch: java.lang.Throwable -> L9c
            if (r8 != r1) goto L96
        L95:
            return r1
        L96:
            kotlin.Unit r8 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L9c
            kotlin.Result.m122974b(r8)     // Catch: java.lang.Throwable -> L9c
            goto La6
        L9c:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.m122983a(r8)
            kotlin.Result.m122974b(r8)
        La6:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl.update(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
