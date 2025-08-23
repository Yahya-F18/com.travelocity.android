package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompositionLocal.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tH ¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\u0082\u0001\u0001\u0011¨\u0006\u0012"}, m122960d2 = {"Ln0/o;", "T", "", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Ln0/v1;", "value", "Ln0/j3;", "previous", "b", "(Ln0/v1;Ln0/j3;)Ln0/j3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/j3;", "()Ln0/j3;", "defaultValueHolder", "Ln0/u1;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.o */
/* loaded from: classes.dex */
public abstract class AbstractC53474o<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53456j3<T> defaultValueHolder;

    public /* synthetic */ AbstractC53474o(Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0);
    }

    @NotNull
    /* renamed from: a */
    public InterfaceC53456j3<T> mo167576a() {
        return this.defaultValueHolder;
    }

    @NotNull
    /* renamed from: b */
    public abstract InterfaceC53456j3<T> mo167577b(@NotNull C53504v1<T> value, InterfaceC53456j3<T> previous);

    public AbstractC53474o(Function0<? extends T> function0) {
        this.defaultValueHolder = new C53495t0(function0);
    }
}
