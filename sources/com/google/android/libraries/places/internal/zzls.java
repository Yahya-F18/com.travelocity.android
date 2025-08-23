package com.google.android.libraries.places.internal;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import mm3.C52609q;
import p692w4.AbstractC78835a;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzls implements C4095g1.c {
    private final zzll zza;
    private final zzly zzb;
    private final zzlz zzc;

    public zzls(zzll zzllVar, zzly zzlyVar, zzlz zzlzVar) {
        this.zza = zzllVar;
        this.zzb = zzlyVar;
        this.zzc = zzlzVar;
    }

    @Override // androidx.view.C4095g1.c
    public final AbstractC4086d1 create(Class cls) {
        C52609q.m165284e(cls == zzlt.class, "This factory can only be used to instantiate its enclosing class.");
        return new zzlt(this.zza, this.zzb, this.zzc, null);
    }

    @Override // androidx.view.C4095g1.c
    public final AbstractC4086d1 create(Class cls, AbstractC78835a abstractC78835a) {
        return create(cls);
    }

    @Override // androidx.view.C4095g1.c
    public final AbstractC4086d1 create(KClass kClass, AbstractC78835a abstractC78835a) {
        return create(JvmClassMappingKt.m123762b(kClass));
    }
}
