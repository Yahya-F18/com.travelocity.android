package com.expedia.communications.navigation;

import com.expedia.communications.p109vm.CommunicationCenterViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: CommunicationCenterNavigation.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.communications.navigation.CommunicationCenterNavigationKt$CommunicationCenterNavigation$1$1$1$2$1 */
/* loaded from: classes5.dex */
public /* synthetic */ class C14179x2e9d24a5 extends FunctionReferenceImpl implements Function0<Unit> {
    public C14179x2e9d24a5(Object obj) {
        super(0, obj, CommunicationCenterViewModel.class, "clearForceSwipeToMessages", "clearForceSwipeToMessages()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((CommunicationCenterViewModel) this.receiver).clearForceSwipeToMessages();
    }
}
