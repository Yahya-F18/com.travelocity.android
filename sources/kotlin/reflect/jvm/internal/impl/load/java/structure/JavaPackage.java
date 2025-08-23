package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: javaElements.kt */
/* loaded from: classes11.dex */
public interface JavaPackage extends JavaAnnotationOwner {
    @NotNull
    /* renamed from: J */
    Collection<JavaClass> mo125448J(@NotNull Function1<? super Name, Boolean> function1);

    @NotNull
    /* renamed from: e */
    FqName mo125449e();

    @NotNull
    /* renamed from: o */
    Collection<JavaPackage> mo125450o();
}
