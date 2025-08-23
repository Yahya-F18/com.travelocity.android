package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: javaElements.kt */
/* loaded from: classes11.dex */
public interface JavaMethod extends JavaMember, JavaTypeParameterListOwner {
    /* renamed from: N */
    boolean mo125443N();

    @NotNull
    JavaType getReturnType();

    @NotNull
    /* renamed from: j */
    List<JavaValueParameter> mo125446j();

    /* renamed from: n */
    JavaAnnotationArgument mo125447n();
}
