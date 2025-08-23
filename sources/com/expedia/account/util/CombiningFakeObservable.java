package com.expedia.account.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* loaded from: classes3.dex */
public class CombiningFakeObservable {
    private boolean last;
    private List<InterfaceC80856x<Boolean>> mSubscribers = new LinkedList();
    private HashMap<InterfaceC80856x<Boolean>, Boolean> mObservations = new HashMap<>();

    public void addSource(StatusObservableWrapper statusObservableWrapper) {
        InterfaceC80856x<Boolean> interfaceC80856x = new InterfaceC80856x<Boolean>() { // from class: com.expedia.account.util.CombiningFakeObservable.1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                CombiningFakeObservable.this.mObservations.remove(this);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Boolean bool) {
                CombiningFakeObservable.this.recompute(this, bool);
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            }
        };
        this.mObservations.put(interfaceC80856x, Boolean.FALSE);
        statusObservableWrapper.subscribe(interfaceC80856x);
    }

    public void emit() {
        Iterator<InterfaceC80856x<Boolean>> it = this.mSubscribers.iterator();
        while (it.hasNext()) {
            it.next().onNext(Boolean.valueOf(this.last));
        }
    }

    public void recompute(InterfaceC80856x<Boolean> interfaceC80856x, Boolean bool) {
        boolean z14;
        if (this.mObservations.get(interfaceC80856x) != bool) {
            this.mObservations.put(interfaceC80856x, bool);
            Iterator<Boolean> it = this.mObservations.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z14 = true;
                    break;
                } else if (!it.next().booleanValue()) {
                    z14 = false;
                    break;
                }
            }
            if (this.last != z14) {
                this.last = z14;
                emit();
            }
        }
    }

    public void subscribe(InterfaceC80856x<Boolean> interfaceC80856x) {
        this.mSubscribers.add(interfaceC80856x);
        interfaceC80856x.onNext(Boolean.valueOf(this.last));
    }

    public void unsubscribe(InterfaceC80856x<Boolean> interfaceC80856x) {
        this.mSubscribers.remove(interfaceC80856x);
    }
}
