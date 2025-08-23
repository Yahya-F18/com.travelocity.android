package com.expedia.packages.search.view;

import android.content.Context;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.search.utils.SearchFormLogHelperKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesSearchFragment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.search.view.PackagesSearchFragment$SharedUiPackagesSearchForm$1$1", m123675f = "PackagesSearchFragment.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackagesSearchFragment$SharedUiPackagesSearchForm$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53449i1<PackageSearchParams> $searchParams$delegate;
    final /* synthetic */ InterfaceC53449i1<Boolean> $tryRestoreStateFromHistory;
    Object L$0;
    int label;
    final /* synthetic */ PackagesSearchFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesSearchFragment$SharedUiPackagesSearchForm$1$1(PackagesSearchFragment packagesSearchFragment, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<PackageSearchParams> interfaceC53449i12, Continuation<? super PackagesSearchFragment$SharedUiPackagesSearchForm$1$1> continuation) {
        super(2, continuation);
        this.this$0 = packagesSearchFragment;
        this.$tryRestoreStateFromHistory = interfaceC53449i1;
        this.$searchParams$delegate = interfaceC53449i12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackagesSearchFragment$SharedUiPackagesSearchForm$1$1(this.this$0, this.$tryRestoreStateFromHistory, this.$searchParams$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLoadPreviousPackageSearchParams;
        InterfaceC53449i1<PackageSearchParams> interfaceC53449i1;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC53449i1<PackageSearchParams> interfaceC53449i12 = this.$searchParams$delegate;
            PackagesSearchParamsHistoryUtil packagesSearchParamsHistoryUtil = PackagesSearchParamsHistoryUtil.INSTANCE;
            Context contextRequireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.L$0 = interfaceC53449i12;
            this.label = 1;
            objLoadPreviousPackageSearchParams = packagesSearchParamsHistoryUtil.loadPreviousPackageSearchParams(contextRequireContext, this);
            if (objLoadPreviousPackageSearchParams == objM68194g) {
                return objM68194g;
            }
            interfaceC53449i1 = interfaceC53449i12;
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC53449i1 = (InterfaceC53449i1) this.L$0;
            ResultKt.m122984b(obj);
            objLoadPreviousPackageSearchParams = obj;
        }
        PackageSearchParams packageSearchParams = (PackageSearchParams) objLoadPreviousPackageSearchParams;
        interfaceC53449i1.setValue(packageSearchParams != null ? PackageSearchParams.copy$default(packageSearchParams, null, null, null, null, 0, null, false, false, false, null, null, null, null, null, false, PackageSearchParams.PackageType.FLIGHT_HOTEL, null, null, false, false, null, null, null, null, null, null, 67076095, null) : null);
        SearchFormLogHelper searchFormLogHelper = this.this$0.getSearchFormLogHelper();
        PackageSearchParams packageSearchParamsSharedUiPackagesSearchForm$lambda$5 = PackagesSearchFragment.SharedUiPackagesSearchForm$lambda$5(this.$searchParams$delegate);
        searchFormLogHelper.logPackageTryGetParamFromHistory(packageSearchParamsSharedUiPackagesSearchForm$lambda$5 != null ? SearchFormLogHelperKt.toJson(packageSearchParamsSharedUiPackagesSearchForm$lambda$5) : null);
        this.$tryRestoreStateFromHistory.setValue(Boxing.m123669a(false));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((PackagesSearchFragment$SharedUiPackagesSearchForm$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
