package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public abstract class AbstractReceiverValue implements ReceiverValue {

    /* renamed from: a */
    public final KotlinType f163442a;

    /* renamed from: b */
    public final ReceiverValue f163443b;

    public AbstractReceiverValue(@NotNull KotlinType kotlinType, ReceiverValue receiverValue) {
        if (kotlinType == null) {
            m129003c(0);
        }
        this.f163442a = kotlinType;
        this.f163443b = receiverValue == null ? this : receiverValue;
    }

    /* renamed from: c */
    private static /* synthetic */ void m129003c(int i14) {
        String str = (i14 == 1 || i14 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 1 || i14 == 2) ? 2 : 3];
        if (i14 == 1 || i14 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i14 == 1) {
            objArr[1] = "getType";
        } else if (i14 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i14 != 1 && i14 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i14 != 1 && i14 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
    @NotNull
    public KotlinType getType() {
        KotlinType kotlinType = this.f163442a;
        if (kotlinType == null) {
            m129003c(1);
        }
        return kotlinType;
    }
}
