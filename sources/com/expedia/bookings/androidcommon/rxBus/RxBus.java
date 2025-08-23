package com.expedia.bookings.androidcommon.rxBus;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: RxBus.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u00020\t\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086\b¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0086\b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R)\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u000f0\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/rxBus/RxBus;", "", "<init>", "()V", "V", "", "event", "Lzs3/g;", "onNext", "Lxs3/c;", "register", "(Ljava/lang/String;Lzs3/g;)Lxs3/c;", "Lws3/q;", "registerForObservable", "(Ljava/lang/String;)Lws3/q;", "Lkotlin/Pair;", "", "post", "(Lkotlin/Pair;)V", "Lvt3/e;", "mBusSubject", "Lvt3/e;", "getMBusSubject", "()Lvt3/e;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RxBus {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC78335e<Pair<Object, Object>> mBusSubject;

    public RxBus() {
        AbstractC78335e abstractC78335eM246071a = C78332b.m246056c().m246071a();
        Intrinsics.checkNotNullExpressionValue(abstractC78335eM246071a, "toSerialized(...)");
        this.mBusSubject = abstractC78335eM246071a;
    }

    @NotNull
    public final AbstractC78335e<Pair<Object, Object>> getMBusSubject() {
        return this.mBusSubject;
    }

    public final void post(@NotNull Pair<? extends Object, ? extends Object> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.mBusSubject.onNext(event);
    }

    public final /* synthetic */ <V> InterfaceC83962c register(final String event, InterfaceC88517g<V> onNext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        AbstractC78335e<Pair<Object, Object>> mBusSubject = getMBusSubject();
        Intrinsics.m123817l();
        AbstractC80849q<Pair<Object, Object>> abstractC80849qFilter = mBusSubject.filter(new InterfaceC88527q() { // from class: com.expedia.bookings.androidcommon.rxBus.RxBus.register.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Pair<? extends Object, ? extends Object> value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!Intrinsics.m123810e(value.m122970e(), event)) {
                    return false;
                }
                Object objM122971f = value.m122971f();
                Intrinsics.m123818m(3, "V");
                return objM122971f != null;
            }
        });
        Intrinsics.m123817l();
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849qFilter.map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.rxBus.RxBus.register.2
            /* JADX WARN: Type inference failed for: r1v2, types: [V, java.lang.Object] */
            @Override // zs3.InterfaceC88525o
            public final V apply(Pair<? extends Object, ? extends Object> obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                ?? M122971f = obj.m122971f();
                Intrinsics.m123818m(1, "V");
                return M122971f;
            }
        }).subscribe((InterfaceC88517g<? super R>) onNext);
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    public final /* synthetic */ <V> AbstractC80849q<V> registerForObservable(final String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC78335e<Pair<Object, Object>> mBusSubject = getMBusSubject();
        Intrinsics.m123817l();
        AbstractC80849q<Pair<Object, Object>> abstractC80849qFilter = mBusSubject.filter(new InterfaceC88527q() { // from class: com.expedia.bookings.androidcommon.rxBus.RxBus.registerForObservable.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Pair<? extends Object, ? extends Object> value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!Intrinsics.m123810e(value.m122970e(), event)) {
                    return false;
                }
                Object objM122971f = value.m122971f();
                Intrinsics.m123818m(3, "V");
                return objM122971f != null;
            }
        });
        Intrinsics.m123817l();
        AbstractC80849q<V> abstractC80849q = (AbstractC80849q<V>) abstractC80849qFilter.map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.rxBus.RxBus.registerForObservable.2
            /* JADX WARN: Type inference failed for: r1v2, types: [V, java.lang.Object] */
            @Override // zs3.InterfaceC88525o
            public final V apply(Pair<? extends Object, ? extends Object> obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                ?? M122971f = obj.m122971f();
                Intrinsics.m123818m(1, "V");
                return M122971f;
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849q, "map(...)");
        return abstractC80849q;
    }
}
