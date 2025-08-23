package kotlin;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.p063eg.universal_login.p068ui.C9492R;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import v13.ErrorDialog;

/* compiled from: ErrorDialog.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lv13/e;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv13/e;Landroidx/compose/runtime/a;I)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.g */
/* loaded from: classes3.dex */
public final class C45955g {

    /* compiled from: ErrorDialog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.g$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ ErrorDialog f184559d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ErrorDialog errorDialog) {
            super(0);
            this.f184559d = errorDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f184559d.m241875c().invoke();
        }
    }

    /* compiled from: ErrorDialog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.g$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ ErrorDialog f184560d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ErrorDialog errorDialog) {
            super(0);
            this.f184560d = errorDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f184560d.m241876d().invoke();
        }
    }

    /* compiled from: ErrorDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.g$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ErrorDialog f184561d;

        /* renamed from: e */
        public final /* synthetic */ int f184562e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ErrorDialog errorDialog, int i14) {
            super(2);
            this.f184561d = errorDialog;
            this.f184562e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45955g.m144727a(this.f184561d, interfaceC3048a, C53512x1.m167679a(this.f184562e | 1));
        }
    }

    /* renamed from: a */
    public static final void m144727a(@NotNull ErrorDialog errorDialog, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(errorDialog, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(56871887);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(errorDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(56871887, i15, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSDialog (ErrorDialog.kt:11)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String heading = errorDialog.getHeading();
            if (heading == null) {
                heading = context.getString(C9492R.string.ul_naver_error_dialog_title);
                Intrinsics.checkNotNullExpressionValue(heading, "getString(...)");
            }
            String paragraph = errorDialog.getParagraph();
            if (paragraph == null) {
                paragraph = context.getString(C9492R.string.ul_naver_error_dialog_paragraph);
                Intrinsics.checkNotNullExpressionValue(paragraph, "getString(...)");
            }
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            String buttonLabel = errorDialog.getButtonLabel();
            if (buttonLabel == null) {
                buttonLabel = context.getString(C9492R.string.ul_naver_error_dialog_button_label);
                Intrinsics.checkNotNullExpressionValue(buttonLabel, "getString(...)");
            }
            interfaceC3048aMo12172C.mo12197N(1510428098);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(errorDialog);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(buttonLabel, false, (Function0) objMo12199O)};
            interfaceC3048aMo12172C.mo12197N(1510428145);
            boolean z15 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(errorDialog);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C18450q.m46267d(heading, paragraph, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O2, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(errorDialog, i14));
        }
    }
}
