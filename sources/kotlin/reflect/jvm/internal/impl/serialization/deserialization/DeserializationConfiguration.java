package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeserializationConfiguration.kt */
/* loaded from: classes11.dex */
public interface DeserializationConfiguration {

    /* compiled from: DeserializationConfiguration.kt */
    public static final class Default implements DeserializationConfiguration {

        /* renamed from: a */
        @NotNull
        public static final Default f163519a = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* renamed from: a */
        public BinaryVersion mo129082a() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* renamed from: b */
        public boolean mo129083b() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* renamed from: c */
        public boolean mo129084c() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* renamed from: d */
        public boolean mo129085d() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* renamed from: e */
        public boolean mo129086e() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* renamed from: f */
        public boolean mo129087f() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration
        /* renamed from: g */
        public boolean mo129088g() {
            return false;
        }
    }

    /* renamed from: a */
    BinaryVersion mo129082a();

    /* renamed from: b */
    boolean mo129083b();

    /* renamed from: c */
    boolean mo129084c();

    /* renamed from: d */
    boolean mo129085d();

    /* renamed from: e */
    boolean mo129086e();

    /* renamed from: f */
    boolean mo129087f();

    /* renamed from: g */
    boolean mo129088g();
}
