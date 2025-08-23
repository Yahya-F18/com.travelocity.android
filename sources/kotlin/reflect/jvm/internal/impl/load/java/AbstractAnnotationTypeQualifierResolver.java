package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import wu3.C80950a;

/* compiled from: AbstractAnnotationTypeQualifierResolver.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class AbstractAnnotationTypeQualifierResolver<TAnnotation> {

    /* renamed from: c */
    @NotNull
    public static final C41176a f161496c = new C41176a(null);

    /* renamed from: d */
    @NotNull
    public static final Map<String, AnnotationQualifierApplicabilityType> f161497d;

    /* renamed from: a */
    @NotNull
    public final JavaTypeEnhancementState f161498a;

    /* renamed from: b */
    @NotNull
    public final ConcurrentHashMap<Object, TAnnotation> f161499b;

    /* compiled from: AbstractAnnotationTypeQualifierResolver.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver$a */
    public static final class C41176a {
        public /* synthetic */ C41176a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C41176a() {
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType : AnnotationQualifierApplicabilityType.values()) {
            String strM125496b = annotationQualifierApplicabilityType.m125496b();
            if (linkedHashMap.get(strM125496b) == null) {
                linkedHashMap.put(strM125496b, annotationQualifierApplicabilityType);
            }
        }
        f161497d = linkedHashMap;
    }

    public AbstractAnnotationTypeQualifierResolver(@NotNull JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f161498a = javaTypeEnhancementState;
        this.f161499b = new ConcurrentHashMap<>();
    }

    /* renamed from: f */
    public static final boolean m125473f(Object extractNullability) {
        Intrinsics.checkNotNullParameter(extractNullability, "$this$extractNullability");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final Set<AnnotationQualifierApplicabilityType> m125474b(Set<? extends AnnotationQualifierApplicabilityType> set) {
        return set.contains(AnnotationQualifierApplicabilityType.f161503h) ? C41082y.m123637m(C41082y.m123636l(ArraysKt___ArraysKt.m123274o1(AnnotationQualifierApplicabilityType.values()), AnnotationQualifierApplicabilityType.f161504i), set) : set;
    }

    @NotNull
    /* renamed from: c */
    public abstract Iterable<String> mo125475c(@NotNull TAnnotation tannotation, boolean z14);

    /* renamed from: d */
    public final JavaTypeQualifiersByElementType m125476d(JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, @NotNull Iterable<? extends TAnnotation> annotations) {
        EnumMap<AnnotationQualifierApplicabilityType, JavaDefaultQualifiers> enumMapM125586b;
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (!this.f161498a.m125580b()) {
            ArrayList<JavaDefaultQualifiers> arrayList = new ArrayList();
            Iterator<? extends TAnnotation> it = annotations.iterator();
            while (it.hasNext()) {
                JavaDefaultQualifiers javaDefaultQualifiersM125477e = m125477e(it.next());
                if (javaDefaultQualifiersM125477e != null) {
                    arrayList.add(javaDefaultQualifiersM125477e);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(AnnotationQualifierApplicabilityType.class);
                for (JavaDefaultQualifiers javaDefaultQualifiers : arrayList) {
                    for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType : javaDefaultQualifiers.m125548e()) {
                        if (enumMap.containsKey(annotationQualifierApplicabilityType) && mo125486o()) {
                            JavaDefaultQualifiers javaDefaultQualifiers2 = (JavaDefaultQualifiers) enumMap.get(annotationQualifierApplicabilityType);
                            if (javaDefaultQualifiers2 != null) {
                                NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM125547d = javaDefaultQualifiers2.m125547d();
                                NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM125547d2 = javaDefaultQualifiers.m125547d();
                                if (!Intrinsics.m123810e(nullabilityQualifierWithMigrationStatusM125547d2, nullabilityQualifierWithMigrationStatusM125547d) && (!nullabilityQualifierWithMigrationStatusM125547d2.m126132d() || nullabilityQualifierWithMigrationStatusM125547d.m126132d())) {
                                    javaDefaultQualifiers2 = (nullabilityQualifierWithMigrationStatusM125547d2.m126132d() || !nullabilityQualifierWithMigrationStatusM125547d.m126132d()) ? null : javaDefaultQualifiers;
                                }
                                enumMap.put((EnumMap) annotationQualifierApplicabilityType, (AnnotationQualifierApplicabilityType) javaDefaultQualifiers2);
                            }
                        } else {
                            enumMap.put((EnumMap) annotationQualifierApplicabilityType, (AnnotationQualifierApplicabilityType) javaDefaultQualifiers);
                        }
                    }
                }
                EnumMap enumMap2 = (javaTypeQualifiersByElementType == null || (enumMapM125586b = javaTypeQualifiersByElementType.m125586b()) == null) ? new EnumMap(AnnotationQualifierApplicabilityType.class) : new EnumMap((EnumMap) enumMapM125586b);
                boolean z14 = false;
                for (Map.Entry entry : enumMap.entrySet()) {
                    AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 = (AnnotationQualifierApplicabilityType) entry.getKey();
                    JavaDefaultQualifiers javaDefaultQualifiers3 = (JavaDefaultQualifiers) entry.getValue();
                    if (javaDefaultQualifiers3 != null) {
                        enumMap2.put((EnumMap) annotationQualifierApplicabilityType2, (AnnotationQualifierApplicabilityType) javaDefaultQualifiers3);
                        z14 = true;
                    }
                }
                if (z14) {
                    return new JavaTypeQualifiersByElementType(enumMap2);
                }
            }
        }
        return javaTypeQualifiersByElementType;
    }

    /* renamed from: e */
    public final JavaDefaultQualifiers m125477e(TAnnotation tannotation) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM125480i;
        JavaDefaultQualifiers javaDefaultQualifiersM125492u = m125492u(tannotation);
        if (javaDefaultQualifiersM125492u != null) {
            return javaDefaultQualifiersM125492u;
        }
        Pair<TAnnotation, Set<AnnotationQualifierApplicabilityType>> pairM125494w = m125494w(tannotation);
        if (pairM125494w == null) {
            return null;
        }
        TAnnotation tannotationM122967a = pairM125494w.m122967a();
        Set<AnnotationQualifierApplicabilityType> setM122968b = pairM125494w.m122968b();
        ReportLevel reportLevelM125491t = m125491t(tannotation);
        if (reportLevelM125491t == null) {
            reportLevelM125491t = m125490s(tannotationM122967a);
        }
        if (reportLevelM125491t.m125627i() || (nullabilityQualifierWithMigrationStatusM125480i = m125480i(tannotationM122967a, C80950a.f334411d)) == null) {
            return null;
        }
        return new JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus.m126129b(nullabilityQualifierWithMigrationStatusM125480i, null, reportLevelM125491t.m125628l(), 1, null), setM122968b, false, 4, null);
    }

    /* renamed from: g */
    public final MutabilityQualifier m125478g(@NotNull Iterable<? extends TAnnotation> annotations) {
        MutabilityQualifier mutabilityQualifier;
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        MutabilityQualifier mutabilityQualifier2 = null;
        while (it.hasNext()) {
            FqName fqNameMo125482k = mo125482k(it.next());
            if (CollectionsKt.m123339k0(JvmAnnotationNamesKt.m125613o(), fqNameMo125482k)) {
                mutabilityQualifier = MutabilityQualifier.f161896d;
            } else if (CollectionsKt.m123339k0(JvmAnnotationNamesKt.m125610l(), fqNameMo125482k)) {
                mutabilityQualifier = MutabilityQualifier.f161897e;
            } else {
                continue;
            }
            if (mutabilityQualifier2 != null && mutabilityQualifier2 != mutabilityQualifier) {
                return null;
            }
            mutabilityQualifier2 = mutabilityQualifier;
        }
        return mutabilityQualifier2;
    }

    /* renamed from: h */
    public final NullabilityQualifierWithMigrationStatus m125479h(@NotNull Iterable<? extends TAnnotation> annotations, @NotNull Function1<? super TAnnotation, Boolean> forceWarning) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(forceWarning, "forceWarning");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = null;
        while (it.hasNext()) {
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM125480i = m125480i(it.next(), forceWarning);
            if (nullabilityQualifierWithMigrationStatus != null) {
                if (nullabilityQualifierWithMigrationStatusM125480i != null && !Intrinsics.m123810e(nullabilityQualifierWithMigrationStatusM125480i, nullabilityQualifierWithMigrationStatus) && (!nullabilityQualifierWithMigrationStatusM125480i.m126132d() || nullabilityQualifierWithMigrationStatus.m126132d())) {
                    if (nullabilityQualifierWithMigrationStatusM125480i.m126132d() || !nullabilityQualifierWithMigrationStatus.m126132d()) {
                        return null;
                    }
                }
            }
            nullabilityQualifierWithMigrationStatus = nullabilityQualifierWithMigrationStatusM125480i;
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    /* renamed from: i */
    public final NullabilityQualifierWithMigrationStatus m125480i(TAnnotation tannotation, Function1<? super TAnnotation, Boolean> function1) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM125488q;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM125488q2 = m125488q(tannotation, function1.invoke(tannotation).booleanValue());
        if (nullabilityQualifierWithMigrationStatusM125488q2 != null) {
            return nullabilityQualifierWithMigrationStatusM125488q2;
        }
        TAnnotation tannotationM125493v = m125493v(tannotation);
        if (tannotationM125493v == null) {
            return null;
        }
        ReportLevel reportLevelM125490s = m125490s(tannotation);
        if (reportLevelM125490s.m125627i() || (nullabilityQualifierWithMigrationStatusM125488q = m125488q(tannotationM125493v, function1.invoke(tannotationM125493v).booleanValue())) == null) {
            return null;
        }
        return NullabilityQualifierWithMigrationStatus.m126129b(nullabilityQualifierWithMigrationStatusM125488q, null, reportLevelM125490s.m125628l(), 1, null);
    }

    /* renamed from: j */
    public final TAnnotation m125481j(TAnnotation tannotation, FqName fqName) {
        for (TAnnotation tannotation2 : mo125484m(tannotation)) {
            if (Intrinsics.m123810e(mo125482k(tannotation2), fqName)) {
                return tannotation2;
            }
        }
        return null;
    }

    /* renamed from: k */
    public abstract FqName mo125482k(@NotNull TAnnotation tannotation);

    @NotNull
    /* renamed from: l */
    public abstract Object mo125483l(@NotNull TAnnotation tannotation);

    @NotNull
    /* renamed from: m */
    public abstract Iterable<TAnnotation> mo125484m(@NotNull TAnnotation tannotation);

    /* renamed from: n */
    public final boolean m125485n(TAnnotation tannotation, FqName fqName) {
        Iterable<TAnnotation> iterableMo125484m = mo125484m(tannotation);
        if ((iterableMo125484m instanceof Collection) && ((Collection) iterableMo125484m).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableMo125484m.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(mo125482k(it.next()), fqName)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public abstract boolean mo125486o();

    /* renamed from: p */
    public final boolean m125487p(@NotNull TAnnotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        TAnnotation tannotationM125481j = m125481j(annotation, StandardNames.FqNames.f160749H);
        if (tannotationM125481j == null) {
            return false;
        }
        Iterable<String> iterableMo125475c = mo125475c(tannotationM125481j, false);
        if ((iterableMo125475c instanceof Collection) && ((Collection) iterableMo125475c).isEmpty()) {
            return false;
        }
        Iterator<String> it = iterableMo125475c.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(it.next(), "TYPE")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r5.equals("ALWAYS") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r5.equals("NEVER") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
    
        if (r5.equals("MAYBE") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        r5 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.f161902e;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus m125488q(TAnnotation r6, boolean r7) {
        /*
            r5 = this;
            kotlin.reflect.jvm.internal.impl.name.FqName r0 = r5.mo125482k(r6)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState r2 = r5.f161498a
            kotlin.jvm.functions.Function1 r2 = r2.m125581c()
            java.lang.Object r2 = r2.invoke(r0)
            kotlin.reflect.jvm.internal.impl.load.java.ReportLevel r2 = (kotlin.reflect.jvm.internal.impl.load.java.ReportLevel) r2
            boolean r3 = r2.m125627i()
            if (r3 == 0) goto L1b
            return r1
        L1b:
            java.util.Set r3 = kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNamesKt.m125611m()
            boolean r3 = r3.contains(r0)
            r4 = 0
            if (r3 == 0) goto L29
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r5 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.f161903f
            goto L8d
        L29:
            java.util.Set r3 = kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNamesKt.m125612n()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L36
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r5 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.f161902e
            goto L8d
        L36:
            java.util.Set r3 = kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNamesKt.m125600b()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L43
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r5 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.f161901d
            goto L8d
        L43:
            kotlin.reflect.jvm.internal.impl.name.FqName r3 = kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNamesKt.m125601c()
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r3)
            if (r0 == 0) goto L9c
            java.lang.Iterable r5 = r5.mo125475c(r6, r4)
            java.lang.Object r5 = kotlin.collections.CollectionsKt.m123363w0(r5)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L8b
            int r6 = r5.hashCode()
            switch(r6) {
                case 73135176: goto L7f;
                case 74175084: goto L76;
                case 433141802: goto L6a;
                case 1933739535: goto L61;
                default: goto L60;
            }
        L60:
            goto L87
        L61:
            java.lang.String r6 = "ALWAYS"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L87
            goto L8b
        L6a:
            java.lang.String r6 = "UNKNOWN"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L73
            goto L87
        L73:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r5 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.f161901d
            goto L8d
        L76:
            java.lang.String r6 = "NEVER"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L88
            goto L87
        L7f:
            java.lang.String r6 = "MAYBE"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L88
        L87:
            return r1
        L88:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r5 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.f161902e
            goto L8d
        L8b:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier r5 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.f161903f
        L8d:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus r6 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus
            boolean r0 = r2.m125628l()
            if (r0 != 0) goto L97
            if (r7 == 0) goto L98
        L97:
            r4 = 1
        L98:
            r6.<init>(r5, r4)
            return r6
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver.m125488q(java.lang.Object, boolean):kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus");
    }

    /* renamed from: r */
    public final ReportLevel m125489r(TAnnotation tannotation) {
        FqName fqNameMo125482k = mo125482k(tannotation);
        return (fqNameMo125482k == null || !JavaDefaultQualifiersKt.m125550b().containsKey(fqNameMo125482k)) ? m125490s(tannotation) : this.f161498a.m125581c().invoke(fqNameMo125482k);
    }

    /* renamed from: s */
    public final ReportLevel m125490s(TAnnotation tannotation) {
        ReportLevel reportLevelM125491t = m125491t(tannotation);
        return reportLevelM125491t != null ? reportLevelM125491t : this.f161498a.m125582d().m125589c();
    }

    /* renamed from: t */
    public final ReportLevel m125491t(TAnnotation tannotation) {
        Iterable<String> iterableMo125475c;
        String str;
        ReportLevel reportLevel = this.f161498a.m125582d().m125591e().get(mo125482k(tannotation));
        if (reportLevel != null) {
            return reportLevel;
        }
        TAnnotation tannotationM125481j = m125481j(tannotation, JvmAnnotationNamesKt.m125614p());
        if (tannotationM125481j == null || (iterableMo125475c = mo125475c(tannotationM125481j, false)) == null || (str = (String) CollectionsKt.m123363w0(iterableMo125475c)) == null) {
            return null;
        }
        ReportLevel reportLevelM125590d = this.f161498a.m125582d().m125590d();
        if (reportLevelM125590d != null) {
            return reportLevelM125590d;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -2137067054) {
            if (iHashCode != -1838656823) {
                if (iHashCode == 2656902 && str.equals("WARN")) {
                    return ReportLevel.f161626g;
                }
            } else if (str.equals("STRICT")) {
                return ReportLevel.f161627h;
            }
        } else if (str.equals("IGNORE")) {
            return ReportLevel.f161625f;
        }
        return null;
    }

    /* renamed from: u */
    public final JavaDefaultQualifiers m125492u(TAnnotation tannotation) {
        JavaDefaultQualifiers javaDefaultQualifiers;
        if (this.f161498a.m125580b() || (javaDefaultQualifiers = JavaDefaultQualifiersKt.m125549a().get(mo125482k(tannotation))) == null) {
            return null;
        }
        ReportLevel reportLevelM125489r = m125489r(tannotation);
        if (reportLevelM125489r == ReportLevel.f161625f) {
            reportLevelM125489r = null;
        }
        if (reportLevelM125489r == null) {
            return null;
        }
        return JavaDefaultQualifiers.m125544b(javaDefaultQualifiers, NullabilityQualifierWithMigrationStatus.m126129b(javaDefaultQualifiers.m125547d(), null, reportLevelM125489r.m125628l(), 1, null), null, false, 6, null);
    }

    /* renamed from: v */
    public final TAnnotation m125493v(@NotNull TAnnotation annotation) {
        TAnnotation tannotationM125493v;
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        if (this.f161498a.m125582d().m125592f()) {
            return null;
        }
        if (CollectionsKt.m123339k0(JvmAnnotationNamesKt.m125599a(), mo125482k(annotation)) || m125485n(annotation, JvmAnnotationNamesKt.m125604f())) {
            return annotation;
        }
        if (!m125485n(annotation, JvmAnnotationNamesKt.m125606h())) {
            return null;
        }
        ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.f161499b;
        Object objMo125483l = mo125483l(annotation);
        TAnnotation tannotation = concurrentHashMap.get(objMo125483l);
        if (tannotation != null) {
            return tannotation;
        }
        Iterator<TAnnotation> it = mo125484m(annotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                tannotationM125493v = null;
                break;
            }
            tannotationM125493v = m125493v(it.next());
            if (tannotationM125493v != null) {
                break;
            }
        }
        if (tannotationM125493v == null) {
            return null;
        }
        TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(objMo125483l, tannotationM125493v);
        return tannotationPutIfAbsent == null ? tannotationM125493v : tannotationPutIfAbsent;
    }

    /* renamed from: w */
    public final Pair<TAnnotation, Set<AnnotationQualifierApplicabilityType>> m125494w(TAnnotation tannotation) {
        TAnnotation tannotationM125481j;
        TAnnotation next;
        if (this.f161498a.m125582d().m125592f() || (tannotationM125481j = m125481j(tannotation, JvmAnnotationNamesKt.m125605g())) == null) {
            return null;
        }
        Iterator<TAnnotation> it = mo125484m(tannotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (m125493v(next) != null) {
                break;
            }
        }
        if (next == null) {
            return null;
        }
        Iterable<String> iterableMo125475c = mo125475c(tannotationM125481j, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it4 = iterableMo125475c.iterator();
        while (it4.hasNext()) {
            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = f161497d.get(it4.next());
            if (annotationQualifierApplicabilityType != null) {
                linkedHashSet.add(annotationQualifierApplicabilityType);
            }
        }
        return new Pair<>(next, m125474b(linkedHashSet));
    }
}
