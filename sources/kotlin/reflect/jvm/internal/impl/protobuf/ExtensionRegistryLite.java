package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import okhttp3.internal.http2.Settings;

/* loaded from: classes11.dex */
public class ExtensionRegistryLite {

    /* renamed from: b */
    public static final ExtensionRegistryLite f163011b = new ExtensionRegistryLite(true);

    /* renamed from: a */
    public final Map<C41255a, GeneratedMessageLite.GeneratedExtension<?, ?>> f163012a;

    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite$a */
    public static final class C41255a {

        /* renamed from: a */
        public final Object f163013a;

        /* renamed from: b */
        public final int f163014b;

        public C41255a(Object obj, int i14) {
            this.f163013a = obj;
            this.f163014b = i14;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C41255a)) {
                return false;
            }
            C41255a c41255a = (C41255a) obj;
            return this.f163013a == c41255a.f163013a && this.f163014b == c41255a.f163014b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f163013a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f163014b;
        }
    }

    public ExtensionRegistryLite() {
        this.f163012a = new HashMap();
    }

    /* renamed from: c */
    public static ExtensionRegistryLite m128102c() {
        return f163011b;
    }

    /* renamed from: d */
    public static ExtensionRegistryLite m128103d() {
        return new ExtensionRegistryLite();
    }

    /* renamed from: a */
    public final void m128104a(GeneratedMessageLite.GeneratedExtension<?, ?> generatedExtension) {
        this.f163012a.put(new C41255a(generatedExtension.m128162b(), generatedExtension.m128164d()), generatedExtension);
    }

    /* renamed from: b */
    public <ContainingType extends MessageLite> GeneratedMessageLite.GeneratedExtension<ContainingType, ?> m128105b(ContainingType containingtype, int i14) {
        return (GeneratedMessageLite.GeneratedExtension) this.f163012a.get(new C41255a(containingtype, i14));
    }

    public ExtensionRegistryLite(boolean z14) {
        this.f163012a = Collections.EMPTY_MAP;
    }
}
