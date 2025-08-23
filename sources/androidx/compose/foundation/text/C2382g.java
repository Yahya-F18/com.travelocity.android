package androidx.compose.foundation.text;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: CoreTextField.kt */
@Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.g */
/* loaded from: classes.dex */
public final class C2382g {

    /* renamed from: a */
    @NotNull
    public static final C2382g f12365a = new C2382g();

    /* renamed from: b */
    @NotNull
    public static Function3<Function2<? super InterfaceC3048a, ? super Integer, Unit>, InterfaceC3048a, Integer, Unit> f12366b = C76975c.m241306c(671295101, false, a.f12367d);

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.g$a */
    public static final class a extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f12367d = new a();

        public a() {
            super(3);
        }

        /* renamed from: a */
        public final void m8982a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12203Q(function2) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(671295101, i14, -1, "androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt.lambda-1.<anonymous> (CoreTextField.kt:219)");
            }
            function2.invoke(interfaceC3048a, Integer.valueOf(i14 & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m8982a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Function2<? super InterfaceC3048a, ? super Integer, Unit>, InterfaceC3048a, Integer, Unit> m8981a() {
        return f12366b;
    }
}
