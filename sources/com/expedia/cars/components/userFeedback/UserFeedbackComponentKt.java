package com.expedia.cars.components.userFeedback;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.components.userFeedback.FeedbackEvent;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.feedback.Option;
import com.expedia.cars.data.feedback.UserFeedback;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.C75355b;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tl.CarAnalytics;

/* compiled from: UserFeedbackComponent.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a_\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aW\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aQ\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00180\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\r2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a5\u0010 \u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\rH\u0007¢\u0006\u0004\b \u0010!\u001aA\u0010&\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00182\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/cars/data/feedback/UserFeedback;", "userFeedback", "Lcom/expedia/cars/analytics/CarsTracking;", "tracking", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/cars/components/userFeedback/UserFeedbackViewModel;", "viewModel", "Lcom/expedia/cars/components/userFeedback/FeedbackResponse;", "result", "Lkotlin/Function0;", "", "onOptionClicked", "Lkotlin/Function1;", "", "onSubmit", "UserFeedbackComponent", "(Lcom/expedia/cars/data/feedback/UserFeedback;Lcom/expedia/cars/analytics/CarsTracking;Landroidx/compose/ui/Modifier;Lcom/expedia/cars/components/userFeedback/UserFeedbackViewModel;Lcom/expedia/cars/components/userFeedback/FeedbackResponse;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/components/userFeedback/FeedbackState;", "state", "Lcom/expedia/cars/components/userFeedback/FeedbackEvent;", "action", "FeedbackContent", "(Lcom/expedia/cars/components/userFeedback/FeedbackState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "isButtonActive", "FeedbackHeader", "(Lcom/expedia/cars/data/feedback/UserFeedback;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/components/userFeedback/Selection;", "selection", "userInput", "onValueChange", "FeedbackInput", "(Lcom/expedia/cars/components/userFeedback/Selection;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/details/CarActionableItem;", "submit", "isEnabled", "isLoading", "FeedbackSubmitButton", "(Lcom/expedia/cars/data/details/CarActionableItem;ZZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UserFeedbackComponentKt {

    /* compiled from: UserFeedbackComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SelectionState.values().length];
            try {
                iArr[SelectionState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectionState.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectionState.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SelectionState.OPTION_SELECTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FeedbackContent(@org.jetbrains.annotations.NotNull final com.expedia.cars.components.userFeedback.FeedbackState r23, androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.expedia.cars.components.userFeedback.FeedbackEvent, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.userFeedback.UserFeedbackComponentKt.FeedbackContent(com.expedia.cars.components.userFeedback.FeedbackState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackContent$lambda$10(FeedbackState feedbackState, Modifier modifier, Function1 function1, Function0 function0, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        FeedbackContent(feedbackState, modifier, function1, function0, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FeedbackContent$lambda$9$lambda$2$lambda$1(FeedbackState feedbackState, String option) {
        Intrinsics.checkNotNullParameter(option, "option");
        return Intrinsics.m123810e(feedbackState.getSelection().getTitle(), option);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackContent$lambda$9$lambda$4$lambda$3(Function1 function1, String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        function1.invoke(new FeedbackEvent.UpdateUserInput(input));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackContent$lambda$9$lambda$6$lambda$5(Function1 function1, FeedbackState feedbackState) {
        String userInput = feedbackState.getUserInput();
        if (userInput == null) {
            userInput = "";
        }
        function1.invoke(userInput);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FeedbackContent$lambda$9$lambda$8$lambda$7(FeedbackState feedbackState, String option) {
        Intrinsics.checkNotNullParameter(option, "option");
        return Intrinsics.m123810e(feedbackState.getSelection().getTitle(), option);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FeedbackHeader(final com.expedia.cars.data.feedback.UserFeedback r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.components.userFeedback.FeedbackEvent, kotlin.Unit> r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.userFeedback.UserFeedbackComponentKt.FeedbackHeader(com.expedia.cars.data.feedback.UserFeedback, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackHeader$lambda$20$lambda$19$lambda$18$lambda$14$lambda$13(Function1 function1, Option option, String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (!((Boolean) function1.invoke(option.getInputHeading())).booleanValue()) {
            str = str2;
        }
        C77035t.m241664t0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackHeader$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(Function1 function1, Option option, Function0 function0) {
        function1.invoke(new FeedbackEvent.UpdateSelection(new Selection(SelectionState.OPTION_SELECTION, option.getInputHeading(), option.getInputTextPlaceholder())));
        CarAnalytics analytics = option.getOption().getAction().getAnalytics();
        if (analytics != null) {
            function1.invoke(new FeedbackEvent.SendAnalytics(analytics));
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackHeader$lambda$21(UserFeedback userFeedback, Function1 function1, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        FeedbackHeader(userFeedback, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void FeedbackInput(@NotNull final Selection selection, String str, @NotNull final Function1<? super String, Unit> onValueChange, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2 = str;
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(77963838);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(selection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onValueChange) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(77963838, i16, -1, "com.expedia.cars.components.userFeedback.FeedbackInput (UserFeedbackComponent.kt:199)");
            }
            String title = selection.getTitle();
            String str3 = title == null ? "" : title;
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18465v0.m46468a(str3, cVar, C1998d1.m7350m(companion, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            String hint = selection.getHint();
            String str4 = hint != null ? hint : "";
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(2017120007);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.userFeedback.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UserFeedbackComponentKt.FeedbackInput$lambda$24$lambda$23$lambda$22(onValueChange, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            str2 = str;
            C75355b.m236223b(str4, modifierM7573h, str2, null, null, null, false, false, false, null, 8, null, (Function1) objMo12199O, interfaceC3048aMo12172C, ((i16 << 3) & 896) | 3120, 6, 3056);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.userFeedback.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserFeedbackComponentKt.FeedbackInput$lambda$25(selection, str2, onValueChange, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackInput$lambda$24$lambda$23$lambda$22(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackInput$lambda$25(Selection selection, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FeedbackInput(selection, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FeedbackSubmitButton(final com.expedia.cars.data.details.CarActionableItem r22, final boolean r23, final boolean r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.userFeedback.UserFeedbackComponentKt.FeedbackSubmitButton(com.expedia.cars.data.details.CarActionableItem, boolean, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackSubmitButton$lambda$28$lambda$27$lambda$26(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackSubmitButton$lambda$29(CarActionableItem carActionableItem, boolean z14, boolean z15, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        FeedbackSubmitButton(carActionableItem, z14, z15, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void UserFeedbackComponent(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.feedback.UserFeedback r24, @org.jetbrains.annotations.NotNull final com.expedia.cars.analytics.CarsTracking r25, androidx.compose.p019ui.Modifier r26, com.expedia.cars.components.userFeedback.UserFeedbackViewModel r27, final com.expedia.cars.components.userFeedback.FeedbackResponse r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.userFeedback.UserFeedbackComponentKt.UserFeedbackComponent(com.expedia.cars.data.feedback.UserFeedback, com.expedia.cars.analytics.CarsTracking, androidx.compose.ui.Modifier, com.expedia.cars.components.userFeedback.UserFeedbackViewModel, com.expedia.cars.components.userFeedback.FeedbackResponse, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserFeedbackComponent$lambda$0(UserFeedback userFeedback, CarsTracking carsTracking, Modifier modifier, UserFeedbackViewModel userFeedbackViewModel, FeedbackResponse feedbackResponse, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        UserFeedbackComponent(userFeedback, carsTracking, modifier, userFeedbackViewModel, feedbackResponse, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
