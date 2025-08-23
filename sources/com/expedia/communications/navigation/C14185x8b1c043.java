package com.expedia.communications.navigation;

import com.expedia.communications.p109vm.DeeplinkConversationDetailViewModelImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CommunicationCenterNavigation.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.communications.navigation.CommunicationCenterNavigationKt$DeeplinkConversationDestination$1$1 */
/* loaded from: classes5.dex */
public /* synthetic */ class C14185x8b1c043 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public C14185x8b1c043(Object obj) {
        super(1, obj, DeeplinkConversationDetailViewModelImpl.class, "fetchConversation", "fetchConversation(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((DeeplinkConversationDetailViewModelImpl) this.receiver).fetchConversation(p04);
    }
}
