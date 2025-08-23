package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes11.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i14, KDeclarationContainer kDeclarationContainer, String str, String str2) {
        super(i14, CallableReference.NO_RECEIVER, ((ClassBasedDeclarationContainer) kDeclarationContainer).mo123786b(), str, str2, !(kDeclarationContainer instanceof KClass) ? 1 : 0);
    }

    @SinceKotlin
    public FunctionReferenceImpl(int i14, Class cls, String str, String str2, int i15) {
        super(i14, CallableReference.NO_RECEIVER, cls, str, str2, i15);
    }

    @SinceKotlin
    public FunctionReferenceImpl(int i14, Object obj, Class cls, String str, String str2, int i15) {
        super(i14, obj, cls, str, str2, i15);
    }
}
