package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.androidcommon.uilistitem.OneIdentityPreAnnouncementBannerItem;
import com.expedia.bookings.utils.raf.ReferFriendItem;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;

/* compiled from: ItinConfirmationBannersViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"Lcom/expedia/bookings/utils/raf/ReferFriendItem;", "referFriendItem", "Lsw/a$b;", "oneKeyBanner", "Lcom/expedia/bookings/androidcommon/uilistitem/OneIdentityPreAnnouncementBannerItem;", "prenotifBanner", "", "", "<anonymous>", "(Lcom/expedia/bookings/utils/raf/ReferFriendItem;Lsw/a$b;Lcom/expedia/bookings/androidcommon/uilistitem/OneIdentityPreAnnouncementBannerItem;)Ljava/util/List;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1", m123675f = "ItinConfirmationBannersViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class ItinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1 extends SuspendLambda implements Function4<ReferFriendItem, AndroidOneKeyLoyaltyBannerQuery.Data, OneIdentityPreAnnouncementBannerItem, Continuation<? super List<? extends Object>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    public ItinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1(Continuation<? super ItinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1> continuation) {
        super(4, continuation);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(ReferFriendItem referFriendItem, AndroidOneKeyLoyaltyBannerQuery.Data data, OneIdentityPreAnnouncementBannerItem oneIdentityPreAnnouncementBannerItem, Continuation<? super List<? extends Object>> continuation) {
        ItinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1 itinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1 = new ItinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1(continuation);
        itinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1.L$0 = referFriendItem;
        itinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1.L$1 = data;
        itinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1.L$2 = oneIdentityPreAnnouncementBannerItem;
        return itinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return C41063f.m123532s((ReferFriendItem) this.L$0, (OneIdentityPreAnnouncementBannerItem) this.L$2, (AndroidOneKeyLoyaltyBannerQuery.Data) this.L$1);
    }
}
