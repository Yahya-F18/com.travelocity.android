package rw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import org.jetbrains.annotations.NotNull;

/* compiled from: Caching.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lrw3/y0;", "Lkotlin/reflect/KType;", "origin", "<init>", "(Lkotlin/reflect/KType;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "d", "Lkotlin/reflect/KType;", "", "Lkotlin/reflect/KTypeProjection;", "getArguments", "()Ljava/util/List;", Condition.JSON_PROPERTY_ARGUMENTS, "Lkotlin/reflect/KClassifier;", "g", "()Lkotlin/reflect/KClassifier;", "classifier", "n", "()Z", "isMarkedNullable", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.y0 */
/* loaded from: classes11.dex */
public final class C66304y0 implements KType {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final KType origin;

    public C66304y0(@NotNull KType origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }

    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }
        KType kType = this.origin;
        C66304y0 c66304y0 = other instanceof C66304y0 ? (C66304y0) other : null;
        if (!Intrinsics.m123810e(kType, c66304y0 != null ? c66304y0.origin : null)) {
            return false;
        }
        KClassifier kClassifierMo123898g = mo123898g();
        if (kClassifierMo123898g instanceof KClass) {
            KType kType2 = other instanceof KType ? (KType) other : null;
            KClassifier kClassifierMo123898g2 = kType2 != null ? kType2.mo123898g() : null;
            if (kClassifierMo123898g2 != null && (kClassifierMo123898g2 instanceof KClass)) {
                return Intrinsics.m123810e(JvmClassMappingKt.m123762b((KClass) kClassifierMo123898g), JvmClassMappingKt.m123762b((KClass) kClassifierMo123898g2));
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KType
    /* renamed from: g */
    public KClassifier mo123898g() {
        return this.origin.mo123898g();
    }

    @Override // kotlin.reflect.KType
    @NotNull
    public List<KTypeProjection> getArguments() {
        return this.origin.getArguments();
    }

    public int hashCode() {
        return this.origin.hashCode();
    }

    @Override // kotlin.reflect.KType
    /* renamed from: n */
    public boolean mo123902n() {
        return this.origin.mo123902n();
    }

    @NotNull
    public String toString() {
        return "KTypeWrapper: " + this.origin;
    }
}
