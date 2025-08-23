package com.expedia.bookings.repo;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.CustomerSpinnerService;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import md0.EnumC50802u;
import mm.CouponsAndCreditsQuery;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;

/* compiled from: CouponActiveStateRepo.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0011\u001a$\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\b0\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/repo/CouponActiveStateRepoImpl;", "Lcom/expedia/bookings/repo/CouponActiveStateRepo;", "Lcom/expedia/bookings/services/CustomerSpinnerService;", "customerSpinnerService", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "<init>", "(Lcom/expedia/bookings/services/CustomerSpinnerService;Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Lkotlin/Triple;", "", "", "checkIsActiveFromCache", "()Lkotlin/Triple;", "userId", "()Ljava/lang/String;", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "loadCouponAndCreditsStatus", "()Lws3/q;", "Lcom/expedia/bookings/services/CustomerSpinnerService;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Ljava/lang/String;", "isActive", "Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CouponActiveStateRepoImpl implements CouponActiveStateRepo {
    public static final int $stable = 8;

    @NotNull
    private final CustomerSpinnerService customerSpinnerService;
    private boolean isActive;

    @NotNull
    private String userId;

    @NotNull
    private final UserState userState;

    public CouponActiveStateRepoImpl(@NotNull CustomerSpinnerService customerSpinnerService, @NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(customerSpinnerService, "customerSpinnerService");
        Intrinsics.checkNotNullParameter(userState, "userState");
        this.customerSpinnerService = customerSpinnerService;
        this.userState = userState;
        this.userId = "";
    }

    private final synchronized Triple<Boolean, String, String> checkIsActiveFromCache() {
        try {
            String strUserId = userId();
            if (!Intrinsics.m123810e(this.userId, strUserId)) {
                this.userId = strUserId;
                this.isActive = false;
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return new Triple<>(Boolean.valueOf(this.isActive), null, null);
    }

    private final String userId() {
        String expediaUserId = this.userState.getExpediaUserId();
        return expediaUserId == null ? "" : expediaUserId;
    }

    @Override // com.expedia.bookings.repo.CouponActiveStateRepo
    @NotNull
    public AbstractC80849q<EGResult<Triple<Boolean, String, String>>> loadCouponAndCreditsStatus() {
        AbstractC80849q<EGResult<Triple<Boolean, String, String>>> abstractC80849qStartWithItem = this.customerSpinnerService.getActiveState().map(new InterfaceC88525o() { // from class: com.expedia.bookings.repo.CouponActiveStateRepoImpl.loadCouponAndCreditsStatus.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<Triple<Boolean, String, String>> apply(C46469e<CouponsAndCreditsQuery.Data> it) {
                CouponsAndCreditsQuery.CouponsAndCredits couponsAndCredits;
                CouponsAndCreditsQuery.NavLink navLink;
                CouponsAndCreditsQuery.Analytics analytics;
                CouponsAndCreditsQuery.CouponsAndCredits couponsAndCredits2;
                Intrinsics.checkNotNullParameter(it, "it");
                CouponsAndCreditsQuery.Data data = (CouponsAndCreditsQuery.Data) it.data;
                boolean z14 = ((data == null || (couponsAndCredits2 = data.getCouponsAndCredits()) == null) ? null : couponsAndCredits2.getActiveStatus()) == EnumC50802u.f201873g;
                CouponActiveStateRepoImpl.this.isActive = z14;
                CouponsAndCreditsQuery.Data data2 = (CouponsAndCreditsQuery.Data) it.data;
                ClientSideAnalytics clientSideAnalytics = (data2 == null || (couponsAndCredits = data2.getCouponsAndCredits()) == null || (navLink = couponsAndCredits.getNavLink()) == null || (analytics = navLink.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
                return new EGResult.Success(new Triple(Boolean.valueOf(z14), clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null, clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null));
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.bookings.repo.CouponActiveStateRepoImpl.loadCouponAndCreditsStatus.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<Triple<Boolean, String, String>> apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new EGResult.Error(null, it);
            }
        }).startWithItem(new EGResult.Loading(checkIsActiveFromCache()));
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
        return abstractC80849qStartWithItem;
    }
}
