package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectJavaRecordComponent.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ReflectJavaRecordComponent extends ReflectJavaMember implements JavaRecordComponent {

    /* renamed from: a */
    @NotNull
    public final Object f161452a;

    public ReflectJavaRecordComponent(@NotNull Object recordComponent) {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        this.f161452a = recordComponent;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMember
    @NotNull
    /* renamed from: P */
    public Member mo125431P() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method methodM125344c = Java16RecordComponentsLoader.f161407a.m125344c(this.f161452a);
        if (methodM125344c != null) {
            return methodM125344c;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent
    @NotNull
    public JavaType getType() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?> clsM125345d = Java16RecordComponentsLoader.f161407a.m125345d(this.f161452a);
        if (clsM125345d != null) {
            return new ReflectJavaClassifierType(clsM125345d);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent
    /* renamed from: i */
    public boolean mo125452i() {
        return false;
    }
}
