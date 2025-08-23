package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import kotlin.InterfaceC53434f1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: com.quantummetric.instrument.internal.ae */
/* loaded from: classes11.dex */
final class C19909ae implements InterfaceC53434f1, InterfaceC19912ah {

    /* renamed from: a */
    private InterfaceC53434f1 f66567a;

    /* renamed from: b */
    private InterfaceC19990db<Object> f66568b;

    public C19909ae(InterfaceC53434f1 interfaceC53434f1) {
        this.f66567a = interfaceC53434f1;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19912ah
    /* renamed from: a */
    public final void mo56192a(InterfaceC19990db<Object> interfaceC19990db) {
        this.f66568b = interfaceC19990db;
    }

    @Override // kotlin.InterfaceC53449i1
    public final /* bridge */ /* synthetic */ Integer component1() {
        return this.f66567a.component1();
    }

    @Override // kotlin.InterfaceC53449i1
    @NonNull
    public final Function1<Integer, Unit> component2() {
        return this.f66567a.component2();
    }

    @Override // kotlin.InterfaceC53434f1, kotlin.InterfaceC53467m0
    public final int getIntValue() {
        return this.f66567a.getIntValue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.InterfaceC53434f1, kotlin.InterfaceC53426d3
    @NonNull
    public final Integer getValue() {
        return this.f66567a.getValue();
    }

    @Override // kotlin.InterfaceC53434f1
    public final void setIntValue(int i14) {
        this.f66567a.setIntValue(i14);
        m56201a(Integer.valueOf(i14), this.f66568b);
    }

    @Override // kotlin.InterfaceC53434f1
    public final void setValue(int i14) {
        this.f66567a.setValue(i14);
        m56201a(Integer.valueOf(i14), this.f66568b);
    }

    @Override // kotlin.InterfaceC53434f1, kotlin.InterfaceC53449i1
    public final /* synthetic */ void setValue(Object obj) {
        Integer num = (Integer) obj;
        this.f66567a.setValue(num);
        m56201a(num, this.f66568b);
    }
}
