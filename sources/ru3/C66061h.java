package ru3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* renamed from: ru3.h */
/* loaded from: classes11.dex */
public class C66061h implements Function0 {

    /* renamed from: d */
    public final ScopesHolderForClass f265290d;

    /* renamed from: e */
    public final KotlinTypeRefiner f265291e;

    public C66061h(ScopesHolderForClass scopesHolderForClass, KotlinTypeRefiner kotlinTypeRefiner) {
        this.f265290d = scopesHolderForClass;
        this.f265291e = kotlinTypeRefiner;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return ScopesHolderForClass.m124960d(this.f265290d, this.f265291e);
    }
}
