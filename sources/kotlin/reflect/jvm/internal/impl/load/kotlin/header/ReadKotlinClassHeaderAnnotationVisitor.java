package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.BitEncoding;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class ReadKotlinClassHeaderAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor {

    /* renamed from: j */
    public static boolean f162073j;

    /* renamed from: k */
    public static final Map<ClassId, KotlinClassHeader.Kind> f162074k;

    /* renamed from: a */
    public int[] f162075a = null;

    /* renamed from: b */
    public String f162076b = null;

    /* renamed from: c */
    public int f162077c = 0;

    /* renamed from: d */
    public String f162078d = null;

    /* renamed from: e */
    public String[] f162079e = null;

    /* renamed from: f */
    public String[] f162080f = null;

    /* renamed from: g */
    public String[] f162081g = null;

    /* renamed from: h */
    public KotlinClassHeader.Kind f162082h = null;

    /* renamed from: i */
    public String[] f162083i = null;

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor$b */
    public static abstract class AbstractC41202b implements KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor {

        /* renamed from: a */
        public final List<String> f162084a = new ArrayList();

        /* renamed from: f */
        private static /* synthetic */ void m126478f(int i14) {
            Object[] objArr = new Object[3];
            if (i14 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i14 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i14 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i14 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i14 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        /* renamed from: a */
        public void mo126324a() {
            mo126479g((String[]) this.f162084a.toArray(new String[0]));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        /* renamed from: b */
        public void mo126325b(Object obj) {
            if (obj instanceof String) {
                this.f162084a.add((String) obj);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        /* renamed from: c */
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo126326c(@NotNull ClassId classId) {
            if (classId != null) {
                return null;
            }
            m126478f(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        /* renamed from: d */
        public void mo126327d(@NotNull ClassId classId, @NotNull Name name) {
            if (classId == null) {
                m126478f(0);
            }
            if (name == null) {
                m126478f(1);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        /* renamed from: e */
        public void mo126328e(@NotNull ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m126478f(2);
            }
        }

        /* renamed from: g */
        public abstract void mo126479g(@NotNull String[] strArr);
    }

    static {
        try {
            f162073j = InterfaceC20301b.a.f69438p.equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f162073j = false;
        }
        HashMap map = new HashMap();
        f162074k = map;
        map.put(ClassId.m127838k(new FqName("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.Kind.f162065h);
        map.put(ClassId.m127838k(new FqName("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.f162066i);
        map.put(ClassId.m127838k(new FqName("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.f162068k);
        map.put(ClassId.m127838k(new FqName("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.f162069l);
        map.put(ClassId.m127838k(new FqName("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.f162067j);
    }

    /* renamed from: d */
    public static /* synthetic */ void m126466d(int i14) {
        Object[] objArr = new Object[3];
        if (i14 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
    /* renamed from: c */
    public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo124476c(@NotNull ClassId classId, @NotNull SourceElement sourceElement) {
        KotlinClassHeader.Kind kind;
        if (classId == null) {
            m126466d(0);
        }
        if (sourceElement == null) {
            m126466d(1);
        }
        FqName fqNameM127839a = classId.m127839a();
        if (fqNameM127839a.equals(JvmAnnotationNames.f161570a)) {
            return new C41203c();
        }
        if (fqNameM127839a.equals(JvmAnnotationNames.f161589t)) {
            return new C41204d();
        }
        if (f162073j || this.f162082h != null || (kind = f162074k.get(classId)) == null) {
            return null;
        }
        this.f162082h = kind;
        return new C41205e();
    }

    /* renamed from: m */
    public KotlinClassHeader m126475m(JvmMetadataVersion jvmMetadataVersion) {
        if (this.f162082h == null || this.f162075a == null) {
            return null;
        }
        JvmMetadataVersion jvmMetadataVersion2 = new JvmMetadataVersion(this.f162075a, (this.f162077c & 8) != 0);
        if (!jvmMetadataVersion2.m127816h(jvmMetadataVersion)) {
            this.f162081g = this.f162079e;
            this.f162079e = null;
        } else if (m126477o() && this.f162079e == null) {
            return null;
        }
        String[] strArr = this.f162083i;
        return new KotlinClassHeader(this.f162082h, jvmMetadataVersion2, this.f162079e, this.f162081g, this.f162080f, this.f162076b, this.f162077c, this.f162078d, strArr != null ? BitEncoding.m127802e(strArr) : null);
    }

    /* renamed from: n */
    public KotlinClassHeader m126476n() {
        return m126475m(JvmMetadataVersion.f162829i);
    }

    /* renamed from: o */
    public final boolean m126477o() {
        KotlinClassHeader.Kind kind = this.f162082h;
        return kind == KotlinClassHeader.Kind.f162065h || kind == KotlinClassHeader.Kind.f162066i || kind == KotlinClassHeader.Kind.f162069l;
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor$c */
    public class C41203c implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {

        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor$c$a */
        public class a extends AbstractC41202b {
            public a() {
            }

            /* renamed from: f */
            public static /* synthetic */ void m126483f(int i14) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.AbstractC41202b
            /* renamed from: g */
            public void mo126479g(@NotNull String[] strArr) {
                if (strArr == null) {
                    m126483f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f162079e = strArr;
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor$c$b */
        public class b extends AbstractC41202b {
            public b() {
            }

            /* renamed from: f */
            private static /* synthetic */ void m126484f(int i14) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.AbstractC41202b
            /* renamed from: g */
            public void mo126479g(@NotNull String[] strArr) {
                if (strArr == null) {
                    m126484f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f162080f = strArr;
            }
        }

        public C41203c() {
        }

        /* renamed from: g */
        public static /* synthetic */ void m126480g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 == 1) {
                objArr[0] = "enumClassId";
            } else if (i14 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i14 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i14 == 1 || i14 == 2) {
                objArr[2] = "visitEnum";
            } else if (i14 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: b */
        public void mo126315b(Name name, @NotNull ClassId classId, @NotNull Name name2) {
            if (classId == null) {
                m126480g(1);
            }
            if (name2 == null) {
                m126480g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: c */
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo126316c(Name name, @NotNull ClassId classId) {
            if (classId != null) {
                return null;
            }
            m126480g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: d */
        public void mo126317d(Name name, @NotNull ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m126480g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: e */
        public void mo126318e(Name name, Object obj) {
            if (name == null) {
                return;
            }
            String strM127888b = name.m127888b();
            if ("k".equals(strM127888b)) {
                if (obj instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f162082h = KotlinClassHeader.Kind.m126464i(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strM127888b)) {
                if (obj instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f162075a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strM127888b)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.f162076b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strM127888b)) {
                if (obj instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f162077c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strM127888b) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f162078d = str2;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: f */
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor mo126319f(Name name) {
            String strM127888b = name != null ? name.m127888b() : null;
            if (CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2.equals(strM127888b)) {
                return m126481h();
            }
            if (CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2.equals(strM127888b)) {
                return m126482i();
            }
            return null;
        }

        @NotNull
        /* renamed from: h */
        public final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor m126481h() {
            return new a();
        }

        @NotNull
        /* renamed from: i */
        public final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor m126482i() {
            return new b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: a */
        public void mo126322a() {
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor$d */
    public class C41204d implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {

        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor$d$a */
        public class a extends AbstractC41202b {
            public a() {
            }

            /* renamed from: f */
            private static /* synthetic */ void m126487f(int i14) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.AbstractC41202b
            /* renamed from: g */
            public void mo126479g(@NotNull String[] strArr) {
                if (strArr == null) {
                    m126487f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f162083i = strArr;
            }
        }

        public C41204d() {
        }

        /* renamed from: g */
        private static /* synthetic */ void m126485g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 == 1) {
                objArr[0] = "enumClassId";
            } else if (i14 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i14 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i14 == 1 || i14 == 2) {
                objArr[2] = "visitEnum";
            } else if (i14 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: b */
        public void mo126315b(Name name, @NotNull ClassId classId, @NotNull Name name2) {
            if (classId == null) {
                m126485g(1);
            }
            if (name2 == null) {
                m126485g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: c */
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo126316c(Name name, @NotNull ClassId classId) {
            if (classId != null) {
                return null;
            }
            m126485g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: d */
        public void mo126317d(Name name, @NotNull ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m126485g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: f */
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor mo126319f(Name name) {
            if ("b".equals(name != null ? name.m127888b() : null)) {
                return m126486h();
            }
            return null;
        }

        @NotNull
        /* renamed from: h */
        public final KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor m126486h() {
            return new a();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: a */
        public void mo126322a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: e */
        public void mo126318e(Name name, Object obj) {
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor$e */
    public class C41205e implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {

        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor$e$a */
        public class a extends AbstractC41202b {
            public a() {
            }

            /* renamed from: f */
            private static /* synthetic */ void m126491f(int i14) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.AbstractC41202b
            /* renamed from: g */
            public void mo126479g(@NotNull String[] strArr) {
                if (strArr == null) {
                    m126491f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f162079e = strArr;
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor$e$b */
        public class b extends AbstractC41202b {
            public b() {
            }

            /* renamed from: f */
            private static /* synthetic */ void m126492f(int i14) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.AbstractC41202b
            /* renamed from: g */
            public void mo126479g(@NotNull String[] strArr) {
                if (strArr == null) {
                    m126492f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f162080f = strArr;
            }
        }

        public C41205e() {
        }

        /* renamed from: g */
        private static /* synthetic */ void m126488g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 == 1) {
                objArr[0] = "enumClassId";
            } else if (i14 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i14 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i14 == 1 || i14 == 2) {
                objArr[2] = "visitEnum";
            } else if (i14 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @NotNull
        /* renamed from: h */
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor m126489h() {
            return new a();
        }

        @NotNull
        /* renamed from: i */
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor m126490i() {
            return new b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: b */
        public void mo126315b(Name name, @NotNull ClassId classId, @NotNull Name name2) {
            if (classId == null) {
                m126488g(1);
            }
            if (name2 == null) {
                m126488g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: c */
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo126316c(Name name, @NotNull ClassId classId) {
            if (classId != null) {
                return null;
            }
            m126488g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: d */
        public void mo126317d(Name name, @NotNull ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m126488g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: e */
        public void mo126318e(Name name, Object obj) {
            if (name == null) {
                return;
            }
            String strM127888b = name.m127888b();
            if ("version".equals(strM127888b)) {
                if (obj instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f162075a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strM127888b)) {
                ReadKotlinClassHeaderAnnotationVisitor.this.f162076b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: f */
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor mo126319f(Name name) {
            String strM127888b = name != null ? name.m127888b() : null;
            if ("data".equals(strM127888b) || "filePartClassNames".equals(strM127888b)) {
                return m126489h();
            }
            if ("strings".equals(strM127888b)) {
                return m126490i();
            }
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* renamed from: a */
        public void mo126322a() {
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
    /* renamed from: a */
    public void mo124475a() {
    }
}
