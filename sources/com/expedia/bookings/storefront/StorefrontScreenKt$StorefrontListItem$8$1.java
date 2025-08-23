package com.expedia.bookings.storefront;

import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexAttemptAction;
import com.expedia.bookings.androidcommon.uilistitem.PersonalizedOffersRecommendationItem;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p326iw.OffersRecommendationsModuleQuery;
import xv3.InterfaceC84103o0;

/* compiled from: StorefrontScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontListItem$8$1", m123675f = "StorefrontScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class StorefrontScreenKt$StorefrontListItem$8$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ StorefrontItem $item;
    final /* synthetic */ Function1<StorefrontAction, Unit> $onAction;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StorefrontScreenKt$StorefrontListItem$8$1(StorefrontItem storefrontItem, Function1<? super StorefrontAction, Unit> function1, Continuation<? super StorefrontScreenKt$StorefrontListItem$8$1> continuation) {
        super(2, continuation);
        this.$item = storefrontItem;
        this.$onAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StorefrontScreenKt$StorefrontListItem$8$1(this.$item, this.$onAction, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String templateComponentId;
        OffersRecommendationsModuleQuery.PersonalizedOffersRecommendation personalizedOffersRecommendation;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        if (!((PersonalizedOffersRecommendationItem) this.$item).getIsLoading() && (templateComponentId = ((PersonalizedOffersRecommendationItem) this.$item).getTemplateComponentId()) != null && templateComponentId.length() != 0) {
            Function1<StorefrontAction, Unit> function1 = this.$onAction;
            String templateComponentId2 = ((PersonalizedOffersRecommendationItem) this.$item).getTemplateComponentId();
            Intrinsics.m123812g(templateComponentId2);
            OffersRecommendationsModuleQuery.Data dataMo240752a = ((PersonalizedOffersRecommendationItem) this.$item).getResult().mo240752a();
            List<OffersRecommendationsModuleQuery.Offer> listM106720a = (dataMo240752a == null || (personalizedOffersRecommendation = dataMo240752a.getPersonalizedOffersRecommendation()) == null) ? null : personalizedOffersRecommendation.m106720a();
            function1.invoke(new TemplateComponentAdaptexAttemptAction(templateComponentId2, !(listM106720a == null || listM106720a.isEmpty())));
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((StorefrontScreenKt$StorefrontListItem$8$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
