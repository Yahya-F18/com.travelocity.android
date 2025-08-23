package com.expedia.communications.activity;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ConversationActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class ConversationActivity$ErrorState$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ConversationActivity$ErrorState$2$1(Object obj) {
        super(0, obj, ConversationActivity.class, "triggerFetch", "triggerFetch()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((ConversationActivity) this.receiver).triggerFetch();
    }
}
