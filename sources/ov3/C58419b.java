package ov3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* renamed from: ov3.b */
/* loaded from: classes11.dex */
public class C58419b implements Function0 {

    /* renamed from: d */
    public final TypeCheckerState f232416d;

    /* renamed from: e */
    public final TypeSystemContext f232417e;

    /* renamed from: f */
    public final SimpleTypeMarker f232418f;

    /* renamed from: g */
    public final SimpleTypeMarker f232419g;

    public C58419b(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        this.f232416d = typeCheckerState;
        this.f232417e = typeSystemContext;
        this.f232418f = simpleTypeMarker;
        this.f232419g = simpleTypeMarker2;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return Boolean.valueOf(AbstractTypeChecker.m129426y(this.f232416d, this.f232417e, this.f232418f, this.f232419g));
    }
}
