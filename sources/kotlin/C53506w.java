package kotlin;

import androidx.compose.runtime.C3049b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompositionLocal.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\t\u001a\u00028\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Ln0/w;", "T", "Ln0/u1;", "Lkotlin/Function1;", "Ln0/p;", "Lkotlin/ExtensionFunctionType;", "defaultComputation", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "value", "Ln0/v1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;)Ln0/v1;", "Ln0/x;", "b", "Ln0/x;", "g", "()Ln0/x;", "defaultValueHolder", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.w */
/* loaded from: classes.dex */
public final class C53506w<T> extends AbstractC53500u1<T> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ComputedValueHolder<T> defaultValueHolder;

    /* compiled from: CompositionLocal.kt */
    @Metadata(m122959d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n0.w$a */
    public static final class a extends Lambda implements Function0<T> {

        /* renamed from: d */
        public static final a f214291d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            C3049b.m12492t("Unexpected call to default provider");
            throw new KotlinNothingValueException();
        }
    }

    public C53506w(@NotNull Function1<? super InterfaceC53478p, ? extends T> function1) {
        super(a.f214291d);
        this.defaultValueHolder = new ComputedValueHolder<>(function1);
    }

    @Override // kotlin.AbstractC53500u1
    @NotNull
    /* renamed from: c */
    public C53504v1<T> mo167396c(T value) {
        return new C53504v1<>(this, value, value == null, null, null, null, true);
    }

    @Override // kotlin.AbstractC53474o
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public ComputedValueHolder<T> mo167576a() {
        return this.defaultValueHolder;
    }
}
