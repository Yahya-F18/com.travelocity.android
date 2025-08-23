package kotlin.reflect.jvm.internal.impl.name;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public final class Name implements Comparable<Name> {

    /* renamed from: d */
    @NotNull
    public final String f162867d;

    /* renamed from: e */
    public final boolean f162868e;

    public Name(@NotNull String str, boolean z14) {
        if (str == null) {
            m127883a(0);
        }
        this.f162867d = str;
        this.f162868e = z14;
    }

    /* renamed from: a */
    public static /* synthetic */ void m127883a(int i14) {
        String str = (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) ? 2 : 3];
        if (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i14 == 1) {
            objArr[1] = "asString";
        } else if (i14 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i14 == 3 || i14 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i14) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = ConditionArgument.JSON_PROPERTY_IDENTIFIER;
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "identifierIfValid";
                break;
            case 8:
                objArr[2] = "special";
                break;
            case 9:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i14 != 1 && i14 != 2 && i14 != 3 && i14 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    /* renamed from: l */
    public static Name m127884l(@NotNull String str) {
        if (str == null) {
            m127883a(9);
        }
        return str.startsWith("<") ? m127887r(str) : m127885m(str);
    }

    @NotNull
    /* renamed from: m */
    public static Name m127885m(@NotNull String str) {
        if (str == null) {
            m127883a(5);
        }
        return new Name(str, false);
    }

    /* renamed from: q */
    public static boolean m127886q(@NotNull String str) {
        if (str == null) {
            m127883a(6);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: r */
    public static Name m127887r(@NotNull String str) {
        if (str == null) {
            m127883a(8);
        }
        if (str.startsWith("<")) {
            return new Name(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    @NotNull
    /* renamed from: b */
    public String m127888b() {
        String str = this.f162867d;
        if (str == null) {
            m127883a(1);
        }
        return str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Name)) {
            return false;
        }
        Name name = (Name) obj;
        return this.f162868e == name.f162868e && this.f162867d.equals(name.f162867d);
    }

    public int hashCode() {
        return (this.f162867d.hashCode() * 31) + (this.f162868e ? 1 : 0);
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(Name name) {
        return this.f162867d.compareTo(name.f162867d);
    }

    @NotNull
    /* renamed from: k */
    public String m127890k() {
        if (this.f162868e) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strM127888b = m127888b();
        if (strM127888b == null) {
            m127883a(2);
        }
        return strM127888b;
    }

    /* renamed from: p */
    public boolean m127891p() {
        return this.f162868e;
    }

    public String toString() {
        return this.f162867d;
    }
}
