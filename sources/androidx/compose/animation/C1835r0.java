package androidx.compose.animation;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C76878a;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76936o1;
import kotlin.C76938p;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC76910i;
import kotlin.InterfaceC76972z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleValueAnimation.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aR\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "targetValue", "Lv/i;", "animationSpec", "", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function1;", "", "finishedListener", "Ln0/d3;", "b", "(JLv/i;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Ln0/d3;", "initialValue", "Lv/a;", "Lv/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lv/a;", "Lv/o1;", "Lv/o1;", "colorDefaultSpring", "animation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.r0 */
/* loaded from: classes.dex */
public final class C1835r0 {

    /* renamed from: a */
    @NotNull
    public static final C76936o1<Color> f8891a = C76914j.m240972l(0.0f, 0.0f, null, 7, null);

    @NotNull
    /* renamed from: a */
    public static final C76878a<Color, C76938p> m6485a(long j14) {
        return new C76878a<>(Color.m13116j(j14), C1825m.m6459a(Color.INSTANCE).invoke(Color.m13125s(j14)), null, null, 12, null);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC53426d3<Color> m6486b(long j14, InterfaceC76910i<Color> interfaceC76910i, String str, Function1<? super Color, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            interfaceC76910i = f8891a;
        }
        InterfaceC76910i<Color> interfaceC76910i2 = interfaceC76910i;
        if ((i15 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        if ((i15 & 8) != 0) {
            function1 = null;
        }
        Function1<? super Color, Unit> function12 = function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-451899108, i14, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:61)");
        }
        boolean zMo12268t = interfaceC3048a.mo12268t(Color.m13125s(j14));
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = (InterfaceC76972z1) C1825m.m6459a(Color.INSTANCE).invoke(Color.m13125s(j14));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        int i16 = i14 << 6;
        InterfaceC53426d3<Color> interfaceC53426d3M240893g = C76886c.m240893g(Color.m13116j(j14), (InterfaceC76972z1) objMo12199O, interfaceC76910i2, null, str2, function12, interfaceC3048a, (i14 & 14) | ((i14 << 3) & 896) | (57344 & i16) | (i16 & 458752), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M240893g;
    }
}
