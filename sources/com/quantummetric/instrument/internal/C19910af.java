package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import androidx.compose.runtime.MutableState;
import kotlin.InterfaceC53489r2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p760y0.AbstractC84451i0;

/* renamed from: com.quantummetric.instrument.internal.af */
/* loaded from: classes11.dex */
public final class C19910af<T> extends MutableState<T> implements InterfaceC19912ah {

    /* renamed from: a */
    private MutableState<T> f66569a;

    /* renamed from: b */
    private InterfaceC19990db<Object> f66570b;

    public C19910af(MutableState<T> mutableState) {
        super(mutableState.getValue(), mutableState.getPolicy());
        this.f66569a = mutableState;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19912ah
    /* renamed from: a */
    public final void mo56192a(InterfaceC19990db<Object> interfaceC19990db) {
        this.f66570b = interfaceC19990db;
    }

    @Override // androidx.compose.runtime.MutableState, kotlin.InterfaceC53449i1
    public final T component1() {
        return this.f66569a.component1();
    }

    @Override // androidx.compose.runtime.MutableState, kotlin.InterfaceC53449i1
    @NonNull
    public final Function1<T, Unit> component2() {
        return this.f66569a.component2();
    }

    @Override // androidx.compose.runtime.MutableState, p760y0.InterfaceC84447g0
    @NonNull
    public final AbstractC84451i0 getFirstStateRecord() {
        return this.f66569a.getFirstStateRecord();
    }

    @Override // androidx.compose.runtime.MutableState, p760y0.InterfaceC84466u
    @NonNull
    public final InterfaceC53489r2<T> getPolicy() {
        return this.f66569a.getPolicy();
    }

    @Override // androidx.compose.runtime.MutableState, kotlin.InterfaceC53449i1, kotlin.InterfaceC53426d3
    public final T getValue() {
        return this.f66569a.getValue();
    }

    @Override // androidx.compose.runtime.MutableState, p760y0.InterfaceC84447g0
    public final AbstractC84451i0 mergeRecords(@NonNull AbstractC84451i0 abstractC84451i0, @NonNull AbstractC84451i0 abstractC84451i02, @NonNull AbstractC84451i0 abstractC84451i03) {
        return this.f66569a.mergeRecords(abstractC84451i0, abstractC84451i02, abstractC84451i03);
    }

    @Override // androidx.compose.runtime.MutableState, p760y0.InterfaceC84447g0
    public final void prependStateRecord(@NonNull AbstractC84451i0 abstractC84451i0) {
        this.f66569a.prependStateRecord(abstractC84451i0);
    }

    @Override // androidx.compose.runtime.MutableState, kotlin.InterfaceC53449i1
    public final void setValue(T t14) {
        this.f66569a.setValue(t14);
        m56201a(t14, this.f66570b);
    }
}
