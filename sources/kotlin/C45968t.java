package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import md3.AbstractC52073a;
import o03.IdentityText;
import o03.PlainText;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;

/* compiled from: Text.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0006"}, m122960d2 = {"Lo03/o6;", "Li2/j;", "textAlign", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/o6;ILandroidx/compose/runtime/a;I)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: m13.t */
/* loaded from: classes3.dex */
public final class C45968t {

    /* compiled from: Text.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.t$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityText f184784d;

        /* renamed from: e */
        public final /* synthetic */ int f184785e;

        /* renamed from: f */
        public final /* synthetic */ int f184786f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(IdentityText identityText, int i14, int i15) {
            super(2);
            this.f184784d = identityText;
            this.f184785e = i14;
            this.f184786f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45968t.m144821a(this.f184784d, this.f184785e, interfaceC3048a, C53512x1.m167679a(this.f184786f | 1));
        }
    }

    /* renamed from: a */
    public static final void m144821a(@NotNull IdentityText ToEGDSText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(ToEGDSText, "$this$ToEGDSText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2071054568);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2071054568, i15, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSText (Text.kt:12)");
        }
        PlainText plainText = ToEGDSText.getPlainText().getPlainText();
        if (plainText != null) {
            C18465v0.m46468a(plainText.getText(), new AbstractC52073a.c(null, null, i14, null, 11, null), null, C33529t.INSTANCE.m99605c(), 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 3072, 52);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(ToEGDSText, i14, i15));
        }
    }
}
