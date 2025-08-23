package zj0;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import org.jetbrains.annotations.NotNull;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;

/* compiled from: NullableTypeAdapterFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\"\n\b\u0000\u0010\u0005*\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lzj0/a;", "Lcom/google/gson/w;", "<init>", "()V", "", "T", "Lcom/google/gson/e;", "gson", "Ltp3/a;", "type", "Lcom/google/gson/v;", "create", "(Lcom/google/gson/e;Ltp3/a;)Lcom/google/gson/v;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zj0.a */
/* loaded from: classes17.dex */
public final class C87882a implements InterfaceC19445w {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: NullableTypeAdapterFactory.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"zj0/a$a", "Lcom/google/gson/v;", "Lup3/c;", "out", "value", "", "write", "(Lup3/c;Ljava/lang/Object;)V", "Lup3/a;", "input", "read", "(Lup3/a;)Ljava/lang/Object;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zj0.a$a */
    public static final class a<T> extends AbstractC19444v<T> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC19444v<T> f363781a;

        /* renamed from: b */
        public final /* synthetic */ C73923a<T> f363782b;

        public a(AbstractC19444v<T> abstractC19444v, C73923a<T> c73923a) {
            this.f363781a = abstractC19444v;
            this.f363782b = c73923a;
        }

        @Override // com.google.gson.AbstractC19444v
        public T read(C76131a input) throws IOException {
            Intrinsics.checkNotNullParameter(input, "input");
            T t14 = this.f363781a.read(input);
            if (t14 != null) {
                KClass kClassM123837a = Reflection.m123837a(this.f363782b.getRawType());
                Intrinsics.checkNotNullExpressionValue(kClassM123837a, "createKotlinClass(...)");
                for (KProperty1 kProperty1 : KClasses.m124016a(kClassM123837a)) {
                    if (!kProperty1.getReturnType().mo123902n() && kProperty1.get(t14) == null) {
                        throw new JsonParseException("Value of non-nullable member [" + kProperty1.getName() + "] cannot be null");
                    }
                }
            }
            return t14;
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c out, T value) throws IOException {
            Intrinsics.checkNotNullParameter(out, "out");
            this.f363781a.write(out, value);
        }
    }

    @Override // com.google.gson.InterfaceC19445w
    public <T> AbstractC19444v<T> create(@NotNull C19427e gson, @NotNull C73923a<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        AbstractC19444v<T> abstractC19444vM53913s = gson.m53913s(this, type);
        Annotation[] declaredAnnotations = type.getRawType().getDeclaredAnnotations();
        Intrinsics.checkNotNullExpressionValue(declaredAnnotations, "getDeclaredAnnotations(...)");
        for (Annotation annotation : declaredAnnotations) {
            if (Intrinsics.m123810e(JvmClassMappingKt.m123761a(annotation).mo123792w(), "kotlin.Metadata")) {
                return new a(abstractC19444vM53913s, type);
            }
        }
        return null;
    }
}
