package com.expedia.bookings.androidcommon.search;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zs3.InterfaceC88517g;

/* compiled from: BaseTwoLocationSearchPresenter.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.bookings.androidcommon.search.BaseTwoLocationSearchPresenter$sam$io_reactivex_rxjava3_functions_Consumer$0 */
/* loaded from: classes3.dex */
public final class C10487x8c050c3a implements InterfaceC88517g {
    private final /* synthetic */ Function1 function;

    public C10487x8c050c3a(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    @Override // zs3.InterfaceC88517g
    public final /* synthetic */ void accept(Object obj) {
        this.function.invoke(obj);
    }
}
