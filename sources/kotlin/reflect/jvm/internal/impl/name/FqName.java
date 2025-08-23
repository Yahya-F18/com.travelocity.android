package kotlin.reflect.jvm.internal.impl.name;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public final class FqName {

    /* renamed from: c */
    public static final FqName f162856c = new FqName("");

    /* renamed from: a */
    @NotNull
    public final FqNameUnsafe f162857a;

    /* renamed from: b */
    public transient FqName f162858b;

    public FqName(@NotNull String str) {
        if (str == null) {
            m127851a(1);
        }
        this.f162857a = new FqNameUnsafe(str, this);
    }

    /* renamed from: a */
    public static /* synthetic */ void m127851a(int i14) {
        String str;
        int i15;
        switch (i14) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i14) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i15 = 2;
                break;
            case 8:
            default:
                i15 = 3;
                break;
        }
        Object[] objArr = new Object[i15];
        switch (i14) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "other";
                break;
            case 14:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i14) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = LocalState.JSON_PROPERTY_PARENT;
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i14) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
            case 13:
                objArr[2] = "startsWith";
                break;
            case 14:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i14) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    /* renamed from: k */
    public static FqName m127852k(@NotNull Name name) {
        if (name == null) {
            m127851a(14);
        }
        return new FqName(FqNameUnsafe.m127863m(name));
    }

    @NotNull
    /* renamed from: b */
    public String m127853b() {
        String strM127864b = this.f162857a.m127864b();
        if (strM127864b == null) {
            m127851a(4);
        }
        return strM127864b;
    }

    @NotNull
    /* renamed from: c */
    public FqName m127854c(@NotNull Name name) {
        if (name == null) {
            m127851a(8);
        }
        return new FqName(this.f162857a.m127865c(name), this);
    }

    /* renamed from: d */
    public boolean m127855d() {
        return this.f162857a.m127867e();
    }

    @NotNull
    /* renamed from: e */
    public FqName m127856e() {
        FqName fqName = this.f162858b;
        if (fqName != null) {
            if (fqName == null) {
                m127851a(6);
            }
            return fqName;
        }
        if (m127855d()) {
            throw new IllegalStateException("root");
        }
        FqName fqName2 = new FqName(this.f162857a.m127869g());
        this.f162858b = fqName2;
        return fqName2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FqName) && this.f162857a.equals(((FqName) obj).f162857a);
    }

    @NotNull
    /* renamed from: f */
    public List<Name> m127857f() {
        List<Name> listM127870h = this.f162857a.m127870h();
        if (listM127870h == null) {
            m127851a(11);
        }
        return listM127870h;
    }

    @NotNull
    /* renamed from: g */
    public Name m127858g() {
        Name nameM127871i = this.f162857a.m127871i();
        if (nameM127871i == null) {
            m127851a(9);
        }
        return nameM127871i;
    }

    @NotNull
    /* renamed from: h */
    public Name m127859h() {
        Name nameM127872j = this.f162857a.m127872j();
        if (nameM127872j == null) {
            m127851a(10);
        }
        return nameM127872j;
    }

    public int hashCode() {
        return this.f162857a.hashCode();
    }

    /* renamed from: i */
    public boolean m127860i(@NotNull Name name) {
        if (name == null) {
            m127851a(12);
        }
        return this.f162857a.m127873k(name);
    }

    @NotNull
    /* renamed from: j */
    public FqNameUnsafe m127861j() {
        FqNameUnsafe fqNameUnsafe = this.f162857a;
        if (fqNameUnsafe == null) {
            m127851a(5);
        }
        return fqNameUnsafe;
    }

    public String toString() {
        return this.f162857a.toString();
    }

    public FqName(@NotNull FqNameUnsafe fqNameUnsafe) {
        if (fqNameUnsafe == null) {
            m127851a(2);
        }
        this.f162857a = fqNameUnsafe;
    }

    public FqName(@NotNull FqNameUnsafe fqNameUnsafe, FqName fqName) {
        if (fqNameUnsafe == null) {
            m127851a(3);
        }
        this.f162857a = fqNameUnsafe;
        this.f162858b = fqName;
    }
}
