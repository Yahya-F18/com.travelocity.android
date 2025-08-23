package com.expedia.productdetails.template.repository;

import cm.PageLayoutQuery;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ma.C46469e;

/* compiled from: ProductDetailsTemplateRepository.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1$1", m123675f = "ProductDetailsTemplateRepository.kt", m123676l = {Constants.MERCH_WEB_VIEW_REQUEST_CODE, 64}, m123677m = "emit")
/* renamed from: com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1$1$emit$1 */
/* loaded from: classes6.dex */
public final class C17399x91a50e65 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProductDetailsTemplateRepositoryImpl.C173981.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C17399x91a50e65(ProductDetailsTemplateRepositoryImpl.C173981.AnonymousClass1<? super T> anonymousClass1, Continuation<? super C17399x91a50e65> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((C46469e<PageLayoutQuery.Data>) null, (Continuation<? super Unit>) this);
    }
}
