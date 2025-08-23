package ru3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* renamed from: ru3.f */
/* loaded from: classes11.dex */
public class C66059f implements Function1 {

    /* renamed from: d */
    public final FqName f265288d;

    public C66059f(FqName fqName) {
        this.f265288d = fqName;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(PackageFragmentProviderImpl.m124938g(this.f265288d, (FqName) obj));
    }
}
