package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.storefront.StorefrontState;
import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsItemFactory;
import com.expedia.bookings.storefront.sheets.StorefrontSheetItem;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StateProperty;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function7;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\n"}, m122960d2 = {"<anonymous>", "Lcom/expedia/bookings/storefront/StorefrontState;", "items", "", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "sheets", "Lcom/expedia/bookings/storefront/sheets/StorefrontSheetItem;", "mojoSheets", "", "", "Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", "mojoLocalState", "", "Lcom/expediagroup/ui/platform/mojo/protocol/model/StateProperty;", "fabVisible", "", "isBottomLoaderVisible"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$state$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentViewModelImpl$state$1 extends SuspendLambda implements Function7<List<? extends StorefrontItem>, List<? extends StorefrontSheetItem>, Map<String, ? extends Element>, Set<? extends StateProperty>, Boolean, Boolean, Continuation<? super StorefrontState>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneLaunchFragmentViewModelImpl$state$1(PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super PhoneLaunchFragmentViewModelImpl$state$1> continuation) {
        super(7, continuation);
        this.this$0 = phoneLaunchFragmentViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function7
    public /* bridge */ /* synthetic */ Object invoke(List<? extends StorefrontItem> list, List<? extends StorefrontSheetItem> list2, Map<String, ? extends Element> map, Set<? extends StateProperty> set, Boolean bool, Boolean bool2, Continuation<? super StorefrontState> continuation) {
        return invoke(list, list2, map, set, bool.booleanValue(), bool2.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        boolean z14;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        List list = (List) this.L$0;
        List list2 = (List) this.L$1;
        Map map = (Map) this.L$2;
        Set set = (Set) this.L$3;
        boolean z15 = this.Z$0;
        boolean z16 = this.Z$1;
        if (this.this$0.searchFormHelper.isHcom() || this.this$0.productFlavourFeatureConfig.isVrBrand() || TnLEvaluator.DefaultImpls.isVariant$default(this.this$0.tnLEvaluator, TnLMVTValue.PROPERTY_TYPES_CAROUSEL_FEATURE_FLAG, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.this$0.tnLEvaluator, TnLMVTValue.VALUE_PROP_CAROUSEL_FEATURE_FLAG, false, 2, null)) {
            obj2 = null;
            z14 = false;
        } else {
            obj2 = null;
            z14 = true;
        }
        return new StorefrontState(list, list2, map, set, this.this$0.isTablet, z15, z16, z14, TnLEvaluator.DefaultImpls.isVariant$default(this.this$0.tnLEvaluator, TnLMVTValue.TRAVELER_CHAT, false, 2, obj2), this.this$0.aiAgentHelper.getShowAiAgentFab(), this.this$0.tnLEvaluator.isVariant(TnLMVTValue.HOME_TEMPLATE_API_SCREEN, true), CategoricalRecommendationsItemFactory.DefaultImpls.showCategoricalRecommendations$default(this.this$0.categoricalRecommendationsBucketingHelper, false, 1, obj2));
    }

    public final Object invoke(List<? extends StorefrontItem> list, List<? extends StorefrontSheetItem> list2, Map<String, ? extends Element> map, Set<? extends StateProperty> set, boolean z14, boolean z15, Continuation<? super StorefrontState> continuation) {
        PhoneLaunchFragmentViewModelImpl$state$1 phoneLaunchFragmentViewModelImpl$state$1 = new PhoneLaunchFragmentViewModelImpl$state$1(this.this$0, continuation);
        phoneLaunchFragmentViewModelImpl$state$1.L$0 = list;
        phoneLaunchFragmentViewModelImpl$state$1.L$1 = list2;
        phoneLaunchFragmentViewModelImpl$state$1.L$2 = map;
        phoneLaunchFragmentViewModelImpl$state$1.L$3 = set;
        phoneLaunchFragmentViewModelImpl$state$1.Z$0 = z14;
        phoneLaunchFragmentViewModelImpl$state$1.Z$1 = z15;
        return phoneLaunchFragmentViewModelImpl$state$1.invokeSuspend(Unit.f159932a);
    }
}
