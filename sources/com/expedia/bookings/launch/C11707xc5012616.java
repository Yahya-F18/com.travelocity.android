package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.CategoricalRecommendationsItem;
import com.expedia.bookings.androidcommon.uilistitem.LxActivityRecommendationsItem;
import com.expedia.bookings.androidcommon.uilistitem.PersonalizedOffersRecommendationItem;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n"}, m122960d2 = {"<anonymous>", "Lcom/expedia/bookings/launch/HomeCollectionsAndRecommendations;", "personalizedOffersRecommendationItem", "Lcom/expedia/bookings/androidcommon/uilistitem/PersonalizedOffersRecommendationItem;", "lxActivityRecommendationItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LxActivityRecommendationsItem;", "categoricalRecommendationsItem", "Lcom/expedia/bookings/androidcommon/uilistitem/CategoricalRecommendationsItem;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$homeCollectionsAndRecommendationsState$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$homeCollectionsAndRecommendationsState$1 */
/* loaded from: classes4.dex */
public final class C11707xc5012616 extends SuspendLambda implements Function4<PersonalizedOffersRecommendationItem, LxActivityRecommendationsItem, CategoricalRecommendationsItem, Continuation<? super HomeCollectionsAndRecommendations>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    public C11707xc5012616(Continuation<? super C11707xc5012616> continuation) {
        super(4, continuation);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(PersonalizedOffersRecommendationItem personalizedOffersRecommendationItem, LxActivityRecommendationsItem lxActivityRecommendationsItem, CategoricalRecommendationsItem categoricalRecommendationsItem, Continuation<? super HomeCollectionsAndRecommendations> continuation) {
        C11707xc5012616 c11707xc5012616 = new C11707xc5012616(continuation);
        c11707xc5012616.L$0 = personalizedOffersRecommendationItem;
        c11707xc5012616.L$1 = lxActivityRecommendationsItem;
        c11707xc5012616.L$2 = categoricalRecommendationsItem;
        return c11707xc5012616.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return new HomeCollectionsAndRecommendations((PersonalizedOffersRecommendationItem) this.L$0, (LxActivityRecommendationsItem) this.L$1, (CategoricalRecommendationsItem) this.L$2);
    }
}
