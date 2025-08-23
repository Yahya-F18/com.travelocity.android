package com.expedia.packages.psr.search.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PackagesSearchResultsFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public /* synthetic */ class PackagesSearchResultsFragment$addPSR$1$3$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    public PackagesSearchResultsFragment$addPSR$1$3$1(Object obj) {
        super(2, obj, PackagesSearchResultsFragment.class, "openWebView", "openWebView(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p04, String str) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((PackagesSearchResultsFragment) this.receiver).openWebView(p04, str);
    }
}
