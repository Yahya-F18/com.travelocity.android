package kotlin;

import androidx.compose.runtime.C3049b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Composer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bl\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\u0012\u0019\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f¢\u0006\u0002\b\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R-\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f¢\u0006\u0002\b\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\"\u001a\u0004\b\u001a\u0010#R\u001a\u0010\u0010\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b$\u0010%R\u0016\u0010(\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u0015\u0010%R\u0017\u0010\u0005\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b,\u0010-\u001a\u0004\b&\u0010+R\u001a\u0010/\u001a\u00028\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b.\u0010-\u001a\u0004\b\u001e\u0010+R\u0014\u00101\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b0\u0010%¨\u00062"}, m122960d2 = {"Ln0/v1;", "T", "", "Ln0/o;", "compositionLocal", "value", "", "explicitNull", "Ln0/r2;", "mutationPolicy", "Ln0/i1;", "state", "Lkotlin/Function1;", "Ln0/p;", "Lkotlin/ExtensionFunctionType;", "compute", "isDynamic", "<init>", "(Ln0/o;Ljava/lang/Object;ZLn0/r2;Ln0/i1;Lkotlin/jvm/functions/Function1;Z)V", "h", "()Ln0/v1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/o;", "b", "()Ln0/o;", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/r2;", "e", "()Ln0/r2;", "d", "Ln0/i1;", PhoneLaunchActivity.TAG, "()Ln0/i1;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "i", "()Z", "g", "Ljava/lang/Object;", "providedValue", "<set-?>", "canOverride", "()Ljava/lang/Object;", "getValue$annotations", "()V", "getEffectiveValue$runtime_release$annotations", "effectiveValue", "j", "isStatic", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.v1 */
/* loaded from: classes.dex */
public final class C53504v1<T> {

    /* renamed from: i */
    public static final int f214261i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC53474o<T> compositionLocal;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean explicitNull;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC53489r2<T> mutationPolicy;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC53449i1<T> state;

    /* renamed from: e, reason: from kotlin metadata */
    public final Function1<InterfaceC53478p, T> compute;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean isDynamic;

    /* renamed from: g, reason: from kotlin metadata */
    public final T providedValue;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean canOverride = true;

    /* JADX WARN: Multi-variable type inference failed */
    public C53504v1(@NotNull AbstractC53474o<T> abstractC53474o, T t14, boolean z14, InterfaceC53489r2<T> interfaceC53489r2, InterfaceC53449i1<T> interfaceC53449i1, Function1<? super InterfaceC53478p, ? extends T> function1, boolean z15) {
        this.compositionLocal = abstractC53474o;
        this.explicitNull = z14;
        this.mutationPolicy = interfaceC53489r2;
        this.state = interfaceC53449i1;
        this.compute = function1;
        this.isDynamic = z15;
        this.providedValue = t14;
    }

    @JvmName
    /* renamed from: a, reason: from getter */
    public final boolean getCanOverride() {
        return this.canOverride;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC53474o<T> m167653b() {
        return this.compositionLocal;
    }

    /* renamed from: c */
    public final Function1<InterfaceC53478p, T> m167654c() {
        return this.compute;
    }

    /* renamed from: d */
    public final T m167655d() {
        if (this.explicitNull) {
            return null;
        }
        InterfaceC53449i1<T> interfaceC53449i1 = this.state;
        if (interfaceC53449i1 != null) {
            return interfaceC53449i1.getValue();
        }
        T t14 = this.providedValue;
        if (t14 != null) {
            return t14;
        }
        C3049b.m12492t("Unexpected form of a provided value");
        throw new KotlinNothingValueException();
    }

    /* renamed from: e */
    public final InterfaceC53489r2<T> m167656e() {
        return this.mutationPolicy;
    }

    /* renamed from: f */
    public final InterfaceC53449i1<T> m167657f() {
        return this.state;
    }

    /* renamed from: g */
    public final T m167658g() {
        return this.providedValue;
    }

    @NotNull
    /* renamed from: h */
    public final C53504v1<T> m167659h() {
        this.canOverride = false;
        return this;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsDynamic() {
        return this.isDynamic;
    }

    /* renamed from: j */
    public final boolean m167661j() {
        return (this.explicitNull || m167658g() != null) && !this.isDynamic;
    }
}
