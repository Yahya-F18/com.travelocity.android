package kotlin.reflect.jvm.internal.impl.name;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public final class FqNameUnsafe {

    /* renamed from: e */
    public static final Name f162859e = Name.m127887r("<root>");

    /* renamed from: f */
    public static final Pattern f162860f = Pattern.compile("\\.");

    /* renamed from: g */
    public static final Function1<String, Name> f162861g = new C41253a();

    /* renamed from: a */
    @NotNull
    public final String f162862a;

    /* renamed from: b */
    public transient FqName f162863b;

    /* renamed from: c */
    public transient FqNameUnsafe f162864c;

    /* renamed from: d */
    public transient Name f162865d;

    /* renamed from: kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe$a */
    public static class C41253a implements Function1<String, Name> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Name invoke(String str) {
            return Name.m127884l(str);
        }
    }

    public FqNameUnsafe(@NotNull String str, @NotNull FqName fqName) {
        if (str == null) {
            m127862a(0);
        }
        if (fqName == null) {
            m127862a(1);
        }
        this.f162862a = str;
        this.f162863b = fqName;
    }

    /* renamed from: a */
    public static /* synthetic */ void m127862a(int i14) {
        String str;
        int i15;
        switch (i14) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i14) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                i15 = 2;
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                i15 = 3;
                break;
        }
        Object[] objArr = new Object[i15];
        if (i14 != 1) {
            switch (i14) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 18:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = "name";
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "other";
                    break;
                case 17:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i14) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = LocalState.JSON_PROPERTY_PARENT;
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 18:
                objArr[1] = "toString";
                break;
        }
        switch (i14) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                break;
            case 9:
                objArr[2] = "child";
                break;
            case 15:
            case 16:
                objArr[2] = "startsWith";
                break;
            case 17:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i14) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                throw new IllegalStateException(str2);
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    /* renamed from: m */
    public static FqNameUnsafe m127863m(@NotNull Name name) {
        if (name == null) {
            m127862a(17);
        }
        return new FqNameUnsafe(name.m127888b(), FqName.f162856c.m127861j(), name);
    }

    @NotNull
    /* renamed from: b */
    public String m127864b() {
        String str = this.f162862a;
        if (str == null) {
            m127862a(4);
        }
        return str;
    }

    @NotNull
    /* renamed from: c */
    public FqNameUnsafe m127865c(@NotNull Name name) {
        String strM127888b;
        if (name == null) {
            m127862a(9);
        }
        if (m127867e()) {
            strM127888b = name.m127888b();
        } else {
            strM127888b = this.f162862a + TypeaheadConstants.DOT_VALUE + name.m127888b();
        }
        return new FqNameUnsafe(strM127888b, this, name);
    }

    /* renamed from: d */
    public final void m127866d() {
        int iLastIndexOf = this.f162862a.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            this.f162865d = Name.m127884l(this.f162862a.substring(iLastIndexOf + 1));
            this.f162864c = new FqNameUnsafe(this.f162862a.substring(0, iLastIndexOf));
        } else {
            this.f162865d = Name.m127884l(this.f162862a);
            this.f162864c = FqName.f162856c.m127861j();
        }
    }

    /* renamed from: e */
    public boolean m127867e() {
        return this.f162862a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FqNameUnsafe) && this.f162862a.equals(((FqNameUnsafe) obj).f162862a);
    }

    /* renamed from: f */
    public boolean m127868f() {
        return this.f162863b != null || m127864b().indexOf(60) < 0;
    }

    @NotNull
    /* renamed from: g */
    public FqNameUnsafe m127869g() {
        FqNameUnsafe fqNameUnsafe = this.f162864c;
        if (fqNameUnsafe != null) {
            if (fqNameUnsafe == null) {
                m127862a(7);
            }
            return fqNameUnsafe;
        }
        if (m127867e()) {
            throw new IllegalStateException("root");
        }
        m127866d();
        FqNameUnsafe fqNameUnsafe2 = this.f162864c;
        if (fqNameUnsafe2 == null) {
            m127862a(8);
        }
        return fqNameUnsafe2;
    }

    @NotNull
    /* renamed from: h */
    public List<Name> m127870h() {
        List<Name> listM123207G0 = m127867e() ? Collections.EMPTY_LIST : ArraysKt___ArraysKt.m123207G0(f162860f.split(this.f162862a), f162861g);
        if (listM123207G0 == null) {
            m127862a(14);
        }
        return listM123207G0;
    }

    public int hashCode() {
        return this.f162862a.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public Name m127871i() {
        Name name = this.f162865d;
        if (name != null) {
            if (name == null) {
                m127862a(10);
            }
            return name;
        }
        if (m127867e()) {
            throw new IllegalStateException("root");
        }
        m127866d();
        Name name2 = this.f162865d;
        if (name2 == null) {
            m127862a(11);
        }
        return name2;
    }

    @NotNull
    /* renamed from: j */
    public Name m127872j() {
        if (m127867e()) {
            Name name = f162859e;
            if (name == null) {
                m127862a(12);
            }
            return name;
        }
        Name nameM127871i = m127871i();
        if (nameM127871i == null) {
            m127862a(13);
        }
        return nameM127871i;
    }

    /* renamed from: k */
    public boolean m127873k(@NotNull Name name) {
        if (name == null) {
            m127862a(15);
        }
        if (m127867e()) {
            return false;
        }
        int iIndexOf = this.f162862a.indexOf(46);
        if (iIndexOf == -1) {
            iIndexOf = this.f162862a.length();
        }
        String strM127888b = name.m127888b();
        return iIndexOf == strM127888b.length() && this.f162862a.regionMatches(0, strM127888b, 0, iIndexOf);
    }

    @NotNull
    /* renamed from: l */
    public FqName m127874l() {
        FqName fqName = this.f162863b;
        if (fqName != null) {
            if (fqName == null) {
                m127862a(5);
            }
            return fqName;
        }
        FqName fqName2 = new FqName(this);
        this.f162863b = fqName2;
        return fqName2;
    }

    @NotNull
    public String toString() {
        String strM127888b = m127867e() ? f162859e.m127888b() : this.f162862a;
        if (strM127888b == null) {
            m127862a(18);
        }
        return strM127888b;
    }

    public FqNameUnsafe(@NotNull String str) {
        if (str == null) {
            m127862a(2);
        }
        this.f162862a = str;
    }

    public FqNameUnsafe(@NotNull String str, FqNameUnsafe fqNameUnsafe, Name name) {
        if (str == null) {
            m127862a(3);
        }
        this.f162862a = str;
        this.f162864c = fqNameUnsafe;
        this.f162865d = name;
    }
}
