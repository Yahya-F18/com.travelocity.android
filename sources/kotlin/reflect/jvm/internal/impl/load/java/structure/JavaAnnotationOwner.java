package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: javaElements.kt */
/* loaded from: classes11.dex */
public interface JavaAnnotationOwner extends JavaElement {
    /* renamed from: c */
    JavaAnnotation mo125382c(@NotNull FqName fqName);

    @NotNull
    Collection<JavaAnnotation> getAnnotations();

    /* renamed from: v */
    boolean mo125389v();
}
