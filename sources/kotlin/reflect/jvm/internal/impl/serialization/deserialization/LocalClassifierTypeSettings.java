package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocalClassifierTypeSettings.kt */
/* loaded from: classes11.dex */
public interface LocalClassifierTypeSettings {

    /* compiled from: LocalClassifierTypeSettings.kt */
    public static final class Default implements LocalClassifierTypeSettings {

        /* renamed from: a */
        @NotNull
        public static final Default f163547a = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings
        /* renamed from: a */
        public SimpleType mo129110a() {
            return null;
        }
    }

    /* renamed from: a */
    SimpleType mo129110a();
}
