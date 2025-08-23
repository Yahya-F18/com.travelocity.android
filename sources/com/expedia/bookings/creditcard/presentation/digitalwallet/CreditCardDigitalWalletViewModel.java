package com.expedia.bookings.creditcard.presentation.digitalwallet;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewActivity;
import com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletEvent;
import com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardErrorType;
import com.expedia.bookings.creditcard.utils.logger.OKCCEventLogger;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.creditcard.analytics.CreditCardAnalyticsTracking;
import com.expedia.creditcard.analytics.CreditCardTrackingConstants;
import com.expedia.creditcard.analytics.CreditCardTrackingEvent;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import com.expedia.creditcard.wallet.data.model.CreditCardHolder;
import com.expedia.creditcard.wallet.data.model.DigitalWalletRequest;
import com.expedia.creditcard.wallet.domain.repository.CreditCardWalletRepository;
import du3.C23268a;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.la0;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardDigitalWalletViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000eJ\u0015\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u000fH\u0007¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u000206098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001f\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010H\u001a\u0004\u0018\u00010G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006J"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletViewModel;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/creditcard/wallet/domain/repository/CreditCardWalletRepository;", "digitalWalletRepository", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/creditcard/utils/logger/OKCCEventLogger;", "okccEventLogger", "<init>", "(Landroidx/lifecycle/s0;Lcom/expedia/creditcard/wallet/domain/repository/CreditCardWalletRepository;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/creditcard/utils/logger/OKCCEventLogger;)V", "Lxv3/b2;", "emitProvisionDataError", "()Lxv3/b2;", "", GrowthMobileProviderImpl.MESSAGE, "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "logDigitalWalletError", "(Ljava/lang/String;Ljava/lang/Exception;)V", "trackAddToGoogleWalletClicked", "()V", "firstName", "lastName", "last4CardNumber", "cardNickName", "fetchCreditCardData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/creditcard/wallet/data/model/DigitalWalletRequest;", "provisionData", "provisionCreditCardData", "(Lcom/expedia/creditcard/wallet/data/model/DigitalWalletRequest;)V", "onAddToGoogleWalletClicked", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType;", "error", "handleError", "(Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardErrorType;)V", "data", "onProvisionDataSuccess", "(Ljava/lang/String;)Lxv3/b2;", "Lcom/expedia/creditcard/wallet/domain/repository/CreditCardWalletRepository;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/creditcard/utils/logger/OKCCEventLogger;", "Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;", "tracking", "Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;", "getTracking", "()Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;", "setTracking", "(Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;)V", "Law3/d0;", "Lcom/expedia/bookings/creditcard/presentation/digitalwallet/CreditCardDigitalWalletEvent;", "_digitalWalletEvent", "Law3/d0;", "Law3/i0;", "digitalWalletEvent", "Law3/i0;", "getDigitalWalletEvent", "()Law3/i0;", "Law3/e0;", "Lcom/expedia/creditcard/wallet/data/model/CreditCardHolder;", "_creditCardHolder", "Law3/e0;", "Law3/s0;", "creditCardHolder", "Law3/s0;", "getCreditCardHolder", "()Law3/s0;", "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "Lmd0/la0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CreditCardDigitalWalletViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<CreditCardHolder> _creditCardHolder;

    @NotNull
    private final InterfaceC5595d0<CreditCardDigitalWalletEvent> _digitalWalletEvent;

    @NotNull
    private final InterfaceC5625s0<CreditCardHolder> creditCardHolder;

    @NotNull
    private final InterfaceC5605i0<CreditCardDigitalWalletEvent> digitalWalletEvent;

    @NotNull
    private final CreditCardWalletRepository digitalWalletRepository;

    @NotNull
    private final OKCCEventLogger okccEventLogger;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;
    private final la0 sourcePage;
    public CreditCardAnalyticsTracking tracking;

    /* compiled from: CreditCardDigitalWalletViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[la0.values().length];
            try {
                iArr[la0.f194910g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[la0.f194911h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: CreditCardDigitalWalletViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$emitProvisionDataError$1", m123675f = "CreditCardDigitalWalletViewModel.kt", m123676l = {122}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$emitProvisionDataError$1 */
    public static final class C107421 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C107421(Continuation<? super C107421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardDigitalWalletViewModel.this.new C107421(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = CreditCardDigitalWalletViewModel.this._digitalWalletEvent;
                CreditCardDigitalWalletEvent.ProvisionDataError provisionDataError = CreditCardDigitalWalletEvent.ProvisionDataError.INSTANCE;
                this.label = 1;
                if (interfaceC5595d0.emit(provisionDataError, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C107421) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CreditCardDigitalWalletViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$fetchCreditCardData$1", m123675f = "CreditCardDigitalWalletViewModel.kt", m123676l = {66}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$fetchCreditCardData$1 */
    public static final class C107431 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cardNickName;
        final /* synthetic */ String $firstName;
        final /* synthetic */ String $last4CardNumber;
        final /* synthetic */ String $lastName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C107431(String str, String str2, String str3, String str4, Continuation<? super C107431> continuation) {
            super(2, continuation);
            this.$firstName = str;
            this.$lastName = str2;
            this.$cardNickName = str3;
            this.$last4CardNumber = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardDigitalWalletViewModel.this.new C107431(this.$firstName, this.$lastName, this.$cardNickName, this.$last4CardNumber, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                IPointOfSale pointOfSale = CreditCardDigitalWalletViewModel.this.pointOfSaleSource.getPointOfSale();
                InterfaceC5597e0 interfaceC5597e0 = CreditCardDigitalWalletViewModel.this._creditCardHolder;
                String languageCode = pointOfSale.getPosLocale(Locale.getDefault()).getLanguageCode();
                if (languageCode == null) {
                    languageCode = "en";
                }
                String twoLetterCountryCode = pointOfSale.getTwoLetterCountryCode();
                Intrinsics.checkNotNullExpressionValue(twoLetterCountryCode, "getTwoLetterCountryCode(...)");
                String upperCase = twoLetterCountryCode.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                interfaceC5597e0.setValue(new CreditCardHolder(this.$firstName, this.$lastName, languageCode, upperCase, this.$cardNickName, this.$last4CardNumber));
                InterfaceC5595d0 interfaceC5595d0 = CreditCardDigitalWalletViewModel.this._digitalWalletEvent;
                CreditCardDigitalWalletEvent.FetchCreditCardData fetchCreditCardData = CreditCardDigitalWalletEvent.FetchCreditCardData.INSTANCE;
                this.label = 1;
                if (interfaceC5595d0.emit(fetchCreditCardData, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C107431) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CreditCardDigitalWalletViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$onAddToGoogleWalletClicked$1", m123675f = "CreditCardDigitalWalletViewModel.kt", m123676l = {91}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$onAddToGoogleWalletClicked$1 */
    public static final class C107441 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C107441(Continuation<? super C107441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardDigitalWalletViewModel.this.new C107441(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                CreditCardDigitalWalletViewModel.this.trackAddToGoogleWalletClicked();
                InterfaceC5595d0 interfaceC5595d0 = CreditCardDigitalWalletViewModel.this._digitalWalletEvent;
                CreditCardDigitalWalletEvent.AddToGoogleWallet addToGoogleWallet = CreditCardDigitalWalletEvent.AddToGoogleWallet.INSTANCE;
                this.label = 1;
                if (interfaceC5595d0.emit(addToGoogleWallet, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C107441) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CreditCardDigitalWalletViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$onProvisionDataSuccess$1", m123675f = "CreditCardDigitalWalletViewModel.kt", m123676l = {118}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$onProvisionDataSuccess$1 */
    public static final class C107451 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C107451(String str, Continuation<? super C107451> continuation) {
            super(2, continuation);
            this.$data = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardDigitalWalletViewModel.this.new C107451(this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = CreditCardDigitalWalletViewModel.this._digitalWalletEvent;
                CreditCardDigitalWalletEvent.ProvisionDataSuccess provisionDataSuccess = new CreditCardDigitalWalletEvent.ProvisionDataSuccess(this.$data);
                this.label = 1;
                if (interfaceC5595d0.emit(provisionDataSuccess, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C107451) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CreditCardDigitalWalletViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$provisionCreditCardData$1", m123675f = "CreditCardDigitalWalletViewModel.kt", m123676l = {72, 72}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$provisionCreditCardData$1 */
    public static final class C107461 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ DigitalWalletRequest $provisionData;
        int label;

        /* compiled from: CreditCardDigitalWalletViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$provisionCreditCardData$1$1", m123675f = "CreditCardDigitalWalletViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$provisionCreditCardData$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<EGResult<? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CreditCardDigitalWalletViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CreditCardDigitalWalletViewModel creditCardDigitalWalletViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = creditCardDigitalWalletViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(EGResult<String> eGResult, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(eGResult, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                EGResult eGResult = (EGResult) this.L$0;
                if (eGResult instanceof EGResult.Success) {
                    this.this$0.onProvisionDataSuccess((String) ((EGResult.Success) eGResult).getData());
                } else if (eGResult instanceof EGResult.Error) {
                    EGResult.Error error = (EGResult.Error) eGResult;
                    this.this$0.handleError(new CreditCardErrorType.ProvisionDataError("Fetching Credit Card error: " + error.getData(), new Exception(error.getThrowable())));
                } else if (!(eGResult instanceof EGResult.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(EGResult<? extends String> eGResult, Continuation<? super Unit> continuation) {
                return invoke2((EGResult<String>) eGResult, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C107461(DigitalWalletRequest digitalWalletRequest, Continuation<? super C107461> continuation) {
            super(2, continuation);
            this.$provisionData = digitalWalletRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardDigitalWalletViewModel.this.new C107461(this.$provisionData, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (aw3.C5608k.m25696k((aw3.InterfaceC5604i) r6, r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r6)
                com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel r6 = com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel.this
                com.expedia.creditcard.wallet.domain.repository.CreditCardWalletRepository r6 = com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel.access$getDigitalWalletRepository$p(r6)
                com.expedia.creditcard.wallet.data.model.DigitalWalletRequest r1 = r5.$provisionData
                r5.label = r3
                java.lang.Object r6 = r6.fetchCreditCardData(r1, r5)
                if (r6 != r0) goto L32
                goto L44
            L32:
                aw3.i r6 = (aw3.InterfaceC5604i) r6
                com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$provisionCreditCardData$1$1 r1 = new com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel$provisionCreditCardData$1$1
                com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel r3 = com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel.this
                r4 = 0
                r1.<init>(r3, r4)
                r5.label = r2
                java.lang.Object r5 = aw3.C5608k.m25696k(r6, r1, r5)
                if (r5 != r0) goto L45
            L44:
                return r0
            L45:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel.C107461.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C107461) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CreditCardDigitalWalletViewModel(@NotNull C4135s0 savedStateHandle, @NotNull CreditCardWalletRepository digitalWalletRepository, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull OKCCEventLogger okccEventLogger) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(digitalWalletRepository, "digitalWalletRepository");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(okccEventLogger, "okccEventLogger");
        this.digitalWalletRepository = digitalWalletRepository;
        this.pointOfSaleSource = pointOfSaleSource;
        this.okccEventLogger = okccEventLogger;
        InterfaceC5595d0<CreditCardDigitalWalletEvent> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._digitalWalletEvent = interfaceC5595d0M25715b;
        this.digitalWalletEvent = interfaceC5595d0M25715b;
        InterfaceC5597e0<CreditCardHolder> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._creditCardHolder = interfaceC5597e0M25784a;
        this.creditCardHolder = interfaceC5597e0M25784a;
        this.sourcePage = (la0) savedStateHandle.m18773g(CreditCardApplicationWebViewActivity.SOURCE_PAGE);
    }

    private final InterfaceC84046b2 emitProvisionDataError() {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new C107421(null), 3, null);
    }

    private final void logDigitalWalletError(String message, Exception exception) {
        this.okccEventLogger.logDigitalWalletError(message, exception);
    }

    public static /* synthetic */ void logDigitalWalletError$default(CreditCardDigitalWalletViewModel creditCardDigitalWalletViewModel, String str, Exception exc, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            exc = null;
        }
        creditCardDigitalWalletViewModel.logDigitalWalletError(str, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackAddToGoogleWalletClicked() {
        la0 la0Var = this.sourcePage;
        int i14 = la0Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[la0Var.ordinal()];
        String str = i14 != 1 ? i14 != 2 ? null : "Booking Form" : CreditCardTrackingConstants.WALLET_APPLICATION_PAGE_NAME;
        if (str != null) {
            getTracking().trackEvent(new CreditCardTrackingEvent.WalletSelected(CreditCardTrackingConstants.WALLET_COMPONENT_NAME, str));
        }
    }

    public final void fetchCreditCardData(@NotNull String firstName, @NotNull String lastName, @NotNull String last4CardNumber, @NotNull String cardNickName) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(last4CardNumber, "last4CardNumber");
        Intrinsics.checkNotNullParameter(cardNickName, "cardNickName");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C107431(firstName, lastName, cardNickName, last4CardNumber, null), 3, null);
    }

    @NotNull
    public final InterfaceC5625s0<CreditCardHolder> getCreditCardHolder() {
        return this.creditCardHolder;
    }

    @NotNull
    public final InterfaceC5605i0<CreditCardDigitalWalletEvent> getDigitalWalletEvent() {
        return this.digitalWalletEvent;
    }

    @NotNull
    public final CreditCardAnalyticsTracking getTracking() {
        CreditCardAnalyticsTracking creditCardAnalyticsTracking = this.tracking;
        if (creditCardAnalyticsTracking != null) {
            return creditCardAnalyticsTracking;
        }
        Intrinsics.m123828w("tracking");
        return null;
    }

    public final void handleError(@NotNull CreditCardErrorType error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error instanceof CreditCardErrorType.WalletNotInitialized) {
            logDigitalWalletError$default(this, "Google Wallet not initialized", null, 2, null);
            Unit unit = Unit.f159932a;
            return;
        }
        if (error instanceof CreditCardErrorType.CardExistsInWallet) {
            logDigitalWalletError$default(this, "Card already exists in Google Wallet", null, 2, null);
            emitProvisionDataError();
            return;
        }
        if (error instanceof CreditCardErrorType.JsonFormattingError) {
            logDigitalWalletError$default(this, "Error in JSON formatting", null, 2, null);
            emitProvisionDataError();
        } else if (error instanceof CreditCardErrorType.ProvisionDataError) {
            CreditCardErrorType.ProvisionDataError provisionDataError = (CreditCardErrorType.ProvisionDataError) error;
            logDigitalWalletError(provisionDataError.getMessage(), provisionDataError.getException());
            emitProvisionDataError();
        } else {
            if (!(error instanceof CreditCardErrorType.JsonDecodingError)) {
                throw new NoWhenBranchMatchedException();
            }
            logDigitalWalletError$default(this, "Error during JSON decoding", null, 2, null);
            Unit unit2 = Unit.f159932a;
        }
    }

    @NotNull
    public final InterfaceC84046b2 onAddToGoogleWalletClicked() {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new C107441(null), 3, null);
    }

    @NotNull
    public final InterfaceC84046b2 onProvisionDataSuccess(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new C107451(data, null), 3, null);
    }

    public final void provisionCreditCardData(@NotNull DigitalWalletRequest provisionData) {
        Intrinsics.checkNotNullParameter(provisionData, "provisionData");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C107461(provisionData, null), 3, null);
    }

    public final void setTracking(@NotNull CreditCardAnalyticsTracking creditCardAnalyticsTracking) {
        Intrinsics.checkNotNullParameter(creditCardAnalyticsTracking, "<set-?>");
        this.tracking = creditCardAnalyticsTracking;
    }
}
