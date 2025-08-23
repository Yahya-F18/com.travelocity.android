package ru3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* renamed from: ru3.c */
/* loaded from: classes11.dex */
public class C66056c implements Function1 {

    /* renamed from: d */
    public final NotFoundClasses f265285d;

    public C66056c(NotFoundClasses notFoundClasses) {
        this.f265285d = notFoundClasses;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return NotFoundClasses.m124925e(this.f265285d, (FqName) obj);
    }
}
