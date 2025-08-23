package com.expedia.bookings.shaketoreport.view;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2773l2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.airbnb.lottie.C8619h;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.shaketoreport.view.ShakeToReportViewModelImpl;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.Function0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p658v0.C76975c;
import p804z9.C86936e;
import p804z9.C86946o;
import p804z9.InterfaceC86940i;
import p804z9.InterfaceC86942k;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import sb3.EnumC68191p;
import sb3.Option;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ShakeToReportScreen.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a'\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aE\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aq\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u001a\b\u0002\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00190\u00182\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00192\u001e\u0010\u001b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0019\u0012\u0004\u0012\u00020\u00020\u0014H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aO\u0010 \u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00020\u0014H\u0007¢\u0006\u0004\b \u0010!¨\u0006%²\u0006\u000e\u0010#\u001a\u0004\u0018\u00010\"8\nX\u008a\u0084\u0002²\u0006\u000e\u0010$\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewModelImpl;", "shakeToReportViewmodel", "", "ShakeToReportScreen", "(Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewModelImpl;Landroidx/compose/runtime/a;I)V", "afterContent", "(Landroidx/compose/runtime/a;I)V", "loadingContent", "Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewData;", "shakeToReportViewData", "Lcom/expedia/bookings/shaketoreport/view/ShakeToReportUIState;", "uiState", "formContent", "(Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewData;Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewModelImpl;Lcom/expedia/bookings/shaketoreport/view/ShakeToReportUIState;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", PillElement.JSON_PROPERTY_LABEL, "value", "errorMessage", "Lkotlin/Function1;", "onValueChanged", "FeedbackTextArea", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lkotlin/Pair;", UrlParamsAndKeys.optionsParam, "onSelection", "FeedbackSelector", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/Pair;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lsb3/p;", "type", "FeedbackTextInput", "(Landroidx/compose/ui/Modifier;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/airbnb/lottie/h;", "successComposition", TextNodeElement.JSON_PROPERTY_TEXT, "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ShakeToReportScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0125 A[LOOP:0: B:79:0x011f->B:81:0x0125, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FeedbackSelector(@org.jetbrains.annotations.NotNull final java.lang.String r19, androidx.compose.p019ui.Modifier r20, java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r21, @org.jetbrains.annotations.NotNull final kotlin.Pair<java.lang.String, java.lang.String> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.Pair<java.lang.String, java.lang.String>, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.shaketoreport.view.ShakeToReportScreenKt.FeedbackSelector(java.lang.String, androidx.compose.ui.Modifier, java.util.List, kotlin.Pair, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackSelector$lambda$49$lambda$48(InterfaceC53449i1 interfaceC53449i1, Function1 function1, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        function1.invoke(new Pair(it.getIdentifier(), it.getLabel()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackSelector$lambda$50(String str, Modifier modifier, List list, Pair pair, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        FeedbackSelector(str, modifier, list, pair, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FeedbackTextArea(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final java.lang.String r20, @org.jetbrains.annotations.NotNull final java.lang.String r21, java.lang.String r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.shaketoreport.view.ShakeToReportScreenKt.FeedbackTextArea(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackTextArea$lambda$42$lambda$41(Function1 function1, InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackTextArea$lambda$43(Modifier modifier, String str, String str2, String str3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        FeedbackTextArea(modifier, str, str2, str3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FeedbackTextInput(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r22, sb3.EnumC68191p r23, @org.jetbrains.annotations.NotNull final java.lang.String r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, java.lang.String r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.shaketoreport.view.ShakeToReportScreenKt.FeedbackTextInput(androidx.compose.ui.Modifier, sb3.p, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    private static final String FeedbackTextInput$lambda$52(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackTextInput$lambda$55$lambda$54(Function1 function1, InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackTextInput$lambda$56(Modifier modifier, EnumC68191p enumC68191p, String str, String str2, String str3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        FeedbackTextInput(modifier, enumC68191p, str, str2, str3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ShakeToReportScreen(@NotNull final ShakeToReportViewModelImpl shakeToReportViewmodel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(shakeToReportViewmodel, "shakeToReportViewmodel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2077445700);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shakeToReportViewmodel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2077445700, i15, -1, "com.expedia.bookings.shaketoreport.view.ShakeToReportScreen (ShakeToReportScreen.kt:60)");
            }
            final ShakeToReportViewData shakeToReportViewData = new ShakeToReportViewData();
            final ShakeToReportUIState shakeToReportUIState = (ShakeToReportUIState) C53493s2.m167615b(shakeToReportViewmodel.getFormState(), null, interfaceC3048aMo12172C, 0, 1).getValue();
            final ShakeToReportViewModelImpl.ScreenState screenState = (ShakeToReportViewModelImpl.ScreenState) C53493s2.m167615b(shakeToReportViewmodel.getUiState(), null, interfaceC3048aMo12172C, 0, 1).getValue();
            Function0.m31514c(C76975c.m241308e(-415656591, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.shaketoreport.view.ShakeToReportScreenKt.ShakeToReportScreen.1

                /* compiled from: ShakeToReportScreen.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                /* renamed from: com.expedia.bookings.shaketoreport.view.ShakeToReportScreenKt$ShakeToReportScreen$1$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[ShakeToReportViewModelImpl.ScreenState.values().length];
                        try {
                            iArr[ShakeToReportViewModelImpl.ScreenState.FORM.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[ShakeToReportViewModelImpl.ScreenState.REQUEST_IN_PROGRESS.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[ShakeToReportViewModelImpl.ScreenState.AFTER_ANIMATION.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-415656591, i16, -1, "com.expedia.bookings.shaketoreport.view.ShakeToReportScreen.<anonymous> (ShakeToReportScreen.kt:67)");
                    }
                    int i17 = WhenMappings.$EnumSwitchMapping$0[screenState.ordinal()];
                    if (i17 == 1) {
                        interfaceC3048a2.mo12271u(1783477792);
                        ShakeToReportScreenKt.formContent(shakeToReportViewData, shakeToReportViewmodel, shakeToReportUIState, interfaceC3048a2, 0);
                        interfaceC3048a2.mo12262r();
                    } else if (i17 == 2) {
                        interfaceC3048a2.mo12271u(1783650741);
                        ShakeToReportScreenKt.loadingContent(interfaceC3048a2, 0);
                        interfaceC3048a2.mo12262r();
                    } else {
                        if (i17 != 3) {
                            interfaceC3048a2.mo12271u(473171463);
                            interfaceC3048a2.mo12262r();
                            throw new NoWhenBranchMatchedException();
                        }
                        interfaceC3048a2.mo12271u(1783768727);
                        ShakeToReportScreenKt.afterContent(interfaceC3048a2, 0);
                        interfaceC3048a2.mo12262r();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.shaketoreport.view.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShakeToReportScreenKt.ShakeToReportScreen$lambda$0(shakeToReportViewmodel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShakeToReportScreen$lambda$0(ShakeToReportViewModelImpl shakeToReportViewModelImpl, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShakeToReportScreen(shakeToReportViewModelImpl, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void afterContent(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1858921277);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1858921277, i14, -1, "com.expedia.bookings.shaketoreport.view.afterContent (ShakeToReportScreen.kt:82)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC86940i interfaceC86940iM272911r = C86946o.m272911r(InterfaceC86942k.a.m272854a(InterfaceC86942k.a.m272855b("lottie/animation_success.json")), null, null, null, null, null, interfaceC3048aMo12172C, 6, 62);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7569d = C2043r1.m7569d(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            Modifier modifierMo7508d = C2024l.f10204a.mo7508d(companion, companion2.m12802e());
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a2 = aVar.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = aVar.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C86936e.m272833a(afterContent$lambda$1(interfaceC86940iM272911r), null, false, false, null, 0.0f, 0, false, false, false, null, false, false, null, null, null, false, null, interfaceC3048aMo12172C, 0, 0, 262142);
            Modifier modifierMo7548c = c2044s.mo7548c(companion, companion2.m12804g());
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7548c);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a3 = aVar.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = aVar.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, aVar.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            AbstractC52073a.d dVar = new AbstractC52073a.d(enumC52076d, null, C33519j.INSTANCE.m99525a(), null, 10, null);
            int i15 = AbstractC52073a.d.f208128f;
            C18465v0.m46468a("Thank you for your submission", dVar, null, 0, 0, null, interfaceC3048aMo12172C, (i15 << 3) | 6, 60);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierMo7548c2 = c2044s.mo7548c(C3519q2.m15206a(companion, "dismissButton"), companion2.m12804g());
            interfaceC3048aMo12172C.mo12271u(72748010);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new kotlin.jvm.functions.Function0() { // from class: com.expedia.bookings.shaketoreport.view.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShakeToReportScreenKt.afterContent$lambda$7$lambda$6$lambda$4$lambda$3(context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierMo7548c2, true, null, null, (kotlin.jvm.functions.Function0) objMo12199O, 6, null);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a4 = aVar.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b2, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = aVar.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, aVar.m14362f());
            float f14 = 20;
            C18399a0.m45666b(new AbstractC62206h.Local(C18515R.drawable.icon__refresh, false, 2, null), C1998d1.m7352o(C2043r1.m7557A(C2043r1.m7574i(companion, C42759h.m134762p(f14)), C42759h.m134762p(f14)), 0.0f, 0.0f, C42759h.m134762p(6), 0.0f, 11, null), null, null, null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 48, 0, 8188);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C18465v0.m46468a("Dismiss", new AbstractC52073a.d(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 << 3) | 6, 60);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.shaketoreport.view.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShakeToReportScreenKt.afterContent$lambda$8(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final C8619h afterContent$lambda$1(InterfaceC86940i interfaceC86940i) {
        return interfaceC86940i.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit afterContent$lambda$7$lambda$6$lambda$4$lambda$3(Context context) {
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((AppCompatActivity) context).finish();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit afterContent$lambda$8(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        afterContent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void formContent(@NotNull final ShakeToReportViewData shakeToReportViewData, @NotNull final ShakeToReportViewModelImpl shakeToReportViewmodel, @NotNull final ShakeToReportUIState uiState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        C18518c c18518c;
        final ShakeToReportViewModelImpl shakeToReportViewModelImpl;
        Intrinsics.checkNotNullParameter(shakeToReportViewData, "shakeToReportViewData");
        Intrinsics.checkNotNullParameter(shakeToReportViewmodel, "shakeToReportViewmodel");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-181870012);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shakeToReportViewData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shakeToReportViewmodel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(uiState) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            shakeToReportViewModelImpl = shakeToReportViewmodel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-181870012, i15, -1, "com.expedia.bookings.shaketoreport.view.formContent (ShakeToReportScreen.kt:143)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7350m(companion, c18518c2.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 2, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7555a = C2042r0.m7555a(companion, EnumC2048t0.Min);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a2 = aVar.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = aVar.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, aVar.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            float f14 = 60;
            C18399a0.m45666b(new AbstractC62206h.Local(C9869R.mipmap.ic_launcher, false, 2, null), C2043r1.m7574i(C2043r1.m7557A(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c2.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 11, null), C42759h.m134762p(f14)), C42759h.m134762p(f14)), null, null, EnumC62199a.f247572i, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), EnumC62201c.f247588f, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1794048, 0, 8076);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
            InterfaceC3070c.b bVarM12807j = companion2.m12807j();
            Modifier modifierM7569d = C2043r1.m7569d(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), bVarM12807j, interfaceC3048a2, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7569d);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a3 = aVar.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = aVar.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, aVar.m14362f());
            String headerText = shakeToReportViewData.getHeaderText();
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            C33519j.Companion companion3 = C33519j.INSTANCE;
            C18465v0.m46468a(headerText, new AbstractC52073a.f(enumC52076d, null, companion3.m99525a(), null, 10, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.f.f208130f << 3, 60);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a2, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a2, companion);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a4 = aVar.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b2, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = aVar.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, aVar.m14362f());
            String headerSubText = shakeToReportViewData.getHeaderSubText();
            EnumC52076d enumC52076d2 = EnumC52076d.f208148e;
            AbstractC52073a.b bVar = new AbstractC52073a.b(enumC52076d2, null, companion3.m99526b(), null, 10, null);
            Modifier modifierMo7513c = c2038p1.mo7513c(companion, companion2.m12798a());
            int i18 = AbstractC52073a.b.f208126f;
            C18465v0.m46468a(headerSubText, bVar, modifierMo7513c, 0, 0, null, interfaceC3048a2, i18 << 3, 56);
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12271u(1506821861);
            if (uiState.getApiError().length() > 0) {
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(companion, 0.0f, c18518c2.m48517z5(interfaceC3048a2, i17), 1, null), "apiErrorMessage");
                InterfaceC3321k0 interfaceC3321k0M7537b3 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a2, 0);
                int iM167445a5 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a2, modifierM15206a);
                kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a5 = aVar.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a5);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7537b3, aVar.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, aVar.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = aVar.m14358b();
                if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                    interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                    interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                }
                C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, aVar.m14362f());
                c18518c = c18518c2;
                i16 = i17;
                C2711a4.m10603b(uiState.getApiError(), C1998d1.m7350m(companion, 0.0f, c18518c2.m48517z5(interfaceC3048a2, i17), 1, null), Color.INSTANCE.m13136f(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a2, 384, 0, 131064);
                interfaceC3048a2 = interfaceC3048a2;
                interfaceC3048a2.mo12244l();
            } else {
                i16 = i17;
                c18518c = c18518c2;
            }
            interfaceC3048a2.mo12262r();
            C18465v0.m46468a(shakeToReportViewData.getInstructionsText(), new AbstractC52073a.b(enumC52076d2, null, companion3.m99530f(), null, 10, null), C1998d1.m7350m(companion, 0.0f, c18518c.m48517z5(interfaceC3048a2, i16), 1, null), 0, 0, null, interfaceC3048a2, i18 << 3, 56);
            Modifier modifierM7350m = C1998d1.m7350m(companion, 0.0f, c18518c.m48517z5(interfaceC3048a2, i16), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b4 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a2, 0);
            int iM167445a6 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i6 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f6 = C3093f.m12883f(interfaceC3048a2, modifierM7350m);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a6 = aVar.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a6);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a6 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC3321k0M7537b4, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC53486rMo12239i6, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b6 = aVar.m14358b();
            if (interfaceC3048aM167455a6.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a6.mo12199O(), Integer.valueOf(iM167445a6))) {
                interfaceC3048aM167455a6.mo12187I(Integer.valueOf(iM167445a6));
                interfaceC3048aM167455a6.mo12235g(Integer.valueOf(iM167445a6), function2M14358b6);
            }
            C53451i3.m167457c(interfaceC3048aM167455a6, modifierM12883f6, aVar.m14362f());
            String loBTitle = shakeToReportViewData.getLoBTitle();
            List<Pair<String, String>> loBOptions = shakeToReportViewData.getLoBOptions();
            Pair<String, String> lob = uiState.getLob();
            interfaceC3048a2.mo12271u(-251875081);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(shakeToReportViewmodel);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.shaketoreport.view.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShakeToReportScreenKt.formContent$lambda$36$lambda$17$lambda$16$lambda$15(shakeToReportViewmodel, (Pair) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
            FeedbackSelector(loBTitle, null, loBOptions, lob, (Function1) objMo12199O, interfaceC3048a3, 0, 2);
            interfaceC3048a3.mo12244l();
            Modifier modifierM7350m2 = C1998d1.m7350m(companion, 0.0f, c18518c.m48517z5(interfaceC3048a3, i16), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b5 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a3, 0);
            int iM167445a7 = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i7 = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f7 = C3093f.m12883f(interfaceC3048a3, modifierM7350m2);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a7 = aVar.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a7);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a7 = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a7, interfaceC3321k0M7537b5, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a7, interfaceC53486rMo12239i7, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b7 = aVar.m14358b();
            if (interfaceC3048aM167455a7.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a7.mo12199O(), Integer.valueOf(iM167445a7))) {
                interfaceC3048aM167455a7.mo12187I(Integer.valueOf(iM167445a7));
                interfaceC3048aM167455a7.mo12235g(Integer.valueOf(iM167445a7), function2M14358b7);
            }
            C53451i3.m167457c(interfaceC3048aM167455a7, modifierM12883f7, aVar.m14362f());
            String pathTitle = shakeToReportViewData.getPathTitle();
            List<Pair<String, String>> pathOptions = shakeToReportViewData.getPathOptions();
            Pair<String, String> path = uiState.getPath();
            interfaceC3048a3.mo12271u(-251862632);
            boolean zMo12203Q2 = interfaceC3048a3.mo12203Q(shakeToReportViewmodel);
            Object objMo12199O2 = interfaceC3048a3.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.bookings.shaketoreport.view.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShakeToReportScreenKt.formContent$lambda$36$lambda$20$lambda$19$lambda$18(shakeToReportViewmodel, (Pair) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O2);
            }
            interfaceC3048a3.mo12262r();
            FeedbackSelector(pathTitle, null, pathOptions, path, (Function1) objMo12199O2, interfaceC3048a3, 0, 2);
            interfaceC3048a3.mo12244l();
            C18452r.m46347a(C2043r1.m7574i(companion, C42759h.m134762p(1)), interfaceC3048a3, 6);
            shakeToReportViewModelImpl = shakeToReportViewmodel;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048a3, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b6 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a3, 0);
            int iM167445a8 = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i8 = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f8 = C3093f.m12883f(interfaceC3048a3, modifierM7352o);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a8 = aVar.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a8);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a8 = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a8, interfaceC3321k0M7537b6, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a8, interfaceC53486rMo12239i8, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b8 = aVar.m14358b();
            if (interfaceC3048aM167455a8.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a8.mo12199O(), Integer.valueOf(iM167445a8))) {
                interfaceC3048aM167455a8.mo12187I(Integer.valueOf(iM167445a8));
                interfaceC3048aM167455a8.mo12235g(Integer.valueOf(iM167445a8), function2M14358b8);
            }
            C53451i3.m167457c(interfaceC3048aM167455a8, modifierM12883f8, aVar.m14362f());
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "topicInput");
            String topicText = shakeToReportViewData.getTopicText();
            String topic = uiState.getTopic();
            String topicError = uiState.getTopicError();
            interfaceC3048a3.mo12271u(-251846818);
            boolean zMo12203Q3 = interfaceC3048a3.mo12203Q(shakeToReportViewModelImpl);
            Object objMo12199O3 = interfaceC3048a3.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.bookings.shaketoreport.view.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShakeToReportScreenKt.formContent$lambda$36$lambda$23$lambda$22$lambda$21(shakeToReportViewModelImpl, (String) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O3);
            }
            interfaceC3048a3.mo12262r();
            FeedbackTextInput(modifierM15206a2, null, topicText, topic, topicError, (Function1) objMo12199O3, interfaceC3048a3, 6, 2);
            interfaceC3048a3.mo12244l();
            C18465v0.m46468a(shakeToReportViewData.getIssueDescriptionLabel(), new AbstractC52073a.d(enumC52076d, null, companion3.m99530f(), null, 10, null), null, 0, 0, null, interfaceC3048a3, AbstractC52073a.d.f208128f << 3, 60);
            C18465v0.m46468a(shakeToReportViewData.getIssueDescriptionText(), new AbstractC52073a.b(enumC52076d2, null, companion3.m99530f(), null, 10, null), null, 0, 0, null, interfaceC3048a3, i18 << 3, 60);
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048a3, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b7 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a3, 0);
            int iM167445a9 = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i9 = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f9 = C3093f.m12883f(interfaceC3048a3, modifierM7352o2);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a9 = aVar.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a9);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a9 = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a9, interfaceC3321k0M7537b7, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a9, interfaceC53486rMo12239i9, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b9 = aVar.m14358b();
            if (interfaceC3048aM167455a9.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a9.mo12199O(), Integer.valueOf(iM167445a9))) {
                interfaceC3048aM167455a9.mo12187I(Integer.valueOf(iM167445a9));
                interfaceC3048aM167455a9.mo12235g(Integer.valueOf(iM167445a9), function2M14358b9);
            }
            C53451i3.m167457c(interfaceC3048aM167455a9, modifierM12883f9, aVar.m14362f());
            Modifier modifierM15206a3 = C3519q2.m15206a(companion, "descriptionInput");
            String issueDescriptionTextAreaLabel = shakeToReportViewData.getIssueDescriptionTextAreaLabel();
            String description = uiState.getDescription();
            String descriptionError = uiState.getDescriptionError();
            interfaceC3048a3.mo12271u(-251815452);
            boolean zMo12203Q4 = interfaceC3048a3.mo12203Q(shakeToReportViewModelImpl);
            Object objMo12199O4 = interfaceC3048a3.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.bookings.shaketoreport.view.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShakeToReportScreenKt.formContent$lambda$36$lambda$26$lambda$25$lambda$24(shakeToReportViewModelImpl, (String) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O4);
            }
            interfaceC3048a3.mo12262r();
            FeedbackTextArea(modifierM15206a3, issueDescriptionTextAreaLabel, description, descriptionError, (Function1) objMo12199O4, interfaceC3048a3, 6, 0);
            interfaceC3048a3.mo12244l();
            Modifier modifierM7350m3 = C1998d1.m7350m(companion, 0.0f, c18518c.m48517z5(interfaceC3048a3, i16), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b8 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a3, 0);
            int iM167445a10 = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i10 = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f10 = C3093f.m12883f(interfaceC3048a3, modifierM7350m3);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a10 = aVar.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a10);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a10 = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a10, interfaceC3321k0M7537b8, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a10, interfaceC53486rMo12239i10, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b10 = aVar.m14358b();
            if (interfaceC3048aM167455a10.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a10.mo12199O(), Integer.valueOf(iM167445a10))) {
                interfaceC3048aM167455a10.mo12187I(Integer.valueOf(iM167445a10));
                interfaceC3048aM167455a10.mo12235g(Integer.valueOf(iM167445a10), function2M14358b10);
            }
            C53451i3.m167457c(interfaceC3048aM167455a10, modifierM12883f10, aVar.m14362f());
            String severityLabel = shakeToReportViewData.getSeverityLabel();
            List<Pair<String, String>> severityOptions = shakeToReportViewData.getSeverityOptions();
            Pair<String, String> severity = uiState.getSeverity();
            interfaceC3048a3.mo12271u(-251802212);
            boolean zMo12203Q5 = interfaceC3048a3.mo12203Q(shakeToReportViewModelImpl);
            Object objMo12199O5 = interfaceC3048a3.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: com.expedia.bookings.shaketoreport.view.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShakeToReportScreenKt.formContent$lambda$36$lambda$29$lambda$28$lambda$27(shakeToReportViewModelImpl, (Pair) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O5);
            }
            interfaceC3048a3.mo12262r();
            FeedbackSelector(severityLabel, null, severityOptions, severity, (Function1) objMo12199O5, interfaceC3048a3, 0, 2);
            interfaceC3048a3.mo12244l();
            Modifier modifierM7350m4 = C1998d1.m7350m(companion, 0.0f, c18518c.m48517z5(interfaceC3048a3, i16), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b9 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a3, 0);
            int iM167445a11 = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i11 = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f11 = C3093f.m12883f(interfaceC3048a3, modifierM7350m4);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a11 = aVar.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a11);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a11 = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a11, interfaceC3321k0M7537b9, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a11, interfaceC53486rMo12239i11, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b11 = aVar.m14358b();
            if (interfaceC3048aM167455a11.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a11.mo12199O(), Integer.valueOf(iM167445a11))) {
                interfaceC3048aM167455a11.mo12187I(Integer.valueOf(iM167445a11));
                interfaceC3048aM167455a11.mo12235g(Integer.valueOf(iM167445a11), function2M14358b11);
            }
            C53451i3.m167457c(interfaceC3048aM167455a11, modifierM12883f11, aVar.m14362f());
            Modifier modifierM15206a4 = C3519q2.m15206a(companion, "emailInput");
            EnumC68191p enumC68191p = EnumC68191p.f272826n;
            String emailLabel = shakeToReportViewData.getEmailLabel();
            String email = uiState.getEmail();
            String emailError = uiState.getEmailError();
            interfaceC3048a3.mo12271u(-251786306);
            boolean zMo12203Q6 = interfaceC3048a3.mo12203Q(shakeToReportViewModelImpl);
            Object objMo12199O6 = interfaceC3048a3.mo12199O();
            if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = new Function1() { // from class: com.expedia.bookings.shaketoreport.view.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShakeToReportScreenKt.formContent$lambda$36$lambda$32$lambda$31$lambda$30(shakeToReportViewModelImpl, (String) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O6);
            }
            interfaceC3048a3.mo12262r();
            FeedbackTextInput(modifierM15206a4, enumC68191p, emailLabel, email, emailError, (Function1) objMo12199O6, interfaceC3048a3, 54, 0);
            interfaceC3048a3.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7537b10 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a3, 0);
            int iM167445a12 = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i12 = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f12 = C3093f.m12883f(interfaceC3048a3, companion);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a12 = aVar.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a12);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a12 = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a12, interfaceC3321k0M7537b10, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a12, interfaceC53486rMo12239i12, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b12 = aVar.m14358b();
            if (interfaceC3048aM167455a12.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a12.mo12199O(), Integer.valueOf(iM167445a12))) {
                interfaceC3048aM167455a12.mo12187I(Integer.valueOf(iM167445a12));
                interfaceC3048aM167455a12.mo12235g(Integer.valueOf(iM167445a12), function2M14358b12);
            }
            C53451i3.m167457c(interfaceC3048aM167455a12, modifierM12883f12, aVar.m14362f());
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340254h), new AbstractC82436f.Leading(C18515R.drawable.icon__send, null, 2, null), shakeToReportViewData.getSubmitButtonText(), false, uiState.getSubmitButtonEnabled(), false, null, 104, null);
            interfaceC3048a3.mo12271u(-251766985);
            boolean zMo12203Q7 = interfaceC3048a3.mo12203Q(shakeToReportViewModelImpl);
            Object objMo12199O7 = interfaceC3048a3.mo12199O();
            if (zMo12203Q7 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O7 = new kotlin.jvm.functions.Function0() { // from class: com.expedia.bookings.shaketoreport.view.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShakeToReportScreenKt.formContent$lambda$36$lambda$35$lambda$34$lambda$33(shakeToReportViewModelImpl);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O7);
            }
            interfaceC3048a3.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (kotlin.jvm.functions.Function0) objMo12199O7, C2043r1.m7573h(companion, 0.0f, 1, null), null, interfaceC3048a3, 384, 8);
            interfaceC3048aMo12172C = interfaceC3048a3;
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.shaketoreport.view.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShakeToReportScreenKt.formContent$lambda$37(shakeToReportViewData, shakeToReportViewModelImpl, uiState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit formContent$lambda$36$lambda$17$lambda$16$lambda$15(ShakeToReportViewModelImpl shakeToReportViewModelImpl, Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        shakeToReportViewModelImpl.setLob(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit formContent$lambda$36$lambda$20$lambda$19$lambda$18(ShakeToReportViewModelImpl shakeToReportViewModelImpl, Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        shakeToReportViewModelImpl.setPath(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit formContent$lambda$36$lambda$23$lambda$22$lambda$21(ShakeToReportViewModelImpl shakeToReportViewModelImpl, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        shakeToReportViewModelImpl.updateTopic(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit formContent$lambda$36$lambda$26$lambda$25$lambda$24(ShakeToReportViewModelImpl shakeToReportViewModelImpl, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        shakeToReportViewModelImpl.updateDescription(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit formContent$lambda$36$lambda$29$lambda$28$lambda$27(ShakeToReportViewModelImpl shakeToReportViewModelImpl, Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        shakeToReportViewModelImpl.setSeverity(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit formContent$lambda$36$lambda$32$lambda$31$lambda$30(ShakeToReportViewModelImpl shakeToReportViewModelImpl, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        shakeToReportViewModelImpl.updateEmail(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit formContent$lambda$36$lambda$35$lambda$34$lambda$33(ShakeToReportViewModelImpl shakeToReportViewModelImpl) {
        shakeToReportViewModelImpl.submit();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit formContent$lambda$37(ShakeToReportViewData shakeToReportViewData, ShakeToReportViewModelImpl shakeToReportViewModelImpl, ShakeToReportUIState shakeToReportUIState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        formContent(shakeToReportViewData, shakeToReportViewModelImpl, shakeToReportUIState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void loadingContent(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1146491363);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1146491363, i14, -1, "com.expedia.bookings.shaketoreport.view.loadingContent (ShakeToReportScreen.kt:125)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7569d = C2043r1.m7569d(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            float f14 = 60;
            C2773l2.m10966b(C2024l.f10204a.mo7508d(C2043r1.m7557A(C2043r1.m7574i(C3519q2.m15206a(companion, "loadingIndicator"), C42759h.m134762p(f14)), C42759h.m134762p(f14)), companion2.m12802e()), 0L, 0.0f, 0L, 0, interfaceC3048aMo12172C, 0, 30);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.shaketoreport.view.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShakeToReportScreenKt.loadingContent$lambda$10(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadingContent$lambda$10(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        loadingContent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
