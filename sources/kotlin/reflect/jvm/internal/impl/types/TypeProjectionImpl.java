package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class TypeProjectionImpl extends TypeProjectionBase {

    /* renamed from: a */
    public final Variance f163838a;

    /* renamed from: b */
    public final KotlinType f163839b;

    public TypeProjectionImpl(@NotNull Variance variance, @NotNull KotlinType kotlinType) {
        if (variance == null) {
            m129665d(0);
        }
        if (kotlinType == null) {
            m129665d(1);
        }
        this.f163838a = variance;
        this.f163839b = kotlinType;
    }

    /* renamed from: d */
    public static /* synthetic */ void m129665d(int i14) {
        String str = (i14 == 4 || i14 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 4 || i14 == 5) ? 2 : 3];
        switch (i14) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i14 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i14 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i14 == 3) {
            objArr[2] = "replaceType";
        } else if (i14 != 4 && i14 != 5) {
            if (i14 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i14 != 4 && i14 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeProjection
    @NotNull
    /* renamed from: a */
    public TypeProjection mo129574a(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m129665d(6);
        }
        return new TypeProjectionImpl(this.f163838a, kotlinTypeRefiner.mo129471a(this.f163839b));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeProjection
    /* renamed from: b */
    public boolean mo129575b() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeProjection
    @NotNull
    /* renamed from: c */
    public Variance mo129576c() {
        Variance variance = this.f163838a;
        if (variance == null) {
            m129665d(4);
        }
        return variance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeProjection
    @NotNull
    public KotlinType getType() {
        KotlinType kotlinType = this.f163839b;
        if (kotlinType == null) {
            m129665d(5);
        }
        return kotlinType;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeProjectionImpl(@NotNull KotlinType kotlinType) {
        this(Variance.f163859h, kotlinType);
        if (kotlinType == null) {
            m129665d(2);
        }
    }
}
