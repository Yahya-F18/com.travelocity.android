package ct2;

import a40.TravelContentTextQuery;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bt2.InterfaceC7003a;
import c40.TextClickActions;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import p307i2.C33519j;

/* compiled from: TravelContentTextCenteredCard.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"La40/a$m;", "data", "Lkotlin/Function1;", "Lbt2/a;", "", "onAction", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(La40/a$m;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "travel-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ct2.g */
/* loaded from: classes2.dex */
public final class C20637g {

    /* compiled from: TravelContentTextCenteredCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ct2.g$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TravelContentTextQuery.OnEMRichTextMediaActions f71216d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC7003a, Unit> f71217e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TravelContentTextQuery.OnEMRichTextMediaActions onEMRichTextMediaActions, Function1<? super InterfaceC7003a, Unit> function1) {
            this.f71216d = onEMRichTextMediaActions;
            this.f71217e = function1;
        }

        /* renamed from: a */
        public final void m60509a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(paddingValues) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1008553118, i14, -1, "com.eg.shareduicomponents.travelcontent.editorial.text.components.TravelContentTextCenteredCard.<anonymous> (TravelContentTextCenteredCard.kt:27)");
            }
            C20643m.m60517h(this.f71216d.getTextComponents(), C1998d1.m7347j(Modifier.INSTANCE, paddingValues), AbstractC52077e.s.f208330b, InterfaceC3070c.INSTANCE.m12804g(), C33519j.INSTANCE.m99525a(), this.f71217e, interfaceC3048a, (AbstractC52077e.s.f208339k << 6) | 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m60509a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60506c(@org.jetbrains.annotations.NotNull final a40.TravelContentTextQuery.OnEMRichTextMediaActions r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super bt2.InterfaceC7003a, kotlin.Unit> r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ct2.C20637g.m60506c(a40.a$m, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m60507d(TravelContentTextQuery.OnEMRichTextMediaActions onEMRichTextMediaActions, Function1 function1) {
        TravelContentTextQuery.ClickAction clickAction;
        TextClickActions textClickActions;
        TextClickActions.Action action;
        UiLinkAction uiLinkAction;
        List<TravelContentTextQuery.ClickAction> listM657c = onEMRichTextMediaActions.m657c();
        if (listM657c != null && (clickAction = (TravelContentTextQuery.ClickAction) CollectionsKt.firstOrNull(listM657c)) != null && (textClickActions = clickAction.getTextClickActions()) != null && (action = textClickActions.getAction()) != null && (uiLinkAction = action.getUiLinkAction()) != null) {
            function1.invoke(new InterfaceC7003a.CardClicked(uiLinkAction));
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m60508e(TravelContentTextQuery.OnEMRichTextMediaActions onEMRichTextMediaActions, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60506c(onEMRichTextMediaActions, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
