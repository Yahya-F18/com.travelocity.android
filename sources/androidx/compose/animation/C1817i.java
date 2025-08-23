package androidx.compose.animation;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76914j;
import kotlin.C76945q2;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p396l2.C42770s;

/* compiled from: AnimationModifier.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a]\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012:\b\u0002\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lv/n0;", "Ll2/r;", "animationSpec", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "initialValue", "targetValue", "", "finishedListener", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lv/n0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/Modifier;", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "InvalidSize", "", "d", "(J)Z", "isValid", "animation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.i */
/* loaded from: classes.dex */
public final class C1817i {

    /* renamed from: a */
    public static final long f8808a = C42770s.m134851a(Integer.MIN_VALUE, Integer.MIN_VALUE);

    @NotNull
    /* renamed from: a */
    public static final Modifier m6413a(@NotNull Modifier modifier, @NotNull InterfaceC76931n0<C42769r> interfaceC76931n0, Function2<? super C42769r, ? super C42769r, Unit> function2) {
        return C3080h.m12844b(modifier).then(new SizeAnimationModifierElement(interfaceC76931n0, InterfaceC3070c.INSTANCE.m12812o(), function2));
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m6414b(Modifier modifier, InterfaceC76931n0 interfaceC76931n0, Function2 function2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42769r.m134841b(C76945q2.m241078f(C42769r.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            function2 = null;
        }
        return m6413a(modifier, interfaceC76931n0, function2);
    }

    /* renamed from: c */
    public static final long m6415c() {
        return f8808a;
    }

    /* renamed from: d */
    public static final boolean m6416d(long j14) {
        return !C42769r.m134844e(j14, f8808a);
    }
}
