package com.expedia.bookings.services;

import com.expedia.bookings.data.ShareResponse;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: GrowthSharingService.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/expedia/bookings/data/ShareResponse;", "<anonymous>", "(Lxv3/o0;)Lcom/expedia/bookings/data/ShareResponse;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.services.NewGrowthSharingService$share$2$response$1", m123675f = "GrowthSharingService.kt", m123676l = {124}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class NewGrowthSharingService$share$2$response$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super ShareResponse>, Object> {
    final /* synthetic */ Map<String, String> $deeplinkParams;
    final /* synthetic */ String $evaluatedBucketId;
    final /* synthetic */ String $imageUrl;
    final /* synthetic */ String $lob;
    final /* synthetic */ String $mcicidParams;
    final /* synthetic */ String $message;
    final /* synthetic */ String $screenType;
    final /* synthetic */ String $title;
    final /* synthetic */ String $urlParams;
    int label;
    final /* synthetic */ NewGrowthSharingService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewGrowthSharingService$share$2$response$1(NewGrowthSharingService newGrowthSharingService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, Continuation<? super NewGrowthSharingService$share$2$response$1> continuation) {
        super(2, continuation);
        this.this$0 = newGrowthSharingService;
        this.$screenType = str;
        this.$title = str2;
        this.$message = str3;
        this.$imageUrl = str4;
        this.$urlParams = str5;
        this.$mcicidParams = str6;
        this.$lob = str7;
        this.$evaluatedBucketId = str8;
        this.$deeplinkParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewGrowthSharingService$share$2$response$1(this.this$0, this.$screenType, this.$title, this.$message, this.$imageUrl, this.$urlParams, this.$mcicidParams, this.$lob, this.$evaluatedBucketId, this.$deeplinkParams, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 != 0) {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return obj;
        }
        ResultKt.m122984b(obj);
        NewGrowthShareApi newGrowthShareApi = this.this$0.api;
        String endpoint = this.this$0.context.getEndpoint();
        String str = this.$screenType;
        String locale = this.this$0.context.getLocale();
        String str2 = this.$title;
        String brand = this.this$0.context.getBrand();
        String str3 = this.$message;
        String str4 = this.$imageUrl;
        String str5 = this.$urlParams;
        String str6 = this.$mcicidParams;
        String str7 = this.$lob;
        String platform = this.this$0.context.getPlatform();
        String siteId = this.this$0.context.getSiteId();
        String twoLetterCountryCode = this.this$0.context.getTwoLetterCountryCode();
        String str8 = this.$evaluatedBucketId;
        Map<String, String> map = this.$deeplinkParams;
        this.label = 1;
        Object objShare = newGrowthShareApi.share(endpoint, str, locale, str2, brand, str3, str4, str5, str6, false, str7, platform, siteId, twoLetterCountryCode, str8, map, this);
        return objShare == objM68194g ? objM68194g : objShare;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super ShareResponse> continuation) {
        return ((NewGrowthSharingService$share$2$response$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
