package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: javaElements.kt */
/* loaded from: classes11.dex */
public interface JavaClass extends JavaClassifier, JavaModifierListOwner, JavaTypeParameterListOwner {
    @NotNull
    /* renamed from: C */
    Collection<JavaRecordComponent> mo125396C();

    /* renamed from: D */
    boolean mo125397D();

    /* renamed from: E */
    boolean mo125398E();

    /* renamed from: H */
    boolean mo125399H();

    /* renamed from: I */
    boolean mo125400I();

    /* renamed from: L */
    boolean mo125401L();

    @NotNull
    /* renamed from: d */
    Collection<JavaField> mo125409d();

    /* renamed from: e */
    FqName mo125410e();

    @NotNull
    /* renamed from: f */
    Collection<JavaClassifierType> mo125411f();

    /* renamed from: k */
    JavaClass mo125413k();

    /* renamed from: m */
    boolean mo125414m();

    @NotNull
    /* renamed from: p */
    Collection<JavaConstructor> mo125415p();

    @NotNull
    /* renamed from: s */
    Collection<Name> mo125416s();

    @NotNull
    /* renamed from: t */
    Collection<JavaMethod> mo125417t();

    @NotNull
    /* renamed from: u */
    Sequence<JavaClassifierType> mo125418u();

    /* renamed from: z */
    LightClassOriginKind mo125419z();
}
