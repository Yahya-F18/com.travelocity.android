package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;

/* compiled from: Caching.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR/\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lrw3/t;", "T", "Lrw3/t2;", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "Lnw3/d;", "compute", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KClass;)Lnw3/d;", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "Lrw3/v;", "Lrw3/m;", "Lrw3/v;", "classValue", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.t */
/* loaded from: classes11.dex */
public final class C66283t<T> implements InterfaceC66286t2<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<KClass<?>, InterfaceC56343d<T>> compute;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C66291v<C66248m<T>> classValue;

    /* compiled from: Caching.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rw3.t$a */
    public static final class a implements Function0<T> {

        /* renamed from: e */
        public final /* synthetic */ KClass f265832e;

        public a(KClass kClass) {
            this.f265832e = kClass;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            return (T) new C66248m(C66283t.this.m207858b().invoke(this.f265832e));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C66283t(@NotNull Function1<? super KClass<?>, ? extends InterfaceC56343d<T>> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.compute = compute;
        this.classValue = new C66291v<>();
    }

    @Override // rw3.InterfaceC66286t2
    /* renamed from: a */
    public InterfaceC56343d<T> mo207857a(@NotNull KClass<Object> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.classValue.get(JvmClassMappingKt.m123762b(key));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        C66250m1 c66250m1 = (C66250m1) obj;
        T t14 = c66250m1.reference.get();
        if (t14 == null) {
            t14 = (T) c66250m1.m207779a(new a(key));
        }
        return t14.serializer;
    }

    @NotNull
    /* renamed from: b */
    public final Function1<KClass<?>, InterfaceC56343d<T>> m207858b() {
        return this.compute;
    }
}
