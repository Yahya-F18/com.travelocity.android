package kotlin.reflect.jvm.internal.impl.types;

/* loaded from: classes11.dex */
public abstract class TypeProjectionBase implements TypeProjection {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeProjection)) {
            return false;
        }
        TypeProjection typeProjection = (TypeProjection) obj;
        return mo129575b() == typeProjection.mo129575b() && mo129576c() == typeProjection.mo129576c() && getType().equals(typeProjection.getType());
    }

    public int hashCode() {
        int iHashCode = mo129576c().hashCode();
        if (TypeUtils.m129721w(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (mo129575b() ? 17 : getType().hashCode());
    }

    public String toString() {
        if (mo129575b()) {
            return "*";
        }
        if (mo129576c() == Variance.f163859h) {
            return getType().toString();
        }
        return mo129576c() + " " + getType();
    }
}
