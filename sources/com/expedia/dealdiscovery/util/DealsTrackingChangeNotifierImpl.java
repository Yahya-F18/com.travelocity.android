package com.expedia.dealdiscovery.util;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsTrackingChangeNotifier.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/dealdiscovery/util/DealsTrackingChangeNotifierImpl;", "Lcom/expedia/dealdiscovery/util/DealsTrackingChangeNotifier;", "<init>", "()V", "Lcom/expedia/dealdiscovery/util/DealsChangeNotifierTriggers;", "changeTrigger", "", "notify", "(Lcom/expedia/dealdiscovery/util/DealsChangeNotifierTriggers;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/d0;", "_notifierState", "Law3/d0;", "Law3/i0;", "notifierState", "Law3/i0;", "getNotifierState", "()Law3/i0;", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DealsTrackingChangeNotifierImpl implements DealsTrackingChangeNotifier {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<DealsChangeNotifierTriggers> _notifierState;

    @NotNull
    private final InterfaceC5605i0<DealsChangeNotifierTriggers> notifierState;

    public DealsTrackingChangeNotifierImpl() {
        InterfaceC5595d0<DealsChangeNotifierTriggers> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this._notifierState = interfaceC5595d0M25715b;
        this.notifierState = C5608k.m25676a(interfaceC5595d0M25715b);
    }

    @Override // com.expedia.dealdiscovery.util.DealsTrackingChangeListener
    @NotNull
    public InterfaceC5605i0<DealsChangeNotifierTriggers> getNotifierState() {
        return this.notifierState;
    }

    @Override // com.expedia.dealdiscovery.util.DealsTrackingChangeNotifier
    public Object notify(@NotNull DealsChangeNotifierTriggers dealsChangeNotifierTriggers, @NotNull Continuation<? super Unit> continuation) {
        this._notifierState.mo25601h(dealsChangeNotifierTriggers);
        return Unit.f159932a;
    }
}
