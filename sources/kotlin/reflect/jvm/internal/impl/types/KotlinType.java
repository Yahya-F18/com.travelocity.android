package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.StrictEqualityTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinType.kt */
/* loaded from: classes11.dex */
public abstract class KotlinType implements Annotated, KotlinTypeMarker {

    /* renamed from: d */
    public int f163777d;

    public /* synthetic */ KotlinType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: J0 */
    public final int m129531J0() {
        return KotlinTypeKt.m129553a(this) ? super.hashCode() : (((mo128792M0().hashCode() * 31) + mo128790K0().hashCode()) * 31) + (mo126119N0() ? 1 : 0);
    }

    @NotNull
    /* renamed from: K0 */
    public abstract List<TypeProjection> mo128790K0();

    @NotNull
    /* renamed from: L0 */
    public abstract TypeAttributes mo128791L0();

    @NotNull
    /* renamed from: M0 */
    public abstract TypeConstructor mo128792M0();

    /* renamed from: N0 */
    public abstract boolean mo126119N0();

    @NotNull
    /* renamed from: O0 */
    public abstract KotlinType mo126064O0(@NotNull KotlinTypeRefiner kotlinTypeRefiner);

    @NotNull
    /* renamed from: P0 */
    public abstract UnwrappedType mo129532P0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KotlinType)) {
            return false;
        }
        KotlinType kotlinType = (KotlinType) obj;
        return mo126119N0() == kotlinType.mo126119N0() && StrictEqualityTypeChecker.f163899a.m129853a(mo129532P0(), kotlinType.mo129532P0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        return AnnotationsTypeAttributeKt.m129478a(mo128791L0());
    }

    public final int hashCode() {
        int i14 = this.f163777d;
        if (i14 != 0) {
            return i14;
        }
        int iM129531J0 = m129531J0();
        this.f163777d = iM129531J0;
        return iM129531J0;
    }

    @NotNull
    /* renamed from: s */
    public abstract MemberScope mo126073s();

    private KotlinType() {
    }
}
