package com.expedia.p125lx.infosite.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: LXInfositeContentWidget.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class LXInfositeContentWidget$showOneKeyMessagingCard$2$1$1$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public LXInfositeContentWidget$showOneKeyMessagingCard$2$1$1$1$1(Object obj) {
        super(1, obj, LXInfositeContentWidget.class, "startActivityByDeepLink", "startActivityByDeepLink$lx_release(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((LXInfositeContentWidget) this.receiver).startActivityByDeepLink$lx_release(str);
    }
}
