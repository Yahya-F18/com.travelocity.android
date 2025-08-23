package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinType.kt */
/* loaded from: classes11.dex */
public abstract class UnwrappedType extends KotlinType {
    public /* synthetic */ UnwrappedType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: Q0 */
    public abstract UnwrappedType mo126065Q0(boolean z14);

    @NotNull
    /* renamed from: R0 */
    public abstract UnwrappedType mo126066R0(@NotNull KotlinTypeRefiner kotlinTypeRefiner);

    @NotNull
    /* renamed from: S0 */
    public abstract UnwrappedType mo126067S0(@NotNull TypeAttributes typeAttributes);

    private UnwrappedType() {
        super(null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: P0 */
    public final UnwrappedType mo129532P0() {
        return this;
    }
}
