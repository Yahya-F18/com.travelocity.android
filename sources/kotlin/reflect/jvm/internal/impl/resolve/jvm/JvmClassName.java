package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import io.ably.lib.util.AgentHeaderCreator;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class JvmClassName {

    /* renamed from: a */
    public final String f163359a;

    /* renamed from: b */
    public FqName f163360b;

    public JvmClassName(@NotNull String str) {
        if (str == null) {
            m128918a(7);
        }
        this.f163359a = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m128918a(int r9) {
        /*
            r0 = 5
            r1 = 3
            if (r9 == r1) goto Lc
            if (r9 == r0) goto Lc
            switch(r9) {
                case 8: goto Lc;
                case 9: goto Lc;
                case 10: goto Lc;
                default: goto L9;
            }
        L9:
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Le:
            r3 = 2
            if (r9 == r1) goto L18
            if (r9 == r0) goto L18
            switch(r9) {
                case 8: goto L18;
                case 9: goto L18;
                case 10: goto L18;
                default: goto L16;
            }
        L16:
            r4 = r1
            goto L19
        L18:
            r4 = r3
        L19:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName"
            r6 = 0
            switch(r9) {
                case 1: goto L2e;
                case 2: goto L2e;
                case 3: goto L2b;
                case 4: goto L26;
                case 5: goto L2b;
                case 6: goto L26;
                case 7: goto L21;
                case 8: goto L2b;
                case 9: goto L2b;
                case 10: goto L2b;
                default: goto L21;
            }
        L21:
            java.lang.String r7 = "internalName"
            r4[r6] = r7
            goto L32
        L26:
            java.lang.String r7 = "fqName"
            r4[r6] = r7
            goto L32
        L2b:
            r4[r6] = r5
            goto L32
        L2e:
            java.lang.String r7 = "classId"
            r4[r6] = r7
        L32:
            java.lang.String r6 = "internalNameByClassId"
            java.lang.String r7 = "byFqNameWithoutInnerClasses"
            r8 = 1
            if (r9 == r1) goto L53
            if (r9 == r0) goto L50
            switch(r9) {
                case 8: goto L4b;
                case 9: goto L46;
                case 10: goto L41;
                default: goto L3e;
            }
        L3e:
            r4[r8] = r5
            goto L55
        L41:
            java.lang.String r5 = "getInternalName"
            r4[r8] = r5
            goto L55
        L46:
            java.lang.String r5 = "getPackageFqName"
            r4[r8] = r5
            goto L55
        L4b:
            java.lang.String r5 = "getFqNameForClassNameWithoutDollars"
            r4[r8] = r5
            goto L55
        L50:
            r4[r8] = r7
            goto L55
        L53:
            r4[r8] = r6
        L55:
            switch(r9) {
                case 1: goto L68;
                case 2: goto L65;
                case 3: goto L6c;
                case 4: goto L62;
                case 5: goto L6c;
                case 6: goto L62;
                case 7: goto L5d;
                case 8: goto L6c;
                case 9: goto L6c;
                case 10: goto L6c;
                default: goto L58;
            }
        L58:
            java.lang.String r5 = "byInternalName"
            r4[r3] = r5
            goto L6c
        L5d:
            java.lang.String r5 = "<init>"
            r4[r3] = r5
            goto L6c
        L62:
            r4[r3] = r7
            goto L6c
        L65:
            r4[r3] = r6
            goto L6c
        L68:
            java.lang.String r5 = "byClassId"
            r4[r3] = r5
        L6c:
            java.lang.String r2 = java.lang.String.format(r2, r4)
            if (r9 == r1) goto L7d
            if (r9 == r0) goto L7d
            switch(r9) {
                case 8: goto L7d;
                case 9: goto L7d;
                case 10: goto L7d;
                default: goto L77;
            }
        L77:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            goto L82
        L7d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
        L82:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName.m128918a(int):void");
    }

    @NotNull
    /* renamed from: b */
    public static JvmClassName m128919b(@NotNull ClassId classId) {
        if (classId == null) {
            m128918a(1);
        }
        return new JvmClassName(m128922h(classId));
    }

    @NotNull
    /* renamed from: c */
    public static JvmClassName m128920c(@NotNull FqName fqName) {
        if (fqName == null) {
            m128918a(4);
        }
        JvmClassName jvmClassName = new JvmClassName(fqName.m127853b().replace('.', '/'));
        jvmClassName.f163360b = fqName;
        return jvmClassName;
    }

    @NotNull
    /* renamed from: d */
    public static JvmClassName m128921d(@NotNull String str) {
        if (str == null) {
            m128918a(0);
        }
        return new JvmClassName(str);
    }

    @NotNull
    /* renamed from: h */
    public static String m128922h(@NotNull ClassId classId) {
        if (classId == null) {
            m128918a(2);
        }
        FqName fqNameM127843f = classId.m127843f();
        String strReplace = classId.m127844g().m127853b().replace('.', '$');
        if (!fqNameM127843f.m127855d()) {
            strReplace = fqNameM127843f.m127853b().replace('.', '/') + AgentHeaderCreator.AGENT_DIVIDER + strReplace;
        }
        if (strReplace == null) {
            m128918a(3);
        }
        return strReplace;
    }

    @NotNull
    /* renamed from: e */
    public FqName m128923e() {
        return new FqName(this.f163359a.replace('/', '.'));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f163359a.equals(((JvmClassName) obj).f163359a);
    }

    @NotNull
    /* renamed from: f */
    public String m128924f() {
        String str = this.f163359a;
        if (str == null) {
            m128918a(10);
        }
        return str;
    }

    @NotNull
    /* renamed from: g */
    public FqName m128925g() {
        int iLastIndexOf = this.f163359a.lastIndexOf(AgentHeaderCreator.AGENT_DIVIDER);
        if (iLastIndexOf != -1) {
            return new FqName(this.f163359a.substring(0, iLastIndexOf).replace('/', '.'));
        }
        FqName fqName = FqName.f162856c;
        if (fqName == null) {
            m128918a(9);
        }
        return fqName;
    }

    public int hashCode() {
        return this.f163359a.hashCode();
    }

    public String toString() {
        return this.f163359a;
    }
}
