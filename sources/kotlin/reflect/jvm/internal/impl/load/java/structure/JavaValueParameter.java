package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: javaElements.kt */
/* loaded from: classes11.dex */
public interface JavaValueParameter extends JavaAnnotationOwner {
    Name getName();

    @NotNull
    JavaType getType();

    /* renamed from: i */
    boolean mo125456i();
}
