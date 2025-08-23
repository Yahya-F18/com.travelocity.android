package kotlin;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import v13.CenteredSheetInfoModel;
import za3.C87005e;

/* compiled from: CenteredSheet.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\f\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Lv13/c;", "model", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Lv13/c;Landroidx/compose/runtime/a;I)V", "", "", "lines", "b", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Ljava/lang/String;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.d, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C90420d {

    /* compiled from: CenteredSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: m13.d$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CenteredSheetInfoModel f184534d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CenteredSheetInfoModel centeredSheetInfoModel) {
            super(2);
            this.f184534d = centeredSheetInfoModel;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2140180613, i14, -1, "com.eg.universal_login.ui.common.component.creation.CenteredSheet.<anonymous> (CenteredSheet.kt:26)");
            }
            C90420d.m144715b(this.f184534d.m241871a(), interfaceC3048a, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.d$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f184535d;

        /* renamed from: e */
        public final /* synthetic */ CenteredSheetInfoModel f184536e;

        /* renamed from: f */
        public final /* synthetic */ int f184537f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, CenteredSheetInfoModel centeredSheetInfoModel, int i14) {
            super(2);
            this.f184535d = function0;
            this.f184536e = centeredSheetInfoModel;
            this.f184537f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C90420d.m144714a(this.f184535d, this.f184536e, interfaceC3048a, C53512x1.m167679a(this.f184537f | 1));
        }
    }

    /* compiled from: CenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.d$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<String> f184538d;

        /* renamed from: e */
        public final /* synthetic */ int f184539e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<String> list, int i14) {
            super(2);
            this.f184538d = list;
            this.f184539e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C90420d.m144715b(this.f184538d, interfaceC3048a, C53512x1.m167679a(this.f184539e | 1));
        }
    }

    /* renamed from: a */
    public static final void m144714a(@NotNull Function0<Unit> onDismissRequest, @NotNull CenteredSheetInfoModel model, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-876610195);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-876610195, i14, -1, "com.eg.universal_login.ui.common.component.creation.CenteredSheet (CenteredSheet.kt:19)");
        }
        C87005e.m273034b(new AbstractC7990d.e(model.getHeading(), onDismissRequest, null, null, null, null, true, C76975c.m241305b(interfaceC3048aMo12172C, -2140180613, true, new a(model)), 60, null), null, false, onDismissRequest, interfaceC3048aMo12172C, AbstractC7990d.e.f41035o | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(onDismissRequest, model, i14));
        }
    }

    /* renamed from: b */
    public static final void m144715b(@NotNull List<String> lines, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1554609874);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1554609874, i14, -1, "com.eg.universal_login.ui.common.component.creation.CenteredSheetContent (CenteredSheet.kt:33)");
        }
        C18465v0.m46468a(m144716c(lines), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99530f(), null, 11, null), C1882e.m6778d(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), Color.INSTANCE.m13137g(), null, 2, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(lines, i14));
        }
    }

    /* renamed from: c */
    public static final String m144716c(List<String> list) {
        String str = "";
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            String str2 = (String) obj;
            if (i14 > 0 && str2.length() > 0) {
                str = ((Object) str) + "\n";
            }
            str = ((Object) str) + str2;
            i14 = i15;
        }
        return str;
    }
}
