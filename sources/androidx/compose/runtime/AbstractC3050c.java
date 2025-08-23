package androidx.compose.runtime;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import kotlin.C53414b1;
import kotlin.C53419c1;
import kotlin.C53466m;
import kotlin.C53494t;
import kotlin.InterfaceC53472n1;
import kotlin.InterfaceC53514y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p795z0.InterfaceC86423a;

/* compiled from: CompositionContext.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H ¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0019\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH ¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH ¢\u0006\u0004\b!\u0010 J\u001f\u0010$\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"H ¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001e\u001a\u00020\u001dH\u0010¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b(\u0010\fR\u0014\u0010,\u001a\u00020)8 X \u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8 X \u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8 X \u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u0014\u00104\u001a\u00020-8 X \u0004¢\u0006\u0006\u001a\u0004\b3\u0010/R\u0016\u00108\u001a\u0004\u0018\u0001058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, m122960d2 = {"Landroidx/compose/runtime/c;", "", "<init>", "()V", "Ln0/y;", "composition", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/y;Lkotlin/jvm/functions/Function2;)V", "l", "(Ln0/y;)V", "", "Lz0/a;", "table", "o", "(Ljava/util/Set;)V", "Landroidx/compose/runtime/a;", "composer", "p", "(Landroidx/compose/runtime/a;)V", "s", "t", "Ln0/n1;", "g", "()Ln0/n1;", "r", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/c1;", "reference", "k", "(Ln0/c1;)V", "b", "Ln0/b1;", "data", "m", "(Ln0/c1;Ln0/b1;)V", "n", "(Ln0/c1;)Ln0/b1;", "q", "", "h", "()I", "compoundHashKey", "", "e", "()Z", "collectingParameterInformation", PhoneLaunchActivity.TAG, "collectingSourceInformation", "d", "collectingCallByInformation", "Ln0/t;", "j", "()Ln0/t;", "observerHolder", "Lkotlin/coroutines/CoroutineContext;", "i", "()Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.runtime.c */
/* loaded from: classes.dex */
public abstract class AbstractC3050c {
    /* renamed from: a */
    public abstract void mo12290a(@NotNull InterfaceC53514y composition, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content);

    /* renamed from: b */
    public abstract void mo12291b(@NotNull C53419c1 reference);

    /* renamed from: d */
    public abstract boolean mo12293d();

    /* renamed from: e */
    public abstract boolean mo12294e();

    /* renamed from: f */
    public abstract boolean mo12295f();

    @NotNull
    /* renamed from: g */
    public InterfaceC53472n1 mo12296g() {
        return C53466m.f214193a;
    }

    /* renamed from: h */
    public abstract int mo12297h();

    @NotNull
    /* renamed from: i */
    public abstract CoroutineContext getEffectCoroutineContext();

    /* renamed from: j */
    public C53494t mo12299j() {
        return null;
    }

    /* renamed from: k */
    public abstract void mo12300k(@NotNull C53419c1 reference);

    /* renamed from: l */
    public abstract void mo12301l(@NotNull InterfaceC53514y composition);

    /* renamed from: m */
    public abstract void mo12302m(@NotNull C53419c1 reference, @NotNull C53414b1 data);

    /* renamed from: n */
    public C53414b1 mo12303n(@NotNull C53419c1 reference) {
        return null;
    }

    /* renamed from: q */
    public abstract void mo12306q(@NotNull InterfaceC53514y composition);

    /* renamed from: t */
    public abstract void mo12309t(@NotNull InterfaceC53514y composition);

    /* renamed from: c */
    public void mo12292c() {
    }

    /* renamed from: r */
    public void mo12307r() {
    }

    /* renamed from: o */
    public void mo12304o(@NotNull Set<InterfaceC86423a> table) {
    }

    /* renamed from: p */
    public void mo12305p(@NotNull InterfaceC3048a composer) {
    }

    /* renamed from: s */
    public void mo12308s(@NotNull InterfaceC3048a composer) {
    }
}
