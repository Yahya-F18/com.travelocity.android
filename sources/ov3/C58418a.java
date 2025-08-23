package ov3;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* renamed from: ov3.a */
/* loaded from: classes11.dex */
public class C58418a implements Function1 {

    /* renamed from: d */
    public final Collection f232412d;

    /* renamed from: e */
    public final TypeCheckerState f232413e;

    /* renamed from: f */
    public final TypeSystemContext f232414f;

    /* renamed from: g */
    public final SimpleTypeMarker f232415g;

    public C58418a(Collection collection, TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        this.f232412d = collection;
        this.f232413e = typeCheckerState;
        this.f232414f = typeSystemContext;
        this.f232415g = simpleTypeMarker;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeChecker.m129425x(this.f232412d, this.f232413e, this.f232414f, this.f232415g, (TypeCheckerState.ForkPointContext) obj);
    }
}
