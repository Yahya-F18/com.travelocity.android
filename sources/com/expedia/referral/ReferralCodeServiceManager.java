package com.expedia.referral;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.referral.ReferralCodeParams;
import com.expedia.bookings.data.referral.ReferralCodeResponse;
import com.expedia.bookings.data.referral.ReferralConfigResponse;
import com.expedia.bookings.launch.referral.invite.InviteFriendActivity;
import com.expedia.bookings.services.referral.ReferralCodeServiceSource;
import com.expedia.bookings.utils.NetworkError;
import com.expedia.bookings.utils.RetrofitUtils;
import com.expedia.cars.utils.Navigation;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.InterfaceC83962c;

/* compiled from: ReferralCodeServiceManager.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0002¢\u0006\u0004\b\u000f\u0010\u0014J?\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b \u0010!J\r\u0010 \u001a\u00020\u001a¢\u0006\u0004\b \u0010\"J)\u0010 \u001a\u00020\u001a2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0004\b \u0010#J\r\u0010$\u001a\u00020\r¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R*\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b \u0010+\"\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/referral/ReferralCodeServiceManager;", "", "Lcom/expedia/bookings/services/referral/ReferralCodeServiceSource;", "referralCodeServiceSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "<init>", "(Lcom/expedia/bookings/services/referral/ReferralCodeServiceSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "", "e", "Lvt3/b;", "Lcom/expedia/bookings/utils/NetworkError;", "errorHandler", "", "apiErrorSubject", "doOnErrorConfig", "(Ljava/lang/Throwable;Lvt3/b;Lvt3/b;)V", "Lkotlin/Function0;", "onNetworkError", "onAPIError", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/bookings/data/referral/ReferralCodeParams;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/data/referral/ReferralCodeResponse;", "successHandler", "networkErrorHandler", "Lxs3/c;", "getReferralCode", "(Lcom/expedia/bookings/data/referral/ReferralCodeParams;Lvt3/b;Lvt3/b;Lvt3/b;)Lxs3/c;", "", "siteId", "Lcom/expedia/bookings/data/referral/ReferralConfigResponse;", "getReferralConfig", "(Ljava/lang/String;Lvt3/b;Lvt3/b;Lvt3/b;)Lxs3/c;", "()Lxs3/c;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lxs3/c;", "dispose", "()V", "Lcom/expedia/bookings/services/referral/ReferralCodeServiceSource;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Law3/e0;", "referralConfig", "Law3/e0;", "()Law3/e0;", "setReferralConfig", "(Law3/e0;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ReferralCodeServiceManager {
    public static final int $stable = 8;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final ReferralCodeServiceSource referralCodeServiceSource;

    @NotNull
    private InterfaceC5597e0<ReferralConfigResponse> referralConfig;

    public ReferralCodeServiceManager(@NotNull ReferralCodeServiceSource referralCodeServiceSource, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(referralCodeServiceSource, "referralCodeServiceSource");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.referralCodeServiceSource = referralCodeServiceSource;
        this.pointOfSaleSource = pointOfSaleSource;
        this.referralConfig = C5629u0.m25784a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doOnErrorConfig(Throwable e14, C78332b<NetworkError> errorHandler, C78332b<Unit> apiErrorSubject) {
        if (RetrofitUtils.isNetworkError(e14)) {
            errorHandler.onNext(RetrofitUtils.getNetworkError(e14));
        } else {
            apiErrorSubject.onNext(Unit.f159932a);
        }
    }

    public final void dispose() {
        this.referralCodeServiceSource.dispose();
    }

    @NotNull
    public final InterfaceC83962c getReferralCode(@NotNull ReferralCodeParams params, @NotNull final C78332b<ReferralCodeResponse> successHandler, @NotNull final C78332b<NetworkError> networkErrorHandler, @NotNull final C78332b<Unit> apiErrorSubject) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(successHandler, "successHandler");
        Intrinsics.checkNotNullParameter(networkErrorHandler, "networkErrorHandler");
        Intrinsics.checkNotNullParameter(apiErrorSubject, "apiErrorSubject");
        return this.referralCodeServiceSource.getReferralCode(params, new AbstractC35179c<ReferralCodeResponse>() { // from class: com.expedia.referral.ReferralCodeServiceManager$getReferralCode$observer$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                if (!RetrofitUtils.isNetworkError(e14)) {
                    apiErrorSubject.onNext(Unit.f159932a);
                } else {
                    networkErrorHandler.onNext(RetrofitUtils.getNetworkError(e14));
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(ReferralCodeResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.getReferralURL() == null) {
                    networkErrorHandler.onNext(new NetworkError.Unknown(InviteFriendActivity.ERROR_GENERATING_RAF_LINK));
                } else {
                    successHandler.onNext(response);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }

    @NotNull
    public final InterfaceC5597e0<ReferralConfigResponse> getReferralConfig() {
        return this.referralConfig;
    }

    public final void setReferralConfig(@NotNull InterfaceC5597e0<ReferralConfigResponse> interfaceC5597e0) {
        Intrinsics.checkNotNullParameter(interfaceC5597e0, "<set-?>");
        this.referralConfig = interfaceC5597e0;
    }

    @NotNull
    public final InterfaceC83962c getReferralConfig(@NotNull String siteId, @NotNull final C78332b<ReferralConfigResponse> successHandler, @NotNull final C78332b<NetworkError> networkErrorHandler, @NotNull final C78332b<Unit> apiErrorSubject) {
        Intrinsics.checkNotNullParameter(siteId, "siteId");
        Intrinsics.checkNotNullParameter(successHandler, "successHandler");
        Intrinsics.checkNotNullParameter(networkErrorHandler, "networkErrorHandler");
        Intrinsics.checkNotNullParameter(apiErrorSubject, "apiErrorSubject");
        return this.referralCodeServiceSource.getReferralConfiguration(siteId, new AbstractC35179c<ReferralConfigResponse>() { // from class: com.expedia.referral.ReferralCodeServiceManager$getReferralConfig$observer$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                this.doOnErrorConfig(e14, (C78332b<NetworkError>) networkErrorHandler, (C78332b<Unit>) apiErrorSubject);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(ReferralConfigResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                successHandler.onNext(response);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }

    @NotNull
    /* renamed from: getReferralConfig, reason: collision with other method in class */
    public final InterfaceC83962c m280062getReferralConfig() {
        return this.referralCodeServiceSource.getReferralConfiguration(String.valueOf(this.pointOfSaleSource.getPointOfSale().getSiteId()), new AbstractC35179c<ReferralConfigResponse>() { // from class: com.expedia.referral.ReferralCodeServiceManager$getReferralConfig$observer$2
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                ReferralCodeServiceManager referralCodeServiceManager = this.this$0;
                C78332b c78332bM246056c = C78332b.m246056c();
                Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
                C78332b c78332bM246056c2 = C78332b.m246056c();
                Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
                referralCodeServiceManager.doOnErrorConfig(e14, (C78332b<NetworkError>) c78332bM246056c, (C78332b<Unit>) c78332bM246056c2);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(ReferralConfigResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.this$0.getReferralConfig().setValue(response);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doOnErrorConfig(Throwable e14, Function0<Unit> onNetworkError, Function0<Unit> onAPIError) {
        if (RetrofitUtils.isNetworkError(e14)) {
            onNetworkError.invoke();
        } else {
            onAPIError.invoke();
        }
    }

    @NotNull
    public final InterfaceC83962c getReferralConfig(@NotNull final Function0<Unit> onNetworkError, @NotNull final Function0<Unit> onAPIError) {
        Intrinsics.checkNotNullParameter(onNetworkError, "onNetworkError");
        Intrinsics.checkNotNullParameter(onAPIError, "onAPIError");
        return this.referralCodeServiceSource.getReferralConfiguration(String.valueOf(this.pointOfSaleSource.getPointOfSale().getSiteId()), new AbstractC35179c<ReferralConfigResponse>() { // from class: com.expedia.referral.ReferralCodeServiceManager$getReferralConfig$observer$3
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                this.this$0.doOnErrorConfig(e14, (Function0<Unit>) onNetworkError, (Function0<Unit>) onAPIError);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(ReferralConfigResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.this$0.getReferralConfig().setValue(response);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }
}
