package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

/* compiled from: javaElements.kt */
/* loaded from: classes11.dex */
public interface JavaAnnotation extends JavaElement {
    /* renamed from: G */
    JavaClass mo125374G();

    /* renamed from: a */
    ClassId mo125377a();

    /* renamed from: b */
    boolean mo125378b();

    @NotNull
    Collection<JavaAnnotationArgument> getArguments();

    /* renamed from: x */
    boolean mo125379x();
}
